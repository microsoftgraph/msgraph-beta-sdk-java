package com.microsoft.graph.beta.models.security;

import com.microsoft.graph.beta.models.Entity;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class HuntingSavedFunction extends Entity implements Parsable {
    /**
     * Instantiates a new {@link HuntingSavedFunction} and sets the default values.
     */
    public HuntingSavedFunction() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link HuntingSavedFunction}
     */
    @jakarta.annotation.Nonnull
    public static HuntingSavedFunction createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new HuntingSavedFunction();
    }
    /**
     * Gets the body property value. The body property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBody() {
        return this.backingStore.get("body");
    }
    /**
     * Gets the createdBy property value. The createdBy property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedBy() {
        return this.backingStore.get("createdBy");
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.backingStore.get("description");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("body", (n) -> { this.setBody(n.getStringValue()); });
        deserializerMap.put("createdBy", (n) -> { this.setCreatedBy(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("functionType", (n) -> { this.setFunctionType(n.getEnumValue(HuntingFunctionType::forValue)); });
        deserializerMap.put("inputParameters", (n) -> { this.setInputParameters(n.getCollectionOfObjectValues(HuntingSchemaFunctionParameter::createFromDiscriminatorValue)); });
        deserializerMap.put("isReadOnly", (n) -> { this.setIsReadOnly(n.getBooleanValue()); });
        deserializerMap.put("isShared", (n) -> { this.setIsShared(n.getBooleanValue()); });
        deserializerMap.put("lastModifiedBy", (n) -> { this.setLastModifiedBy(n.getStringValue()); });
        deserializerMap.put("lastModifiedDateTime", (n) -> { this.setLastModifiedDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("outputColumns", (n) -> { this.setOutputColumns(n.getCollectionOfObjectValues(HuntingSchemaTableColumn::createFromDiscriminatorValue)); });
        deserializerMap.put("path", (n) -> { this.setPath(n.getStringValue()); });
        deserializerMap.put("resourceId", (n) -> { this.setResourceId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the functionType property value. The functionType property
     * @return a {@link HuntingFunctionType}
     */
    @jakarta.annotation.Nullable
    public HuntingFunctionType getFunctionType() {
        return this.backingStore.get("functionType");
    }
    /**
     * Gets the inputParameters property value. The inputParameters property
     * @return a {@link java.util.List<HuntingSchemaFunctionParameter>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<HuntingSchemaFunctionParameter> getInputParameters() {
        return this.backingStore.get("inputParameters");
    }
    /**
     * Gets the isReadOnly property value. The isReadOnly property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsReadOnly() {
        return this.backingStore.get("isReadOnly");
    }
    /**
     * Gets the isShared property value. The isShared property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsShared() {
        return this.backingStore.get("isShared");
    }
    /**
     * Gets the lastModifiedBy property value. The lastModifiedBy property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastModifiedBy() {
        return this.backingStore.get("lastModifiedBy");
    }
    /**
     * Gets the lastModifiedDateTime property value. The lastModifiedDateTime property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastModifiedDateTime() {
        return this.backingStore.get("lastModifiedDateTime");
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.backingStore.get("name");
    }
    /**
     * Gets the outputColumns property value. The outputColumns property
     * @return a {@link java.util.List<HuntingSchemaTableColumn>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<HuntingSchemaTableColumn> getOutputColumns() {
        return this.backingStore.get("outputColumns");
    }
    /**
     * Gets the path property value. The path property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPath() {
        return this.backingStore.get("path");
    }
    /**
     * Gets the resourceId property value. The resourceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getResourceId() {
        return this.backingStore.get("resourceId");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeStringValue("body", this.getBody());
        writer.writeStringValue("description", this.getDescription());
        writer.writeEnumValue("functionType", this.getFunctionType());
        writer.writeCollectionOfObjectValues("inputParameters", this.getInputParameters());
        writer.writeBooleanValue("isShared", this.getIsShared());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("path", this.getPath());
    }
    /**
     * Sets the body property value. The body property
     * @param value Value to set for the body property.
     */
    public void setBody(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("body", value);
    }
    /**
     * Sets the createdBy property value. The createdBy property
     * @param value Value to set for the createdBy property.
     */
    public void setCreatedBy(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("createdBy", value);
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("description", value);
    }
    /**
     * Sets the functionType property value. The functionType property
     * @param value Value to set for the functionType property.
     */
    public void setFunctionType(@jakarta.annotation.Nullable final HuntingFunctionType value) {
        this.backingStore.set("functionType", value);
    }
    /**
     * Sets the inputParameters property value. The inputParameters property
     * @param value Value to set for the inputParameters property.
     */
    public void setInputParameters(@jakarta.annotation.Nullable final java.util.List<HuntingSchemaFunctionParameter> value) {
        this.backingStore.set("inputParameters", value);
    }
    /**
     * Sets the isReadOnly property value. The isReadOnly property
     * @param value Value to set for the isReadOnly property.
     */
    public void setIsReadOnly(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("isReadOnly", value);
    }
    /**
     * Sets the isShared property value. The isShared property
     * @param value Value to set for the isShared property.
     */
    public void setIsShared(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("isShared", value);
    }
    /**
     * Sets the lastModifiedBy property value. The lastModifiedBy property
     * @param value Value to set for the lastModifiedBy property.
     */
    public void setLastModifiedBy(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("lastModifiedBy", value);
    }
    /**
     * Sets the lastModifiedDateTime property value. The lastModifiedDateTime property
     * @param value Value to set for the lastModifiedDateTime property.
     */
    public void setLastModifiedDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("lastModifiedDateTime", value);
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("name", value);
    }
    /**
     * Sets the outputColumns property value. The outputColumns property
     * @param value Value to set for the outputColumns property.
     */
    public void setOutputColumns(@jakarta.annotation.Nullable final java.util.List<HuntingSchemaTableColumn> value) {
        this.backingStore.set("outputColumns", value);
    }
    /**
     * Sets the path property value. The path property
     * @param value Value to set for the path property.
     */
    public void setPath(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("path", value);
    }
    /**
     * Sets the resourceId property value. The resourceId property
     * @param value Value to set for the resourceId property.
     */
    public void setResourceId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("resourceId", value);
    }
}
