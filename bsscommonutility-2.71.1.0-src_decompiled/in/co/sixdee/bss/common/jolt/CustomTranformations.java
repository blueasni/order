/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.bazaarvoice.jolt.ContextualTransform
 *  com.bazaarvoice.jolt.SpecDriven
 *  com.bazaarvoice.jolt.common.Optional
 *  com.bazaarvoice.jolt.common.tree.MatchedElement
 *  com.bazaarvoice.jolt.common.tree.WalkedPath
 *  com.bazaarvoice.jolt.exception.SpecException
 *  com.bazaarvoice.jolt.modifier.OpMode
 *  com.bazaarvoice.jolt.modifier.TemplatrSpecBuilder
 *  com.bazaarvoice.jolt.modifier.function.Function
 *  com.bazaarvoice.jolt.modifier.spec.ModifierCompositeSpec
 *  org.apache.commons.collections.MapUtils
 */
package in.co.sixdee.bss.common.jolt;

import com.bazaarvoice.jolt.ContextualTransform;
import com.bazaarvoice.jolt.SpecDriven;
import com.bazaarvoice.jolt.common.Optional;
import com.bazaarvoice.jolt.common.tree.MatchedElement;
import com.bazaarvoice.jolt.common.tree.WalkedPath;
import com.bazaarvoice.jolt.exception.SpecException;
import com.bazaarvoice.jolt.modifier.OpMode;
import com.bazaarvoice.jolt.modifier.TemplatrSpecBuilder;
import com.bazaarvoice.jolt.modifier.function.Function;
import com.bazaarvoice.jolt.modifier.spec.ModifierCompositeSpec;
import in.co.sixdee.bss.common.jolt.CustomOperations;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.collections.MapUtils;

public class CustomTranformations
implements SpecDriven,
ContextualTransform {
    private static final Map<String, Function> STOCK_FUNCTIONS = new HashMap<String, Function>();
    private ModifierCompositeSpec rootSpec;

    public CustomTranformations(Object spec) {
        this(spec, OpMode.OVERWRITR, STOCK_FUNCTIONS);
    }

    public CustomTranformations(Object spec, OpMode opMode, Map<String, Function> functionsMap) {
        if (spec == null) {
            throw new SpecException(opMode.name() + " expected a spec of Map type, got 'null'.");
        }
        if (!(spec instanceof Map)) {
            throw new SpecException(opMode.name() + " expected a spec of Map type, got " + spec.getClass().getSimpleName());
        }
        if (MapUtils.isEmpty(functionsMap)) {
            throw new SpecException(opMode.name() + " expected a populated functions' map type, got " + (functionsMap == null ? "null" : "empty"));
        }
        functionsMap = Collections.unmodifiableMap(functionsMap);
        TemplatrSpecBuilder templatrSpecBuilder = new TemplatrSpecBuilder(opMode, functionsMap);
        this.rootSpec = new ModifierCompositeSpec("root", (Map)spec, opMode, templatrSpecBuilder);
    }

    public Object transform(Object input, Map<String, Object> context) {
        HashMap<String, Map<String, Object>> contextWrapper = new HashMap<String, Map<String, Object>>();
        contextWrapper.put("root", context);
        MatchedElement rootLpe = new MatchedElement("root");
        WalkedPath walkedPath = new WalkedPath();
        walkedPath.add(input, rootLpe);
        this.rootSpec.apply("root", Optional.of((Object)input), walkedPath, null, contextWrapper);
        return input;
    }

    static {
        STOCK_FUNCTIONS.put("getExpiryDate", (Function)new CustomOperations.getExpiryDate());
        STOCK_FUNCTIONS.put("generateUniqueId", new CustomOperations.generateUniqueId());
        STOCK_FUNCTIONS.put("currentDate", new CustomOperations.currentDate());
        STOCK_FUNCTIONS.put("appendAccPrefix", new CustomOperations.appendAccPrefix());
        STOCK_FUNCTIONS.put("appendUserPrefix", new CustomOperations.appendUserPrefix());
        STOCK_FUNCTIONS.put("appendDevPrefix", new CustomOperations.appendDevPrefix());
        STOCK_FUNCTIONS.put("appendGrpPrefix", new CustomOperations.appendGroupPrefix());
        STOCK_FUNCTIONS.put("transformToContactMedium", (Function)new CustomOperations.transformToContactMedium());
        STOCK_FUNCTIONS.put("formatDate", (Function)new CustomOperations.formatDate());
        STOCK_FUNCTIONS.put("getSystemConfigValue", new CustomOperations.getSystemConfigValue());
        STOCK_FUNCTIONS.put("getNCCNotificationProfileId", (Function)new CustomOperations.getNCCNotificationProfileId());
        STOCK_FUNCTIONS.put("getOcsSubscriptionId", (Function)new CustomOperations.getOcsSubscriptionId());
        STOCK_FUNCTIONS.put("getApplicationConfigValue", new CustomOperations.getApplicationConfigValue());
        STOCK_FUNCTIONS.put("appendPrefix", new CustomOperations.appendPrefix());
        STOCK_FUNCTIONS.put("getOperationCode", (Function)new CustomOperations.getOperationCode());
        STOCK_FUNCTIONS.put("getContractExpiryDate", (Function)new CustomOperations.getContractExpiryDate());
        STOCK_FUNCTIONS.put("getChannelId", new CustomOperations.getChannelId());
        STOCK_FUNCTIONS.put("getSdpChannelId", new CustomOperations.getSdpChannelId());
        STOCK_FUNCTIONS.put("getPaymentValue", new CustomOperations.getPaymentValue());
        STOCK_FUNCTIONS.put("getTopUpConfigValue", (Function)new CustomOperations.getTopUpConfigValue());
        STOCK_FUNCTIONS.put("formatBareDate", (Function)new CustomOperations.formatBareDate());
        STOCK_FUNCTIONS.put("formatDateTime", (Function)new CustomOperations.formatDateTime());
        STOCK_FUNCTIONS.put("lmsLanguageValue", new CustomOperations.lmsLanguageValue());
        STOCK_FUNCTIONS.put("getAttributeValue", (Function)new CustomOperations.getAttributeValue());
        STOCK_FUNCTIONS.put("getFirstDayOfNextMonth", new CustomOperations.getFirstDayOfNextMonth());
        STOCK_FUNCTIONS.put("getLastDayOfCurrentMonth", new CustomOperations.getLastDayOfCurrentMonth());
    }
}

