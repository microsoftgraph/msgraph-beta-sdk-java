package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Wi-Fi Security Types for Android Device Owner.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AndroidDeviceOwnerWiFiSecurityType implements ValuedEnum {
    /** Open (No Authentication). */
    Open("open"),
    /** WEP Encryption. */
    Wep("wep"),
    /** WPA-Personal/WPA2-Personal. */
    WpaPersonal("wpaPersonal"),
    /** WPA-Enterprise/WPA2-Enterprise. Must use AndroidDeviceOwnerEnterpriseWifiConfiguration type to configure enterprise options. */
    WpaEnterprise("wpaEnterprise"),
    /** Indicates the Wi-Fi Security Type is set to WPA3-Enterprise 192-bit mode. Must use AndroidDeviceOwnerEnterpriseWifiConfiguration type to configure enterprise options. */
    Wpa3Enterprise192Bit("wpa3Enterprise192Bit");
    public final String value;
    AndroidDeviceOwnerWiFiSecurityType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AndroidDeviceOwnerWiFiSecurityType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "open": return Open;
            case "wep": return Wep;
            case "wpaPersonal": return WpaPersonal;
            case "wpaEnterprise": return WpaEnterprise;
            case "wpa3Enterprise192Bit": return Wpa3Enterprise192Bit;
            default: return null;
        }
    }
}
