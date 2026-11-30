package com.microsoft.graph.beta.models.entrarecoveryservices;

import com.microsoft.graph.beta.models.Entity;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Represents the tenant&apos;s Microsoft Entra Backup and Recovery configuration.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RecoveryConfiguration extends Entity implements Parsable {
    /**
     * Instantiates a new {@link RecoveryConfiguration} and sets the default values.
     */
    public RecoveryConfiguration() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RecoveryConfiguration}
     */
    @jakarta.annotation.Nonnull
    public static RecoveryConfiguration createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RecoveryConfiguration();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("lastModifiedDateTime", (n) -> { this.setLastModifiedDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("premiumPlan", (n) -> { this.setPremiumPlan(n.getObjectValue(PremiumPlanConfiguration::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the lastModifiedDateTime property value. The lastModifiedDateTime property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastModifiedDateTime() {
        return this.backingStore.get("lastModifiedDateTime");
    }
    /**
     * Gets the premiumPlan property value. Represents the tenant&apos;s Microsoft Entra Backup Premium plan configuration.
     * @return a {@link PremiumPlanConfiguration}
     */
    @jakarta.annotation.Nullable
    public PremiumPlanConfiguration getPremiumPlan() {
        return this.backingStore.get("premiumPlan");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeObjectValue("premiumPlan", this.getPremiumPlan());
    }
    /**
     * Sets the lastModifiedDateTime property value. The lastModifiedDateTime property
     * @param value Value to set for the lastModifiedDateTime property.
     */
    public void setLastModifiedDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("lastModifiedDateTime", value);
    }
    /**
     * Sets the premiumPlan property value. Represents the tenant&apos;s Microsoft Entra Backup Premium plan configuration.
     * @param value Value to set for the premiumPlan property.
     */
    public void setPremiumPlan(@jakarta.annotation.Nullable final PremiumPlanConfiguration value) {
        this.backingStore.set("premiumPlan", value);
    }
}
