package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConfigurationTemplateVersion implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link ConfigurationTemplateVersion} and sets the default values.
     */
    public ConfigurationTemplateVersion() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConfigurationTemplateVersion}
     */
    @jakarta.annotation.Nonnull
    public static ConfigurationTemplateVersion createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConfigurationTemplateVersion();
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
     * Gets the baseline property value. The baseline property
     * @return a {@link ConfigurationBaseline}
     */
    @jakarta.annotation.Nullable
    public ConfigurationBaseline getBaseline() {
        return this.backingStore.get("baseline");
    }
    /**
     * Gets the createdBy property value. The createdBy property
     * @return a {@link IdentitySet}
     */
    @jakarta.annotation.Nullable
    public IdentitySet getCreatedBy() {
        return this.backingStore.get("createdBy");
    }
    /**
     * Gets the createdDateTime property value. The date and time in ISO 8601 format and UTC. Identifies when the version was created. Read-only. Supports $filter and $orderby.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedDateTime() {
        return this.backingStore.get("createdDateTime");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("baseline", (n) -> { this.setBaseline(n.getObjectValue(ConfigurationBaseline::createFromDiscriminatorValue)); });
        deserializerMap.put("createdBy", (n) -> { this.setCreatedBy(n.getObjectValue(IdentitySet::createFromDiscriminatorValue)); });
        deserializerMap.put("createdDateTime", (n) -> { this.setCreatedDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("@odata.type", (n) -> { this.setOdataType(n.getStringValue()); });
        deserializerMap.put("referencedExternalMonitors", (n) -> { this.setReferencedExternalMonitors(n.getCollectionOfObjectValues(ExternalTenantMonitors::createFromDiscriminatorValue)); });
        deserializerMap.put("referencedInternalMonitors", (n) -> { this.setReferencedInternalMonitors(n.getCollectionOfObjectValues(ConfigurationMonitor::createFromDiscriminatorValue)); });
        deserializerMap.put("templateId", (n) -> { this.setTemplateId(n.getStringValue()); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the referencedExternalMonitors property value. Read-only references to monitors in other tenants, grouped by tenant. Supports $expand. To include monitor identifiers, use $expand=referencedExternalMonitors($expand=monitors($select=id)). Only the monitor id is available in this nested expansion.
     * @return a {@link java.util.List<ExternalTenantMonitors>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ExternalTenantMonitors> getReferencedExternalMonitors() {
        return this.backingStore.get("referencedExternalMonitors");
    }
    /**
     * Gets the referencedInternalMonitors property value. The monitors in the template&apos;s tenant that reference this version. Read-only; end users can&apos;t add or remove references directly. Supports $expand.
     * @return a {@link java.util.List<ConfigurationMonitor>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ConfigurationMonitor> getReferencedInternalMonitors() {
        return this.backingStore.get("referencedInternalMonitors");
    }
    /**
     * Gets the templateId property value. The identifier of the parent configuration template. Read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTemplateId() {
        return this.backingStore.get("templateId");
    }
    /**
     * Gets the version property value. The version identifier and key of this resource. The service assigns sequential string values, such as &apos;1&apos; and &apos;2&apos;. Read-only. Supports $filter and $orderby.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVersion() {
        return this.backingStore.get("version");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("baseline", this.getBaseline());
        writer.writeObjectValue("createdBy", this.getCreatedBy());
        writer.writeStringValue("@odata.type", this.getOdataType());
        writer.writeCollectionOfObjectValues("referencedExternalMonitors", this.getReferencedExternalMonitors());
        writer.writeCollectionOfObjectValues("referencedInternalMonitors", this.getReferencedInternalMonitors());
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
     * Sets the baseline property value. The baseline property
     * @param value Value to set for the baseline property.
     */
    public void setBaseline(@jakarta.annotation.Nullable final ConfigurationBaseline value) {
        this.backingStore.set("baseline", value);
    }
    /**
     * Sets the createdBy property value. The createdBy property
     * @param value Value to set for the createdBy property.
     */
    public void setCreatedBy(@jakarta.annotation.Nullable final IdentitySet value) {
        this.backingStore.set("createdBy", value);
    }
    /**
     * Sets the createdDateTime property value. The date and time in ISO 8601 format and UTC. Identifies when the version was created. Read-only. Supports $filter and $orderby.
     * @param value Value to set for the createdDateTime property.
     */
    public void setCreatedDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("createdDateTime", value);
    }
    /**
     * Sets the @odata.type property value. The OdataType property
     * @param value Value to set for the @odata.type property.
     */
    public void setOdataType(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("odataType", value);
    }
    /**
     * Sets the referencedExternalMonitors property value. Read-only references to monitors in other tenants, grouped by tenant. Supports $expand. To include monitor identifiers, use $expand=referencedExternalMonitors($expand=monitors($select=id)). Only the monitor id is available in this nested expansion.
     * @param value Value to set for the referencedExternalMonitors property.
     */
    public void setReferencedExternalMonitors(@jakarta.annotation.Nullable final java.util.List<ExternalTenantMonitors> value) {
        this.backingStore.set("referencedExternalMonitors", value);
    }
    /**
     * Sets the referencedInternalMonitors property value. The monitors in the template&apos;s tenant that reference this version. Read-only; end users can&apos;t add or remove references directly. Supports $expand.
     * @param value Value to set for the referencedInternalMonitors property.
     */
    public void setReferencedInternalMonitors(@jakarta.annotation.Nullable final java.util.List<ConfigurationMonitor> value) {
        this.backingStore.set("referencedInternalMonitors", value);
    }
    /**
     * Sets the templateId property value. The identifier of the parent configuration template. Read-only.
     * @param value Value to set for the templateId property.
     */
    public void setTemplateId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("templateId", value);
    }
    /**
     * Sets the version property value. The version identifier and key of this resource. The service assigns sequential string values, such as &apos;1&apos; and &apos;2&apos;. Read-only. Supports $filter and $orderby.
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("version", value);
    }
}
