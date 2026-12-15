package com.microsoft.graph.beta.models.security;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AlertGroupingMatchingMethod implements ValuedEnum {
    AllEntities("allEntities"),
    RuleOnly("ruleOnly"),
    Selected("selected"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    AlertGroupingMatchingMethod(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AlertGroupingMatchingMethod forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "allEntities": return AllEntities;
            case "ruleOnly": return RuleOnly;
            case "selected": return Selected;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
