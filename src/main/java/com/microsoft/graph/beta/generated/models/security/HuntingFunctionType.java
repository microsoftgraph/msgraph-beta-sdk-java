package com.microsoft.graph.beta.models.security;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum HuntingFunctionType implements ValuedEnum {
    DefenderBuiltinFunction("defenderBuiltinFunction"),
    LogAnalyticsBuiltinFunction("logAnalyticsBuiltinFunction"),
    DefenderSavedFunction("defenderSavedFunction"),
    LogAnalyticsSavedFunction("logAnalyticsSavedFunction"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    HuntingFunctionType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static HuntingFunctionType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "defenderBuiltinFunction": return DefenderBuiltinFunction;
            case "logAnalyticsBuiltinFunction": return LogAnalyticsBuiltinFunction;
            case "defenderSavedFunction": return DefenderSavedFunction;
            case "logAnalyticsSavedFunction": return LogAnalyticsSavedFunction;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
