package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.store.BackedModel;
import com.microsoft.kiota.store.BackingStore;
import com.microsoft.kiota.store.BackingStoreFactorySingleton;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MigrationDetails implements AdditionalDataHolder, BackedModel, Parsable {
    /**
     * Stores model information.
     */
    @jakarta.annotation.Nonnull
    protected BackingStore backingStore;
    /**
     * Instantiates a new {@link MigrationDetails} and sets the default values.
     */
    public MigrationDetails() {
        this.backingStore = BackingStoreFactorySingleton.instance.createBackingStore();
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MigrationDetails}
     */
    @jakarta.annotation.Nonnull
    public static MigrationDetails createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MigrationDetails();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("migratedAtDateTime", (n) -> { this.setMigratedAtDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("migrationReason", (n) -> { this.setMigrationReason(n.getEnumValue(ChatMessageMigrationReason::forValue)); });
        deserializerMap.put("migrationSource", (n) -> { this.setMigrationSource(n.getObjectValue(MigrationSource::createFromDiscriminatorValue)); });
        deserializerMap.put("@odata.type", (n) -> { this.setOdataType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the migratedAtDateTime property value. Date and time of the migration, in UTC. The timestamp uses ISO 8601 format. Read-only.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getMigratedAtDateTime() {
        return this.backingStore.get("migratedAtDateTime");
    }
    /**
     * Gets the migrationReason property value. The migrationReason property
     * @return a {@link ChatMessageMigrationReason}
     */
    @jakarta.annotation.Nullable
    public ChatMessageMigrationReason getMigrationReason() {
        return this.backingStore.get("migrationReason");
    }
    /**
     * Gets the migrationSource property value. The source of the migration. Read-only.
     * @return a {@link MigrationSource}
     */
    @jakarta.annotation.Nullable
    public MigrationSource getMigrationSource() {
        return this.backingStore.get("migrationSource");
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("migratedAtDateTime", this.getMigratedAtDateTime());
        writer.writeEnumValue("migrationReason", this.getMigrationReason());
        writer.writeObjectValue("migrationSource", this.getMigrationSource());
        writer.writeStringValue("@odata.type", this.getOdataType());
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
     * Sets the migratedAtDateTime property value. Date and time of the migration, in UTC. The timestamp uses ISO 8601 format. Read-only.
     * @param value Value to set for the migratedAtDateTime property.
     */
    public void setMigratedAtDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("migratedAtDateTime", value);
    }
    /**
     * Sets the migrationReason property value. The migrationReason property
     * @param value Value to set for the migrationReason property.
     */
    public void setMigrationReason(@jakarta.annotation.Nullable final ChatMessageMigrationReason value) {
        this.backingStore.set("migrationReason", value);
    }
    /**
     * Sets the migrationSource property value. The source of the migration. Read-only.
     * @param value Value to set for the migrationSource property.
     */
    public void setMigrationSource(@jakarta.annotation.Nullable final MigrationSource value) {
        this.backingStore.set("migrationSource", value);
    }
    /**
     * Sets the @odata.type property value. The OdataType property
     * @param value Value to set for the @odata.type property.
     */
    public void setOdataType(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("odataType", value);
    }
}
