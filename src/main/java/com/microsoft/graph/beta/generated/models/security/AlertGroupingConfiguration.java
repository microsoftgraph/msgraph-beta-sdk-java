package com.microsoft.graph.beta.models.security;

import com.microsoft.kiota.PeriodAndDuration;
import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AlertGroupingConfiguration implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link AlertGroupingConfiguration} and sets the default values.
     */
    public AlertGroupingConfiguration() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AlertGroupingConfiguration}
     */
    @jakarta.annotation.Nonnull
    public static AlertGroupingConfiguration createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AlertGroupingConfiguration();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        Map<String, Object> value = this.backingStore.get("additionalData");
        if(value == null) {
            value = new HashMap<>();
            this.setAdditionalData(value);
        }
        return value;
    }
    /**
     * Gets the backingStore property value. Stores model information.
     * @return a {@link BackingStore}
     */
    @jakarta.annotation.Nonnull
    public BackingStore getBackingStore() {
        return this.backingStore;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("groupByAlertFields", (n) -> { this.setGroupByAlertFields(n.getEnumSetValue(AlertGroupingFields::forValue)); });
        deserializerMap.put("groupByCustomFields", (n) -> { this.setGroupByCustomFields(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("groupByEntities", (n) -> { this.setGroupByEntities(n.getEnumSetValue(IncidentGroupingEntityTypes::forValue)); });
        deserializerMap.put("isEnabled", (n) -> { this.setIsEnabled(n.getBooleanValue()); });
        deserializerMap.put("lookbackDuration", (n) -> { this.setLookbackDuration(n.getPeriodAndDurationValue()); });
        deserializerMap.put("matchingMethod", (n) -> { this.setMatchingMethod(n.getEnumValue(AlertGroupingMatchingMethod::forValue)); });
        deserializerMap.put("@odata.type", (n) -> { this.setOdataType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the groupByAlertFields property value. The groupByAlertFields property
     * @return a {@link EnumSet<AlertGroupingFields>}
     */
    @jakarta.annotation.Nullable
    public EnumSet<AlertGroupingFields> getGroupByAlertFields() {
        return this.backingStore.get("groupByAlertFields");
    }
    /**
     * Gets the groupByCustomFields property value. The names of custom fields used to group alerts when matchingMethod is selected.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getGroupByCustomFields() {
        return this.backingStore.get("groupByCustomFields");
    }
    /**
     * Gets the groupByEntities property value. The groupByEntities property
     * @return a {@link EnumSet<IncidentGroupingEntityTypes>}
     */
    @jakarta.annotation.Nullable
    public EnumSet<IncidentGroupingEntityTypes> getGroupByEntities() {
        return this.backingStore.get("groupByEntities");
    }
    /**
     * Gets the isEnabled property value. Indicates whether custom alert grouping is enabled. The default is false. This setting doesn&apos;t affect automatic incident correlation.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsEnabled() {
        return this.backingStore.get("isEnabled");
    }
    /**
     * Gets the lookbackDuration property value. The period during which alerts are considered for custom grouping. The default is five hours (PT5H). When custom grouping is enabled, the duration must be from five minutes through seven days.
     * @return a {@link PeriodAndDuration}
     */
    @jakarta.annotation.Nullable
    public PeriodAndDuration getLookbackDuration() {
        return this.backingStore.get("lookbackDuration");
    }
    /**
     * Gets the matchingMethod property value. The matchingMethod property
     * @return a {@link AlertGroupingMatchingMethod}
     */
    @jakarta.annotation.Nullable
    public AlertGroupingMatchingMethod getMatchingMethod() {
        return this.backingStore.get("matchingMethod");
    }
    /**
     * Gets the @odata.type property value. The OdataType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOdataType() {
        return this.backingStore.get("odataType");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumSetValue("groupByAlertFields", this.getGroupByAlertFields());
        writer.writeCollectionOfPrimitiveValues("groupByCustomFields", this.getGroupByCustomFields());
        writer.writeEnumSetValue("groupByEntities", this.getGroupByEntities());
        writer.writeBooleanValue("isEnabled", this.getIsEnabled());
        writer.writePeriodAndDurationValue("lookbackDuration", this.getLookbackDuration());
        writer.writeEnumValue("matchingMethod", this.getMatchingMethod());
        writer.writeStringValue("@odata.type", this.getOdataType());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.backingStore.set("additionalData", value);
    }
    /**
     * Sets the backingStore property value. Stores model information.
     * @param value Value to set for the backingStore property.
     */
    public void setBackingStore(@jakarta.annotation.Nonnull final BackingStore value) {
        Objects.requireNonNull(value);
        this.backingStore = value;
    }
    /**
     * Sets the groupByAlertFields property value. The groupByAlertFields property
     * @param value Value to set for the groupByAlertFields property.
     */
    public void setGroupByAlertFields(@jakarta.annotation.Nullable final EnumSet<AlertGroupingFields> value) {
        this.backingStore.set("groupByAlertFields", value);
    }
    /**
     * Sets the groupByCustomFields property value. The names of custom fields used to group alerts when matchingMethod is selected.
     * @param value Value to set for the groupByCustomFields property.
     */
    public void setGroupByCustomFields(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("groupByCustomFields", value);
    }
    /**
     * Sets the groupByEntities property value. The groupByEntities property
     * @param value Value to set for the groupByEntities property.
     */
    public void setGroupByEntities(@jakarta.annotation.Nullable final EnumSet<IncidentGroupingEntityTypes> value) {
        this.backingStore.set("groupByEntities", value);
    }
    /**
     * Sets the isEnabled property value. Indicates whether custom alert grouping is enabled. The default is false. This setting doesn&apos;t affect automatic incident correlation.
     * @param value Value to set for the isEnabled property.
     */
    public void setIsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("isEnabled", value);
    }
    /**
     * Sets the lookbackDuration property value. The period during which alerts are considered for custom grouping. The default is five hours (PT5H). When custom grouping is enabled, the duration must be from five minutes through seven days.
     * @param value Value to set for the lookbackDuration property.
     */
    public void setLookbackDuration(@jakarta.annotation.Nullable final PeriodAndDuration value) {
        this.backingStore.set("lookbackDuration", value);
    }
    /**
     * Sets the matchingMethod property value. The matchingMethod property
     * @param value Value to set for the matchingMethod property.
     */
    public void setMatchingMethod(@jakarta.annotation.Nullable final AlertGroupingMatchingMethod value) {
        this.backingStore.set("matchingMethod", value);
    }
    /**
     * Sets the @odata.type property value. The OdataType property
     * @param value Value to set for the @odata.type property.
     */
    public void setOdataType(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("odataType", value);
    }
}
