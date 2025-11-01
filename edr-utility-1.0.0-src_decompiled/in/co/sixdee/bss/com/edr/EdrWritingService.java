/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonProcessingException
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  in.co.sixdee.bss.common.cache.CacheTableDataDTO
 *  in.co.sixdee.bss.common.cache.GetDataFromCache
 *  in.co.sixdee.bss.om.model.dto.OrderFlowContext
 *  in.co.sixdee.bss.om.model.dto.order.Characteristic
 *  in.co.sixdee.bss.om.model.dto.order.OrderItem
 *  org.apache.commons.lang3.ObjectUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package in.co.sixdee.bss.com.edr;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.com.edr.EdrFormatter;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EdrWritingService {
    private static final Logger log = LoggerFactory.getLogger(EdrWritingService.class);
    public static final EdrWritingService INSTANCE = new EdrWritingService();
    private ObjectMapper objectMapper = new ObjectMapper();
    private GetDataFromCache cache = new GetDataFromCache();

    private EdrWritingService() {
    }

    public void createEdr(OrderFlowContext orderFlowContext) {
        try {
            this.modifyAttributes(orderFlowContext);
            String input = this.objectMapper.writeValueAsString((Object)orderFlowContext);
            String edrPattern = this.getEdrPattern(orderFlowContext);
            if (edrPattern != null) {
                log.info(EdrFormatter.INSTANCE.format("TEST", edrPattern, input, this.initEdrVariables()));
            }
        }
        catch (JsonProcessingException jsonProcessingException) {
            // empty catch block
        }
    }

    private String getEdrPattern(OrderFlowContext orderFlowContext) {
        CacheTableDataDTO edrConfig = this.cache.getCacheDetailsFromDBMap("EDR_CONFIG", orderFlowContext.getOrder().getOrderType() + "_" + orderFlowContext.getEdrType());
        if (edrConfig != null) {
            return (String)edrConfig.getNgTableData().get("EDR_PATTERN");
        }
        return null;
    }

    private Map<String, Object> initEdrVariables() {
        HashMap<String, Object> edrVariables = new HashMap<String, Object>();
        edrVariables.put("EDR_TIMESTAMP", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        edrVariables.put("REQUEST_TIMESTAMP", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        return edrVariables;
    }

    /*
     * Unable to fully structure code
     */
    private void modifyAttributes(OrderFlowContext orderFlowContext) {
        var3_3 = orderType = orderFlowContext.getOrder().getOrderType();
        var4_4 = -1;
        switch (var3_3.hashCode()) {
            case 308473238: {
                if (!var3_3.equals("UpdateStarterPackKYC")) break;
                var4_4 = 0;
                break;
            }
            case 1029671477: {
                if (!var3_3.equals("StarterPackProvisioning")) break;
                var4_4 = 1;
                break;
            }
            case 2014581307: {
                if (!var3_3.equals("Onboarding")) break;
                var4_4 = 2;
                break;
            }
            case 2004186736: {
                if (!var3_3.equals("ConnectionMigration")) break;
                var4_4 = 3;
                break;
            }
            case -1090076397: {
                if (!var3_3.equals("TransferOfService")) break;
                var4_4 = 4;
                break;
            }
            case 1674343693: {
                if (!var3_3.equals("ChangeSubscription")) break;
                var4_4 = 5;
                break;
            }
            case 1346774324: {
                if (!var3_3.equals("TerminateService")) break;
                var4_4 = 6;
                break;
            }
            case 1420358718: {
                if (!var3_3.equals("AddSubscription")) break;
                var4_4 = 7;
            }
        }
        switch (var4_4) {
            case 0: {
                appConfig = this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "SM_WELCOME_SUBSCRIPTION");
                if (appConfig != null) {
                    orderFlowContext.getAttributes().put("welcomePlanId", (String)appConfig.getNgTableData().get("CONFIG_VALUE"));
                }
                if ("UpdateStarterPackKYC".equals(orderFlowContext.getEnrichmentType())) {
                    if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getCustomerInfo().getGivenName()) && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getCustomerInfo().getFamilyName()) && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getCustomerInfo().getMiddleName())) {
                        orderFlowContext.getAttributes().put("customerName", orderFlowContext.getOrder().getCustomerInfo().getGivenName() + " " + orderFlowContext.getOrder().getCustomerInfo().getMiddleName() + " " + orderFlowContext.getOrder().getCustomerInfo().getFamilyName());
                    } else if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getCustomerInfo().getGivenName()) && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getCustomerInfo().getFamilyName())) {
                        orderFlowContext.getAttributes().put("customerName", orderFlowContext.getOrder().getCustomerInfo().getGivenName() + " " + orderFlowContext.getOrder().getCustomerInfo().getFamilyName());
                    } else {
                        orderFlowContext.getAttributes().put("customerName", orderFlowContext.getOrder().getCustomerInfo().getGivenName());
                    }
                    if (!ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getCustomerInfo().getPartyCharacteristic())) break;
                    partyCharacteristics = orderFlowContext.getOrder().getCustomerInfo().getPartyCharacteristic();
                    for (Characteristic partyCharacteristic : partyCharacteristics) {
                        if ("profileType".equals(partyCharacteristic.getName())) {
                            orderFlowContext.getAttributes().put("profileType", partyCharacteristic.getValue());
                        }
                        if ("subscriberCategory".equals(partyCharacteristic.getName())) {
                            orderFlowContext.getAttributes().put("subscriberCategory", partyCharacteristic.getValue());
                        }
                        if (!"subscriberSubCategory".equals(partyCharacteristic.getName())) continue;
                        orderFlowContext.getAttributes().put("subscriberSubCategory", partyCharacteristic.getValue());
                    }
                    break;
                }
                if (!"UpdateStarterPackKYCExistingProfile".equals(orderFlowContext.getEnrichmentType()) || orderFlowContext.getEnrichmentResults() == null || !orderFlowContext.getEnrichmentResults().containsKey("profileInfo")) break;
                profileInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("profileInfo"), LinkedHashMap.class);
                if (ObjectUtils.isNotEmpty(profileInfo.get("customerName"))) {
                    orderFlowContext.getAttributes().put("customerName", profileInfo.get("customerName").toString());
                }
                if (ObjectUtils.isNotEmpty(profileInfo.get("profileType"))) {
                    orderFlowContext.getAttributes().put("profileType", profileInfo.get("profileType").toString());
                }
                if (ObjectUtils.isNotEmpty(profileInfo.get("subscriberCategory"))) {
                    orderFlowContext.getAttributes().put("subscriberCategory", profileInfo.get("subscriberCategory").toString());
                }
                if (!ObjectUtils.isNotEmpty(profileInfo.get("subscriberSubCategory"))) break;
                orderFlowContext.getAttributes().put("subscriberSubCategory", profileInfo.get("subscriberSubCategory").toString());
                break;
            }
            case 1: {
                appConfigProf = this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "StarterPackProfileId");
                appConfigAcc = this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "StarterPackAccountId");
                if (appConfigProf == null || appConfigAcc == null) break;
                orderFlowContext.getAttributes().put("profileId", (String)appConfigProf.getNgTableData().get("CONFIG_VALUE"));
                orderFlowContext.getAttributes().put("accountId", (String)appConfigAcc.getNgTableData().get("CONFIG_VALUE"));
                break;
            }
            case 2: {
                companyName = "";
                customerName = "";
                profileType = "";
                customerName = ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getGivenName()) != false && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getFamilyName()) != false && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getMiddleName()) != false ? orderFlowContext.getOrder().getProfile().getGivenName() + " " + orderFlowContext.getOrder().getProfile().getMiddleName() + " " + orderFlowContext.getOrder().getProfile().getFamilyName() : (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getGivenName()) != false && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getFamilyName()) != false ? orderFlowContext.getOrder().getProfile().getGivenName() + " " + orderFlowContext.getOrder().getProfile().getFamilyName() : orderFlowContext.getOrder().getProfile().getGivenName());
                if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getPartyCharacteristic())) {
                    partyCharacteristics = orderFlowContext.getOrder().getProfile().getPartyCharacteristic();
                    for (Characteristic partyCharacteristic : partyCharacteristics) {
                        if (partyCharacteristic == null) continue;
                        if ("companyName".equals(partyCharacteristic.getName())) {
                            companyName = partyCharacteristic.getValue();
                            continue;
                        }
                        if (!"profileType".equals(partyCharacteristic.getName())) continue;
                        profileType = partyCharacteristic.getValue();
                    }
                }
                if ("1".equals(profileType)) {
                    orderFlowContext.getAttributes().put("name", companyName);
                } else {
                    orderFlowContext.getAttributes().put("name", customerName);
                }
                if (orderFlowContext.getAttributes().get("onboardingEdrServiceId") != null) break;
                orderFlowContext.getAttributes().put("onboardingServiceId", "Batch-serviceId");
                break;
            }
            case 3: {
                if ("ConnectionMigrationExistingAccount".equalsIgnoreCase(orderFlowContext.getEnrichmentType())) {
                    orderFlowContext.getAttributes().put("accountId", orderFlowContext.getOrder().getProfile().getAccount().getAccountId());
                }
                if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getServiceManagement().getCreditLimit())) {
                    orderFlowContext.getAttributes().put("creditLimit", orderFlowContext.getOrder().getServiceManagement().getCreditLimit());
                    break;
                }
                if (orderFlowContext.getEnrichmentResults() == null || !orderFlowContext.getEnrichmentResults().containsKey("serviceInfo") || !ObjectUtils.isNotEmpty((serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("serviceInfo"), LinkedHashMap.class)).get("creditLimit"))) break;
                orderFlowContext.getAttributes().put("creditLimit", serviceInfo.get("creditLimit").toString());
                break;
            }
            case 4: {
                if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getServiceManagement().getDestinationProfileId())) {
                    orderFlowContext.getAttributes().put("profileId", orderFlowContext.getOrder().getServiceManagement().getDestinationProfileId());
                    if (orderFlowContext.getEnrichmentResults() != null && orderFlowContext.getEnrichmentResults().containsKey("profileInfo")) {
                        profileInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("profileInfo"), LinkedHashMap.class);
                        if (ObjectUtils.isNotEmpty(profileInfo.get("customerName"))) {
                            orderFlowContext.getAttributes().put("customerName", profileInfo.get("customerName").toString());
                        }
                        if (ObjectUtils.isNotEmpty(profileInfo.get("profileType"))) {
                            orderFlowContext.getAttributes().put("profileType", profileInfo.get("profileType").toString());
                        }
                        if (ObjectUtils.isNotEmpty(profileInfo.get("subscriberCategory"))) {
                            orderFlowContext.getAttributes().put("subscriberCategory", profileInfo.get("subscriberCategory").toString());
                        }
                        if (ObjectUtils.isNotEmpty(profileInfo.get("subscriberSubCategory"))) {
                            orderFlowContext.getAttributes().put("subscriberSubCategory", profileInfo.get("subscriberSubCategory").toString());
                        }
                    }
                    if (orderFlowContext.getEnrichmentResults() != null && orderFlowContext.getEnrichmentResults().containsKey("serviceInfo")) {
                        serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("serviceInfo"), LinkedHashMap.class);
                        if (ObjectUtils.isNotEmpty(serviceInfo.get("profileId"))) {
                            orderFlowContext.getAttributes().put("sourceProfileId", serviceInfo.get("profileId").toString());
                        }
                        if (ObjectUtils.isNotEmpty(serviceInfo.get("sourceCustomerName"))) {
                            orderFlowContext.getAttributes().put("sourceCustomerName", serviceInfo.get("sourceCustomerName").toString());
                        }
                    }
                } else {
                    if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getGivenName()) && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getMiddleName()) && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getFamilyName())) {
                        orderFlowContext.getAttributes().put("customerName", orderFlowContext.getOrder().getProfile().getGivenName() + " " + orderFlowContext.getOrder().getProfile().getMiddleName() + " " + orderFlowContext.getOrder().getProfile().getFamilyName());
                    } else if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getGivenName()) && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getFamilyName())) {
                        orderFlowContext.getAttributes().put("customerName", orderFlowContext.getOrder().getProfile().getGivenName() + " " + orderFlowContext.getOrder().getProfile().getFamilyName());
                    } else {
                        orderFlowContext.getAttributes().put("customerName", orderFlowContext.getOrder().getProfile().getGivenName());
                    }
                    if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getPartyCharacteristic())) {
                        partyCharacteristics = orderFlowContext.getOrder().getProfile().getPartyCharacteristic();
                        for (Characteristic partyCharacteristic : partyCharacteristics) {
                            if ("profileType".equals(partyCharacteristic.getName())) {
                                orderFlowContext.getAttributes().put("profileType", partyCharacteristic.getValue());
                            }
                            if ("subscriberCategory".equals(partyCharacteristic.getName())) {
                                orderFlowContext.getAttributes().put("subscriberCategory", partyCharacteristic.getValue());
                            }
                            if (!"subscriberSubCategory".equals(partyCharacteristic.getName())) continue;
                            orderFlowContext.getAttributes().put("subscriberSubCategory", partyCharacteristic.getValue());
                        }
                    }
                    if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getWorkflowData()) && ObjectUtils.isNotEmpty(orderFlowContext.getWorkflowData().get("BSCreateProfileResponseAttributes"))) {
                        bsCreateProfile = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getWorkflowData().get("BSCreateProfileResponseAttributes"), LinkedHashMap.class);
                        if (ObjectUtils.isNotEmpty(bsCreateProfile.get("profileId"))) {
                            orderFlowContext.getAttributes().put("profileId", bsCreateProfile.get("profileId").toString());
                        }
                        if (ObjectUtils.isNotEmpty(bsCreateProfile.get("customerName"))) {
                            orderFlowContext.getAttributes().put("customerName", bsCreateProfile.get("customerName").toString());
                        }
                        if (orderFlowContext.getEnrichmentResults() != null && orderFlowContext.getEnrichmentResults().containsKey("profileInfo")) {
                            profileInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("profileInfo"), LinkedHashMap.class);
                            if (ObjectUtils.isNotEmpty(profileInfo.get("profileId"))) {
                                orderFlowContext.getAttributes().put("sourceProfileId", profileInfo.get("profileId").toString());
                            }
                            if (ObjectUtils.isNotEmpty(profileInfo.get("customerName"))) {
                                orderFlowContext.getAttributes().put("sourceCustomerName", profileInfo.get("customerName").toString());
                            }
                        }
                    }
                }
                if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getServiceManagement().getDestinationAccountId())) {
                    orderFlowContext.getAttributes().put("accountId", orderFlowContext.getOrder().getServiceManagement().getDestinationAccountId());
                }
                if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getServiceManagement().getCreditLimit())) {
                    orderFlowContext.getAttributes().put("creditLimit", orderFlowContext.getOrder().getServiceManagement().getCreditLimit());
                    break;
                }
                if (orderFlowContext.getEnrichmentResults() == null || !orderFlowContext.getEnrichmentResults().containsKey("serviceInfo") || !ObjectUtils.isNotEmpty((serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("serviceInfo"), LinkedHashMap.class)).get("creditLimit"))) break;
                orderFlowContext.getAttributes().put("creditLimit", serviceInfo.get("creditLimit").toString());
                break;
            }
            case 5: {
                if (!StringUtils.isEmpty((CharSequence)((CharSequence)orderFlowContext.getAttributes().get("changePlanOrderId")))) ** GOTO lbl232
                if (orderFlowContext.getEnrichmentResults() != null && orderFlowContext.getEnrichmentResults().containsKey("profileInfo")) {
                    profileInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("profileInfo"), LinkedHashMap.class);
                    if (ObjectUtils.isNotEmpty(profileInfo.get("customerName"))) {
                        orderFlowContext.getAttributes().put("customerName", profileInfo.get("customerName").toString());
                    }
                    if (ObjectUtils.isNotEmpty(profileInfo.get("profileType"))) {
                        orderFlowContext.getAttributes().put("profileType", profileInfo.get("profileType").toString());
                    }
                    if (ObjectUtils.isNotEmpty(profileInfo.get("subscriberCategory"))) {
                        orderFlowContext.getAttributes().put("subscriberCategory", profileInfo.get("subscriberCategory").toString());
                    }
                    if (ObjectUtils.isNotEmpty(profileInfo.get("subscriberSubCategory"))) {
                        orderFlowContext.getAttributes().put("subscriberSubCategory", profileInfo.get("subscriberSubCategory").toString());
                    }
                }
                if (orderFlowContext.getEnrichmentResults() == null || !orderFlowContext.getEnrichmentResults().containsKey("serviceInfo")) ** GOTO lbl273
                serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("serviceInfo"), LinkedHashMap.class);
                if (ObjectUtils.isNotEmpty(serviceInfo.get("profileId"))) {
                    orderFlowContext.getAttributes().put("profileId", serviceInfo.get("profileId").toString());
                }
                if (ObjectUtils.isNotEmpty(serviceInfo.get("accountId"))) {
                    orderFlowContext.getAttributes().put("accountId", serviceInfo.get("accountId").toString());
                }
                if (!ObjectUtils.isNotEmpty(serviceInfo.get("serviceSeqId"))) ** GOTO lbl273
                orderFlowContext.getAttributes().put("serviceSeqId", serviceInfo.get("serviceSeqId").toString());
                ** GOTO lbl273
