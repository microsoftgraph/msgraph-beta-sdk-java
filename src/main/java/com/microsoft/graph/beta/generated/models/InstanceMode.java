package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InstanceMode implements ValuedEnum {
    MultiInstance("multiInstance"),
    SingleInstance("singleInstance"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    InstanceMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InstanceMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "multiInstance": return MultiInstance;
            case "singleInstance": return SingleInstance;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
