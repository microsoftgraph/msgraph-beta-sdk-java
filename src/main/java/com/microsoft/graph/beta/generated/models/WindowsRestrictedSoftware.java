package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Represents a contained software definition that must not be installed. The entity combines a server-generated identity, an administrator-provided label, and one or more identifiers used to match installed software.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WindowsRestrictedSoftware extends Entity implements Parsable {
    /**
     * Instantiates a new {@link WindowsRestrictedSoftware} and sets the default values.
     */
    public WindowsRestrictedSoftware() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WindowsRestrictedSoftware}
     */
    @jakarta.annotation.Nonnull
    public static WindowsRestrictedSoftware createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WindowsRestrictedSoftware();
    }
    /**
     * Gets the discoveryInstances property value. Indicates the contained discovery instances used to match this restricted-software definition against software installed on a device. The software is detected when any discovery instance matches. Supports $expand. Read/write.
     * @return a {@link java.util.List<WindowsSoftwareDiscovery>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WindowsSoftwareDiscovery> getDiscoveryInstances() {
        return this.backingStore.get("discoveryInstances");
    }
    /**
     * Gets the displayName property value. Indicates the administrator-provided label for the restricted software. Used to identify the software when managing the policy; this value does not participate in software matching. Maximum length is 1000 characters. For example: Contoso legacy desktop client. Returned by default. $filter, $search, and $orderby aren&apos;t supported. Read/write. Not nullable.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayName() {
        return this.backingStore.get("displayName");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("discoveryInstances", (n) -> { this.setDiscoveryInstances(n.getCollectionOfObjectValues(WindowsSoftwareDiscovery::createFromDiscriminatorValue)); });
        deserializerMap.put("displayName", (n) -> { this.setDisplayName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeCollectionOfObjectValues("discoveryInstances", this.getDiscoveryInstances());
        writer.writeStringValue("displayName", this.getDisplayName());
    }
    /**
     * Sets the discoveryInstances property value. Indicates the contained discovery instances used to match this restricted-software definition against software installed on a device. The software is detected when any discovery instance matches. Supports $expand. Read/write.
     * @param value Value to set for the discoveryInstances property.
     */
    public void setDiscoveryInstances(@jakarta.annotation.Nullable final java.util.List<WindowsSoftwareDiscovery> value) {
        this.backingStore.set("discoveryInstances", value);
    }
    /**
     * Sets the displayName property value. Indicates the administrator-provided label for the restricted software. Used to identify the software when managing the policy; this value does not participate in software matching. Maximum length is 1000 characters. For example: Contoso legacy desktop client. Returned by default. $filter, $search, and $orderby aren&apos;t supported. Read/write. Not nullable.
     * @param value Value to set for the displayName property.
     */
    public void setDisplayName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("displayName", value);
    }
}
