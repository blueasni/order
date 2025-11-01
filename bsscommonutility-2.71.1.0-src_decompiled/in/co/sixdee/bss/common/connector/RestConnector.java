/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelOption
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.reactivestreams.Publisher
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.client.reactive.ClientHttpConnector
 *  org.springframework.http.client.reactive.ReactorClientHttpConnector
 *  org.springframework.web.reactive.function.client.ExchangeFilterFunction
 *  org.springframework.web.reactive.function.client.WebClient
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 *  org.springframework.web.reactive.function.client.WebClient$RequestBodySpec
 *  reactor.core.publisher.Mono
 *  reactor.netty.http.client.HttpClient
 *  reactor.netty.http.client.HttpClientRequest
 *  reactor.netty.resources.ConnectionProvider
 *  reactor.netty.resources.ConnectionProvider$Builder
 */
package in.co.sixdee.bss.common.connector;

import in.co.sixdee.bss.common.config.AppProperties;
import in.co.sixdee.bss.common.core.ThirdPartyFailureException;
import in.co.sixdee.bss.common.dto.CallThirdPartyDTO;
import io.netty.channel.ChannelOption;
import java.net.URI;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.reactivestreams.Publisher;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.reactive.ClientHttpConnector;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;
import reactor.netty.http.client.HttpClientRequest;
import reactor.netty.resources.ConnectionProvider;

public class RestConnector {
    private static final Logger log = LogManager.getLogger(RestConnector.class);
    private WebClient webClient;

    public RestConnector(WebClient.Builder builder, AppProperties applicationProperties) {
        this.buildWebClient(builder, applicationProperties);
    }

    private static void logRequest(CallThirdPartyDTO callThirdPartyDTO) {
        StringBuilder msg = new StringBuilder();
        msg.append("Request sending [");
        msg.append((Object)callThirdPartyDTO.getTransportMethod()).append(' ');
        msg.append(callThirdPartyDTO.getUri());
        msg.append(", third party id=").append(callThirdPartyDTO.getThirdPartyId());
        if (callThirdPartyDTO.getHeaderMap() != null) {
            msg.append(", headers=").append(callThirdPartyDTO.getHeaderMap());
        }
        if (callThirdPartyDTO.getRequest() != null) {
            msg.append(", payload=").append(callThirdPartyDTO.getRequest());
        }
        log.info(msg.toString());
    }

