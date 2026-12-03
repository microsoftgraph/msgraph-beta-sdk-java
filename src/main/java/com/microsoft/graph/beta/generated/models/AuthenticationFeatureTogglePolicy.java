package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * One server-owned tenant policy with named feature settings, accessed through the unkeyed authenticationFeatureTogglePolicy singleton.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AuthenticationFeatureTogglePolicy extends Entity implements Parsable {
    /**
     * Instantiates a new {@link AuthenticationFeatureTogglePolicy} and sets the default values.
     */
    public AuthenticationFeatureTogglePolicy() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AuthenticationFeatureTogglePolicy}
     */
    @jakarta.annotation.Nonnull
    public static AuthenticationFeatureTogglePolicy createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AuthenticationFeatureTogglePolicy();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("kerberosChannelBinding", (n) -> { this.setKerberosChannelBinding(n.getEnumValue(FeatureToggleState::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the kerberosChannelBinding property value. The kerberosChannelBinding property
     * @return a {@link FeatureToggleState}
     */
    @jakarta.annotation.Nullable
    public FeatureToggleState getKerberosChannelBinding() {
        return this.backingStore.get("kerberosChannelBinding");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeEnumValue("kerberosChannelBinding", this.getKerberosChannelBinding());
    }
    /**
     * Sets the kerberosChannelBinding property value. The kerberosChannelBinding property
     * @param value Value to set for the kerberosChannelBinding property.
     */
    public void setKerberosChannelBinding(@jakarta.annotation.Nullable final FeatureToggleState value) {
        this.backingStore.set("kerberosChannelBinding", value);
    }
}
