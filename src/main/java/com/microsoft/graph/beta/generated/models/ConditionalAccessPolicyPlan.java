package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConditionalAccessPolicyPlan extends PolicyDeletableItem implements Parsable {
    /**
     * Instantiates a new {@link ConditionalAccessPolicyPlan} and sets the default values.
     */
    public ConditionalAccessPolicyPlan() {
        super();
        this.setOdataType("#microsoft.graph.conditionalAccessPolicyPlan");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConditionalAccessPolicyPlan}
     */
    @jakarta.annotation.Nonnull
    public static ConditionalAccessPolicyPlan createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConditionalAccessPolicyPlan();
    }
    /**
     * Gets the createdDateTime property value. The date and time the plan was created, in UTC. Read-only.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedDateTime() {
        return this.backingStore.get("createdDateTime");
    }
    /**
     * Gets the description property value. A free-text description of the plan&apos;s purpose and scope.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.backingStore.get("description");
    }
    /**
     * Gets the displayName property value. The administrator-defined display name for the plan.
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
        deserializerMap.put("createdDateTime", (n) -> { this.setCreatedDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("displayName", (n) -> { this.setDisplayName(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("modifiedDateTime", (n) -> { this.setModifiedDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("owners", (n) -> { this.setOwners(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(ConditionalAccessPolicyRule::createFromDiscriminatorValue)); });
        deserializerMap.put("sharedConditions", (n) -> { this.setSharedConditions(n.getObjectValue(ConditionalAccessConditionSet::createFromDiscriminatorValue)); });
        deserializerMap.put("tags", (n) -> { this.setTags(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("templateId", (n) -> { this.setTemplateId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The unique identifier for the plan. Read-only. Inherits from entity.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.backingStore.get("id");
    }
    /**
     * Gets the modifiedDateTime property value. The date and time the plan was last modified, in UTC. Read-only.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getModifiedDateTime() {
        return this.backingStore.get("modifiedDateTime");
    }
    /**
     * Gets the owners property value. The IDs of users and groups recorded as metadata owners of the plan. Does not grant any role or permission to the plan.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getOwners() {
        return this.backingStore.get("owners");
    }
    /**
     * Gets the rules property value. The unordered collection of rules contained in the plan. Each rule defines scenario-specific conditions and enforcement controls.
     * @return a {@link java.util.List<ConditionalAccessPolicyRule>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ConditionalAccessPolicyRule> getRules() {
        return this.backingStore.get("rules");
    }
    /**
     * Gets the sharedConditions property value. The conditions that apply to every rule in the plan. During evaluation, these conditions are combined with each rule&apos;s conditions property; rules can add conditions but can&apos;t remove plan-level conditions.
     * @return a {@link ConditionalAccessConditionSet}
     */
    @jakarta.annotation.Nullable
    public ConditionalAccessConditionSet getSharedConditions() {
        return this.backingStore.get("sharedConditions");
    }
    /**
     * Gets the tags property value. The administrator-defined tags used to categorize and organize the plan.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTags() {
        return this.backingStore.get("tags");
    }
    /**
     * Gets the templateId property value. The identifier of the Microsoft-managed template from which the plan was created. The value is null for custom plans.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTemplateId() {
        return this.backingStore.get("templateId");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeOffsetDateTimeValue("createdDateTime", this.getCreatedDateTime());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("displayName", this.getDisplayName());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("modifiedDateTime", this.getModifiedDateTime());
        writer.writeCollectionOfPrimitiveValues("owners", this.getOwners());
        writer.writeCollectionOfObjectValues("rules", this.getRules());
        writer.writeObjectValue("sharedConditions", this.getSharedConditions());
        writer.writeCollectionOfPrimitiveValues("tags", this.getTags());
        writer.writeStringValue("templateId", this.getTemplateId());
    }
    /**
     * Sets the createdDateTime property value. The date and time the plan was created, in UTC. Read-only.
     * @param value Value to set for the createdDateTime property.
     */
    public void setCreatedDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("createdDateTime", value);
    }
    /**
     * Sets the description property value. A free-text description of the plan&apos;s purpose and scope.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("description", value);
    }
    /**
     * Sets the displayName property value. The administrator-defined display name for the plan.
     * @param value Value to set for the displayName property.
     */
    public void setDisplayName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("displayName", value);
    }
    /**
     * Sets the id property value. The unique identifier for the plan. Read-only. Inherits from entity.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("id", value);
    }
    /**
     * Sets the modifiedDateTime property value. The date and time the plan was last modified, in UTC. Read-only.
     * @param value Value to set for the modifiedDateTime property.
     */
    public void setModifiedDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("modifiedDateTime", value);
    }
    /**
     * Sets the owners property value. The IDs of users and groups recorded as metadata owners of the plan. Does not grant any role or permission to the plan.
     * @param value Value to set for the owners property.
     */
    public void setOwners(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("owners", value);
    }
    /**
     * Sets the rules property value. The unordered collection of rules contained in the plan. Each rule defines scenario-specific conditions and enforcement controls.
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<ConditionalAccessPolicyRule> value) {
        this.backingStore.set("rules", value);
    }
    /**
     * Sets the sharedConditions property value. The conditions that apply to every rule in the plan. During evaluation, these conditions are combined with each rule&apos;s conditions property; rules can add conditions but can&apos;t remove plan-level conditions.
     * @param value Value to set for the sharedConditions property.
     */
    public void setSharedConditions(@jakarta.annotation.Nullable final ConditionalAccessConditionSet value) {
        this.backingStore.set("sharedConditions", value);
    }
    /**
     * Sets the tags property value. The administrator-defined tags used to categorize and organize the plan.
     * @param value Value to set for the tags property.
     */
    public void setTags(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("tags", value);
    }
    /**
     * Sets the templateId property value. The identifier of the Microsoft-managed template from which the plan was created. The value is null for custom plans.
     * @param value Value to set for the templateId property.
     */
    public void setTemplateId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("templateId", value);
    }
}
