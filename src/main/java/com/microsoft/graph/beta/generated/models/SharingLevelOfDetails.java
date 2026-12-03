package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SharingLevelOfDetails implements ValuedEnum {
    Unknown("unknown"),
    None("none"),
    Availability("availability"),
    Limited("limited"),
    Full("full"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    SharingLevelOfDetails(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SharingLevelOfDetails forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "unknown": return Unknown;
            case "none": return None;
            case "availability": return Availability;
            case "limited": return Limited;
            case "full": return Full;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
