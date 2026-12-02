package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ClassificationGradingContentLocation extends SensitiveContentLocation implements Parsable {
    /**
     * Instantiates a new {@link ClassificationGradingContentLocation} and sets the default values.
     */
    public ClassificationGradingContentLocation() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ClassificationGradingContentLocation}
     */
    @jakarta.annotation.Nonnull
    public static ClassificationGradingContentLocation createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ClassificationGradingContentLocation();
    }
    /**
     * Gets the contextText property value. The complete match and surrounding text, clipped to document boundaries. The default context is up to 100 characters on each side. Read-only, nullable, and omitted when unavailable.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContextText() {
        return this.backingStore.get("contextText");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("contextText", (n) -> { this.setContextText(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeStringValue("contextText", this.getContextText());
    }
    /**
     * Sets the contextText property value. The complete match and surrounding text, clipped to document boundaries. The default context is up to 100 characters on each side. Read-only, nullable, and omitted when unavailable.
     * @param value Value to set for the contextText property.
     */
    public void setContextText(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("contextText", value);
    }
}
