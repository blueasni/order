/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package in.co.sixdee.bss.om.model.dto.esb;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;

public class ESBRequest
implements Serializable {
    private static final long serialVersionUID = 1112429249633342212L;
    private List<ServiceCharacteristic> serviceCharacteristic;

    public List<ServiceCharacteristic> getServiceCharacteristic() {
        return this.serviceCharacteristic;
    }

    public void setServiceCharacteristic(List<ServiceCharacteristic> serviceCharacteristic) {
        this.serviceCharacteristic = serviceCharacteristic;
    }

    public static class CharacteristicRelationship
    implements Serializable {
        private static final long serialVersionUID = -8809863206061218993L;
        private String id;
        private String relationshipType;

        public String getId() {
            return this.id;
        }

        public String getRelationshipType() {
            return this.relationshipType;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setRelationshipType(String relationshipType) {
            this.relationshipType = relationshipType;
        }
    }

    public static class ServiceCharacteristic
    implements Serializable {
        private static final long serialVersionUID = -8809863206061218993L;
        private String id;
        private String name;
        private String valueType;
        private String value;
        @JsonProperty(value="@baseType")
        private String baseType;
        @JsonProperty(value="@schemaLocation")
        private String schemaLocation;
        @JsonProperty(value="@type")
        private String type;
        private String arrayIndex;
        private List<CharacteristicRelationship> characteristicRelationship;

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String getValueType() {
            return this.valueType;
        }

        public String getValue() {
            return this.value;
        }

        public String getBaseType() {
            return this.baseType;
        }

        public String getSchemaLocation() {
            return this.schemaLocation;
        }

        public String getType() {
            return this.type;
        }

        public String getArrayIndex() {
            return this.arrayIndex;
        }

        public List<CharacteristicRelationship> getCharacteristicRelationship() {
            return this.characteristicRelationship;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setValueType(String valueType) {
            this.valueType = valueType;
        }

        public void setValue(String value) {
            this.value = value;
        }

        @JsonProperty(value="@baseType")
        public void setBaseType(String baseType) {
            this.baseType = baseType;
        }

        @JsonProperty(value="@schemaLocation")
        public void setSchemaLocation(String schemaLocation) {
            this.schemaLocation = schemaLocation;
        }

        @JsonProperty(value="@type")
        public void setType(String type) {
            this.type = type;
        }

        public void setArrayIndex(String arrayIndex) {
            this.arrayIndex = arrayIndex;
        }

        public void setCharacteristicRelationship(List<CharacteristicRelationship> characteristicRelationship) {
            this.characteristicRelationship = characteristicRelationship;
        }
    }
}

