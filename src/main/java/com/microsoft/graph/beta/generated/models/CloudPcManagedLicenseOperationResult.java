package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CloudPcManagedLicenseOperationResult implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link CloudPcManagedLicenseOperationResult} and sets the default values.
     */
    public CloudPcManagedLicenseOperationResult() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CloudPcManagedLicenseOperationResult}
     */
    @jakarta.annotation.Nonnull
    public static CloudPcManagedLicenseOperationResult createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CloudPcManagedLicenseOperationResult();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        Map<String, Object> value = this.backingStore.get("additionalData");
        if(value == null) {
            value = new HashMap<>();
            this.setAdditionalData(value);
        }
        return value;
    }
    /**
     * Gets the backingStore property value. Stores model information.
     * @return a {@link BackingStore}
     */
    @jakarta.annotation.Nonnull
    public BackingStore getBackingStore() {
        return this.backingStore;
    }
    /**
     * Gets the entraUserId property value. The Microsoft Entra user object identifier to which the result applies that matches one of the values supplied in entraUserIds when the operation was submitted. This value isn&apos;t a user principal name or an entity key. Results are returned inline as part of the operation and can&apos;t be retrieved individually. Read-only. Not nullable.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEntraUserId() {
        return this.backingStore.get("entraUserId");
    }
    /**
     * Gets the failureCode property value. The reason the operation failed for this user. Returned only when operationResultStatus is failed. The possible values are: internalServiceError, noActiveProvisioningPolicyAssignment, userLicenseAssignmentNotEnabled, maximumAccessDurationExceeded, sufficientAccessTimeRemaining, noEligibleLicenseAvailable, unknownFutureValue. Read-only. Nullable.
     * @return a {@link CloudPcManagedLicenseOperationFailureCode}
     */
    @jakarta.annotation.Nullable
    public CloudPcManagedLicenseOperationFailureCode getFailureCode() {
        return this.backingStore.get("failureCode");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("entraUserId", (n) -> { this.setEntraUserId(n.getStringValue()); });
        deserializerMap.put("failureCode", (n) -> { this.setFailureCode(n.getEnumValue(CloudPcManagedLicenseOperationFailureCode::forValue)); });
        deserializerMap.put("@odata.type", (n) -> { this.setOdataType(n.getStringValue()); });
        deserializerMap.put("operationResultStatus", (n) -> { this.setOperationResultStatus(n.getEnumValue(CloudPcManagedLicenseOperationStatus::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the @odata.type property value. The OdataType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOdataType() {
        return this.backingStore.get("odataType");
    }
    /**
     * Gets the operationResultStatus property value. The operationResultStatus property
     * @return a {@link CloudPcManagedLicenseOperationStatus}
     */
    @jakarta.annotation.Nullable
    public CloudPcManagedLicenseOperationStatus getOperationResultStatus() {
        return this.backingStore.get("operationResultStatus");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("@odata.type", this.getOdataType());
        writer.writeEnumValue("operationResultStatus", this.getOperationResultStatus());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.backingStore.set("additionalData", value);
    }
    /**
     * Sets the backingStore property value. Stores model information.
     * @param value Value to set for the backingStore property.
     */
    public void setBackingStore(@jakarta.annotation.Nonnull final BackingStore value) {
        Objects.requireNonNull(value);
        this.backingStore = value;
    }
    /**
     * Sets the entraUserId property value. The Microsoft Entra user object identifier to which the result applies that matches one of the values supplied in entraUserIds when the operation was submitted. This value isn&apos;t a user principal name or an entity key. Results are returned inline as part of the operation and can&apos;t be retrieved individually. Read-only. Not nullable.
     * @param value Value to set for the entraUserId property.
     */
    public void setEntraUserId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("entraUserId", value);
    }
    /**
     * Sets the failureCode property value. The reason the operation failed for this user. Returned only when operationResultStatus is failed. The possible values are: internalServiceError, noActiveProvisioningPolicyAssignment, userLicenseAssignmentNotEnabled, maximumAccessDurationExceeded, sufficientAccessTimeRemaining, noEligibleLicenseAvailable, unknownFutureValue. Read-only. Nullable.
     * @param value Value to set for the failureCode property.
     */
    public void setFailureCode(@jakarta.annotation.Nullable final CloudPcManagedLicenseOperationFailureCode value) {
        this.backingStore.set("failureCode", value);
    }
    /**
     * Sets the @odata.type property value. The OdataType property
     * @param value Value to set for the @odata.type property.
     */
    public void setOdataType(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("odataType", value);
    }
    /**
     * Sets the operationResultStatus property value. The operationResultStatus property
     * @param value Value to set for the operationResultStatus property.
     */
    public void setOperationResultStatus(@jakarta.annotation.Nullable final CloudPcManagedLicenseOperationStatus value) {
        this.backingStore.set("operationResultStatus", value);
    }
}
