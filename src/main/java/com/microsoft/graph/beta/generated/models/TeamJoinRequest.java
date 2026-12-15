package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TeamJoinRequest extends Entity implements Parsable {
    /**
     * Instantiates a new {@link TeamJoinRequest} and sets the default values.
     */
    public TeamJoinRequest() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TeamJoinRequest}
     */
    @jakarta.annotation.Nonnull
    public static TeamJoinRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TeamJoinRequest();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("requester", (n) -> { this.setRequester(n.getObjectValue(IdentitySet::createFromDiscriminatorValue)); });
        deserializerMap.put("sponsors", (n) -> { this.setSponsors(n.getCollectionOfObjectValues(IdentitySet::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the requester property value. The requester property
     * @return a {@link IdentitySet}
     */
    @jakarta.annotation.Nullable
    public IdentitySet getRequester() {
        return this.backingStore.get("requester");
    }
    /**
     * Gets the sponsors property value. The sponsors property
     * @return a {@link java.util.List<IdentitySet>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<IdentitySet> getSponsors() {
        return this.backingStore.get("sponsors");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeObjectValue("requester", this.getRequester());
        writer.writeCollectionOfObjectValues("sponsors", this.getSponsors());
    }
    /**
     * Sets the requester property value. The requester property
     * @param value Value to set for the requester property.
     */
    public void setRequester(@jakarta.annotation.Nullable final IdentitySet value) {
        this.backingStore.set("requester", value);
    }
    /**
     * Sets the sponsors property value. The sponsors property
     * @param value Value to set for the sponsors property.
     */
    public void setSponsors(@jakarta.annotation.Nullable final java.util.List<IdentitySet> value) {
        this.backingStore.set("sponsors", value);
    }
}
