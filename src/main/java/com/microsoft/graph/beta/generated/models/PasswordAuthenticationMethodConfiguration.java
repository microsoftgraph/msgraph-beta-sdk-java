package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PasswordAuthenticationMethodConfiguration extends AuthenticationMethodConfiguration implements Parsable {
    /**
     * Instantiates a new {@link PasswordAuthenticationMethodConfiguration} and sets the default values.
     */
    public PasswordAuthenticationMethodConfiguration() {
        super();
        this.setOdataType("#microsoft.graph.passwordAuthenticationMethodConfiguration");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PasswordAuthenticationMethodConfiguration}
     */
    @jakarta.annotation.Nonnull
    public static PasswordAuthenticationMethodConfiguration createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PasswordAuthenticationMethodConfiguration();
    }
    /**
     * Gets the allowPasswordChangeAfterSecureSignIn property value. Whether users who are registered only for passwordless authentication methods can change their password through the My Sign-ins portal. The default value is false. Not nullable. Applies tenant-wide, without group-level or password-profile-level targeting. Supported in workforce tenants only.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAllowPasswordChangeAfterSecureSignIn() {
        return this.backingStore.get("allowPasswordChangeAfterSecureSignIn");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("allowPasswordChangeAfterSecureSignIn", (n) -> { this.setAllowPasswordChangeAfterSecureSignIn(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeBooleanValue("allowPasswordChangeAfterSecureSignIn", this.getAllowPasswordChangeAfterSecureSignIn());
    }
    /**
     * Sets the allowPasswordChangeAfterSecureSignIn property value. Whether users who are registered only for passwordless authentication methods can change their password through the My Sign-ins portal. The default value is false. Not nullable. Applies tenant-wide, without group-level or password-profile-level targeting. Supported in workforce tenants only.
     * @param value Value to set for the allowPasswordChangeAfterSecureSignIn property.
     */
    public void setAllowPasswordChangeAfterSecureSignIn(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("allowPasswordChangeAfterSecureSignIn", value);
    }
}
