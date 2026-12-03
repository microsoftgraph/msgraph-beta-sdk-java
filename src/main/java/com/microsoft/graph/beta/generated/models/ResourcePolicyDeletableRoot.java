package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ResourcePolicyDeletableRoot extends Entity implements Parsable {
    /**
     * Instantiates a new {@link ResourcePolicyDeletableRoot} and sets the default values.
     */
    public ResourcePolicyDeletableRoot() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ResourcePolicyDeletableRoot}
     */
    @jakarta.annotation.Nonnull
    public static ResourcePolicyDeletableRoot createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ResourcePolicyDeletableRoot();
    }
    /**
     * Gets the assignments property value. The deleted assignments retained for 30 days, during which they can be restored.
     * @return a {@link java.util.List<ResourcePolicyAssignment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ResourcePolicyAssignment> getAssignments() {
        return this.backingStore.get("assignments");
    }
    /**
     * Gets the definitions property value. The deleted definitions retained for 30 days, during which they can be restored.
     * @return a {@link java.util.List<ResourcePolicyDefinition>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ResourcePolicyDefinition> getDefinitions() {
        return this.backingStore.get("definitions");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("assignments", (n) -> { this.setAssignments(n.getCollectionOfObjectValues(ResourcePolicyAssignment::createFromDiscriminatorValue)); });
        deserializerMap.put("definitions", (n) -> { this.setDefinitions(n.getCollectionOfObjectValues(ResourcePolicyDefinition::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeCollectionOfObjectValues("assignments", this.getAssignments());
        writer.writeCollectionOfObjectValues("definitions", this.getDefinitions());
    }
    /**
     * Sets the assignments property value. The deleted assignments retained for 30 days, during which they can be restored.
     * @param value Value to set for the assignments property.
     */
    public void setAssignments(@jakarta.annotation.Nullable final java.util.List<ResourcePolicyAssignment> value) {
        this.backingStore.set("assignments", value);
    }
    /**
     * Sets the definitions property value. The deleted definitions retained for 30 days, during which they can be restored.
     * @param value Value to set for the definitions property.
     */
    public void setDefinitions(@jakarta.annotation.Nullable final java.util.List<ResourcePolicyDefinition> value) {
        this.backingStore.set("definitions", value);
    }
}
