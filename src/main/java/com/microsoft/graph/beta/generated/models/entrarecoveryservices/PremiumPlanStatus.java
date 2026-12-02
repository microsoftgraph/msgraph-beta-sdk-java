package com.microsoft.graph.beta.models.entrarecoveryservices;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PremiumPlanStatus implements ValuedEnum {
    Disabled("disabled"),
    Enabled("enabled"),
    ProtectionPaused("protectionPaused"),
    BillingStopped("billingStopped"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    PremiumPlanStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PremiumPlanStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "disabled": return Disabled;
            case "enabled": return Enabled;
            case "protectionPaused": return ProtectionPaused;
            case "billingStopped": return BillingStopped;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