lbl232:
                // 1 sources

                if (!ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getServiceManagement().getDestinationProfileId())) ** GOTO lbl250
                orderFlowContext.getAttributes().put("profileId", orderFlowContext.getOrder().getServiceManagement().getDestinationProfileId());
                if (orderFlowContext.getEnrichmentResults() == null || !orderFlowContext.getEnrichmentResults().containsKey("profileInfo")) ** GOTO lbl273
                profileInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("profileInfo"), LinkedHashMap.class);
                if (ObjectUtils.isNotEmpty(profileInfo.get("customerName"))) {
                    orderFlowContext.getAttributes().put("customerName", profileInfo.get("customerName").toString());
                }
                if (ObjectUtils.isNotEmpty(profileInfo.get("profileType"))) {
                    orderFlowContext.getAttributes().put("profileType", profileInfo.get("profileType").toString());
                }
                if (ObjectUtils.isNotEmpty(profileInfo.get("subscriberCategory"))) {
                    orderFlowContext.getAttributes().put("subscriberCategory", profileInfo.get("subscriberCategory").toString());
                }
                if (!ObjectUtils.isNotEmpty(profileInfo.get("subscriberSubCategory"))) ** GOTO lbl273
                orderFlowContext.getAttributes().put("subscriberSubCategory", profileInfo.get("subscriberSubCategory").toString());
                ** GOTO lbl273
