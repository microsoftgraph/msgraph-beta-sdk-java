package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Elliptic curve used for a certificate public key.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EccCurve implements ValuedEnum {
    /** NIST P-256 elliptic curve. */
    P256("p256"),
    /** NIST P-384 elliptic curve. */
    P384("p384"),
    /** NIST P-521 elliptic curve. */
    P521("p521"),
    /** Evolvable enumeration sentinel value. Do not use. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    EccCurve(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EccCurve forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "p256": return P256;
            case "p384": return P384;
            case "p521": return P521;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
