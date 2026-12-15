package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Indicates the state of an eSIM profile on a managed device.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ESimProfileState implements ValuedEnum {
    /** Unknown state. */
    Unknown("unknown"),
    /** The eSIM profile is being installed. */
    Installing("installing"),
    /** The eSIM profile has been successfully installed. */
    Installed("installed"),
    /** The eSIM profile is being deleted. */
    Deleting("deleting"),
    /** An error occurred while processing the eSIM profile. */
    Error("error"),
    /** Evolvable enumeration sentinel value. Do not use. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    ESimProfileState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ESimProfileState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "unknown": return Unknown;
            case "installing": return Installing;
            case "installed": return Installed;
            case "deleting": return Deleting;
            case "error": return Error;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
