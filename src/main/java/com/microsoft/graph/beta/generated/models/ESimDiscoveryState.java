package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Current state of the discovery operation for an eSIM download server.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ESimDiscoveryState implements ValuedEnum {
    /** Unknown state. */
    Unknown("unknown"),
    /** The discovery operation has been requested. */
    Requested("requested"),
    /** The discovery operation is executing. */
    Executing("executing"),
    /** The discovery operation has completed successfully. */
    Completed("completed"),
    /** The discovery operation has failed. */
    Failed("failed"),
    /** Evolvable enumeration sentinel value. Do not use. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    ESimDiscoveryState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ESimDiscoveryState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "unknown": return Unknown;
            case "requested": return Requested;
            case "executing": return Executing;
            case "completed": return Completed;
            case "failed": return Failed;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
