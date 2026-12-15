package com.microsoft.graph.beta.models.security;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum IncidentGroupingEntityTypes implements ValuedEnum {
    None("none"),
    Url("url"),
    User("user"),
    File("file"),
    Machine("machine"),
    Ip("ip"),
    Process("process"),
    Mailbox("mailbox"),
    MailCluster("mailCluster"),
    MailMessage("mailMessage"),
    SecurityGroup("securityGroup"),
    RegistryValue("registryValue"),
    CloudApplication("cloudApplication"),
    OAuthApplication("oAuthApplication"),
    CloudLogonSession("cloudLogonSession"),
    AzureResource("azureResource"),
    AmazonResource("amazonResource"),
    GoogleCloudResource("googleCloudResource"),
    TeamsMessage("teamsMessage"),
    IotDevice("iotDevice"),
    Dns("dns"),
    AiAgent("aiAgent"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    IncidentGroupingEntityTypes(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static IncidentGroupingEntityTypes forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "none": return None;
            case "url": return Url;
            case "user": return User;
            case "file": return File;
            case "machine": return Machine;
            case "ip": return Ip;
            case "process": return Process;
            case "mailbox": return Mailbox;
            case "mailCluster": return MailCluster;
            case "mailMessage": return MailMessage;
            case "securityGroup": return SecurityGroup;
            case "registryValue": return RegistryValue;
            case "cloudApplication": return CloudApplication;
            case "oAuthApplication": return OAuthApplication;
            case "cloudLogonSession": return CloudLogonSession;
            case "azureResource": return AzureResource;
            case "amazonResource": return AmazonResource;
            case "googleCloudResource": return GoogleCloudResource;
            case "teamsMessage": return TeamsMessage;
            case "iotDevice": return IotDevice;
            case "dns": return Dns;
            case "aiAgent": return AiAgent;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
