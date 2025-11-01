package in.co.sixdee.bss.com.ordercapture.service;

import com.bazaarvoice.jolt.JsonUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.PathNotFoundException;
import com.jayway.jsonpath.Predicate;
import in.co.sixdee.bss.com.ordercapture.config.exception.CommonException;
import in.co.sixdee.bss.com.ordercapture.config.exception.ConfigurationNotValidException;
import in.co.sixdee.bss.com.ordercapture.config.util.constants.CacheConstants;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.connector.RestConnector;
import in.co.sixdee.bss.common.dto.CallThirdPartyDTO;
import in.co.sixdee.bss.common.dto.CallThirdPartyDTO.TransportMethod;
import in.co.sixdee.bss.om.model.dto.BatchCallBackRequestDTO;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BatchCallBackService {
   private static final Logger log = LogManager.getLogger(BatchCallBackService.class);
   protected final GetDataFromCache cache;
   protected final RestConnector restConnector;
   @Autowired
   private ObjectMapper objectMapper;

   public void sendCallBackRequest(OrderFlowContext executionContext) {
      try {
         String request = this.createCallBackRequest(executionContext);
         CallThirdPartyDTO callThirdPartyDTO = this.initThirdPartyCallDetails(request);
         this.callThirdParty(executionContext, callThirdPartyDTO);
      } catch (Exception var4) {
         log.error("[APP]:: {} | Exception occurred in sendCallBackRequest: ", executionContext.getTraceId(), var4);
      }
   }

   protected String createCallBackRequest(OrderFlowContext executionContext) {
      BatchCallBackRequestDTO batchReq = new BatchCallBackRequestDTO();
      batchReq.setBatchId(executionContext.getBatchId());
      batchReq.setBatchRowSeqId(executionContext.getBatchRowSeqId());
      batchReq.setOrderId(
         executionContext.getOrder() != null && executionContext.getOrder().getOrderId() != null ? executionContext.getOrder().getOrderId() : null
      );
      batchReq.setStatus("Failed");
      batchReq.setFailureReason("500:System error! Unable to process the request");
      return JsonUtils.toJsonString(batchReq);
   }

   protected CallThirdPartyDTO initThirdPartyCallDetails(String request) throws CommonException, IllegalStateException {
      String thirdPartyId = "batch-service";
      CacheTableDataDTO thirdPartyUrlConfig = this.cache.getCacheDetailsFromDBMap(CacheConstants.CacheKeys.COM_THIRD_PARTY_URL_CONFIG.name(), thirdPartyId);
      if (Objects.isNull(thirdPartyUrlConfig)) {
         throw new ConfigurationNotValidException("url configuration not found for the third party id :: " + thirdPartyId);
      } else {
         return this.setupCallThirdPartyDto(thirdPartyUrlConfig, request);
      }
   }

   protected void callThirdParty(OrderFlowContext executionContext, CallThirdPartyDTO callThirdPartyDTO) {
      Map<String, String> headerMap = this.getHeaderMap(callThirdPartyDTO.getHeaders());
      if (headerMap != null) {
         callThirdPartyDTO.setHeaderMap(this.transformHeaders(headerMap, executionContext));
      }

      log.info("Sending CallBack to Batch MS");
      this.restConnector.postRequestAsync(callThirdPartyDTO);
   }

   protected Map<String, String> getHeaderMap(String headerParams) {
      Map<String, String> headerMap = null;

      try {
         if (StringUtils.isNotEmpty(headerParams)) {
            headerMap = new HashMap<>();
            String[] headerParam = headerParams.split(",");

            for (String header : headerParam) {
               if (header.contains("=")) {
                  String name = null;
                  String value = null;

                  try {
                     name = header.split("=")[0];
                     value = header.split("=")[1];
                     headerMap.put(name, value);
                  } catch (Exception var11) {
                     throw var11;
                  }
               }
            }
         }

         return headerMap;
      } catch (Exception var12) {
         throw var12;
      }
   }

   protected Map<String, String> transformHeaders(Map<String, String> headerMap, OrderFlowContext executionContext) {
      Set<Entry<String, String>> entrySet = null;
      Map<String, String> newMap = new HashMap<>();
      String path = null;
      String value = null;

      try {
         DocumentContext docContext = JsonPath.parse(this.objectMapper.writeValueAsString(executionContext));

         for (Entry<String, String> entry : headerMap.entrySet()) {
            if (entry.getValue().startsWith("@(") && entry.getValue().endsWith(")")) {
               path = entry.getValue().substring(2, entry.getValue().length() - 1);

               try {
                  value = (String)docContext.read(path, new Predicate[0]);
               } catch (PathNotFoundException var11) {
                  log.warn("Path {} not found!!!", path);
               }

               if (ObjectUtils.isNotEmpty(value)) {
                  newMap.put(entry.getKey(), value);
               }
            } else if (entry.getValue().startsWith("{") && entry.getValue().endsWith("}")) {
               newMap.put(entry.getKey(), (String)executionContext.getAttributes().get(entry.getValue().substring(1, entry.getValue().length() - 1)));
            } else {
               newMap.put(entry.getKey(), entry.getValue());
            }
         }
      } catch (Exception var12) {
         log.info("[APP]:: {} | Exception occurred in transformHeaders: ", executionContext.getTraceId(), var12);
      }

      return newMap;
   }

   protected CallThirdPartyDTO setupCallThirdPartyDto(CacheTableDataDTO thirdPartyUrlConfig, String request) {
      CallThirdPartyDTO callThirdPartyDTO = new CallThirdPartyDTO();
      callThirdPartyDTO.setThirdPartyId((String)thirdPartyUrlConfig.getNgTableData().get("THIRD_PARTY_ID"));
      callThirdPartyDTO.setUrl((String)thirdPartyUrlConfig.getNgTableData().get(CacheConstants.CacheFields.URL.name()));
      callThirdPartyDTO.setReadTimeout(
         NumberUtils.toInt((String)thirdPartyUrlConfig.getNgTableData().get(CacheConstants.CacheFields.READ_TIMEOUT.name()), 3000)
      );
      callThirdPartyDTO.setConnTimeout(
         NumberUtils.toInt((String)thirdPartyUrlConfig.getNgTableData().get(CacheConstants.CacheFields.CONNECTION_TIMEOUT.name()), 3000)
      );
      callThirdPartyDTO.setRequest(request);
      callThirdPartyDTO.setHeaders((String)thirdPartyUrlConfig.getNgTableData().get(CacheConstants.CacheFields.HEADERS.name()));
      callThirdPartyDTO.setTransportMethod(
         TransportMethod.valueOf((String)thirdPartyUrlConfig.getNgTableData().get(CacheConstants.CacheFields.TRANSPORT_METHOD.name()))
      );
      return callThirdPartyDTO;
   }

   public BatchCallBackService(final GetDataFromCache cache, final RestConnector restConnector) {
      this.cache = cache;
      this.restConnector = restConnector;
   }
}
