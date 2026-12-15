package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CloudCertificationAuthorityCertificateAlgorithm implements ValuedEnum {
    Unknown("unknown"),
    Rsa("rsa"),
    Ecc("ecc"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    CloudCertificationAuthorityCertificateAlgorithm(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CloudCertificationAuthorityCertificateAlgorithm forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
