package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Public key algorithm inferred from an imported PFX certificate.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UserPfxCertificateKeyAlgorithm implements ValuedEnum {
    /** The key algorithm is not known. */
    Unknown("unknown"),
    /** RSA key algorithm. */
    Rsa("rsa"),
    /** Elliptic curve key algorithm. */
    Ecc("ecc"),
    /** Evolvable enumeration sentinel value. Do not use. */
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    UserPfxCertificateKeyAlgorithm(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UserPfxCertificateKeyAlgorithm forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "unknown": return Unknown;
            case "rsa": return Rsa;
            case "ecc": return Ecc;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