lbl250:
                // 1 sources

                if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getGivenName()) && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getMiddleName()) && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getFamilyName())) {
                    orderFlowContext.getAttributes().put("customerName", orderFlowContext.getOrder().getProfile().getGivenName() + " " + orderFlowContext.getOrder().getProfile().getMiddleName() + " " + orderFlowContext.getOrder().getProfile().getFamilyName());
                } else if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getGivenName()) && ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getFamilyName())) {
                    orderFlowContext.getAttributes().put("customerName", orderFlowContext.getOrder().getProfile().getGivenName() + " " + orderFlowContext.getOrder().getProfile().getFamilyName());
                } else {
                    orderFlowContext.getAttributes().put("customerName", orderFlowContext.getOrder().getProfile().getGivenName());
                }
                if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getProfile().getPartyCharacteristic())) {
                    partyCharacteristics = orderFlowContext.getOrder().getProfile().getPartyCharacteristic();
                    for (Characteristic partyCharacteristic : partyCharacteristics) {
                        if ("profileType".equals(partyCharacteristic.getName())) {
                            orderFlowContext.getAttributes().put("profileType", partyCharacteristic.getValue());
                        }
                        if ("subscriberCategory".equals(partyCharacteristic.getName())) {
                            orderFlowContext.getAttributes().put("subscriberCategory", partyCharacteristic.getValue());
                        }
                        if (!"subscriberSubCategory".equals(partyCharacteristic.getName())) continue;
                        orderFlowContext.getAttributes().put("subscriberSubCategory", partyCharacteristic.getValue());
                    }
                }
