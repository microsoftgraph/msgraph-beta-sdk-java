package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExternalConfigurationMonitor extends ConfigurationMonitor implements Parsable {
    /**
     * Instantiates a new {@link ExternalConfigurationMonitor} and sets the default values.
     */
    public ExternalConfigurationMonitor() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExternalConfigurationMonitor}
     */
    @jakarta.annotation.Nonnull
    public static ExternalConfigurationMonitor createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExternalConfigurationMonitor();
    }
    /**
     * Gets the configurationTemplateId property value. The configurationTemplateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConfigurationTemplateId() {
        return this.backingStore.get("configurationTemplateId");
    }
    /**
     * Gets the configurationTemplateVersion property value. The configurationTemplateVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConfigurationTemplateVersion() {
        return this.backingStore.get("configurationTemplateVersion");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("configurationTemplateId", (n) -> { this.setConfigurationTemplateId(n.getStringValue()); });
        deserializerMap.put("configurationTemplateVersion", (n) -> { this.setConfigurationTemplateVersion(n.getStringValue()); });
        deserializerMap.put("monitorId", (n) -> { this.setMonitorId(n.getStringValue()); });
        deserializerMap.put("statusDetail", (n) -> { this.setStatusDetail(n.getStringValue()); });
        deserializerMap.put("tenantDisplayName", (n) -> { this.setTenantDisplayName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the monitorId property value. The monitorId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMonitorId() {
        return this.backingStore.get("monitorId");
    }
    /**
     * Gets the statusDetail property value. The statusDetail property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStatusDetail() {
        return this.backingStore.get("statusDetail");
    }
    /**
     * Gets the tenantDisplayName property value. The tenantDisplayName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTenantDisplayName() {
        return this.backingStore.get("tenantDisplayName");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeStringValue("configurationTemplateId", this.getConfigurationTemplateId());
        writer.writeStringValue("configurationTemplateVersion", this.getConfigurationTemplateVersion());
    }
    /**
     * Sets the configurationTemplateId property value. The configurationTemplateId property
     * @param value Value to set for the configurationTemplateId property.
     */
    public void setConfigurationTemplateId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("configurationTemplateId", value);
    }
    /**
     * Sets the configurationTemplateVersion property value. The configurationTemplateVersion property
     * @param value Value to set for the configurationTemplateVersion property.
     */
    public void setConfigurationTemplateVersion(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("configurationTemplateVersion", value);
    }
    /**
     * Sets the monitorId property value. The monitorId property
     * @param value Value to set for the monitorId property.
     */
    public void setMonitorId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("monitorId", value);
    }
    /**
     * Sets the statusDetail property value. The statusDetail property
     * @param value Value to set for the statusDetail property.
     */
    public void setStatusDetail(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("statusDetail", value);
    }
    /**
     * Sets the tenantDisplayName property value. The tenantDisplayName property
     * @param value Value to set for the tenantDisplayName property.
     */
    public void setTenantDisplayName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("tenantDisplayName", value);
    }
}
