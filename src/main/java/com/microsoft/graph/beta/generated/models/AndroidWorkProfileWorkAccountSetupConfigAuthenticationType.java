package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Indicates the authentication requirement for the user&apos;s Google Workspace account on an Android Work Profile device.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AndroidWorkProfileWorkAccountSetupConfigAuthenticationType implements ValuedEnum {
    /** Default. The authentication status of the user on the device isn&apos;t enforced. */
    NotEnforced("notEnforced"),
    /** The device must be managed with a Google-authenticated account associated with the enterprise. */
    GoogleAuthenticated("googleAuthenticated"),
    /** Evolvable enumeration sentinel value. Do not use. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    AndroidWorkProfileWorkAccountSetupConfigAuthenticationType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AndroidWorkProfileWorkAccountSetupConfigAuthenticationType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "notEnforced": return NotEnforced;
            case "googleAuthenticated": return GoogleAuthenticated;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
