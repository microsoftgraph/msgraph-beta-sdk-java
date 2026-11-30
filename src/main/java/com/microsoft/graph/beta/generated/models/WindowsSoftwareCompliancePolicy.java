package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Represents a Windows 10 and later compliance policy that identifies software that must not be installed. A device is noncompliant when installed software matches any MSI product code or package full name configured in the restrictedSoftwareItems collection.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WindowsSoftwareCompliancePolicy extends DeviceCompliancePolicy implements Parsable {
    /**
     * Instantiates a new {@link WindowsSoftwareCompliancePolicy} and sets the default values.
     */
    public WindowsSoftwareCompliancePolicy() {
        super();
        this.setOdataType("#microsoft.graph.windowsSoftwareCompliancePolicy");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WindowsSoftwareCompliancePolicy}
     */
    @jakarta.annotation.Nonnull
    public static WindowsSoftwareCompliancePolicy createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WindowsSoftwareCompliancePolicy();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("restrictedSoftwareItems", (n) -> { this.setRestrictedSoftwareItems(n.getCollectionOfObjectValues(WindowsRestrictedSoftware::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the restrictedSoftwareItems property value. Indicates the contained restricted-software definitions evaluated by this policy. Each definition is independently addressable within the policy. A device is noncompliant when any configured discovery identifier matches installed software on the device. Supports $expand. Read/write.
     * @return a {@link java.util.List<WindowsRestrictedSoftware>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WindowsRestrictedSoftware> getRestrictedSoftwareItems() {
        return this.backingStore.get("restrictedSoftwareItems");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeCollectionOfObjectValues("restrictedSoftwareItems", this.getRestrictedSoftwareItems());
    }
    /**
     * Sets the restrictedSoftwareItems property value. Indicates the contained restricted-software definitions evaluated by this policy. Each definition is independently addressable within the policy. A device is noncompliant when any configured discovery identifier matches installed software on the device. Supports $expand. Read/write.
     * @param value Value to set for the restrictedSoftwareItems property.
     */
    public void setRestrictedSoftwareItems(@jakarta.annotation.Nullable final java.util.List<WindowsRestrictedSoftware> value) {
        this.backingStore.set("restrictedSoftwareItems", value);
    }
}
