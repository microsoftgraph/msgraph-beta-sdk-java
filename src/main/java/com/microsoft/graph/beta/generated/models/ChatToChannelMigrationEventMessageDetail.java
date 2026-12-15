package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ChatToChannelMigrationEventMessageDetail extends EventMessageDetail implements Parsable {
    /**
     * Instantiates a new {@link ChatToChannelMigrationEventMessageDetail} and sets the default values.
     */
    public ChatToChannelMigrationEventMessageDetail() {
        super();
        this.setOdataType("#microsoft.graph.chatToChannelMigrationEventMessageDetail");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ChatToChannelMigrationEventMessageDetail}
     */
    @jakarta.annotation.Nonnull
    public static ChatToChannelMigrationEventMessageDetail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ChatToChannelMigrationEventMessageDetail();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("initiator", (n) -> { this.setInitiator(n.getObjectValue(IdentitySet::createFromDiscriminatorValue)); });
        deserializerMap.put("migratedAtDateTime", (n) -> { this.setMigratedAtDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("sourceChatId", (n) -> { this.setSourceChatId(n.getStringValue()); });
        deserializerMap.put("targetChannel", (n) -> { this.setTargetChannel(n.getObjectValue(ChannelIdentity::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the initiator property value. Identity of the user who initiated the migration. Read-only.
     * @return a {@link IdentitySet}
     */
    @jakarta.annotation.Nullable
    public IdentitySet getInitiator() {
        return this.backingStore.get("initiator");
    }
    /**
     * Gets the migratedAtDateTime property value. Date and time when the chat was migrated, in UTC. The timestamp uses ISO 8601 format. Read-only.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getMigratedAtDateTime() {
        return this.backingStore.get("migratedAtDateTime");
    }
    /**
     * Gets the sourceChatId property value. ID of the chat that was migrated. Read-only.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceChatId() {
        return this.backingStore.get("sourceChatId");
    }
    /**
     * Gets the targetChannel property value. Identity of the channel that the chat was migrated to, and the team that contains it. Read-only.
     * @return a {@link ChannelIdentity}
     */
    @jakarta.annotation.Nullable
    public ChannelIdentity getTargetChannel() {
        return this.backingStore.get("targetChannel");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeObjectValue("initiator", this.getInitiator());
        writer.writeOffsetDateTimeValue("migratedAtDateTime", this.getMigratedAtDateTime());
        writer.writeStringValue("sourceChatId", this.getSourceChatId());
        writer.writeObjectValue("targetChannel", this.getTargetChannel());
    }
    /**
     * Sets the initiator property value. Identity of the user who initiated the migration. Read-only.
     * @param value Value to set for the initiator property.
     */
    public void setInitiator(@jakarta.annotation.Nullable final IdentitySet value) {
        this.backingStore.set("initiator", value);
    }
    /**
     * Sets the migratedAtDateTime property value. Date and time when the chat was migrated, in UTC. The timestamp uses ISO 8601 format. Read-only.
     * @param value Value to set for the migratedAtDateTime property.
     */
    public void setMigratedAtDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("migratedAtDateTime", value);
    }
    /**
     * Sets the sourceChatId property value. ID of the chat that was migrated. Read-only.
     * @param value Value to set for the sourceChatId property.
     */
    public void setSourceChatId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("sourceChatId", value);
    }
    /**
     * Sets the targetChannel property value. Identity of the channel that the chat was migrated to, and the team that contains it. Read-only.
     * @param value Value to set for the targetChannel property.
     */
    public void setTargetChannel(@jakarta.annotation.Nullable final ChannelIdentity value) {
        this.backingStore.set("targetChannel", value);
    }
}
