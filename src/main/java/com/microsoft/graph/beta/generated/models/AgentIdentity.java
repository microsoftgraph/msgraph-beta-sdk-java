package com.microsoft.graph.beta.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AgentIdentity extends ServicePrincipal implements Parsable {
    /**
     * Instantiates a new {@link AgentIdentity} and sets the default values.
     */
    public AgentIdentity() {
        super();
        this.setOdataType("#microsoft.graph.agentIdentity");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AgentIdentity}
     */
    @jakarta.annotation.Nonnull
    public static AgentIdentity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AgentIdentity();
    }
    /**
     * Gets the agentIdentityBlueprintId property value. The appId of the agent identity blueprint that defines the configuration for this agent identity. For a CIMD-backed identity, this value is derived from the CIMD URL; creating the identity doesn&apos;t create a separate agent identity blueprint object.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAgentIdentityBlueprintId() {
        return this.backingStore.get("agentIdentityBlueprintId");
    }
    /**
     * Gets the clientIdMetadataDocumentUrl property value. The canonical HTTPS URL of the client ID metadata document (CIMD) that identifies this agent identity. Set when creating a CIMD-backed agent identity; can&apos;t be changed afterward. The URL must be absolute, include a host and a path with no . or .. segments, and contain no user information, query, or fragment. An explicit port is allowed and preserved; URLs that differ only by an explicit port are distinct. Microsoft Entra ID validates and canonicalizes the URL but doesn&apos;t retrieve the document. Supports $filter (eq) with $count=true and the ConsistencyLevel header set to eventual.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getClientIdMetadataDocumentUrl() {
        return this.backingStore.get("clientIdMetadataDocumentUrl");
    }
    /**
     * Gets the communicationConfiguration property value. The effective communication configuration for this agent identity. Represents the agent identity-level override that resolves on top of the configuration inherited from the agent identity blueprint.
     * @return a {@link AgentCommunicationConfiguration}
     */
    @jakarta.annotation.Nullable
    public AgentCommunicationConfiguration getCommunicationConfiguration() {
        return this.backingStore.get("communicationConfiguration");
    }
    /**
     * Gets the createdDateTime property value. The date and time the agent identity was created. Read-only. Inherited from servicePrincipal.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedDateTime() {
        return this.backingStore.get("createdDateTime");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("agentIdentityBlueprintId", (n) -> { this.setAgentIdentityBlueprintId(n.getStringValue()); });
        deserializerMap.put("clientIdMetadataDocumentUrl", (n) -> { this.setClientIdMetadataDocumentUrl(n.getStringValue()); });
        deserializerMap.put("communicationConfiguration", (n) -> { this.setCommunicationConfiguration(n.getObjectValue(AgentCommunicationConfiguration::createFromDiscriminatorValue)); });
        deserializerMap.put("createdDateTime", (n) -> { this.setCreatedDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("hasClientIdMetadataDocument", (n) -> { this.setHasClientIdMetadataDocument(n.getBooleanValue()); });
        deserializerMap.put("inheritedAppRoleAssignments", (n) -> { this.setInheritedAppRoleAssignments(n.getCollectionOfObjectValues(AppRoleAssignment::createFromDiscriminatorValue)); });
        deserializerMap.put("inheritedOauth2PermissionGrants", (n) -> { this.setInheritedOauth2PermissionGrants(n.getCollectionOfObjectValues(OAuth2PermissionGrant::createFromDiscriminatorValue)); });
        deserializerMap.put("instanceMode", (n) -> { this.setInstanceMode(n.getEnumValue(InstanceMode::forValue)); });
        deserializerMap.put("lifecyclePolicyComplianceState", (n) -> { this.setLifecyclePolicyComplianceState(n.getEnumValue(LifecyclePolicyComplianceState::forValue)); });
        deserializerMap.put("lifecyclePolicyComplianceStateLastModifiedDateTime", (n) -> { this.setLifecyclePolicyComplianceStateLastModifiedDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lifecyclePolicyComplianceStateReason", (n) -> { this.setLifecyclePolicyComplianceStateReason(n.getStringValue()); });
        deserializerMap.put("lifecyclePolicyNonComplianceDisablementDateTime", (n) -> { this.setLifecyclePolicyNonComplianceDisablementDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("managerApplications", (n) -> { this.setManagerApplications(n.getCollectionOfPrimitiveValues(UUID.class)); });
        deserializerMap.put("sponsors", (n) -> { this.setSponsors(n.getCollectionOfObjectValues(DirectoryObject::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the hasClientIdMetadataDocument property value. true if this agent identity is backed by a client ID metadata document (CIMD); otherwise, false. Read-only. Not nullable. If the service returns null, Microsoft Graph returns false. Supports $filter (eq) with $count=true and the ConsistencyLevel header set to eventual.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasClientIdMetadataDocument() {
        return this.backingStore.get("hasClientIdMetadataDocument");
    }
    /**
     * Gets the inheritedAppRoleAssignments property value. Application role assignments that this agent identity inherits from its parent Agent Identity Blueprint service principal. Read-only. Nullable.
     * @return a {@link java.util.List<AppRoleAssignment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AppRoleAssignment> getInheritedAppRoleAssignments() {
        return this.backingStore.get("inheritedAppRoleAssignments");
    }
    /**
     * Gets the inheritedOauth2PermissionGrants property value. Delegated permission grants that this agent identity inherits from its parent Agent Identity Blueprint service principal. Read-only. Nullable.
     * @return a {@link java.util.List<OAuth2PermissionGrant>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OAuth2PermissionGrant> getInheritedOauth2PermissionGrants() {
        return this.backingStore.get("inheritedOauth2PermissionGrants");
    }
    /**
     * Gets the instanceMode property value. The instanceMode property
     * @return a {@link InstanceMode}
     */
    @jakarta.annotation.Nullable
    public InstanceMode getInstanceMode() {
        return this.backingStore.get("instanceMode");
    }
    /**
     * Gets the lifecyclePolicyComplianceState property value. The current lifecycle policy compliance state of the agent identity. Read-only. Returned only on $select.
     * @return a {@link LifecyclePolicyComplianceState}
     */
    @jakarta.annotation.Nullable
    public LifecyclePolicyComplianceState getLifecyclePolicyComplianceState() {
        return this.backingStore.get("lifecyclePolicyComplianceState");
    }
    /**
     * Gets the lifecyclePolicyComplianceStateLastModifiedDateTime property value. The date and time when the lifecycle policy compliance state was last updated. Read-only. Returned only on $select.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLifecyclePolicyComplianceStateLastModifiedDateTime() {
        return this.backingStore.get("lifecyclePolicyComplianceStateLastModifiedDateTime");
    }
    /**
     * Gets the lifecyclePolicyComplianceStateReason property value. The reason for the current lifecycle policy compliance state. Read-only. Returned only on $select.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLifecyclePolicyComplianceStateReason() {
        return this.backingStore.get("lifecyclePolicyComplianceStateReason");
    }
    /**
     * Gets the lifecyclePolicyNonComplianceDisablementDateTime property value. The date and time when the agent identity was disabled because it was noncompliant with a lifecycle policy. Nullable. Read-only. Returned only on $select.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLifecyclePolicyNonComplianceDisablementDateTime() {
        return this.backingStore.get("lifecyclePolicyNonComplianceDisablementDateTime");
    }
    /**
     * Gets the managerApplications property value. The collection of application IDs designated as managers of this agent identity&apos;s backing agentIdentityBlueprint. Read-only; the value is server-managed and reflects the managerApplications of the backing agentIdentityBlueprint. To change the managers, an owner or administrator must update the managerApplications property on the backing agentIdentityBlueprint in the tenant where it&apos;s registered. For multitenant agent identity blueprints, admins in a tenant where the blueprint is only consumed can&apos;t make this change  they must ask an owner or administrator in the blueprint&apos;s home tenant. Not nullable. Returned only on $select.
     * @return a {@link java.util.List<UUID>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<UUID> getManagerApplications() {
        return this.backingStore.get("managerApplications");
    }
    /**
     * Gets the sponsors property value. The sponsors for this agent identity.
     * @return a {@link java.util.List<DirectoryObject>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DirectoryObject> getSponsors() {
        return this.backingStore.get("sponsors");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeStringValue("agentIdentityBlueprintId", this.getAgentIdentityBlueprintId());
        writer.writeStringValue("clientIdMetadataDocumentUrl", this.getClientIdMetadataDocumentUrl());
        writer.writeObjectValue("communicationConfiguration", this.getCommunicationConfiguration());
        writer.writeOffsetDateTimeValue("createdDateTime", this.getCreatedDateTime());
        writer.writeCollectionOfObjectValues("inheritedAppRoleAssignments", this.getInheritedAppRoleAssignments());
        writer.writeCollectionOfObjectValues("inheritedOauth2PermissionGrants", this.getInheritedOauth2PermissionGrants());
        writer.writeEnumValue("instanceMode", this.getInstanceMode());
        writer.writeEnumValue("lifecyclePolicyComplianceState", this.getLifecyclePolicyComplianceState());
        writer.writeOffsetDateTimeValue("lifecyclePolicyComplianceStateLastModifiedDateTime", this.getLifecyclePolicyComplianceStateLastModifiedDateTime());
        writer.writeStringValue("lifecyclePolicyComplianceStateReason", this.getLifecyclePolicyComplianceStateReason());
        writer.writeOffsetDateTimeValue("lifecyclePolicyNonComplianceDisablementDateTime", this.getLifecyclePolicyNonComplianceDisablementDateTime());
        writer.writeCollectionOfObjectValues("sponsors", this.getSponsors());
    }
    /**
     * Sets the agentIdentityBlueprintId property value. The appId of the agent identity blueprint that defines the configuration for this agent identity. For a CIMD-backed identity, this value is derived from the CIMD URL; creating the identity doesn&apos;t create a separate agent identity blueprint object.
     * @param value Value to set for the agentIdentityBlueprintId property.
     */
    public void setAgentIdentityBlueprintId(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("agentIdentityBlueprintId", value);
    }
    /**
     * Sets the clientIdMetadataDocumentUrl property value. The canonical HTTPS URL of the client ID metadata document (CIMD) that identifies this agent identity. Set when creating a CIMD-backed agent identity; can&apos;t be changed afterward. The URL must be absolute, include a host and a path with no . or .. segments, and contain no user information, query, or fragment. An explicit port is allowed and preserved; URLs that differ only by an explicit port are distinct. Microsoft Entra ID validates and canonicalizes the URL but doesn&apos;t retrieve the document. Supports $filter (eq) with $count=true and the ConsistencyLevel header set to eventual.
     * @param value Value to set for the clientIdMetadataDocumentUrl property.
     */
    public void setClientIdMetadataDocumentUrl(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("clientIdMetadataDocumentUrl", value);
    }
    /**
     * Sets the communicationConfiguration property value. The effective communication configuration for this agent identity. Represents the agent identity-level override that resolves on top of the configuration inherited from the agent identity blueprint.
     * @param value Value to set for the communicationConfiguration property.
     */
    public void setCommunicationConfiguration(@jakarta.annotation.Nullable final AgentCommunicationConfiguration value) {
        this.backingStore.set("communicationConfiguration", value);
    }
    /**
     * Sets the createdDateTime property value. The date and time the agent identity was created. Read-only. Inherited from servicePrincipal.
     * @param value Value to set for the createdDateTime property.
     */
    public void setCreatedDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("createdDateTime", value);
    }
    /**
     * Sets the hasClientIdMetadataDocument property value. true if this agent identity is backed by a client ID metadata document (CIMD); otherwise, false. Read-only. Not nullable. If the service returns null, Microsoft Graph returns false. Supports $filter (eq) with $count=true and the ConsistencyLevel header set to eventual.
     * @param value Value to set for the hasClientIdMetadataDocument property.
     */
    public void setHasClientIdMetadataDocument(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("hasClientIdMetadataDocument", value);
    }
    /**
     * Sets the inheritedAppRoleAssignments property value. Application role assignments that this agent identity inherits from its parent Agent Identity Blueprint service principal. Read-only. Nullable.
     * @param value Value to set for the inheritedAppRoleAssignments property.
     */
    public void setInheritedAppRoleAssignments(@jakarta.annotation.Nullable final java.util.List<AppRoleAssignment> value) {
        this.backingStore.set("inheritedAppRoleAssignments", value);
    }
    /**
     * Sets the inheritedOauth2PermissionGrants property value. Delegated permission grants that this agent identity inherits from its parent Agent Identity Blueprint service principal. Read-only. Nullable.
     * @param value Value to set for the inheritedOauth2PermissionGrants property.
     */
    public void setInheritedOauth2PermissionGrants(@jakarta.annotation.Nullable final java.util.List<OAuth2PermissionGrant> value) {
        this.backingStore.set("inheritedOauth2PermissionGrants", value);
    }
    /**
     * Sets the instanceMode property value. The instanceMode property
     * @param value Value to set for the instanceMode property.
     */
    public void setInstanceMode(@jakarta.annotation.Nullable final InstanceMode value) {
        this.backingStore.set("instanceMode", value);
    }
    /**
     * Sets the lifecyclePolicyComplianceState property value. The current lifecycle policy compliance state of the agent identity. Read-only. Returned only on $select.
     * @param value Value to set for the lifecyclePolicyComplianceState property.
     */
    public void setLifecyclePolicyComplianceState(@jakarta.annotation.Nullable final LifecyclePolicyComplianceState value) {
        this.backingStore.set("lifecyclePolicyComplianceState", value);
    }
    /**
     * Sets the lifecyclePolicyComplianceStateLastModifiedDateTime property value. The date and time when the lifecycle policy compliance state was last updated. Read-only. Returned only on $select.
     * @param value Value to set for the lifecyclePolicyComplianceStateLastModifiedDateTime property.
     */
    public void setLifecyclePolicyComplianceStateLastModifiedDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("lifecyclePolicyComplianceStateLastModifiedDateTime", value);
    }
    /**
     * Sets the lifecyclePolicyComplianceStateReason property value. The reason for the current lifecycle policy compliance state. Read-only. Returned only on $select.
     * @param value Value to set for the lifecyclePolicyComplianceStateReason property.
     */
    public void setLifecyclePolicyComplianceStateReason(@jakarta.annotation.Nullable final String value) {
        this.backingStore.set("lifecyclePolicyComplianceStateReason", value);
    }
    /**
     * Sets the lifecyclePolicyNonComplianceDisablementDateTime property value. The date and time when the agent identity was disabled because it was noncompliant with a lifecycle policy. Nullable. Read-only. Returned only on $select.
     * @param value Value to set for the lifecyclePolicyNonComplianceDisablementDateTime property.
     */
    public void setLifecyclePolicyNonComplianceDisablementDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("lifecyclePolicyNonComplianceDisablementDateTime", value);
    }
    /**
     * Sets the managerApplications property value. The collection of application IDs designated as managers of this agent identity&apos;s backing agentIdentityBlueprint. Read-only; the value is server-managed and reflects the managerApplications of the backing agentIdentityBlueprint. To change the managers, an owner or administrator must update the managerApplications property on the backing agentIdentityBlueprint in the tenant where it&apos;s registered. For multitenant agent identity blueprints, admins in a tenant where the blueprint is only consumed can&apos;t make this change  they must ask an owner or administrator in the blueprint&apos;s home tenant. Not nullable. Returned only on $select.
     * @param value Value to set for the managerApplications property.
     */
    public void setManagerApplications(@jakarta.annotation.Nullable final java.util.List<UUID> value) {
        this.backingStore.set("managerApplications", value);
    }
    /**
     * Sets the sponsors property value. The sponsors for this agent identity.
     * @param value Value to set for the sponsors property.
     */
    public void setSponsors(@jakarta.annotation.Nullable final java.util.List<DirectoryObject> value) {
        this.backingStore.set("sponsors", value);
    }
}
