package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ChannelJoinRequestActionResult extends ActionResultPart implements Parsable {
    /**
     * Instantiates a new {@link ChannelJoinRequestActionResult} and sets the default values.
     */
    public ChannelJoinRequestActionResult() {
        super();
        this.setOdataType("#microsoft.graph.channelJoinRequestActionResult");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ChannelJoinRequestActionResult}
     */
    @jakarta.annotation.Nonnull
    public static ChannelJoinRequestActionResult createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ChannelJoinRequestActionResult();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("joinRequestId", (n) -> { this.setJoinRequestId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the joinRequestId property value. The joinRequestId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getJoinRequestId() {
        return this.backingStore.get("joinRequestId");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeStringValue("joinRequestId", this.getJoinRequestId());
    }
    /**
     * Sets the joinRequestId property value. The joinRequestId property
     * @param value Value to set for the joinRequestId property.
     */
    public void setJoinRequestId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("joinRequestId", value);
    }
}