lbl273:
                // 9 sources

                if (ObjectUtils.isNotEmpty((Object)orderFlowContext.getOrder().getServiceManagement().getCreditLimit())) {
                    orderFlowContext.getAttributes().put("creditLimit", orderFlowContext.getOrder().getServiceManagement().getCreditLimit());
                    break;
                }
                if (orderFlowContext.getEnrichmentResults() == null || !orderFlowContext.getEnrichmentResults().containsKey("serviceInfo") || !ObjectUtils.isNotEmpty((serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("serviceInfo"), LinkedHashMap.class)).get("creditLimit"))) break;
                orderFlowContext.getAttributes().put("creditLimit", serviceInfo.get("creditLimit").toString());
                break;
            }
            case 6: {
                chargingPattern = "";
                enrichmentAccountId = "";
                if (orderFlowContext.getEnrichmentResults() != null && orderFlowContext.getEnrichmentResults().containsKey("serviceInfo")) {
                    serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("serviceInfo"), LinkedHashMap.class);
                    if (ObjectUtils.isNotEmpty(serviceInfo.get("chargingPattern"))) {
                        chargingPattern = serviceInfo.get("chargingPattern").toString();
                    }
                    if (ObjectUtils.isNotEmpty(serviceInfo.get("accountId"))) {
                        enrichmentAccountId = serviceInfo.get("accountId").toString();
                    }
                }
                if (!"2".equals(chargingPattern)) break;
                orderFlowContext.getAttributes().put("accountId", enrichmentAccountId);
                break;
            }
            case 7: {
                if (ObjectUtils.isNotEmpty((Object)((OrderItem)orderFlowContext.getOrder().getOrderItem().get(0)).getCreditLimit())) {
                    orderFlowContext.getAttributes().put("creditLimit", ((OrderItem)orderFlowContext.getOrder().getOrderItem().get(0)).getCreditLimit());
                    break;
                }
                if (orderFlowContext.getEnrichmentResults() == null || !orderFlowContext.getEnrichmentResults().containsKey("serviceInfo") || !ObjectUtils.isNotEmpty((serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(orderFlowContext.getEnrichmentResults().get("serviceInfo"), LinkedHashMap.class)).get("creditLimit"))) break;
                orderFlowContext.getAttributes().put("creditLimit", serviceInfo.get("creditLimit").toString());
            }
        }
    }
}

