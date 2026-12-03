package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Represents a discovery identifier for an MSIX or AppX package. The device matches this discovery instance when an installed package has the configured package full name.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WindowsPackageFullNameDiscovery extends WindowsSoftwareDiscovery implements Parsable {
    /**
     * Instantiates a new {@link WindowsPackageFullNameDiscovery} and sets the default values.
     */
    public WindowsPackageFullNameDiscovery() {
        super();
        this.setOdataType("#microsoft.graph.windowsPackageFullNameDiscovery");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WindowsPackageFullNameDiscovery}
     */
    @jakarta.annotation.Nonnull
    public static WindowsPackageFullNameDiscovery createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WindowsPackageFullNameDiscovery();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("packageFullName", (n) -> { this.setPackageFullName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the packageFullName property value. Indicates the full name of an MSIX or AppX package. Used to match this discovery instance to an installed package. The value is the package full name reported by Windows inventory and includes the package identity name, version, architecture, resource identifier, and publisher identifier. For example: TestApp_1.0.0.0_x64__8wekyb3d8bbwe. Returned by default. $filter, $search, and $orderby aren&apos;t supported. Read/write. Not nullable.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPackageFullName() {
        return this.backingStore.get("packageFullName");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeStringValue("packageFullName", this.getPackageFullName());
    }
    /**
     * Sets the packageFullName property value. Indicates the full name of an MSIX or AppX package. Used to match this discovery instance to an installed package. The value is the package full name reported by Windows inventory and includes the package identity name, version, architecture, resource identifier, and publisher identifier. For example: TestApp_1.0.0.0_x64__8wekyb3d8bbwe. Returned by default. $filter, $search, and $orderby aren&apos;t supported. Read/write. Not nullable.
     * @param value Value to set for the packageFullName property.
     */
    public void setPackageFullName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("packageFullName", value);
    }
}
