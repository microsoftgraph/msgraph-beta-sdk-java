package com.microsoft.graph.beta.models;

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
public class CloudPCUserSettingsPersistenceAutoCleanupDetail implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CloudPCUserSettingsPersistenceAutoCleanupDetail} and sets the default values.
     */
    public CloudPCUserSettingsPersistenceAutoCleanupDetail() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CloudPCUserSettingsPersistenceAutoCleanupDetail}
     */
    @jakarta.annotation.Nonnull
    public static CloudPCUserSettingsPersistenceAutoCleanupDetail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CloudPCUserSettingsPersistenceAutoCleanupDetail();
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
     * Gets the autoCleanupMode property value. Specifies the cleanup mode for detached cloud profiles. This property is a flags enum that supports bitwise combination. Possible values are: none (no automatic cleanup), scheduled (cleanup inactive profiles on a regular schedule), onQuotaExceeded (cleanup only when storage quota is exceeded), unknownFutureValue. The default value is none.
     * @return a {@link EnumSet<CloudPcAutoCleanupMode>}
     */
    @jakarta.annotation.Nullable
    public EnumSet<CloudPcAutoCleanupMode> getAutoCleanupMode() {
        return this.backingStore.get("autoCleanupMode");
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("autoCleanupMode", (n) -> { this.setAutoCleanupMode(n.getEnumSetValue(CloudPcAutoCleanupMode::forValue)); });
        deserializerMap.put("inactiveProfileRetentionDays", (n) -> { this.setInactiveProfileRetentionDays(n.getIntegerValue()); });
        deserializerMap.put("@odata.type", (n) -> { this.setOdataType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the inactiveProfileRetentionDays property value. Specifies the number of inactivity days before a detached cloud profile becomes eligible for cleanup. Only applies when autoCleanupMode includes scheduled or onQuotaExceeded. Valid values range from 5 to 365 days. Default value is null. For example, when set to 45, detached profiles inactive for more than 45 days are eligible for cleanup based on the configured mode.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getInactiveProfileRetentionDays() {
        return this.backingStore.get("inactiveProfileRetentionDays");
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
        writer.writeEnumSetValue("autoCleanupMode", this.getAutoCleanupMode());
        writer.writeIntegerValue("inactiveProfileRetentionDays", this.getInactiveProfileRetentionDays());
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
     * Sets the autoCleanupMode property value. Specifies the cleanup mode for detached cloud profiles. This property is a flags enum that supports bitwise combination. Possible values are: none (no automatic cleanup), scheduled (cleanup inactive profiles on a regular schedule), onQuotaExceeded (cleanup only when storage quota is exceeded), unknownFutureValue. The default value is none.
     * @param value Value to set for the autoCleanupMode property.
     */
    public void setAutoCleanupMode(@jakarta.annotation.Nullable final EnumSet<CloudPcAutoCleanupMode> value) {
        this.backingStore.set("autoCleanupMode", value);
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
     * Sets the inactiveProfileRetentionDays property value. Specifies the number of inactivity days before a detached cloud profile becomes eligible for cleanup. Only applies when autoCleanupMode includes scheduled or onQuotaExceeded. Valid values range from 5 to 365 days. Default value is null. For example, when set to 45, detached profiles inactive for more than 45 days are eligible for cleanup based on the configured mode.
     * @param value Value to set for the inactiveProfileRetentionDays property.
     */
    public void setInactiveProfileRetentionDays(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("inactiveProfileRetentionDays", value);
    }
    /**
     * Sets the @odata.type property value. The OdataType property
     * @param value Value to set for the @odata.type property.
     */
    public void setOdataType(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("odataType", value);
    }
}
