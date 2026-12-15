package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExternalTenants extends Entity implements Parsable {
    /**
     * Instantiates a new {@link ExternalTenants} and sets the default values.
     */
    public ExternalTenants() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExternalTenants}
     */
    @jakarta.annotation.Nonnull
    public static ExternalTenants createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExternalTenants();
    }
    /**
     * Gets the configurationDrifts property value. The configurationDrifts property
     * @return a {@link java.util.List<ExternalConfigurationDrift>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ExternalConfigurationDrift> getConfigurationDrifts() {
        return this.backingStore.get("configurationDrifts");
    }
    /**
     * Gets the configurationMonitoringResults property value. The configurationMonitoringResults property
     * @return a {@link java.util.List<ExternalConfigurationMonitoringResult>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ExternalConfigurationMonitoringResult> getConfigurationMonitoringResults() {
        return this.backingStore.get("configurationMonitoringResults");
    }
    /**
     * Gets the configurationMonitors property value. The configurationMonitors property
     * @return a {@link java.util.List<ExternalConfigurationMonitor>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ExternalConfigurationMonitor> getConfigurationMonitors() {
        return this.backingStore.get("configurationMonitors");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("configurationDrifts", (n) -> { this.setConfigurationDrifts(n.getCollectionOfObjectValues(ExternalConfigurationDrift::createFromDiscriminatorValue)); });
        deserializerMap.put("configurationMonitoringResults", (n) -> { this.setConfigurationMonitoringResults(n.getCollectionOfObjectValues(ExternalConfigurationMonitoringResult::createFromDiscriminatorValue)); });
        deserializerMap.put("configurationMonitors", (n) -> { this.setConfigurationMonitors(n.getCollectionOfObjectValues(ExternalConfigurationMonitor::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeCollectionOfObjectValues("configurationDrifts", this.getConfigurationDrifts());
        writer.writeCollectionOfObjectValues("configurationMonitoringResults", this.getConfigurationMonitoringResults());
        writer.writeCollectionOfObjectValues("configurationMonitors", this.getConfigurationMonitors());
    }
    /**
     * Sets the configurationDrifts property value. The configurationDrifts property
     * @param value Value to set for the configurationDrifts property.
     */
    public void setConfigurationDrifts(@jakarta.annotation.Nullable final java.util.List<ExternalConfigurationDrift> value) {
        this.backingStore.set("configurationDrifts", value);
    }
    /**
     * Sets the configurationMonitoringResults property value. The configurationMonitoringResults property
     * @param value Value to set for the configurationMonitoringResults property.
     */
    public void setConfigurationMonitoringResults(@jakarta.annotation.Nullable final java.util.List<ExternalConfigurationMonitoringResult> value) {
        this.backingStore.set("configurationMonitoringResults", value);
    }
    /**
     * Sets the configurationMonitors property value. The configurationMonitors property
     * @param value Value to set for the configurationMonitors property.
     */
    public void setConfigurationMonitors(@jakarta.annotation.Nullable final java.util.List<ExternalConfigurationMonitor> value) {
        this.backingStore.set("configurationMonitors", value);
    }
}
