package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Represents a discovery identifier for software installed through Windows Installer. The device matches this discovery instance when the installed MSI product has the configured product code.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WindowsMsiProductCodeDiscovery extends WindowsSoftwareDiscovery implements Parsable {
    /**
     * Instantiates a new {@link WindowsMsiProductCodeDiscovery} and sets the default values.
     */
    public WindowsMsiProductCodeDiscovery() {
        super();
        this.setOdataType("#microsoft.graph.windowsMsiProductCodeDiscovery");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WindowsMsiProductCodeDiscovery}
     */
    @jakarta.annotation.Nonnull
    public static WindowsMsiProductCodeDiscovery createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WindowsMsiProductCodeDiscovery();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("productCode", (n) -> { this.setProductCode(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the productCode property value. Indicates the Windows Installer product code. Used to match this discovery instance to an installed MSI product. The value must use the 38-character braced GUID format. For example: {12345678-1234-1234-1234-1234567890AB}. Returned by default. $filter, $search, and $orderby aren&apos;t supported. Read/write. Not nullable.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProductCode() {
        return this.backingStore.get("productCode");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeStringValue("productCode", this.getProductCode());
    }
    /**
     * Sets the productCode property value. Indicates the Windows Installer product code. Used to match this discovery instance to an installed MSI product. The value must use the 38-character braced GUID format. For example: {12345678-1234-1234-1234-1234567890AB}. Returned by default. $filter, $search, and $orderby aren&apos;t supported. Read/write. Not nullable.
     * @param value Value to set for the productCode property.
     */
    public void setProductCode(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("productCode", value);
    }
}