    private static void logResponse(CallThirdPartyDTO callThirdPartyDTO) {
        StringBuilder msg = new StringBuilder();
        msg.append("Response received [");
        msg.append("status=").append(callThirdPartyDTO.getResponseCode());
        if (callThirdPartyDTO.getHeaderMap() != null) {
            msg.append(", headers=").append(callThirdPartyDTO.getHeaderMap());
        }
        if (callThirdPartyDTO.getResponse() != null) {
            msg.append(", payload=").append(callThirdPartyDTO.getResponse());
        }
        log.info(msg.toString());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CallThirdPartyDTO service(CallThirdPartyDTO callThirdPartyDTO) {
        Instant startTime = null;
        try {
            RestConnector.logRequest(callThirdPartyDTO);
            startTime = Instant.now();
            switch (callThirdPartyDTO.getTransportMethod()) {
                case POST: {
                    this.doPost(callThirdPartyDTO);
                    break;
                }
                case GET: {
                    this.doGet(callThirdPartyDTO);
                    break;
                }
                case PUT: {
                    this.doPut(callThirdPartyDTO);
                    break;
                }
                case PATCH: {
                    this.doPatch(callThirdPartyDTO);
                    break;
                }
                case DELETE: {
                    this.doDelete(callThirdPartyDTO);
                }
            }
            RestConnector.logResponse(callThirdPartyDTO);
        }
        catch (ThirdPartyFailureException tpe) {
            this.populateErrorResponse(tpe, callThirdPartyDTO);
        }
        catch (Exception e) {
            log.error("exception occurred ", (Throwable)e);
            callThirdPartyDTO.setError(true);
            callThirdPartyDTO.setStatus(CallThirdPartyDTO.CallStatus.Failure);
            if (e.getMessage().contains("ConnectTimeout")) {
                callThirdPartyDTO.setResponseCode("425");
                callThirdPartyDTO.setResponseMessage("Connection timed out while invoking third party :: " + callThirdPartyDTO.getThirdPartySystem());
            } else if (e.getMessage().contains("ReadTimeout")) {
                callThirdPartyDTO.setResponseCode("424");
                callThirdPartyDTO.setResponseMessage("Read timed out while invoking third party :: " + callThirdPartyDTO.getThirdPartySystem());
            } else if (e.getMessage().contains("Connection refused")) {
                callThirdPartyDTO.setResponseCode("425");
                callThirdPartyDTO.setResponseMessage("Connection refused while invoking third party :: " + callThirdPartyDTO.getThirdPartySystem());
            } else {
                callThirdPartyDTO.setResponseCode("426");
                callThirdPartyDTO.setResponseMessage(e.getMessage());
            }
        }
        finally {
            if (startTime != null) {
                long duration = Duration.between(startTime, Instant.now()).toMillis();
                callThirdPartyDTO.setTimeTaken(duration);
                log.info("Time taken for invoking third party {}: {} milli seconds", (Object)callThirdPartyDTO.getThirdPartyId(), (Object)duration);
            }
        }
        return callThirdPartyDTO;
    }

    private void populateErrorResponse(ThirdPartyFailureException e, CallThirdPartyDTO callThirdPartyDTO) {
        callThirdPartyDTO.setError(true);
        callThirdPartyDTO.setStatus(CallThirdPartyDTO.CallStatus.Failure);
        callThirdPartyDTO.setResponseCode(e.getHttpStatus());
        callThirdPartyDTO.setResponseMessage(e.getStatusValue());
        if (!e.getResponse().equalsIgnoreCase("empty")) {
            callThirdPartyDTO.setResponse(e.getResponse());
        }
        RestConnector.logResponse(callThirdPartyDTO);
    }

    public void doGet(CallThirdPartyDTO callThirdPartyDTO) {
        ResponseEntity clientResponse = (ResponseEntity)this.webClient.get().uri(callThirdPartyDTO.getUri()).httpRequest(httpRequest -> {
            HttpClientRequest reactorRequest = (HttpClientRequest)httpRequest.getNativeRequest();
            reactorRequest.responseTimeout(Duration.ofMillis(callThirdPartyDTO.getReadTimeout()));
        }).headers(httpHeaders -> this.setHttpHeaders((HttpHeaders)httpHeaders, callThirdPartyDTO.getHeaderMap())).retrieve().toEntity(String.class).block();
        this.populateDtoFromClientResponse(callThirdPartyDTO, clientResponse);
    }

    public void doPost(CallThirdPartyDTO callThirdPartyDTO) {
        ResponseEntity clientResponse = StringUtils.isNotEmpty((CharSequence)callThirdPartyDTO.getRequest()) ? (ResponseEntity)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClient.post().uri(callThirdPartyDTO.getUri())).httpRequest(httpRequest -> {
            HttpClientRequest reactorRequest = (HttpClientRequest)httpRequest.getNativeRequest();
            reactorRequest.responseTimeout(Duration.ofMillis(callThirdPartyDTO.getReadTimeout()));
        })).headers(httpHeaders -> this.setHttpHeaders((HttpHeaders)httpHeaders, callThirdPartyDTO.getHeaderMap()))).body((Publisher)Mono.just((Object)callThirdPartyDTO.getRequest()), String.class).retrieve().toEntity(String.class).block() : (ResponseEntity)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClient.post().uri(callThirdPartyDTO.getUri())).httpRequest(httpRequest -> {
            HttpClientRequest reactorRequest = (HttpClientRequest)httpRequest.getNativeRequest();
            reactorRequest.responseTimeout(Duration.ofMillis(callThirdPartyDTO.getReadTimeout()));
        })).headers(httpHeaders -> this.setHttpHeaders((HttpHeaders)httpHeaders, callThirdPartyDTO.getHeaderMap()))).retrieve().toEntity(String.class).block();
        this.populateDtoFromClientResponse(callThirdPartyDTO, clientResponse);
    }

    public void doPut(CallThirdPartyDTO callThirdPartyDTO) {
        ResponseEntity clientResponse = (ResponseEntity)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClient.put().uri(callThirdPartyDTO.getUri())).httpRequest(httpRequest -> {
            HttpClientRequest reactorRequest = (HttpClientRequest)httpRequest.getNativeRequest();
            reactorRequest.responseTimeout(Duration.ofMillis(callThirdPartyDTO.getReadTimeout()));
        })).headers(httpHeaders -> this.setHttpHeaders((HttpHeaders)httpHeaders, callThirdPartyDTO.getHeaderMap()))).body((Publisher)Mono.just((Object)callThirdPartyDTO.getRequest()), String.class).retrieve().toEntity(String.class).block();
        this.populateDtoFromClientResponse(callThirdPartyDTO, clientResponse);
    }

    public void doPatch(CallThirdPartyDTO callThirdPartyDTO) {
        ResponseEntity clientResponse = (ResponseEntity)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClient.patch().uri(callThirdPartyDTO.getUri())).httpRequest(httpRequest -> {
            HttpClientRequest reactorRequest = (HttpClientRequest)httpRequest.getNativeRequest();
            reactorRequest.responseTimeout(Duration.ofMillis(callThirdPartyDTO.getReadTimeout()));
        })).headers(httpHeaders -> this.setHttpHeaders((HttpHeaders)httpHeaders, callThirdPartyDTO.getHeaderMap()))).body((Publisher)Mono.just((Object)callThirdPartyDTO.getRequest()), String.class).retrieve().toEntity(String.class).block();
        this.populateDtoFromClientResponse(callThirdPartyDTO, clientResponse);
    }

    public void doDelete(CallThirdPartyDTO callThirdPartyDto) {
        ResponseEntity clientResponse = StringUtils.isNotEmpty((CharSequence)callThirdPartyDto.getRequest()) ? (ResponseEntity)((WebClient.RequestBodySpec)this.webClient.delete().uri(callThirdPartyDto.getUri()).httpRequest(httpRequest -> {
            HttpClientRequest reactorRequest = (HttpClientRequest)httpRequest.getNativeRequest();
            reactorRequest.responseTimeout(Duration.ofMillis(callThirdPartyDto.getReadTimeout()));
        }).headers(httpHeaders -> this.setHttpHeaders((HttpHeaders)httpHeaders, callThirdPartyDto.getHeaderMap()))).body((Publisher)Mono.just((Object)callThirdPartyDto.getRequest()), String.class).retrieve().toEntity(String.class).block() : (ResponseEntity)this.webClient.delete().uri(callThirdPartyDto.getUri()).httpRequest(httpRequest -> {
            HttpClientRequest reactorRequest = (HttpClientRequest)httpRequest.getNativeRequest();
            reactorRequest.responseTimeout(Duration.ofMillis(callThirdPartyDto.getReadTimeout()));
        }).headers(httpHeaders -> this.setHttpHeaders((HttpHeaders)httpHeaders, callThirdPartyDto.getHeaderMap())).retrieve().toEntity(String.class).block();
        this.populateDtoFromClientResponse(callThirdPartyDto, clientResponse);
    }

    private void populateDtoFromClientResponse(CallThirdPartyDTO callThirdPartyDTO, ResponseEntity responseEntity) {
        if (responseEntity == null) {
            return;
        }
        if (responseEntity.getBody() != null) {
            callThirdPartyDTO.setResponse(responseEntity.getBody().toString());
        }
        callThirdPartyDTO.setResponseCode(String.valueOf(responseEntity.getStatusCode().value()));
        callThirdPartyDTO.setResponseMessage(responseEntity.getStatusCode().getReasonPhrase());
        HashMap<String, String> responseHeaders = new HashMap<String, String>();
        for (Map.Entry header : responseEntity.getHeaders().entrySet()) {
            responseHeaders.put((String)header.getKey(), String.join((CharSequence)",", (Iterable)header.getValue()));
        }
        callThirdPartyDTO.setResponseHeaders(responseHeaders);
    }

    private void buildWebClient(WebClient.Builder builder, AppProperties appProperties) {
        HttpClient httpClient = null;
        if (appProperties.isConnectionPoolEnabled()) {
            ConnectionProvider connectionProvider = ((ConnectionProvider.Builder)((ConnectionProvider.Builder)((ConnectionProvider.Builder)((ConnectionProvider.Builder)((ConnectionProvider.Builder)ConnectionProvider.builder((String)"http-connection-pool-provider").maxConnections(appProperties.getMaxPoolSize())).maxIdleTime(Duration.ofMillis(appProperties.getMaxIdleTime()))).maxLifeTime(Duration.ofMillis(appProperties.getMaxLifeTime()))).pendingAcquireTimeout(Duration.ofMillis(appProperties.getPendingTimeout()))).evictInBackground(Duration.ofMillis(appProperties.getEvictInBackground()))).build();
            httpClient = ((HttpClient)HttpClient.create((ConnectionProvider)connectionProvider).option(ChannelOption.CONNECT_TIMEOUT_MILLIS, (Object)appProperties.getConnectTimeout())).wiretap(appProperties.isWireTapEnable());
        } else {
            httpClient = ((HttpClient)HttpClient.newConnection().option(ChannelOption.CONNECT_TIMEOUT_MILLIS, (Object)appProperties.getConnectTimeout())).wiretap(appProperties.isWireTapEnable());
        }
        this.webClient = builder.filter(this.errorHandler()).clientConnector((ClientHttpConnector)new ReactorClientHttpConnector(httpClient)).build();
    }

    private ExchangeFilterFunction errorHandler() {
        return ExchangeFilterFunction.ofResponseProcessor(clientResponse -> {
            if (clientResponse.statusCode().is5xxServerError() || clientResponse.statusCode().is4xxClientError()) {
                return clientResponse.bodyToMono(String.class).defaultIfEmpty((Object)"empty").flatMap(errorBody -> Mono.error((Throwable)new ThirdPartyFailureException(String.valueOf(clientResponse.statusCode().value()), clientResponse.statusCode().getReasonPhrase().toString(), (String)errorBody)));
            }
            return Mono.just((Object)clientResponse);
        });
    }

    private void setHttpHeaders(HttpHeaders httpHeaders, Map<String, String> headers) {
        if (headers == null || headers.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            httpHeaders.add(entry.getKey(), entry.getValue());
        }
    }

    public Mono<String> postRequestAsync(URI uri, int readTimeout, int connectionTimeout, String request, Map<String, String> headers) {
        Mono response = ((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClient.post().uri(uri)).headers(httpHeaders -> this.setHttpHeaders((HttpHeaders)httpHeaders, headers))).accept(new MediaType[]{MediaType.APPLICATION_JSON})).bodyValue((Object)request).retrieve().onStatus(HttpStatus::is4xxClientError, notFount -> {
            Mono errorMessage = notFount.bodyToMono(String.class);
            return errorMessage.flatMap(message -> {
                throw new RuntimeException("4xx from target source");
            });
        }).onStatus(HttpStatus::is5xxServerError, errorResponse -> {
            Mono errorMessage = errorResponse.bodyToMono(String.class);
            return errorMessage.flatMap(message -> {
                throw new RuntimeException("5xx from target source");
            });
        }).bodyToMono(String.class);
        response.subscribe(arg_0 -> ((Logger)log).info(arg_0));
        return response;
    }

    public Mono<String> postRequestAsync(CallThirdPartyDTO callThirdPartyDTO) {
        RestConnector.logRequest(callThirdPartyDTO);
        Mono response = ((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClient.post().uri(callThirdPartyDTO.getUrl(), new Object[0])).httpRequest(httpRequest -> {
            HttpClientRequest reactorRequest = (HttpClientRequest)httpRequest.getNativeRequest();
            reactorRequest.responseTimeout(Duration.ofMillis(callThirdPartyDTO.getReadTimeout()));
        })).headers(httpHeaders -> this.setHttpHeaders((HttpHeaders)httpHeaders, callThirdPartyDTO.getHeaderMap()))).accept(new MediaType[]{MediaType.APPLICATION_JSON})).bodyValue((Object)callThirdPartyDTO.getRequest()).retrieve().bodyToMono(String.class);
        response.subscribe(arg_0 -> ((Logger)log).info(arg_0));
        return response;
    }
}

