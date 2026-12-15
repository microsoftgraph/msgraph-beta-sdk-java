package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * A MobileApp that is based on a referenced application in a WinGet repository.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WinGetApp extends MobileApp implements Parsable {
    /**
     * Instantiates a new {@link WinGetApp} and sets the default values.
     */
    public WinGetApp() {
        super();
        this.setOdataType("#microsoft.graph.winGetApp");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WinGetApp}
     */
    @jakarta.annotation.Nonnull
    public static WinGetApp createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WinGetApp();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("installExperience", (n) -> { this.setInstallExperience(n.getObjectValue(WinGetAppInstallExperience::createFromDiscriminatorValue)); });
        deserializerMap.put("manifestHash", (n) -> { this.setManifestHash(n.getStringValue()); });
        deserializerMap.put("packageIdentifier", (n) -> { this.setPackageIdentifier(n.getStringValue()); });
        deserializerMap.put("repositoryDetail", (n) -> { this.setRepositoryDetail(n.getStringValue()); });
        deserializerMap.put("repositoryType", (n) -> { this.setRepositoryType(n.getEnumValue(WinGetRepositoryType::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the installExperience property value. The install experience settings associated with this application, which are used to ensure the desired install experiences on the target device are taken into account. This includes the account type (System or User) that actions should be run as on target devices. Required at creation time.
     * @return a {@link WinGetAppInstallExperience}
     */
    @jakarta.annotation.Nullable
    public WinGetAppInstallExperience getInstallExperience() {
        return this.backingStore.get("installExperience");
    }
    /**
     * Gets the manifestHash property value. Hash of package metadata properties used to validate that the application matches the metadata in the source repository.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getManifestHash() {
        return this.backingStore.get("manifestHash");
    }
    /**
     * Gets the packageIdentifier property value. The PackageIdentifier from the WinGet source repository REST API. This also maps to the Id when using the WinGet client command line application. Required at creation time, cannot be modified on existing objects.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPackageIdentifier() {
        return this.backingStore.get("packageIdentifier");
    }
    /**
     * Gets the repositoryDetail property value. Additional repository-specific information interpreted according to repositoryType. For microsoftStore, this is a two-character market code, such as US. For windowsPackageManagerCommunity, this property is not used and is null.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRepositoryDetail() {
        return this.backingStore.get("repositoryDetail");
    }
    /**
     * Gets the repositoryType property value. The source repository type for a WinGet app.
     * @return a {@link WinGetRepositoryType}
     */
    @jakarta.annotation.Nullable
    public WinGetRepositoryType getRepositoryType() {
        return this.backingStore.get("repositoryType");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeObjectValue("installExperience", this.getInstallExperience());
        writer.writeStringValue("manifestHash", this.getManifestHash());
        writer.writeStringValue("packageIdentifier", this.getPackageIdentifier());
        writer.writeStringValue("repositoryDetail", this.getRepositoryDetail());
        writer.writeEnumValue("repositoryType", this.getRepositoryType());
    }
    /**
     * Sets the installExperience property value. The install experience settings associated with this application, which are used to ensure the desired install experiences on the target device are taken into account. This includes the account type (System or User) that actions should be run as on target devices. Required at creation time.
     * @param value Value to set for the installExperience property.
     */
    public void setInstallExperience(@jakarta.annotation.Nullable final WinGetAppInstallExperience value) {
        this.backingStore.set("installExperience", value);
    }
    /**
     * Sets the manifestHash property value. Hash of package metadata properties used to validate that the application matches the metadata in the source repository.
     * @param value Value to set for the manifestHash property.
     */
    public void setManifestHash(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("manifestHash", value);
    }
    /**
     * Sets the packageIdentifier property value. The PackageIdentifier from the WinGet source repository REST API. This also maps to the Id when using the WinGet client command line application. Required at creation time, cannot be modified on existing objects.
     * @param value Value to set for the packageIdentifier property.
     */
    public void setPackageIdentifier(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("packageIdentifier", value);
    }
    /**
     * Sets the repositoryDetail property value. Additional repository-specific information interpreted according to repositoryType. For microsoftStore, this is a two-character market code, such as US. For windowsPackageManagerCommunity, this property is not used and is null.
     * @param value Value to set for the repositoryDetail property.
     */
    public void setRepositoryDetail(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("repositoryDetail", value);
    }
    /**
     * Sets the repositoryType property value. The source repository type for a WinGet app.
     * @param value Value to set for the repositoryType property.
     */
    public void setRepositoryType(@jakarta.annotation.Nullable final WinGetRepositoryType value) {
        this.backingStore.set("repositoryType", value);
    }
}
