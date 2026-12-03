package com.microsoft.graph.beta.models.networkaccess;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WebFilteringRule extends PolicyRule implements Parsable {
    /**
     * Instantiates a new {@link WebFilteringRule} and sets the default values.
     */
    public WebFilteringRule() {
        super();
        this.setOdataType("#microsoft.graph.networkaccess.webFilteringRule");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WebFilteringRule}
     */
    @jakarta.annotation.Nonnull
    public static WebFilteringRule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WebFilteringRule();
    }
    /**
     * Gets the action property value. The action property
     * @return a {@link WebFilteringAction}
     */
    @jakarta.annotation.Nullable
    public WebFilteringAction getAction() {
        return this.backingStore.get("action");
    }
    /**
     * Gets the description property value. The description of the web filtering rule.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.backingStore.get("description");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("action", (n) -> { this.setAction(n.getObjectValue(WebFilteringAction::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("matchingConditions", (n) -> { this.setMatchingConditions(n.getObjectValue(WebFilteringMatchingConditions::createFromDiscriminatorValue)); });
        deserializerMap.put("priority", (n) -> { this.setPriority(n.getLongValue()); });
        deserializerMap.put("settings", (n) -> { this.setSettings(n.getObjectValue(WebFilteringRuleSettings::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the matchingConditions property value. The matchingConditions property
     * @return a {@link WebFilteringMatchingConditions}
     */
    @jakarta.annotation.Nullable
    public WebFilteringMatchingConditions getMatchingConditions() {
        return this.backingStore.get("matchingConditions");
    }
    /**
     * Gets the priority property value. The processing order of the rule within its policy. Rules with lower values are evaluated first.
     * @return a {@link Long}
     */
    @jakarta.annotation.Nullable
    public Long getPriority() {
        return this.backingStore.get("priority");
    }
    /**
     * Gets the settings property value. The settings property
     * @return a {@link WebFilteringRuleSettings}
     */
    @jakarta.annotation.Nullable
    public WebFilteringRuleSettings getSettings() {
        return this.backingStore.get("settings");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeObjectValue("action", this.getAction());
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("matchingConditions", this.getMatchingConditions());
        writer.writeLongValue("priority", this.getPriority());
        writer.writeObjectValue("settings", this.getSettings());
    }
    /**
     * Sets the action property value. The action property
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final WebFilteringAction value) {
        this.backingStore.set("action", value);
    }
    /**
     * Sets the description property value. The description of the web filtering rule.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("description", value);
    }
    /**
     * Sets the matchingConditions property value. The matchingConditions property
     * @param value Value to set for the matchingConditions property.
     */
    public void setMatchingConditions(@jakarta.annotation.Nullable final WebFilteringMatchingConditions value) {
        this.backingStore.set("matchingConditions", value);
    }
    /**
     * Sets the priority property value. The processing order of the rule within its policy. Rules with lower values are evaluated first.
     * @param value Value to set for the priority property.
     */
    public void setPriority(@jakarta.annotation.Nullable final Long value) {
        this.backingStore.set("priority", value);
    }
    /**
     * Sets the settings property value. The settings property
     * @param value Value to set for the settings property.
     */
    public void setSettings(@jakarta.annotation.Nullable final WebFilteringRuleSettings value) {
        this.backingStore.set("settings", value);
    }
}
