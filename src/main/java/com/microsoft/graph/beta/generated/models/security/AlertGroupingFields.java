package com.microsoft.graph.beta.models.security;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AlertGroupingFields implements ValuedEnum {
    None("none"),
    DisplayName("displayName"),
    Severity("severity"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    AlertGroupingFields(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AlertGroupingFields forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "none": return None;
            case "displayName": return DisplayName;
            case "severity": return Severity;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
