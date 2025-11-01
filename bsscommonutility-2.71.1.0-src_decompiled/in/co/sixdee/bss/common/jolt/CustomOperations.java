/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.bazaarvoice.jolt.JsonUtils
 *  com.bazaarvoice.jolt.common.Optional
 *  com.bazaarvoice.jolt.modifier.function.Function
 *  com.bazaarvoice.jolt.modifier.function.Function$ListFunction
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  org.apache.commons.lang3.ObjectUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package in.co.sixdee.bss.common.jolt;

import com.bazaarvoice.jolt.JsonUtils;
import com.bazaarvoice.jolt.common.Optional;
import com.bazaarvoice.jolt.modifier.function.Function;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.util.ApplicationContextUtils;
import in.co.sixdee.bss.common.util.SequenceGenerator;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CustomOperations {
    private static final Logger log = LogManager.getLogger(CustomOperations.class);
    protected static GetDataFromCache cache = ApplicationContextUtils.getBean(GetDataFromCache.class);
    protected static ObjectMapper objectMapper = ApplicationContextUtils.getBean(ObjectMapper.class);

    protected static String getApplicationConfigValue(String configName) {
        CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", configName);
        return appConfig.getNgTableData().get("CONFIG_VALUE");
    }

    protected static final class getFirstDayOfNextMonth
    implements Function {
        protected getFirstDayOfNextMonth() {
        }

        public Optional<Object> apply(Object ... args) {
            String output = null;
            try {
                String ipDatePattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
                if (ObjectUtils.isNotEmpty((Object)args[0])) {
                    ipDatePattern = String.valueOf(args[0]);
                }
                YearMonth currentYearMonth = YearMonth.now();
                LocalDate firstDayOfNextMonth = currentYearMonth.plusMonths(1L).atDay(1);
                DateTimeFormatter pattern = DateTimeFormatter.ofPattern(ipDatePattern);
                output = firstDayOfNextMonth.atStartOfDay().format(pattern);
            }
            catch (Exception e) {
                log.warn("Exception occured in getFirstDayOfNextMonth CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of((Object)output);
        }
    }

    protected static final class getLastDayOfCurrentMonth
    implements Function {
        protected getLastDayOfCurrentMonth() {
        }

        public Optional<Object> apply(Object ... args) {
            String output = null;
            try {
                String ipDatePattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
                if (ObjectUtils.isNotEmpty((Object)args[0])) {
                    ipDatePattern = String.valueOf(args[0]);
                }
                YearMonth currentYearMonth = YearMonth.now();
                LocalDate lastDayOfMonth = currentYearMonth.atEndOfMonth();
                DateTimeFormatter pattern = DateTimeFormatter.ofPattern(ipDatePattern);
                output = lastDayOfMonth.atTime(23, 59, 59).format(pattern);
            }
            catch (Exception e) {
                log.warn("Exception occured in getLastDayOfCurrentMonth CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of((Object)output);
        }
    }

    public static final class lmsLanguageValue
    implements Function {
        public Optional<Object> apply(Object ... args) {
            String lmsLanguageValue2 = null;
            try {
                if (args != null && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0]))) {
                    CacheTableDataDTO languageValueConfig = null;
                    String incomingLanguageId = String.valueOf(args[0]);
                    if (ObjectUtils.isNotEmpty((Object)cache.getCacheDetailsFromDBMap("COM_LANGUAGE_VALUES_BY_LANGUAGE_ID", incomingLanguageId))) {
                        languageValueConfig = cache.getCacheDetailsFromDBMap("COM_LANGUAGE_VALUES_BY_LANGUAGE_ID", incomingLanguageId);
                        lmsLanguageValue2 = languageValueConfig.getNgTableData().get("LMS_LANGUAGE_VALUE");
                    }
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(lmsLanguageValue2);
        }
    }

    public static final class formatDateTime
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argList) {
            LocalDateTime inputDate = null;
            DateTimeFormatter inputFormat = null;
            DateTimeFormatter outputFormat = null;
            try {
                if (argList.size() < 3 || argList.get(0) == null || argList.get(1) == null || argList.get(2) == null) {
                    return Optional.empty();
                }
                inputFormat = DateTimeFormatter.ofPattern(String.valueOf(argList.get(1)));
                outputFormat = DateTimeFormatter.ofPattern(String.valueOf(argList.get(2)));
                inputDate = LocalDateTime.parse(String.valueOf(argList.get(0)), inputFormat);
            }
            catch (Exception e) {
                log.warn(" given format was not proper so sending back the same input");
                return Optional.of((Object)String.valueOf(argList.get(0)));
            }
            return Optional.of((Object)inputDate.format(outputFormat).toString());
        }
    }

    public static final class formatBareDate
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argIntList) {
            LocalDate inDate = null;
            DateTimeFormatter outputFormat = null;
            try {
                if (argIntList.size() < 3 || argIntList.get(0) == null || argIntList.get(1) == null || argIntList.get(2) == null) {
                    return Optional.empty();
                }
                DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern(String.valueOf(argIntList.get(1)));
                outputFormat = DateTimeFormatter.ofPattern(String.valueOf(argIntList.get(2)));
                inDate = LocalDate.parse(String.valueOf(argIntList.get(0)), inputFormat);
            }
            catch (Exception e) {
                log.warn(" given format was not proper so sending back the same input");
                return Optional.of((Object)String.valueOf(argIntList.get(0)));
            }
            return Optional.of((Object)inDate.atStartOfDay().format(outputFormat).toString());
        }
    }

    public static final class getTopUpConfigValue
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argIntList) {
            String configValue = null;
            try {
                if (argIntList.size() <= 2 || ObjectUtils.isEmpty((Object)argIntList.get(0)) || ObjectUtils.isEmpty((Object)argIntList.get(1)) || ObjectUtils.isEmpty((Object)argIntList.get(2))) {
                    return Optional.empty();
                }
                if (argIntList.size() > 2 && ObjectUtils.isNotEmpty(argIntList) && ObjectUtils.isNotEmpty((Object)argIntList.get(0)) && ObjectUtils.isNotEmpty((Object)argIntList.get(1)) && ObjectUtils.isNotEmpty((Object)argIntList.get(2))) {
                    CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("COM_TOPUP_CONFIG_DETAILS", String.valueOf(argIntList.get(0)) + "_" + String.valueOf(argIntList.get(1)));
                    configValue = appConfig.getNgTableData().get(String.valueOf(argIntList.get(2)));
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(configValue);
        }
    }

    public static final class getContractExpiryDate
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argIntList) {
            String contractFrequency = null;
            String expiryDate = null;
            Calendar c = null;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            Date contractExpiry = null;
            try {
                if (ObjectUtils.isEmpty((Object)argIntList.get(0))) {
                    return Optional.empty();
                }
                int contractPeriod = Integer.parseInt(String.valueOf(argIntList.get(0)));
                try {
                    contractFrequency = ObjectUtils.isNotEmpty((Object)argIntList.get(1)) ? String.valueOf(argIntList.get(1)) : "default";
                }
                catch (Exception e) {
                    contractFrequency = "default";
                }
                c = Calendar.getInstance();
                if (Objects.nonNull(contractPeriod)) {
                    switch (contractFrequency) {
                        case "2": {
                            c.add(2, contractPeriod);
                            break;
                        }
                        case "3": {
                            c.add(1, contractPeriod);
                            break;
                        }
                        default: {
                            c.add(2, contractPeriod);
                        }
                    }
                }
                contractExpiry = c.getTime();
                expiryDate = simpleDateFormat.format(contractExpiry);
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of((Object)expiryDate);
        }
    }

    public static final class getOcsSubscriptionId
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argIntList) {
            String ocsSubscriptionId = null;
            try {
                if (argIntList.size() < 2 || ObjectUtils.isEmpty((Object)argIntList.get(0)) || ObjectUtils.isEmpty((Object)argIntList.get(1))) {
                    return Optional.empty();
                }
                String planId = String.valueOf(argIntList.get(0));
                Map subscriptionIdMap = (Map)argIntList.get(1);
                ocsSubscriptionId = (String)subscriptionIdMap.get(planId);
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of((Object)ocsSubscriptionId);
        }
    }

    public static final class getSystemConfigValue
    implements Function {
        public Optional<Object> apply(Object ... args) {
            String configValue = null;
            try {
                if (ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0]))) {
                    String configKey = String.valueOf(args[0]);
                    CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", configKey);
                    configValue = appConfig.getNgTableData().get("CONFIG_VALUE");
                    return Optional.of((Object)configValue);
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(configValue);
        }
    }

    public static final class getPaymentValue
    implements Function {
        public Optional<Object> apply(Object ... args) {
            String paymentValue = null;
            try {
                if (ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0]))) {
                    String paymentMode = String.valueOf(args[0]);
                    CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("COM_PAYMENTMODE_MAPPING_CONFIG", paymentMode);
                    if (ObjectUtils.isEmpty((Object)appConfig)) {
                        return Optional.empty();
                    }
                    paymentValue = appConfig.getNgTableData().get("PAYMENT_VALUE");
                    return Optional.of((Object)paymentValue);
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(paymentValue);
        }
    }

    public static final class getSdpChannelId
    implements Function {
        public Optional<Object> apply(Object ... args) {
            String channelId = null;
            try {
                if (ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0]))) {
                    String channelName = String.valueOf(args[0]);
                    CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("COM_SDP_CHANNEL_CONFIG", channelName);
                    if (ObjectUtils.isEmpty((Object)appConfig)) {
                        return Optional.empty();
                    }
                    channelId = appConfig.getNgTableData().get("CHANNEL_ID");
                    return Optional.of((Object)channelId);
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(channelId);
        }
    }

    public static final class getChannelId
    implements Function {
        public Optional<Object> apply(Object ... args) {
            String channelId = null;
            try {
                if (ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0]))) {
                    String channelName = String.valueOf(args[0]);
                    CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("COM_CHANNEL_CONFIG", channelName);
                    if (ObjectUtils.isEmpty((Object)appConfig)) {
                        return Optional.empty();
                    }
                    channelId = appConfig.getNgTableData().get("CHANNEL_ID");
                    return Optional.of((Object)channelId);
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(channelId);
        }
    }

    public static final class getOperationCode
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argIntList) {
            try {
                if (argIntList.size() <= 2 && ObjectUtils.isNotEmpty(argIntList) && ObjectUtils.isNotEmpty((Object)argIntList.get(0)) && ObjectUtils.isNotEmpty((Object)argIntList.get(1))) {
                    CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("COM_OPERATION_CODE_CONFIG", String.valueOf(argIntList.get(0)) + "_" + String.valueOf(argIntList.get(1)));
                    if (ObjectUtils.isEmpty((Object)appConfig)) {
                        return Optional.empty();
                    }
                    String configValue = appConfig.getNgTableData().get("OPERATION_CODE");
                    return Optional.of((Object)configValue);
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.empty();
        }
    }

    public static final class getNCCNotificationProfileId
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argIntList) {
            String profileId = null;
            try {
                if (argIntList.size() < 1 || ObjectUtils.isEmpty((Object)argIntList.get(0)) || ObjectUtils.isEmpty((Object)argIntList.get(2))) {
                    return Optional.empty();
                }
                if (argIntList.size() > 2 && ObjectUtils.isNotEmpty(argIntList) && ObjectUtils.isNotEmpty((Object)argIntList.get(0)) && ObjectUtils.isNotEmpty((Object)argIntList.get(1)) && ObjectUtils.isNotEmpty((Object)argIntList.get(2))) {
                    CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("COM_NOTIFICATION_PROFILE_CONFIG", String.valueOf(argIntList.get(0)) + "_" + String.valueOf(argIntList.get(1)) + "_" + String.valueOf(argIntList.get(2)));
                    return Optional.of((Object)appConfig.getNgTableData().get("NOTIFICATION_PROFILE_ID"));
                }
                CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("COM_NOTIFICATION_PROFILE_CONFIG", String.valueOf(argIntList.get(0)) + "_DEFAULT_" + String.valueOf(argIntList.get(2)));
                profileId = appConfig.getNgTableData().get("NOTIFICATION_PROFILE_ID");
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of((Object)profileId);
        }
    }

    public static final class transformToContactMedium
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argIntList) {
            List argList = null;
            try {
                if (argIntList.size() < 1) {
                    return Optional.empty();
                }
                if (ObjectUtils.isNotEmpty(argIntList)) {
                    List<Object> arg = argIntList;
                    argList = arg.stream().filter(obj -> ObjectUtils.isNotEmpty((Object)obj)).collect(Collectors.toList());
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(argList);
        }
    }

    public static final class appendPrefix
    implements Function {
        public Optional<Object> apply(Object ... args) {
            String seqId = null;
            try {
                if (!(ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0])) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[1])))) {
                    return Optional.empty();
                }
                CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", String.valueOf(args[1]));
                String prefix = appConfig.getNgTableData().get("CONFIG_VALUE");
                seqId = prefix.concat(String.valueOf(args[0]));
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of((Object)seqId);
        }
    }

    public static final class appendDevPrefix
    implements Function {
        public Optional<Object> apply(Object ... args) {
            CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "NCC_DEVICE_PREFIX");
            String seqId = null;
            try {
                if (ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0]))) {
                    String prefix = appConfig.getNgTableData().get("CONFIG_VALUE");
                    seqId = prefix.concat(String.valueOf(args[0]));
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(seqId);
        }
    }

    public static final class appendGroupPrefix
    implements Function {
        public Optional<Object> apply(Object ... args) {
            CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "NCC_GROUP_PREFIX");
            String seqId = null;
            try {
                if (ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0]))) {
                    String prefix = appConfig.getNgTableData().get("CONFIG_VALUE");
                    seqId = prefix.concat(String.valueOf(args[0]));
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(seqId);
        }
    }

    public static final class getApplicationConfigValue
    implements Function {
        public Optional<Object> apply(Object ... args) {
            String configValue = null;
            try {
                CacheTableDataDTO appConfig;
                if (ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0])) && ObjectUtils.isNotEmpty((Object)(appConfig = cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", String.valueOf(args[0]))))) {
                    configValue = appConfig.getNgTableData().get("CONFIG_VALUE");
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(configValue);
        }
    }

    public static final class appendUserPrefix
    implements Function {
        public Optional<Object> apply(Object ... args) {
            CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "NCC_USER_PREFIX");
            String seqId = null;
            try {
                if (ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0]))) {
                    String prefix = appConfig.getNgTableData().get("CONFIG_VALUE");
                    seqId = prefix.concat(String.valueOf(args[0]));
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(seqId);
        }
    }

    public static final class appendAccPrefix
    implements Function {
        public Optional<Object> apply(Object ... args) {
            CacheTableDataDTO appConfig = cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "NCC_ACCOUNT_PREFIX");
            String seqId = null;
            try {
                if (ObjectUtils.isNotEmpty((Object)args) && ObjectUtils.isNotEmpty((Object)args[0]) && StringUtils.isNotEmpty((CharSequence)String.valueOf(args[0]))) {
                    String prefix = appConfig.getNgTableData().get("CONFIG_VALUE");
                    seqId = prefix.concat(String.valueOf(args[0]));
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
            return Optional.of(seqId);
        }
    }

    public static final class getAttributeValue
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argIntList) {
            try {
                if (argIntList.size() < 4 || argIntList.get(0) == null || argIntList.get(1) == null || argIntList.get(2) == null || argIntList.get(3) == null) {
                    return Optional.empty();
                }
                JsonNode attributes = objectMapper.readTree(JsonUtils.toJsonString((Object)argIntList.get(0)));
                String configChargeType = CustomOperations.getApplicationConfigValue("TAX_CALCULATION_REQD_CHARGE_TYPES");
                if (ObjectUtils.isNotEmpty((Object)configChargeType)) {
                    List<String> chargeTypes = Arrays.asList(configChargeType.split(","));
                    if (chargeTypes.contains(String.valueOf(argIntList.get(1))) && ObjectUtils.isNotEmpty((Object)attributes.get(String.valueOf(argIntList.get(1)) + "_" + String.valueOf(argIntList.get(3)))) && StringUtils.isNotEmpty((CharSequence)attributes.get(String.valueOf(argIntList.get(1)) + "_" + String.valueOf(argIntList.get(3))).asText())) {
                        return Optional.of((Object)attributes.get(String.valueOf(argIntList.get(1)) + "_" + String.valueOf(argIntList.get(3))).asText());
                    }
                    return Optional.of((Object)String.valueOf(argIntList.get(2)));
                }
                return Optional.of((Object)String.valueOf(argIntList.get(2)));
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                return Optional.empty();
            }
        }
    }

    public static final class formatDate
    extends Function.ListFunction {
        protected Optional<Object> applyList(List<Object> argIntList) {
            DateTimeFormatter inputFormat = null;
            OffsetDateTime parse = null;
            try {
                if (argIntList.size() < 2 || argIntList.get(0) == null || argIntList.get(1) == null) {
                    return Optional.empty();
                }
                inputFormat = DateTimeFormatter.ofPattern(String.valueOf(argIntList.get(1)));
                parse = OffsetDateTime.parse(String.valueOf(argIntList.get(0)));
            }
            catch (Exception e) {
                log.warn(" given format was not proper so sending back the same input");
                return Optional.of((Object)String.valueOf(argIntList.get(0)));
            }
            return Optional.of((Object)parse.format(inputFormat));
        }
    }

    public static final class currentDate
    implements Function {
        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Optional<Object> apply(Object ... args) {
            SimpleDateFormat sdf = null;
            String format = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
            String date = null;
            try {
                if (Objects.nonNull(args) && StringUtils.isNotEmpty((CharSequence)((String)args[0]))) {
                    format = (String)args[0];
                }
                if (StringUtils.isNotEmpty((CharSequence)format) && StringUtils.equalsIgnoreCase((CharSequence)format, (CharSequence)"epoch")) {
                    date = String.valueOf(System.currentTimeMillis());
                } else {
                    sdf = new SimpleDateFormat(format);
                    date = sdf.format(System.currentTimeMillis());
                }
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                Optional optional = Optional.empty();
                return optional;
            }
            finally {
                sdf = null;
            }
            return Optional.of((Object)date);
        }
    }

    public static final class generateUniqueId
    implements Function {
        public Optional<Object> apply(Object ... args) {
            return Optional.of((Object)String.valueOf(SequenceGenerator.getSequencerInstance().nextId()));
        }
    }

    public static final class getExpiryDate
    extends Function.ListFunction {
        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        protected Optional<Object> applyList(List<Object> argIntList) {
            Date currentDatePlusOne;
            Calendar c;
            SimpleDateFormat format;
            block16: {
                format = null;
                c = null;
                currentDatePlusOne = null;
                if (argIntList.size() >= 3 && argIntList.get(0) != null) break block16;
                Optional optional = Optional.empty();
                return optional;
            }
            try {
                format = new SimpleDateFormat((String)StringUtils.defaultIfEmpty((CharSequence)((String)argIntList.get(2)), (CharSequence)"dd/MM/YY"));
                int days = Integer.parseInt(String.valueOf(argIntList.get(0)));
                Date date = new Date();
                System.out.println("Current Date " + format.format(date));
                c = Calendar.getInstance();
                c.setTime(date);
                if (Objects.nonNull(argIntList.get(1)) && Objects.nonNull(days)) {
                    String type;
                    switch (type = (String)argIntList.get(1)) {
                        case "Days": {
                            c.add(5, days);
                            break;
                        }
                        case "Month": {
                            c.add(2, days);
                            break;
                        }
                        case "Year": {
                            c.add(1, days);
                            break;
                        }
                    }
                }
                currentDatePlusOne = c.getTime();
                System.out.println("Updated Date " + format.format(currentDatePlusOne));
            }
            catch (Exception e) {
                log.warn("Exception occured in CustomOperation!!! " + e.getMessage(), (Throwable)e);
                Optional optional = Optional.empty();
                return optional;
            }
            return Optional.of((Object)format.format(currentDatePlusOne));
        }
    }
}

