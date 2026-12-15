package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GovernanceRequestType implements ValuedEnum {
    /** Represents an initial request to create a governance relationship. */
    Initial("initial"),
    /** Represents a request to renew an existing governance relationship. */
    Renewal("renewal"),
    /** This will help in making this enum evolvable and adding more values in the future. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    GovernanceRequestType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GovernanceRequestType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "initial": return Initial;
            case "renewal": return Renewal;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
