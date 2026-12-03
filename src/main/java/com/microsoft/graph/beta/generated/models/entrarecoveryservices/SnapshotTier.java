package com.microsoft.graph.beta.models.entrarecoveryservices;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SnapshotTier implements ValuedEnum {
    /** The standard tier for all standard, existing, and legacy snapshots. */
    Basic("basic"),
    /** The advanced offering with recovery up to 30 days back and improved performance. */
    Premium("premium"),
    /** Evolvable enumeration sentinel value. Do not use. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    SnapshotTier(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SnapshotTier forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "basic": return Basic;
            case "premium": return Premium;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
