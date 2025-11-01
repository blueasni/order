/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ObjectUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package in.co.sixdee.bss.common.connector;

import in.co.sixdee.bss.common.dto.CallThirdPartyDTO;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HttpConnector {
    private static final Logger log = LogManager.getLogger(HttpConnector.class);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static CallThirdPartyDTO service(CallThirdPartyDTO callThirdPartyDTO) {
        Instant startTime = null;
        try {
            HttpConnector.logRequest(callThirdPartyDTO);
            startTime = Instant.now();
            switch (callThirdPartyDTO.getTransportMethod()) {
                case POST: {
                    HttpConnector.doPost(callThirdPartyDTO);
                    break;
                }
                case GET: {
                    HttpConnector.doGet(callThirdPartyDTO);
                    break;
                }
                case PUT: {
                    HttpConnector.doPut(callThirdPartyDTO);
                    break;
                }
                case PATCH: {
                    HttpConnector.doPatch(callThirdPartyDTO);
                    break;
                }
                case DELETE: {
                    HttpConnector.doDelete(callThirdPartyDTO);
                }
            }
            HttpConnector.logResponse(callThirdPartyDTO);
            long duration = Duration.between(startTime, Instant.now()).toMillis();
            callThirdPartyDTO.setTimeTaken(duration);
            log.info("Time taken for invoking third party {}: {} milli seconds", (Object)callThirdPartyDTO.getThirdPartyId(), (Object)duration);
        }
        catch (Exception e) {
            log.error("exception occurred while invoking third party {}, URL: {}, {}", (Object)callThirdPartyDTO.getThirdPartyId(), (Object)callThirdPartyDTO.getUrl(), (Object)e.getMessage(), (Object)e);
            callThirdPartyDTO.setError(true);
            callThirdPartyDTO.setResponseCode("424");
            callThirdPartyDTO.setStatus(CallThirdPartyDTO.CallStatus.Failure);
            if (e.getMessage().contains("ConnectTimeout")) {
                log.error("Connection timed out while invoking third party {}, URL: {}", (Object)callThirdPartyDTO.getThirdPartyId(), (Object)callThirdPartyDTO.getUrl());
                callThirdPartyDTO.setResponseMessage("Connection timed out");
            } else if (e.getMessage().contains("ReadTimeout")) {
                log.error("Read timed out while invoking third party {}, URL: {}", (Object)callThirdPartyDTO.getThirdPartyId(), (Object)callThirdPartyDTO.getUrl());
                callThirdPartyDTO.setResponseMessage("Read timed out");
            } else if (e.getMessage().contains("Connection refused")) {
                log.error("Connection refused while invoking third party {}, URL: {}", (Object)callThirdPartyDTO.getThirdPartyId(), (Object)callThirdPartyDTO.getUrl());
                callThirdPartyDTO.setResponseMessage("Connection refused");
            } else {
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

    public static void doGet(CallThirdPartyDTO callThirdPartyDTO) throws Exception {
        URL url = null;
        HttpURLConnection connection = null;
        BufferedReader in = null;
        String rspStr = null;
        try {
            url = callThirdPartyDTO.getUri().toURL();
            connection = (HttpURLConnection)url.openConnection();
            connection.setRequestMethod("GET");
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setReadTimeout(callThirdPartyDTO.getReadTimeout());
            connection.setConnectTimeout(callThirdPartyDTO.getConnTimeout());
            if (callThirdPartyDTO.getHeaderMap() != null) {
                for (Map.Entry<String, String> entry : callThirdPartyDTO.getHeaderMap().entrySet()) {
                    connection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (connection.getResponseCode() >= 200 && connection.getResponseCode() < 400) {
                in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
            } else if (ObjectUtils.isNotEmpty((Object)connection.getErrorStream())) {
                in = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8));
            }
            StringBuffer sb = new StringBuffer();
            int i = -1;
            if (ObjectUtils.isNotEmpty((Object)in)) {
                while ((i = in.read()) != -1) {
                    sb.append((char)i);
                }
            }
            rspStr = sb.toString();
            HttpConnector.populateDtoFromClientResponse(callThirdPartyDTO, connection, rspStr);
        }
        catch (IOException e) {
            log.error((Object)e);
            throw e;
        }
        catch (Exception e) {
            log.error(e.getMessage(), (Throwable)e);
            throw e;
        }
        finally {
            if (in != null) {
                in.close();
            }
            in = null;
            connection = null;
        }
    }

    public static void doPost(CallThirdPartyDTO callThirdPartyDTO) throws Exception {
        URL url = null;
        HttpURLConnection connection = null;
        BufferedReader in = null;
        Object query = null;
        String rspStr = null;
        BufferedWriter out = null;
        try {
            url = callThirdPartyDTO.getUri().toURL();
            connection = (HttpURLConnection)url.openConnection();
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setReadTimeout(callThirdPartyDTO.getReadTimeout());
            connection.setConnectTimeout(callThirdPartyDTO.getConnTimeout());
            connection.setDoOutput(true);
            connection.setDoInput(true);
            if (callThirdPartyDTO.getHeaderMap() != null) {
                for (Map.Entry<String, String> entry : callThirdPartyDTO.getHeaderMap().entrySet()) {
                    connection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (StringUtils.isNotEmpty((CharSequence)callThirdPartyDTO.getRequest())) {
                out = new BufferedWriter(new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8));
                out.write(callThirdPartyDTO.getRequest());
                out.flush();
                out.close();
            }
            if (connection.getResponseCode() >= 200 && connection.getResponseCode() < 400) {
                in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
            } else if (ObjectUtils.isNotEmpty((Object)connection.getErrorStream())) {
                in = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8));
            }
            StringBuffer sb = new StringBuffer();
            int i = -1;
            if (ObjectUtils.isNotEmpty((Object)in)) {
                while ((i = in.read()) != -1) {
                    sb.append((char)i);
                }
            }
            rspStr = sb.toString();
            HttpConnector.populateDtoFromClientResponse(callThirdPartyDTO, connection, rspStr);
        }
        catch (IOException e) {
            log.error((Object)e);
            throw e;
        }
        catch (Exception e) {
            log.error(e.getMessage(), (Throwable)e);
            throw e;
        }
        finally {
            if (out != null) {
                out.close();
            }
            out = null;
            if (in != null) {
                in.close();
            }
            in = null;
            connection = null;
        }
    }

    public static void doPut(CallThirdPartyDTO callThirdPartyDTO) throws Exception {
        URL url = null;
        HttpURLConnection connection = null;
        BufferedReader in = null;
        Object query = null;
        String rspStr = null;
        BufferedWriter out = null;
        try {
            url = callThirdPartyDTO.getUri().toURL();
            connection = (HttpURLConnection)url.openConnection();
            connection.setRequestMethod("PUT");
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setReadTimeout(callThirdPartyDTO.getReadTimeout());
            connection.setConnectTimeout(callThirdPartyDTO.getConnTimeout());
            connection.setDoOutput(true);
            connection.setDoInput(true);
            if (callThirdPartyDTO.getHeaderMap() != null) {
                for (Map.Entry<String, String> entry : callThirdPartyDTO.getHeaderMap().entrySet()) {
                    connection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (StringUtils.isNotEmpty((CharSequence)callThirdPartyDTO.getRequest())) {
                out = new BufferedWriter(new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8));
                out.write(callThirdPartyDTO.getRequest());
                out.flush();
                out.close();
            }
            if (connection.getResponseCode() >= 200 && connection.getResponseCode() < 400) {
                in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
            } else if (ObjectUtils.isNotEmpty((Object)connection.getErrorStream())) {
                in = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8));
            }
            StringBuffer sb = new StringBuffer();
            int i = -1;
            if (ObjectUtils.isNotEmpty((Object)in)) {
                while ((i = in.read()) != -1) {
                    sb.append((char)i);
                }
            }
            rspStr = sb.toString();
            HttpConnector.populateDtoFromClientResponse(callThirdPartyDTO, connection, rspStr);
        }
        catch (IOException e) {
            log.error((Object)e);
            throw e;
        }
        catch (Exception e) {
            log.error(e.getMessage(), (Throwable)e);
            throw e;
        }
        finally {
            if (out != null) {
                out.close();
            }
            out = null;
            if (in != null) {
                in.close();
            }
            in = null;
            connection = null;
        }
    }

    public static void doPatch(CallThirdPartyDTO callThirdPartyDTO) throws Exception {
        URL url = null;
        HttpURLConnection connection = null;
        BufferedReader in = null;
        Object query = null;
        String rspStr = null;
        BufferedWriter out = null;
        try {
            url = callThirdPartyDTO.getUri().toURL();
            connection = (HttpURLConnection)url.openConnection();
            connection.setRequestProperty("X-HTTP-Method-Override", "PATCH");
            connection.setRequestMethod("PATCH");
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setReadTimeout(callThirdPartyDTO.getReadTimeout());
            connection.setConnectTimeout(callThirdPartyDTO.getConnTimeout());
            connection.setDoOutput(true);
            connection.setDoInput(true);
            if (callThirdPartyDTO.getHeaderMap() != null) {
                for (Map.Entry<String, String> entry : callThirdPartyDTO.getHeaderMap().entrySet()) {
                    connection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (StringUtils.isNotEmpty((CharSequence)callThirdPartyDTO.getRequest())) {
                out = new BufferedWriter(new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8));
                out.write(callThirdPartyDTO.getRequest());
                out.flush();
                out.close();
            }
            if (connection.getResponseCode() >= 200 && connection.getResponseCode() < 400) {
                in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
            } else if (ObjectUtils.isNotEmpty((Object)connection.getErrorStream())) {
                in = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8));
            }
            StringBuffer sb = new StringBuffer();
            int i = -1;
            if (ObjectUtils.isNotEmpty((Object)in)) {
                while ((i = in.read()) != -1) {
                    sb.append((char)i);
                }
            }
            rspStr = sb.toString();
            HttpConnector.populateDtoFromClientResponse(callThirdPartyDTO, connection, rspStr);
        }
        catch (IOException e) {
            log.error((Object)e);
            throw e;
        }
        catch (Exception e) {
            log.error(e.getMessage(), (Throwable)e);
            throw e;
        }
        finally {
            if (out != null) {
                out.close();
            }
            out = null;
            if (in != null) {
                in.close();
            }
            in = null;
            connection = null;
        }
    }

    public static void doDelete(CallThirdPartyDTO callThirdPartyDTO) throws Exception {
        URL url = null;
        HttpURLConnection connection = null;
        BufferedReader in = null;
        Object query = null;
        String rspStr = null;
        BufferedWriter out = null;
        try {
            url = callThirdPartyDTO.getUri().toURL();
            connection = (HttpURLConnection)url.openConnection();
            connection.setRequestMethod("DELETE");
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setReadTimeout(callThirdPartyDTO.getReadTimeout());
            connection.setConnectTimeout(callThirdPartyDTO.getConnTimeout());
            connection.setDoOutput(true);
            connection.setDoInput(true);
            if (callThirdPartyDTO.getHeaderMap() != null) {
                for (Map.Entry<String, String> entry : callThirdPartyDTO.getHeaderMap().entrySet()) {
                    connection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (StringUtils.isNotEmpty((CharSequence)callThirdPartyDTO.getRequest())) {
                out = new BufferedWriter(new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8));
                out.write(callThirdPartyDTO.getRequest());
                out.flush();
                out.close();
            }
            if (connection.getResponseCode() >= 200 && connection.getResponseCode() < 400) {
                in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
            } else if (ObjectUtils.isNotEmpty((Object)connection.getErrorStream())) {
                in = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8));
            }
            StringBuffer sb = new StringBuffer();
            int i = -1;
            if (ObjectUtils.isNotEmpty((Object)in)) {
                while ((i = in.read()) != -1) {
                    sb.append((char)i);
                }
            }
            rspStr = sb.toString();
            HttpConnector.populateDtoFromClientResponse(callThirdPartyDTO, connection, rspStr);
        }
        catch (IOException e) {
            log.error((Object)e);
            throw e;
        }
        catch (Exception e) {
            log.error(e.getMessage(), (Throwable)e);
            throw e;
        }
        finally {
            if (out != null) {
                out.close();
            }
            out = null;
            if (in != null) {
                in.close();
            }
            in = null;
            connection = null;
        }
    }

    private static void populateDtoFromClientResponse(CallThirdPartyDTO callThirdPartyDTO, HttpURLConnection connection, String rspStr) throws Exception {
        callThirdPartyDTO.setResponse(rspStr);
        callThirdPartyDTO.setResponseCode(String.valueOf(connection.getResponseCode()));
        callThirdPartyDTO.setResponseMessage(connection.getResponseMessage());
        HashMap<String, String> responseHeaders = new HashMap<String, String>();
        for (Map.Entry<String, List<String>> header : connection.getHeaderFields().entrySet()) {
            responseHeaders.put(header.getKey(), String.join((CharSequence)",", (Iterable<? extends CharSequence>)header.getValue()));
        }
        callThirdPartyDTO.setResponseHeaders(responseHeaders);
    }

    private static void logRequest(CallThirdPartyDTO callThirdPartyDTO) {
        StringBuilder msg = new StringBuilder();
        msg.append("Request sending [");
        msg.append((Object)callThirdPartyDTO.getTransportMethod()).append(' ');
        msg.append(callThirdPartyDTO.getUri());
        msg.append(", third part id=").append(callThirdPartyDTO.getThirdPartyId());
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
}

