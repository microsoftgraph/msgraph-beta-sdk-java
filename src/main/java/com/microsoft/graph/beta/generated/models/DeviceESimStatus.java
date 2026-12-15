package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Represents the eSIM status for a managed device, including all installed eSIM profiles.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeviceESimStatus extends Entity implements Parsable {
    /**
     * Instantiates a new {@link DeviceESimStatus} and sets the default values.
     */
    public DeviceESimStatus() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeviceESimStatus}
     */
    @jakarta.annotation.Nonnull
    public static DeviceESimStatus createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeviceESimStatus();
    }
    /**
     * Gets the eSimProfiles property value. The eSIM profiles installed on the device. This property is read-only.
     * @return a {@link java.util.List<ESimProfile>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ESimProfile> getESimProfiles() {
        return this.backingStore.get("eSimProfiles");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("eSimProfiles", (n) -> { this.setESimProfiles(n.getCollectionOfObjectValues(ESimProfile::createFromDiscriminatorValue)); });
        deserializerMap.put("lastSyncDateTime", (n) -> { this.setLastSyncDateTime(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastSyncDateTime property value. The date and time that the eSIM status was last synced with Intune. This property is read-only.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSyncDateTime() {
        return this.backingStore.get("lastSyncDateTime");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeCollectionOfObjectValues("eSimProfiles", this.getESimProfiles());
    }
    /**
     * Sets the eSimProfiles property value. The eSIM profiles installed on the device. This property is read-only.
     * @param value Value to set for the eSimProfiles property.
     */
    public void setESimProfiles(@jakarta.annotation.Nullable final java.util.List<ESimProfile> value) {
        this.backingStore.set("eSimProfiles", value);
    }
    /**
     * Sets the lastSyncDateTime property value. The date and time that the eSIM status was last synced with Intune. This property is read-only.
     * @param value Value to set for the lastSyncDateTime property.
     */
    public void setLastSyncDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("lastSyncDateTime", value);
    }
}
