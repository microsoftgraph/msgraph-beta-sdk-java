package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConditionalAccessPolicyRule extends Entity implements Parsable {
    /**
     * Instantiates a new {@link ConditionalAccessPolicyRule} and sets the default values.
     */
    public ConditionalAccessPolicyRule() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConditionalAccessPolicyRule}
     */
    @jakarta.annotation.Nonnull
    public static ConditionalAccessPolicyRule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConditionalAccessPolicyRule();
    }
    /**
     * Gets the conditions property value. The conditions specific to the rule. During evaluation, these conditions are combined with the parent plan&apos;s sharedConditions property to determine the rule&apos;s effective targeting.
     * @return a {@link ConditionalAccessConditionSet}
     */
    @jakarta.annotation.Nullable
    public ConditionalAccessConditionSet getConditions() {
        return this.backingStore.get("conditions");
    }
    /**
     * Gets the controls property value. The controls property
     * @return a {@link ConditionalAccessPolicyRuleControls}
     */
    @jakarta.annotation.Nullable
    public ConditionalAccessPolicyRuleControls getControls() {
        return this.backingStore.get("controls");
    }
    /**
     * Gets the description property value. A free-text description of the rule&apos;s purpose.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.backingStore.get("description");
    }
    /**
     * Gets the displayName property value. The administrator-defined display name for the rule.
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
        deserializerMap.put("conditions", (n) -> { this.setConditions(n.getObjectValue(ConditionalAccessConditionSet::createFromDiscriminatorValue)); });
        deserializerMap.put("controls", (n) -> { this.setControls(n.getObjectValue(ConditionalAccessPolicyRuleControls::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("displayName", (n) -> { this.setDisplayName(n.getStringValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(ConditionalAccessPolicyState::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the state property value. The state property
     * @return a {@link ConditionalAccessPolicyState}
     */
    @jakarta.annotation.Nullable
    public ConditionalAccessPolicyState getState() {
        return this.backingStore.get("state");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeObjectValue("conditions", this.getConditions());
        writer.writeObjectValue("controls", this.getControls());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("displayName", this.getDisplayName());
        writer.writeEnumValue("state", this.getState());
    }
    /**
     * Sets the conditions property value. The conditions specific to the rule. During evaluation, these conditions are combined with the parent plan&apos;s sharedConditions property to determine the rule&apos;s effective targeting.
     * @param value Value to set for the conditions property.
     */
    public void setConditions(@jakarta.annotation.Nullable final ConditionalAccessConditionSet value) {
        this.backingStore.set("conditions", value);
    }
    /**
     * Sets the controls property value. The controls property
     * @param value Value to set for the controls property.
     */
    public void setControls(@jakarta.annotation.Nullable final ConditionalAccessPolicyRuleControls value) {
        this.backingStore.set("controls", value);
    }
    /**
     * Sets the description property value. A free-text description of the rule&apos;s purpose.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("description", value);
    }
    /**
     * Sets the displayName property value. The administrator-defined display name for the rule.
     * @param value Value to set for the displayName property.
     */
    public void setDisplayName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("displayName", value);
    }
    /**
     * Sets the state property value. The state property
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final ConditionalAccessPolicyState value) {
        this.backingStore.set("state", value);
    }
}
