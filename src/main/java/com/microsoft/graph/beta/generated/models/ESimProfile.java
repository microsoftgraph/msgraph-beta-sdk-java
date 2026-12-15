package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Represents an eSIM profile installed on a managed device.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ESimProfile implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link ESimProfile} and sets the default values.
     */
    public ESimProfile() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ESimProfile}
     */
    @jakarta.annotation.Nonnull
    public static ESimProfile createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ESimProfile();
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
     * Gets the autoEnable property value. Indicates whether the discovered profile must be enabled automatically after install. Windows only. This property is read-only.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoEnable() {
        return this.backingStore.get("autoEnable");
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
     * Gets the carrierSettingsVersion property value. The version of the carrier settings. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCarrierSettingsVersion() {
        return this.backingStore.get("carrierSettingsVersion");
    }
    /**
     * Gets the configuredBy property value. The identifier of the entity (user or policy) that configured the eSIM profile. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConfiguredBy() {
        return this.backingStore.get("configuredBy");
    }
    /**
     * Gets the discoveryState property value. Current state of the discovery operation for an eSIM download server.
     * @return a {@link ESimDiscoveryState}
     */
    @jakarta.annotation.Nullable
    public ESimDiscoveryState getDiscoveryState() {
        return this.backingStore.get("discoveryState");
    }
    /**
     * Gets the downloadErrorDetail property value. Indicates the detailed error condition for an eSIM profile operation.
     * @return a {@link ESimProfileErrorDetail}
     */
    @jakarta.annotation.Nullable
    public ESimProfileErrorDetail getDownloadErrorDetail() {
        return this.backingStore.get("downloadErrorDetail");
    }
    /**
     * Gets the downloadServerName property value. The name of the download server (SM-DP+ / discovery server). Windows only. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDownloadServerName() {
        return this.backingStore.get("downloadServerName");
    }
    /**
     * Gets the eid property value. The eUICC Identifier (EID) of the eSIM card. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEid() {
        return this.backingStore.get("eid");
    }
    /**
     * Gets the entityId property value. The composite inventory entity identifier for this eSIM profile instance. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEntityId() {
        return this.backingStore.get("entityId");
    }
    /**
     * Gets the errorDetail property value. Indicates the detailed error condition for an eSIM profile operation.
     * @return a {@link ESimProfileErrorDetail}
     */
    @jakarta.annotation.Nullable
    public ESimProfileErrorDetail getErrorDetail() {
        return this.backingStore.get("errorDetail");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(26);
        deserializerMap.put("autoEnable", (n) -> { this.setAutoEnable(n.getBooleanValue()); });
        deserializerMap.put("carrierSettingsVersion", (n) -> { this.setCarrierSettingsVersion(n.getStringValue()); });
        deserializerMap.put("configuredBy", (n) -> { this.setConfiguredBy(n.getStringValue()); });
        deserializerMap.put("discoveryState", (n) -> { this.setDiscoveryState(n.getEnumValue(ESimDiscoveryState::forValue)); });
        deserializerMap.put("downloadErrorDetail", (n) -> { this.setDownloadErrorDetail(n.getEnumValue(ESimProfileErrorDetail::forValue)); });
        deserializerMap.put("downloadServerName", (n) -> { this.setDownloadServerName(n.getStringValue()); });
        deserializerMap.put("eid", (n) -> { this.setEid(n.getStringValue()); });
        deserializerMap.put("entityId", (n) -> { this.setEntityId(n.getStringValue()); });
        deserializerMap.put("errorDetail", (n) -> { this.setErrorDetail(n.getEnumValue(ESimProfileErrorDetail::forValue)); });
        deserializerMap.put("iccid", (n) -> { this.setIccid(n.getStringValue()); });
        deserializerMap.put("imei", (n) -> { this.setImei(n.getStringValue()); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("isDiscoveryServer", (n) -> { this.setIsDiscoveryServer(n.getBooleanValue()); });
        deserializerMap.put("isEnabled", (n) -> { this.setIsEnabled(n.getBooleanValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("labelId", (n) -> { this.setLabelId(n.getStringValue()); });
        deserializerMap.put("matchingId", (n) -> { this.setMatchingId(n.getStringValue()); });
        deserializerMap.put("maximumAttempts", (n) -> { this.setMaximumAttempts(n.getIntegerValue()); });
        deserializerMap.put("meid", (n) -> { this.setMeid(n.getStringValue()); });
        deserializerMap.put("@odata.type", (n) -> { this.setOdataType(n.getStringValue()); });
        deserializerMap.put("phoneNumber", (n) -> { this.setPhoneNumber(n.getStringValue()); });
        deserializerMap.put("serverName", (n) -> { this.setServerName(n.getStringValue()); });
        deserializerMap.put("slot", (n) -> { this.setSlot(n.getStringValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(ESimProfileState::forValue)); });
        deserializerMap.put("subscriberCarrierNetwork", (n) -> { this.setSubscriberCarrierNetwork(n.getStringValue()); });
        deserializerMap.put("windowsESimId", (n) -> { this.setWindowsESimId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the iccid property value. The Integrated Circuit Card Identifier (ICCID) of the eSIM profile. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIccid() {
        return this.backingStore.get("iccid");
    }
    /**
     * Gets the imei property value. The device International Mobile Equipment Identity (IMEI) number. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getImei() {
        return this.backingStore.get("imei");
    }
    /**
     * Gets the isActive property value. Indicates whether the eSIM profile is the currently active profile on the device. This property is read-only.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsActive() {
        return this.backingStore.get("isActive");
    }
    /**
     * Gets the isDiscoveryServer property value. Indicates whether the server is a discovery server or if it is used for bulk download. Windows only. This property is read-only.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsDiscoveryServer() {
        return this.backingStore.get("isDiscoveryServer");
    }
    /**
     * Gets the isEnabled property value. Indicates whether the eSIM profile is currently enabled. This property is read-only.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsEnabled() {
        return this.backingStore.get("isEnabled");
    }
    /**
     * Gets the label property value. The label of this subscription. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.backingStore.get("label");
    }
    /**
     * Gets the labelId property value. The unique identifier for this subscription. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabelId() {
        return this.backingStore.get("labelId");
    }
    /**
     * Gets the matchingId property value. The matching identifier used to download the eSIM profile. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMatchingId() {
        return this.backingStore.get("matchingId");
    }
    /**
     * Gets the maximumAttempts property value. How many times profile download should be attempted before giving up. Windows only. This property is read-only.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaximumAttempts() {
        return this.backingStore.get("maximumAttempts");
    }
    /**
     * Gets the meid property value. The device Mobile Equipment Identifier (MEID) number. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeid() {
        return this.backingStore.get("meid");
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
     * Gets the phoneNumber property value. The raw phone number without punctuation and including country code. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhoneNumber() {
        return this.backingStore.get("phoneNumber");
    }
    /**
     * Gets the serverName property value. The name of the SM-DP+ server for the eSIM profile. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getServerName() {
        return this.backingStore.get("serverName");
    }
    /**
     * Gets the slot property value. The description of the slot that contains the SIM representing this subscription. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSlot() {
        return this.backingStore.get("slot");
    }
    /**
     * Gets the state property value. Indicates the state of an eSIM profile on a managed device.
     * @return a {@link ESimProfileState}
     */
    @jakarta.annotation.Nullable
    public ESimProfileState getState() {
        return this.backingStore.get("state");
    }
    /**
     * Gets the subscriberCarrierNetwork property value. The name of the home carrier network. This value is available in iOS 16 and later. Apple only. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubscriberCarrierNetwork() {
        return this.backingStore.get("subscriberCarrierNetwork");
    }
    /**
     * Gets the windowsESimId property value. The Windows eSIM identifier used as part of the composite inventory entity identifier. This property is read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWindowsESimId() {
        return this.backingStore.get("windowsESimId");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("autoEnable", this.getAutoEnable());
        writer.writeStringValue("carrierSettingsVersion", this.getCarrierSettingsVersion());
        writer.writeStringValue("configuredBy", this.getConfiguredBy());
        writer.writeEnumValue("discoveryState", this.getDiscoveryState());
        writer.writeEnumValue("downloadErrorDetail", this.getDownloadErrorDetail());
        writer.writeStringValue("downloadServerName", this.getDownloadServerName());
        writer.writeStringValue("eid", this.getEid());
        writer.writeEnumValue("errorDetail", this.getErrorDetail());
        writer.writeStringValue("iccid", this.getIccid());
        writer.writeStringValue("imei", this.getImei());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeBooleanValue("isDiscoveryServer", this.getIsDiscoveryServer());
        writer.writeBooleanValue("isEnabled", this.getIsEnabled());
        writer.writeStringValue("label", this.getLabel());
        writer.writeStringValue("labelId", this.getLabelId());
        writer.writeStringValue("matchingId", this.getMatchingId());
        writer.writeIntegerValue("maximumAttempts", this.getMaximumAttempts());
        writer.writeStringValue("meid", this.getMeid());
        writer.writeStringValue("@odata.type", this.getOdataType());
        writer.writeStringValue("phoneNumber", this.getPhoneNumber());
        writer.writeStringValue("serverName", this.getServerName());
        writer.writeStringValue("slot", this.getSlot());
        writer.writeEnumValue("state", this.getState());
        writer.writeStringValue("subscriberCarrierNetwork", this.getSubscriberCarrierNetwork());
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
     * Sets the autoEnable property value. Indicates whether the discovered profile must be enabled automatically after install. Windows only. This property is read-only.
     * @param value Value to set for the autoEnable property.
     */
    public void setAutoEnable(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("autoEnable", value);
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
     * Sets the carrierSettingsVersion property value. The version of the carrier settings. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @param value Value to set for the carrierSettingsVersion property.
     */
    public void setCarrierSettingsVersion(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("carrierSettingsVersion", value);
    }
    /**
     * Sets the configuredBy property value. The identifier of the entity (user or policy) that configured the eSIM profile. This property is read-only.
     * @param value Value to set for the configuredBy property.
     */
    public void setConfiguredBy(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("configuredBy", value);
    }
    /**
     * Sets the discoveryState property value. Current state of the discovery operation for an eSIM download server.
     * @param value Value to set for the discoveryState property.
     */
    public void setDiscoveryState(@jakarta.annotation.Nullable final ESimDiscoveryState value) {
        this.backingStore.set("discoveryState", value);
    }
    /**
     * Sets the downloadErrorDetail property value. Indicates the detailed error condition for an eSIM profile operation.
     * @param value Value to set for the downloadErrorDetail property.
     */
    public void setDownloadErrorDetail(@jakarta.annotation.Nullable final ESimProfileErrorDetail value) {
        this.backingStore.set("downloadErrorDetail", value);
    }
    /**
     * Sets the downloadServerName property value. The name of the download server (SM-DP+ / discovery server). Windows only. This property is read-only.
     * @param value Value to set for the downloadServerName property.
     */
    public void setDownloadServerName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("downloadServerName", value);
    }
    /**
     * Sets the eid property value. The eUICC Identifier (EID) of the eSIM card. This property is read-only.
     * @param value Value to set for the eid property.
     */
    public void setEid(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("eid", value);
    }
    /**
     * Sets the entityId property value. The composite inventory entity identifier for this eSIM profile instance. This property is read-only.
     * @param value Value to set for the entityId property.
     */
    public void setEntityId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("entityId", value);
    }
    /**
     * Sets the errorDetail property value. Indicates the detailed error condition for an eSIM profile operation.
     * @param value Value to set for the errorDetail property.
     */
    public void setErrorDetail(@jakarta.annotation.Nullable final ESimProfileErrorDetail value) {
        this.backingStore.set("errorDetail", value);
    }
    /**
     * Sets the iccid property value. The Integrated Circuit Card Identifier (ICCID) of the eSIM profile. This property is read-only.
     * @param value Value to set for the iccid property.
     */
    public void setIccid(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("iccid", value);
    }
    /**
     * Sets the imei property value. The device International Mobile Equipment Identity (IMEI) number. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @param value Value to set for the imei property.
     */
    public void setImei(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("imei", value);
    }
    /**
     * Sets the isActive property value. Indicates whether the eSIM profile is the currently active profile on the device. This property is read-only.
     * @param value Value to set for the isActive property.
     */
    public void setIsActive(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("isActive", value);
    }
    /**
     * Sets the isDiscoveryServer property value. Indicates whether the server is a discovery server or if it is used for bulk download. Windows only. This property is read-only.
     * @param value Value to set for the isDiscoveryServer property.
     */
    public void setIsDiscoveryServer(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("isDiscoveryServer", value);
    }
    /**
     * Sets the isEnabled property value. Indicates whether the eSIM profile is currently enabled. This property is read-only.
     * @param value Value to set for the isEnabled property.
     */
    public void setIsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("isEnabled", value);
    }
    /**
     * Sets the label property value. The label of this subscription. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("label", value);
    }
    /**
     * Sets the labelId property value. The unique identifier for this subscription. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @param value Value to set for the labelId property.
     */
    public void setLabelId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("labelId", value);
    }
    /**
     * Sets the matchingId property value. The matching identifier used to download the eSIM profile. This property is read-only.
     * @param value Value to set for the matchingId property.
     */
    public void setMatchingId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("matchingId", value);
    }
    /**
     * Sets the maximumAttempts property value. How many times profile download should be attempted before giving up. Windows only. This property is read-only.
     * @param value Value to set for the maximumAttempts property.
     */
    public void setMaximumAttempts(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("maximumAttempts", value);
    }
    /**
     * Sets the meid property value. The device Mobile Equipment Identifier (MEID) number. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @param value Value to set for the meid property.
     */
    public void setMeid(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("meid", value);
    }
    /**
     * Sets the @odata.type property value. The OdataType property
     * @param value Value to set for the @odata.type property.
     */
    public void setOdataType(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("odataType", value);
    }
    /**
     * Sets the phoneNumber property value. The raw phone number without punctuation and including country code. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @param value Value to set for the phoneNumber property.
     */
    public void setPhoneNumber(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("phoneNumber", value);
    }
    /**
     * Sets the serverName property value. The name of the SM-DP+ server for the eSIM profile. This property is read-only.
     * @param value Value to set for the serverName property.
     */
    public void setServerName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("serverName", value);
    }
    /**
     * Sets the slot property value. The description of the slot that contains the SIM representing this subscription. This value is available in iOS 12 and later. Apple only. This property is read-only.
     * @param value Value to set for the slot property.
     */
    public void setSlot(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("slot", value);
    }
    /**
     * Sets the state property value. Indicates the state of an eSIM profile on a managed device.
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final ESimProfileState value) {
        this.backingStore.set("state", value);
    }
    /**
     * Sets the subscriberCarrierNetwork property value. The name of the home carrier network. This value is available in iOS 16 and later. Apple only. This property is read-only.
     * @param value Value to set for the subscriberCarrierNetwork property.
     */
    public void setSubscriberCarrierNetwork(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("subscriberCarrierNetwork", value);
    }
    /**
     * Sets the windowsESimId property value. The Windows eSIM identifier used as part of the composite inventory entity identifier. This property is read-only.
     * @param value Value to set for the windowsESimId property.
     */
    public void setWindowsESimId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("windowsESimId", value);
    }
}
