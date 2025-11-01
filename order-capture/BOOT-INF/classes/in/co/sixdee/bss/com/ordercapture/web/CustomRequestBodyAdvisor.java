package in.co.sixdee.bss.com.ordercapture.web;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.core.ErrorDetail;
import in.co.sixdee.bss.common.logging.LogService;
import in.co.sixdee.bss.common.vaidation.RequestValidationException;
import in.co.sixdee.bss.common.vaidation.ValidationUtils;
import java.lang.reflect.Type;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.RequestBodyAdviceAdapter;

@ControllerAdvice
public class CustomRequestBodyAdvisor extends RequestBodyAdviceAdapter {
   private static final Logger log = LogManager.getLogger(CustomRequestBodyAdvisor.class);
   private final LogService loggingService;
   private final HttpServletRequest httpServletRequest;
   private final ValidationUtils validationUtils;
   private final GetDataFromCache cache;
   private final ObjectMapper objectMapper;

   public boolean supports(MethodParameter methodParameter, Type type, Class<? extends HttpMessageConverter<?>> aClass) {
      return true;
   }

   public Object afterBodyRead(
      Object body, HttpInputMessage inputMessage, MethodParameter parameter, Type targetType, Class<? extends HttpMessageConverter<?>> converterType
   ) {
      this.validateBody(this.httpServletRequest.getRequestURI(), body);
      return super.afterBodyRead(body, inputMessage, parameter, targetType, converterType);
   }

   public void validateBody(String uri, Object body) {
      CacheTableDataDTO validationConfig = this.cache.getCacheDetailsFromDBMap("PAYLOAD_VALIDATION_CONFIG", uri);
      if (validationConfig != null && BooleanUtils.toBoolean((String)validationConfig.getNgTableData().get("ENABLE_VALIDATION"))) {
         try {
            List<ErrorDetail> validationErrors = this.validationUtils
               .validateRequest(uri, this.objectMapper.readTree(this.objectMapper.writeValueAsString(body)));
            if (validationErrors != null && !validationErrors.isEmpty()) {
               throw new RequestValidationException("Request validation failed!", validationErrors);
            } else {
               log.info("Successfully validated request. no errors found");
            }
         } catch (JsonProcessingException var5) {
            throw new RequestValidationException("Invalid Json");
         }
      } else {
         log.info("Payload validation is not configured or disabled for the uri {}", uri);
      }
   }

   public CustomRequestBodyAdvisor(
      final LogService loggingService,
      final HttpServletRequest httpServletRequest,
      final ValidationUtils validationUtils,
      final GetDataFromCache cache,
      final ObjectMapper objectMapper
   ) {
      this.loggingService = loggingService;
      this.httpServletRequest = httpServletRequest;
      this.validationUtils = validationUtils;
      this.cache = cache;
      this.objectMapper = objectMapper;
   }
}
