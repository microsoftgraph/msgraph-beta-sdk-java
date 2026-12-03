package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CloudPcManagedLicenseExtendAccess extends CloudPcManagedLicenseOperation implements Parsable {
    /**
     * Instantiates a new {@link CloudPcManagedLicenseExtendAccess} and sets the default values.
     */
    public CloudPcManagedLicenseExtendAccess() {
        super();
        this.setOdataType("#microsoft.graph.cloudPcManagedLicenseExtendAccess");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CloudPcManagedLicenseExtendAccess}
     */
    @jakarta.annotation.Nonnull
    public static CloudPcManagedLicenseExtendAccess createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CloudPcManagedLicenseExtendAccess();
    }
    /**
     * Gets the entraUserIds property value. The Microsoft Entra user object identifiers of the users whose access is extended, not their user principal names. A maximum of 1,000 user identifiers can be submitted in one operation. Duplicate values aren&apos;t allowed. An invalid identifier or an identifier for a user outside the tenant of the caller produces a failed per-user result rather than failing the entire accepted operation. Required in the submitted operation. Not nullable.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getEntraUserIds() {
        return this.backingStore.get("entraUserIds");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("entraUserIds", (n) -> { this.setEntraUserIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("operationStatus", (n) -> { this.setOperationStatus(n.getEnumValue(CloudPcManagedLicenseOperationStatus::forValue)); });
        deserializerMap.put("results", (n) -> { this.setResults(n.getCollectionOfObjectValues(CloudPcManagedLicenseOperationResult::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the operationStatus property value. The operationStatus property
     * @return a {@link CloudPcManagedLicenseOperationStatus}
     */
    @jakarta.annotation.Nullable
    public CloudPcManagedLicenseOperationStatus getOperationStatus() {
        return this.backingStore.get("operationStatus");
    }
    /**
     * Gets the results property value. The per-user outcomes, with one entry for each identifier supplied in entraUserIds. The collection is empty when operationStatus is inProgress and is populated when the operation reaches a terminal status. Results are returned inline and aren&apos;t independently addressable. Read-only. Not nullable.
     * @return a {@link java.util.List<CloudPcManagedLicenseOperationResult>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CloudPcManagedLicenseOperationResult> getResults() {
        return this.backingStore.get("results");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeCollectionOfPrimitiveValues("entraUserIds", this.getEntraUserIds());
        writer.writeEnumValue("operationStatus", this.getOperationStatus());
    }
    /**
     * Sets the entraUserIds property value. The Microsoft Entra user object identifiers of the users whose access is extended, not their user principal names. A maximum of 1,000 user identifiers can be submitted in one operation. Duplicate values aren&apos;t allowed. An invalid identifier or an identifier for a user outside the tenant of the caller produces a failed per-user result rather than failing the entire accepted operation. Required in the submitted operation. Not nullable.
     * @param value Value to set for the entraUserIds property.
     */
    public void setEntraUserIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.backingStore.set("entraUserIds", value);
    }
    /**
     * Sets the operationStatus property value. The operationStatus property
     * @param value Value to set for the operationStatus property.
     */
    public void setOperationStatus(@jakarta.annotation.Nullable final CloudPcManagedLicenseOperationStatus value) {
        this.backingStore.set("operationStatus", value);
    }
    /**
     * Sets the results property value. The per-user outcomes, with one entry for each identifier supplied in entraUserIds. The collection is empty when operationStatus is inProgress and is populated when the operation reaches a terminal status. Results are returned inline and aren&apos;t independently addressable. Read-only. Not nullable.
     * @param value Value to set for the results property.
     */
    public void setResults(@jakarta.annotation.Nullable final java.util.List<CloudPcManagedLicenseOperationResult> value) {
        this.backingStore.set("results", value);
    }
}
