package com.microsoft.graph.beta.devicemanagement;

import com.microsoft.graph.beta.devicemanagement.advancedthreatprotectiononboardingstatesummary.AdvancedThreatProtectionOnboardingStateSummaryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.androidappconfigurationschema.AndroidAppConfigurationSchemaRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.androiddeviceownerenrollmentprofiles.AndroidDeviceOwnerEnrollmentProfilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.androidforworkappconfigurationschemas.AndroidForWorkAppConfigurationSchemasRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.androidforworkenrollmentprofiles.AndroidForWorkEnrollmentProfilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.androidforworksettings.AndroidForWorkSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.androidmanagedstoreaccountenterprisesettings.AndroidManagedStoreAccountEnterpriseSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.androidmanagedstoreappconfigurationschemas.AndroidManagedStoreAppConfigurationSchemasRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.applepushnotificationcertificate.ApplePushNotificationCertificateRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.appleuserinitiatedenrollmentprofiles.AppleUserInitiatedEnrollmentProfilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.assignmentfilters.AssignmentFiltersRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.auditevents.AuditEventsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.autopilotevents.AutopilotEventsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.carttoclassassociations.CartToClassAssociationsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.categories.CategoriesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.certificateconnectordetails.CertificateConnectorDetailsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.chromeosonboardingsettings.ChromeOSOnboardingSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.cloudcertificationauthority.CloudCertificationAuthorityRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.cloudcertificationauthorityleafcertificate.CloudCertificationAuthorityLeafCertificateRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.cloudpcconnectivityissues.CloudPCConnectivityIssuesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.comanageddevices.ComanagedDevicesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.comanagementeligibledevices.ComanagementEligibleDevicesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.compliancecategories.ComplianceCategoriesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.compliancemanagementpartners.ComplianceManagementPartnersRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.compliancepolicies.CompliancePoliciesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.compliancesettings.ComplianceSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.conditionalaccesssettings.ConditionalAccessSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.configmanagercollections.ConfigManagerCollectionsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.configurationcategories.ConfigurationCategoriesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.configurationpolicies.ConfigurationPoliciesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.configurationpolicytemplates.ConfigurationPolicyTemplatesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.configurationsettings.ConfigurationSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.datasharingconsents.DataSharingConsentsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deponboardingsettings.DepOnboardingSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.derivedcredentials.DerivedCredentialsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.detectedapps.DetectedAppsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.devicecategories.DeviceCategoriesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.devicecompliancepolicies.DeviceCompliancePoliciesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.devicecompliancepolicydevicestatesummary.DeviceCompliancePolicyDeviceStateSummaryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.devicecompliancepolicysettingstatesummaries.DeviceCompliancePolicySettingStateSummariesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.devicecompliancescripts.DeviceComplianceScriptsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deviceconfigurationconflictsummary.DeviceConfigurationConflictSummaryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deviceconfigurationdevicestatesummaries.DeviceConfigurationDeviceStateSummariesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deviceconfigurationrestrictedappsviolations.DeviceConfigurationRestrictedAppsViolationsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deviceconfigurations.DeviceConfigurationsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deviceconfigurationsallmanageddevicecertificatestates.DeviceConfigurationsAllManagedDeviceCertificateStatesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deviceconfigurationuserstatesummaries.DeviceConfigurationUserStateSummariesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.devicecustomattributeshellscripts.DeviceCustomAttributeShellScriptsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deviceenrollmentconfigurations.DeviceEnrollmentConfigurationsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deviceesimstatuses.DeviceESimStatusesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.devicehealthscripts.DeviceHealthScriptsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.devicemanagementpartners.DeviceManagementPartnersRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.devicemanagementscripts.DeviceManagementScriptsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.deviceshellscripts.DeviceShellScriptsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.domainjoinconnectors.DomainJoinConnectorsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.elevationrequests.ElevationRequestsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.embeddedsimactivationcodepools.EmbeddedSIMActivationCodePoolsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.enableandroiddeviceadministratorenrollment.EnableAndroidDeviceAdministratorEnrollmentRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.enableendpointprivilegemanagement.EnableEndpointPrivilegeManagementRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.enablelegacypcmanagement.EnableLegacyPcManagementRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.enableunlicensedadminstrators.EnableUnlicensedAdminstratorsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.endpointprivilegemanagementprovisioningstatus.EndpointPrivilegeManagementProvisioningStatusRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.evaluateassignmentfilter.EvaluateAssignmentFilterRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.exchangeconnectors.ExchangeConnectorsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.exchangeonpremisespolicies.ExchangeOnPremisesPoliciesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.exchangeonpremisespolicy.ExchangeOnPremisesPolicyRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.getassignedroledetails.GetAssignedRoleDetailsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.getassignmentfiltersstatusdetails.GetAssignmentFiltersStatusDetailsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.getcomanageddevicessummary.GetComanagedDevicesSummaryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.getcomanagementeligibledevicessummary.GetComanagementEligibleDevicesSummaryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.geteffectivepermissions.GetEffectivePermissionsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.geteffectivepermissionswithscope.GetEffectivePermissionsWithScopeRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.getrolescopetagsbyidswithids.GetRoleScopeTagsByIdsWithIdsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.getrolescopetagsbyresourcewithresource.GetRoleScopeTagsByResourceWithResourceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.getsuggestedenrollmentlimitwithenrollmenttype.GetSuggestedEnrollmentLimitWithEnrollmentTypeRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.grouppolicycategories.GroupPolicyCategoriesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.grouppolicyconfigurations.GroupPolicyConfigurationsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.grouppolicydefinitionfiles.GroupPolicyDefinitionFilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.grouppolicydefinitions.GroupPolicyDefinitionsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.grouppolicymigrationreports.GroupPolicyMigrationReportsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.grouppolicyobjectfiles.GroupPolicyObjectFilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.grouppolicyuploadeddefinitionfiles.GroupPolicyUploadedDefinitionFilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.hardwareconfigurations.HardwareConfigurationsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.hardwarepassworddetails.HardwarePasswordDetailsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.hardwarepasswordinfo.HardwarePasswordInfoRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.importeddeviceidentities.ImportedDeviceIdentitiesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.importedwindowsautopilotdeviceidentities.ImportedWindowsAutopilotDeviceIdentitiesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.intents.IntentsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.intunebrandingprofiles.IntuneBrandingProfilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.iosupdatestatuses.IosUpdateStatusesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.macossoftwareupdateaccountsummaries.MacOSSoftwareUpdateAccountSummariesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.manageddevicecleanuprules.ManagedDeviceCleanupRulesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.manageddeviceencryptionstates.ManagedDeviceEncryptionStatesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.manageddeviceoverview.ManagedDeviceOverviewRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.manageddevices.ManagedDevicesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.manageddevicewindowsosimages.ManagedDeviceWindowsOSImagesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.microsofttunnelconfigurations.MicrosoftTunnelConfigurationsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.microsofttunnelhealththresholds.MicrosoftTunnelHealthThresholdsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.microsofttunnelserverlogcollectionresponses.MicrosoftTunnelServerLogCollectionResponsesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.microsofttunnelsites.MicrosoftTunnelSitesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.mobileapptroubleshootingevents.MobileAppTroubleshootingEventsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.mobilethreatdefenseconnectors.MobileThreatDefenseConnectorsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.monitoring.MonitoringRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.ndesconnectors.NdesConnectorsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.notificationmessagetemplates.NotificationMessageTemplatesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.operationapprovalpolicies.OperationApprovalPoliciesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.operationapprovalrequests.OperationApprovalRequestsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.privilegemanagementelevations.PrivilegeManagementElevationsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.remoteactionaudits.RemoteActionAuditsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.remoteassistancepartners.RemoteAssistancePartnersRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.remoteassistancesettings.RemoteAssistanceSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.reports.ReportsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.resourceaccessprofiles.ResourceAccessProfilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.resourceoperations.ResourceOperationsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.retrieveuserroledetailwithuserid.RetrieveUserRoleDetailWithUseridRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.reusablepolicysettings.ReusablePolicySettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.reusablesettings.ReusableSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.roleassignments.RoleAssignmentsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.roledefinitions.RoleDefinitionsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.rolescopetags.RoleScopeTagsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.scopedforresourcewithresource.ScopedForResourceWithResourceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.sendcustomnotificationtocompanyportal.SendCustomNotificationToCompanyPortalRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.servicenowconnections.ServiceNowConnectionsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.settingdefinitions.SettingDefinitionsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.softwareupdatestatussummary.SoftwareUpdateStatusSummaryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.templateinsights.TemplateInsightsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.templates.TemplatesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.templatesettings.TemplateSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.tenantattachrbac.TenantAttachRBACRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.termsandconditions.TermsAndConditionsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.troubleshootingevents.TroubleshootingEventsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsanomaly.UserExperienceAnalyticsAnomalyRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsanomalycorrelationgroupoverview.UserExperienceAnalyticsAnomalyCorrelationGroupOverviewRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsanomalydevice.UserExperienceAnalyticsAnomalyDeviceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthapplicationperformance.UserExperienceAnalyticsAppHealthApplicationPerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthapplicationperformancebyappversion.UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthapplicationperformancebyappversiondetails.UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetailsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthapplicationperformancebyappversiondeviceid.UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceIdRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthapplicationperformancebyosversion.UserExperienceAnalyticsAppHealthApplicationPerformanceByOSVersionRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthdevicemodelperformance.UserExperienceAnalyticsAppHealthDeviceModelPerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthdeviceperformance.UserExperienceAnalyticsAppHealthDevicePerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthdeviceperformancedetails.UserExperienceAnalyticsAppHealthDevicePerformanceDetailsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthosversionperformance.UserExperienceAnalyticsAppHealthOSVersionPerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsapphealthoverview.UserExperienceAnalyticsAppHealthOverviewRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsbaselines.UserExperienceAnalyticsBaselinesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsbatteryhealthappimpact.UserExperienceAnalyticsBatteryHealthAppImpactRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsbatteryhealthcapacitydetails.UserExperienceAnalyticsBatteryHealthCapacityDetailsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsbatteryhealthdeviceappimpact.UserExperienceAnalyticsBatteryHealthDeviceAppImpactRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsbatteryhealthdeviceperformance.UserExperienceAnalyticsBatteryHealthDevicePerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsbatteryhealthdeviceruntimehistory.UserExperienceAnalyticsBatteryHealthDeviceRuntimeHistoryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsbatteryhealthmodelperformance.UserExperienceAnalyticsBatteryHealthModelPerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsbatteryhealthosperformance.UserExperienceAnalyticsBatteryHealthOsPerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsbatteryhealthruntimedetails.UserExperienceAnalyticsBatteryHealthRuntimeDetailsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticscategories.UserExperienceAnalyticsCategoriesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdevicemetrichistory.UserExperienceAnalyticsDeviceMetricHistoryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdeviceperformance.UserExperienceAnalyticsDevicePerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdevicescope.UserExperienceAnalyticsDeviceScopeRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdevicescopes.UserExperienceAnalyticsDeviceScopesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdevicescores.UserExperienceAnalyticsDeviceScoresRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdevicestartuphistory.UserExperienceAnalyticsDeviceStartupHistoryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdevicestartupprocesses.UserExperienceAnalyticsDeviceStartupProcessesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdevicestartupprocessperformance.UserExperienceAnalyticsDeviceStartupProcessPerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdeviceswithoutcloudidentity.UserExperienceAnalyticsDevicesWithoutCloudIdentityRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsdevicetimelineevent.UserExperienceAnalyticsDeviceTimelineEventRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsimpactingprocess.UserExperienceAnalyticsImpactingProcessRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsmetrichistory.UserExperienceAnalyticsMetricHistoryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsmodelscores.UserExperienceAnalyticsModelScoresRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsnotautopilotreadydevice.UserExperienceAnalyticsNotAutopilotReadyDeviceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsoverview.UserExperienceAnalyticsOverviewRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsremoteconnection.UserExperienceAnalyticsRemoteConnectionRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsresourceperformance.UserExperienceAnalyticsResourcePerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsscorehistory.UserExperienceAnalyticsScoreHistoryRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticssummarizeddevicescopes.UserExperienceAnalyticsSummarizedDeviceScopesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticssummarizeworkfromanywheredevices.UserExperienceAnalyticsSummarizeWorkFromAnywhereDevicesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsworkfromanywherehardwarereadinessmetric.UserExperienceAnalyticsWorkFromAnywhereHardwareReadinessMetricRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsworkfromanywheremetrics.UserExperienceAnalyticsWorkFromAnywhereMetricsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userexperienceanalyticsworkfromanywheremodelperformance.UserExperienceAnalyticsWorkFromAnywhereModelPerformanceRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.userpfxcertificates.UserPfxCertificatesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.verifywindowsenrollmentautodiscoverywithdomainname.VerifyWindowsEnrollmentAutoDiscoveryWithDomainNameRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.virtualendpoint.VirtualEndpointRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsautopilotdeploymentprofiles.WindowsAutopilotDeploymentProfilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsautopilotdeviceidentities.WindowsAutopilotDeviceIdentitiesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsautopilotsettings.WindowsAutopilotSettingsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsdriverupdateprofiles.WindowsDriverUpdateProfilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsfeatureupdateprofiles.WindowsFeatureUpdateProfilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsinformationprotectionapplearningsummaries.WindowsInformationProtectionAppLearningSummariesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsinformationprotectionnetworklearningsummaries.WindowsInformationProtectionNetworkLearningSummariesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsmalwareinformation.WindowsMalwareInformationRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsqualityupdatepolicies.WindowsQualityUpdatePoliciesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsqualityupdateprofiles.WindowsQualityUpdateProfilesRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.windowsupdatecatalogitems.WindowsUpdateCatalogItemsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.zebrafotaartifacts.ZebraFotaArtifactsRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.zebrafotaconnector.ZebraFotaConnectorRequestBuilder;
import com.microsoft.graph.beta.devicemanagement.zebrafotadeployments.ZebraFotaDeploymentsRequestBuilder;
import com.microsoft.graph.beta.models.DeviceManagement;
import com.microsoft.graph.beta.models.odataerrors.ODataError;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Provides operations to manage the deviceManagement singleton.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeviceManagementRequestBuilder extends BaseRequestBuilder {
    /**
     * Provides operations to manage the advancedThreatProtectionOnboardingStateSummary property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AdvancedThreatProtectionOnboardingStateSummaryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AdvancedThreatProtectionOnboardingStateSummaryRequestBuilder advancedThreatProtectionOnboardingStateSummary() {
        return new AdvancedThreatProtectionOnboardingStateSummaryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the androidAppConfigurationSchema property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AndroidAppConfigurationSchemaRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AndroidAppConfigurationSchemaRequestBuilder androidAppConfigurationSchema() {
        return new AndroidAppConfigurationSchemaRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the androidDeviceOwnerEnrollmentProfiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AndroidDeviceOwnerEnrollmentProfilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AndroidDeviceOwnerEnrollmentProfilesRequestBuilder androidDeviceOwnerEnrollmentProfiles() {
        return new AndroidDeviceOwnerEnrollmentProfilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the androidForWorkAppConfigurationSchemas property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AndroidForWorkAppConfigurationSchemasRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AndroidForWorkAppConfigurationSchemasRequestBuilder androidForWorkAppConfigurationSchemas() {
        return new AndroidForWorkAppConfigurationSchemasRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the androidForWorkEnrollmentProfiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AndroidForWorkEnrollmentProfilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AndroidForWorkEnrollmentProfilesRequestBuilder androidForWorkEnrollmentProfiles() {
        return new AndroidForWorkEnrollmentProfilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the androidForWorkSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AndroidForWorkSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AndroidForWorkSettingsRequestBuilder androidForWorkSettings() {
        return new AndroidForWorkSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the androidManagedStoreAccountEnterpriseSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AndroidManagedStoreAccountEnterpriseSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AndroidManagedStoreAccountEnterpriseSettingsRequestBuilder androidManagedStoreAccountEnterpriseSettings() {
        return new AndroidManagedStoreAccountEnterpriseSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the androidManagedStoreAppConfigurationSchemas property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AndroidManagedStoreAppConfigurationSchemasRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AndroidManagedStoreAppConfigurationSchemasRequestBuilder androidManagedStoreAppConfigurationSchemas() {
        return new AndroidManagedStoreAppConfigurationSchemasRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the applePushNotificationCertificate property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ApplePushNotificationCertificateRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ApplePushNotificationCertificateRequestBuilder applePushNotificationCertificate() {
        return new ApplePushNotificationCertificateRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the appleUserInitiatedEnrollmentProfiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AppleUserInitiatedEnrollmentProfilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AppleUserInitiatedEnrollmentProfilesRequestBuilder appleUserInitiatedEnrollmentProfiles() {
        return new AppleUserInitiatedEnrollmentProfilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the assignmentFilters property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AssignmentFiltersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AssignmentFiltersRequestBuilder assignmentFilters() {
        return new AssignmentFiltersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the auditEvents property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AuditEventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AuditEventsRequestBuilder auditEvents() {
        return new AuditEventsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the autopilotEvents property of the microsoft.graph.deviceManagement entity.
     * @return a {@link AutopilotEventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutopilotEventsRequestBuilder autopilotEvents() {
        return new AutopilotEventsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the cartToClassAssociations property of the microsoft.graph.deviceManagement entity.
     * @return a {@link CartToClassAssociationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CartToClassAssociationsRequestBuilder cartToClassAssociations() {
        return new CartToClassAssociationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the categories property of the microsoft.graph.deviceManagement entity.
     * @return a {@link CategoriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CategoriesRequestBuilder categories() {
        return new CategoriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the certificateConnectorDetails property of the microsoft.graph.deviceManagement entity.
     * @return a {@link CertificateConnectorDetailsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CertificateConnectorDetailsRequestBuilder certificateConnectorDetails() {
        return new CertificateConnectorDetailsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the chromeOSOnboardingSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ChromeOSOnboardingSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ChromeOSOnboardingSettingsRequestBuilder chromeOSOnboardingSettings() {
        return new ChromeOSOnboardingSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the cloudCertificationAuthority property of the microsoft.graph.deviceManagement entity.
     * @return a {@link CloudCertificationAuthorityRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CloudCertificationAuthorityRequestBuilder cloudCertificationAuthority() {
        return new CloudCertificationAuthorityRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the cloudCertificationAuthorityLeafCertificate property of the microsoft.graph.deviceManagement entity.
     * @return a {@link CloudCertificationAuthorityLeafCertificateRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CloudCertificationAuthorityLeafCertificateRequestBuilder cloudCertificationAuthorityLeafCertificate() {
        return new CloudCertificationAuthorityLeafCertificateRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the cloudPCConnectivityIssues property of the microsoft.graph.deviceManagement entity.
     * @return a {@link CloudPCConnectivityIssuesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CloudPCConnectivityIssuesRequestBuilder cloudPCConnectivityIssues() {
        return new CloudPCConnectivityIssuesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the comanagedDevices property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ComanagedDevicesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ComanagedDevicesRequestBuilder comanagedDevices() {
        return new ComanagedDevicesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the comanagementEligibleDevices property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ComanagementEligibleDevicesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ComanagementEligibleDevicesRequestBuilder comanagementEligibleDevices() {
        return new ComanagementEligibleDevicesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the complianceCategories property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ComplianceCategoriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ComplianceCategoriesRequestBuilder complianceCategories() {
        return new ComplianceCategoriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the complianceManagementPartners property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ComplianceManagementPartnersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ComplianceManagementPartnersRequestBuilder complianceManagementPartners() {
        return new ComplianceManagementPartnersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the compliancePolicies property of the microsoft.graph.deviceManagement entity.
     * @return a {@link CompliancePoliciesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CompliancePoliciesRequestBuilder compliancePolicies() {
        return new CompliancePoliciesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the complianceSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ComplianceSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ComplianceSettingsRequestBuilder complianceSettings() {
        return new ComplianceSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the conditionalAccessSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ConditionalAccessSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConditionalAccessSettingsRequestBuilder conditionalAccessSettings() {
        return new ConditionalAccessSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the configManagerCollections property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ConfigManagerCollectionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConfigManagerCollectionsRequestBuilder configManagerCollections() {
        return new ConfigManagerCollectionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the configurationCategories property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ConfigurationCategoriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConfigurationCategoriesRequestBuilder configurationCategories() {
        return new ConfigurationCategoriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the configurationPolicies property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ConfigurationPoliciesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConfigurationPoliciesRequestBuilder configurationPolicies() {
        return new ConfigurationPoliciesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the configurationPolicyTemplates property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ConfigurationPolicyTemplatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConfigurationPolicyTemplatesRequestBuilder configurationPolicyTemplates() {
        return new ConfigurationPolicyTemplatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the configurationSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ConfigurationSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConfigurationSettingsRequestBuilder configurationSettings() {
        return new ConfigurationSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the dataSharingConsents property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DataSharingConsentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DataSharingConsentsRequestBuilder dataSharingConsents() {
        return new DataSharingConsentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the depOnboardingSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DepOnboardingSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DepOnboardingSettingsRequestBuilder depOnboardingSettings() {
        return new DepOnboardingSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the derivedCredentials property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DerivedCredentialsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DerivedCredentialsRequestBuilder derivedCredentials() {
        return new DerivedCredentialsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the detectedApps property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DetectedAppsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DetectedAppsRequestBuilder detectedApps() {
        return new DetectedAppsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceCategories property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceCategoriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceCategoriesRequestBuilder deviceCategories() {
        return new DeviceCategoriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceCompliancePolicies property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceCompliancePoliciesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceCompliancePoliciesRequestBuilder deviceCompliancePolicies() {
        return new DeviceCompliancePoliciesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceCompliancePolicyDeviceStateSummary property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceCompliancePolicyDeviceStateSummaryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceCompliancePolicyDeviceStateSummaryRequestBuilder deviceCompliancePolicyDeviceStateSummary() {
        return new DeviceCompliancePolicyDeviceStateSummaryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceCompliancePolicySettingStateSummaries property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceCompliancePolicySettingStateSummariesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceCompliancePolicySettingStateSummariesRequestBuilder deviceCompliancePolicySettingStateSummaries() {
        return new DeviceCompliancePolicySettingStateSummariesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceComplianceScripts property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceComplianceScriptsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceComplianceScriptsRequestBuilder deviceComplianceScripts() {
        return new DeviceComplianceScriptsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceConfigurationConflictSummary property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceConfigurationConflictSummaryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceConfigurationConflictSummaryRequestBuilder deviceConfigurationConflictSummary() {
        return new DeviceConfigurationConflictSummaryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceConfigurationDeviceStateSummaries property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceConfigurationDeviceStateSummariesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceConfigurationDeviceStateSummariesRequestBuilder deviceConfigurationDeviceStateSummaries() {
        return new DeviceConfigurationDeviceStateSummariesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceConfigurationRestrictedAppsViolations property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceConfigurationRestrictedAppsViolationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceConfigurationRestrictedAppsViolationsRequestBuilder deviceConfigurationRestrictedAppsViolations() {
        return new DeviceConfigurationRestrictedAppsViolationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceConfigurations property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceConfigurationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceConfigurationsRequestBuilder deviceConfigurations() {
        return new DeviceConfigurationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceConfigurationsAllManagedDeviceCertificateStates property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceConfigurationsAllManagedDeviceCertificateStatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceConfigurationsAllManagedDeviceCertificateStatesRequestBuilder deviceConfigurationsAllManagedDeviceCertificateStates() {
        return new DeviceConfigurationsAllManagedDeviceCertificateStatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceConfigurationUserStateSummaries property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceConfigurationUserStateSummariesRequestBuilder}
     * @deprecated
     * This API is deprecated and will stop returning data on July 7, 2026. Use GET /deviceManagement/deviceConfigurations(&amp;apos;{policyId}&amp;apos;)/userStatusOverview or POST /deviceManagement/reports/getDeviceConfigurationPolicyStatusSummary instead. as of 2026-04/Rv1MigrationDeprecation on 2026-04-03 and will be removed 2026-07-07
     */
    @Deprecated
    @jakarta.annotation.Nonnull
    public DeviceConfigurationUserStateSummariesRequestBuilder deviceConfigurationUserStateSummaries() {
        return new DeviceConfigurationUserStateSummariesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceCustomAttributeShellScripts property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceCustomAttributeShellScriptsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceCustomAttributeShellScriptsRequestBuilder deviceCustomAttributeShellScripts() {
        return new DeviceCustomAttributeShellScriptsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceEnrollmentConfigurations property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceEnrollmentConfigurationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceEnrollmentConfigurationsRequestBuilder deviceEnrollmentConfigurations() {
        return new DeviceEnrollmentConfigurationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceESimStatuses property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceESimStatusesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceESimStatusesRequestBuilder deviceESimStatuses() {
        return new DeviceESimStatusesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceHealthScripts property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceHealthScriptsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceHealthScriptsRequestBuilder deviceHealthScripts() {
        return new DeviceHealthScriptsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceManagementPartners property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceManagementPartnersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceManagementPartnersRequestBuilder deviceManagementPartners() {
        return new DeviceManagementPartnersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceManagementScripts property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceManagementScriptsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceManagementScriptsRequestBuilder deviceManagementScripts() {
        return new DeviceManagementScriptsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the deviceShellScripts property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DeviceShellScriptsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceShellScriptsRequestBuilder deviceShellScripts() {
        return new DeviceShellScriptsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the domainJoinConnectors property of the microsoft.graph.deviceManagement entity.
     * @return a {@link DomainJoinConnectorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DomainJoinConnectorsRequestBuilder domainJoinConnectors() {
        return new DomainJoinConnectorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the elevationRequests property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ElevationRequestsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ElevationRequestsRequestBuilder elevationRequests() {
        return new ElevationRequestsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the embeddedSIMActivationCodePools property of the microsoft.graph.deviceManagement entity.
     * @return a {@link EmbeddedSIMActivationCodePoolsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EmbeddedSIMActivationCodePoolsRequestBuilder embeddedSIMActivationCodePools() {
        return new EmbeddedSIMActivationCodePoolsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the enableAndroidDeviceAdministratorEnrollment method.
     * @return a {@link EnableAndroidDeviceAdministratorEnrollmentRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EnableAndroidDeviceAdministratorEnrollmentRequestBuilder enableAndroidDeviceAdministratorEnrollment() {
        return new EnableAndroidDeviceAdministratorEnrollmentRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the enableEndpointPrivilegeManagement method.
     * @return a {@link EnableEndpointPrivilegeManagementRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EnableEndpointPrivilegeManagementRequestBuilder enableEndpointPrivilegeManagement() {
        return new EnableEndpointPrivilegeManagementRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the enableLegacyPcManagement method.
     * @return a {@link EnableLegacyPcManagementRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EnableLegacyPcManagementRequestBuilder enableLegacyPcManagement() {
        return new EnableLegacyPcManagementRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the enableUnlicensedAdminstrators method.
     * @return a {@link EnableUnlicensedAdminstratorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EnableUnlicensedAdminstratorsRequestBuilder enableUnlicensedAdminstrators() {
        return new EnableUnlicensedAdminstratorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the endpointPrivilegeManagementProvisioningStatus property of the microsoft.graph.deviceManagement entity.
     * @return a {@link EndpointPrivilegeManagementProvisioningStatusRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EndpointPrivilegeManagementProvisioningStatusRequestBuilder endpointPrivilegeManagementProvisioningStatus() {
        return new EndpointPrivilegeManagementProvisioningStatusRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the evaluateAssignmentFilter method.
     * @return a {@link EvaluateAssignmentFilterRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EvaluateAssignmentFilterRequestBuilder evaluateAssignmentFilter() {
        return new EvaluateAssignmentFilterRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the exchangeConnectors property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ExchangeConnectorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExchangeConnectorsRequestBuilder exchangeConnectors() {
        return new ExchangeConnectorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the exchangeOnPremisesPolicies property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ExchangeOnPremisesPoliciesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExchangeOnPremisesPoliciesRequestBuilder exchangeOnPremisesPolicies() {
        return new ExchangeOnPremisesPoliciesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the exchangeOnPremisesPolicy property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ExchangeOnPremisesPolicyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExchangeOnPremisesPolicyRequestBuilder exchangeOnPremisesPolicy() {
        return new ExchangeOnPremisesPolicyRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the getAssignedRoleDetails method.
     * @return a {@link GetAssignedRoleDetailsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GetAssignedRoleDetailsRequestBuilder getAssignedRoleDetails() {
        return new GetAssignedRoleDetailsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the getAssignmentFiltersStatusDetails method.
     * @return a {@link GetAssignmentFiltersStatusDetailsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GetAssignmentFiltersStatusDetailsRequestBuilder getAssignmentFiltersStatusDetails() {
        return new GetAssignmentFiltersStatusDetailsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the getComanagedDevicesSummary method.
     * @return a {@link GetComanagedDevicesSummaryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GetComanagedDevicesSummaryRequestBuilder getComanagedDevicesSummary() {
        return new GetComanagedDevicesSummaryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the getComanagementEligibleDevicesSummary method.
     * @return a {@link GetComanagementEligibleDevicesSummaryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GetComanagementEligibleDevicesSummaryRequestBuilder getComanagementEligibleDevicesSummary() {
        return new GetComanagementEligibleDevicesSummaryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the getEffectivePermissions method.
     * @return a {@link GetEffectivePermissionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GetEffectivePermissionsRequestBuilder getEffectivePermissions() {
        return new GetEffectivePermissionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the groupPolicyCategories property of the microsoft.graph.deviceManagement entity.
     * @return a {@link GroupPolicyCategoriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupPolicyCategoriesRequestBuilder groupPolicyCategories() {
        return new GroupPolicyCategoriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the groupPolicyConfigurations property of the microsoft.graph.deviceManagement entity.
     * @return a {@link GroupPolicyConfigurationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupPolicyConfigurationsRequestBuilder groupPolicyConfigurations() {
        return new GroupPolicyConfigurationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the groupPolicyDefinitionFiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link GroupPolicyDefinitionFilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupPolicyDefinitionFilesRequestBuilder groupPolicyDefinitionFiles() {
        return new GroupPolicyDefinitionFilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the groupPolicyDefinitions property of the microsoft.graph.deviceManagement entity.
     * @return a {@link GroupPolicyDefinitionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupPolicyDefinitionsRequestBuilder groupPolicyDefinitions() {
        return new GroupPolicyDefinitionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the groupPolicyMigrationReports property of the microsoft.graph.deviceManagement entity.
     * @return a {@link GroupPolicyMigrationReportsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupPolicyMigrationReportsRequestBuilder groupPolicyMigrationReports() {
        return new GroupPolicyMigrationReportsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the groupPolicyObjectFiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link GroupPolicyObjectFilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupPolicyObjectFilesRequestBuilder groupPolicyObjectFiles() {
        return new GroupPolicyObjectFilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the groupPolicyUploadedDefinitionFiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link GroupPolicyUploadedDefinitionFilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupPolicyUploadedDefinitionFilesRequestBuilder groupPolicyUploadedDefinitionFiles() {
        return new GroupPolicyUploadedDefinitionFilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the hardwareConfigurations property of the microsoft.graph.deviceManagement entity.
     * @return a {@link HardwareConfigurationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public HardwareConfigurationsRequestBuilder hardwareConfigurations() {
        return new HardwareConfigurationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the hardwarePasswordDetails property of the microsoft.graph.deviceManagement entity.
     * @return a {@link HardwarePasswordDetailsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public HardwarePasswordDetailsRequestBuilder hardwarePasswordDetails() {
        return new HardwarePasswordDetailsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the hardwarePasswordInfo property of the microsoft.graph.deviceManagement entity.
     * @return a {@link HardwarePasswordInfoRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public HardwarePasswordInfoRequestBuilder hardwarePasswordInfo() {
        return new HardwarePasswordInfoRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the importedDeviceIdentities property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ImportedDeviceIdentitiesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ImportedDeviceIdentitiesRequestBuilder importedDeviceIdentities() {
        return new ImportedDeviceIdentitiesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the importedWindowsAutopilotDeviceIdentities property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ImportedWindowsAutopilotDeviceIdentitiesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ImportedWindowsAutopilotDeviceIdentitiesRequestBuilder importedWindowsAutopilotDeviceIdentities() {
        return new ImportedWindowsAutopilotDeviceIdentitiesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the intents property of the microsoft.graph.deviceManagement entity.
     * @return a {@link IntentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IntentsRequestBuilder intents() {
        return new IntentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the intuneBrandingProfiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link IntuneBrandingProfilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IntuneBrandingProfilesRequestBuilder intuneBrandingProfiles() {
        return new IntuneBrandingProfilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the iosUpdateStatuses property of the microsoft.graph.deviceManagement entity.
     * @return a {@link IosUpdateStatusesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IosUpdateStatusesRequestBuilder iosUpdateStatuses() {
        return new IosUpdateStatusesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the macOSSoftwareUpdateAccountSummaries property of the microsoft.graph.deviceManagement entity.
     * @return a {@link MacOSSoftwareUpdateAccountSummariesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MacOSSoftwareUpdateAccountSummariesRequestBuilder macOSSoftwareUpdateAccountSummaries() {
        return new MacOSSoftwareUpdateAccountSummariesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the managedDeviceCleanupRules property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ManagedDeviceCleanupRulesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ManagedDeviceCleanupRulesRequestBuilder managedDeviceCleanupRules() {
        return new ManagedDeviceCleanupRulesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the managedDeviceEncryptionStates property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ManagedDeviceEncryptionStatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ManagedDeviceEncryptionStatesRequestBuilder managedDeviceEncryptionStates() {
        return new ManagedDeviceEncryptionStatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the managedDeviceOverview property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ManagedDeviceOverviewRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ManagedDeviceOverviewRequestBuilder managedDeviceOverview() {
        return new ManagedDeviceOverviewRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the managedDevices property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ManagedDevicesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ManagedDevicesRequestBuilder managedDevices() {
        return new ManagedDevicesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the managedDeviceWindowsOSImages property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ManagedDeviceWindowsOSImagesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ManagedDeviceWindowsOSImagesRequestBuilder managedDeviceWindowsOSImages() {
        return new ManagedDeviceWindowsOSImagesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the microsoftTunnelConfigurations property of the microsoft.graph.deviceManagement entity.
     * @return a {@link MicrosoftTunnelConfigurationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MicrosoftTunnelConfigurationsRequestBuilder microsoftTunnelConfigurations() {
        return new MicrosoftTunnelConfigurationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the microsoftTunnelHealthThresholds property of the microsoft.graph.deviceManagement entity.
     * @return a {@link MicrosoftTunnelHealthThresholdsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MicrosoftTunnelHealthThresholdsRequestBuilder microsoftTunnelHealthThresholds() {
        return new MicrosoftTunnelHealthThresholdsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the microsoftTunnelServerLogCollectionResponses property of the microsoft.graph.deviceManagement entity.
     * @return a {@link MicrosoftTunnelServerLogCollectionResponsesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MicrosoftTunnelServerLogCollectionResponsesRequestBuilder microsoftTunnelServerLogCollectionResponses() {
        return new MicrosoftTunnelServerLogCollectionResponsesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the microsoftTunnelSites property of the microsoft.graph.deviceManagement entity.
     * @return a {@link MicrosoftTunnelSitesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MicrosoftTunnelSitesRequestBuilder microsoftTunnelSites() {
        return new MicrosoftTunnelSitesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the mobileAppTroubleshootingEvents property of the microsoft.graph.deviceManagement entity.
     * @return a {@link MobileAppTroubleshootingEventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MobileAppTroubleshootingEventsRequestBuilder mobileAppTroubleshootingEvents() {
        return new MobileAppTroubleshootingEventsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the mobileThreatDefenseConnectors property of the microsoft.graph.deviceManagement entity.
     * @return a {@link MobileThreatDefenseConnectorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MobileThreatDefenseConnectorsRequestBuilder mobileThreatDefenseConnectors() {
        return new MobileThreatDefenseConnectorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the monitoring property of the microsoft.graph.deviceManagement entity.
     * @return a {@link MonitoringRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MonitoringRequestBuilder monitoring() {
        return new MonitoringRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the ndesConnectors property of the microsoft.graph.deviceManagement entity.
     * @return a {@link NdesConnectorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NdesConnectorsRequestBuilder ndesConnectors() {
        return new NdesConnectorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the notificationMessageTemplates property of the microsoft.graph.deviceManagement entity.
     * @return a {@link NotificationMessageTemplatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NotificationMessageTemplatesRequestBuilder notificationMessageTemplates() {
        return new NotificationMessageTemplatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the operationApprovalPolicies property of the microsoft.graph.deviceManagement entity.
     * @return a {@link OperationApprovalPoliciesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OperationApprovalPoliciesRequestBuilder operationApprovalPolicies() {
        return new OperationApprovalPoliciesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the operationApprovalRequests property of the microsoft.graph.deviceManagement entity.
     * @return a {@link OperationApprovalRequestsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OperationApprovalRequestsRequestBuilder operationApprovalRequests() {
        return new OperationApprovalRequestsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the privilegeManagementElevations property of the microsoft.graph.deviceManagement entity.
     * @return a {@link PrivilegeManagementElevationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrivilegeManagementElevationsRequestBuilder privilegeManagementElevations() {
        return new PrivilegeManagementElevationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the remoteActionAudits property of the microsoft.graph.deviceManagement entity.
     * @return a {@link RemoteActionAuditsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RemoteActionAuditsRequestBuilder remoteActionAudits() {
        return new RemoteActionAuditsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the remoteAssistancePartners property of the microsoft.graph.deviceManagement entity.
     * @return a {@link RemoteAssistancePartnersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RemoteAssistancePartnersRequestBuilder remoteAssistancePartners() {
        return new RemoteAssistancePartnersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the remoteAssistanceSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link RemoteAssistanceSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RemoteAssistanceSettingsRequestBuilder remoteAssistanceSettings() {
        return new RemoteAssistanceSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the reports property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ReportsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReportsRequestBuilder reports() {
        return new ReportsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the resourceAccessProfiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ResourceAccessProfilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ResourceAccessProfilesRequestBuilder resourceAccessProfiles() {
        return new ResourceAccessProfilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the resourceOperations property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ResourceOperationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ResourceOperationsRequestBuilder resourceOperations() {
        return new ResourceOperationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the reusablePolicySettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ReusablePolicySettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReusablePolicySettingsRequestBuilder reusablePolicySettings() {
        return new ReusablePolicySettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the reusableSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ReusableSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReusableSettingsRequestBuilder reusableSettings() {
        return new ReusableSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the roleAssignments property of the microsoft.graph.deviceManagement entity.
     * @return a {@link RoleAssignmentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RoleAssignmentsRequestBuilder roleAssignments() {
        return new RoleAssignmentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the roleDefinitions property of the microsoft.graph.deviceManagement entity.
     * @return a {@link RoleDefinitionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RoleDefinitionsRequestBuilder roleDefinitions() {
        return new RoleDefinitionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the roleScopeTags property of the microsoft.graph.deviceManagement entity.
     * @return a {@link RoleScopeTagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RoleScopeTagsRequestBuilder roleScopeTags() {
        return new RoleScopeTagsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the sendCustomNotificationToCompanyPortal method.
     * @return a {@link SendCustomNotificationToCompanyPortalRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendCustomNotificationToCompanyPortalRequestBuilder sendCustomNotificationToCompanyPortal() {
        return new SendCustomNotificationToCompanyPortalRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the serviceNowConnections property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ServiceNowConnectionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ServiceNowConnectionsRequestBuilder serviceNowConnections() {
        return new ServiceNowConnectionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the settingDefinitions property of the microsoft.graph.deviceManagement entity.
     * @return a {@link SettingDefinitionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SettingDefinitionsRequestBuilder settingDefinitions() {
        return new SettingDefinitionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the softwareUpdateStatusSummary property of the microsoft.graph.deviceManagement entity.
     * @return a {@link SoftwareUpdateStatusSummaryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SoftwareUpdateStatusSummaryRequestBuilder softwareUpdateStatusSummary() {
        return new SoftwareUpdateStatusSummaryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the templateInsights property of the microsoft.graph.deviceManagement entity.
     * @return a {@link TemplateInsightsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TemplateInsightsRequestBuilder templateInsights() {
        return new TemplateInsightsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the templates property of the microsoft.graph.deviceManagement entity.
     * @return a {@link TemplatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TemplatesRequestBuilder templates() {
        return new TemplatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the templateSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link TemplateSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TemplateSettingsRequestBuilder templateSettings() {
        return new TemplateSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the tenantAttachRBAC property of the microsoft.graph.deviceManagement entity.
     * @return a {@link TenantAttachRBACRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TenantAttachRBACRequestBuilder tenantAttachRBAC() {
        return new TenantAttachRBACRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the termsAndConditions property of the microsoft.graph.deviceManagement entity.
     * @return a {@link TermsAndConditionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TermsAndConditionsRequestBuilder termsAndConditions() {
        return new TermsAndConditionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the troubleshootingEvents property of the microsoft.graph.deviceManagement entity.
     * @return a {@link TroubleshootingEventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TroubleshootingEventsRequestBuilder troubleshootingEvents() {
        return new TroubleshootingEventsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAnomaly property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAnomalyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAnomalyRequestBuilder userExperienceAnalyticsAnomaly() {
        return new UserExperienceAnalyticsAnomalyRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAnomalyCorrelationGroupOverview property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAnomalyCorrelationGroupOverviewRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAnomalyCorrelationGroupOverviewRequestBuilder userExperienceAnalyticsAnomalyCorrelationGroupOverview() {
        return new UserExperienceAnalyticsAnomalyCorrelationGroupOverviewRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAnomalyDevice property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAnomalyDeviceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAnomalyDeviceRequestBuilder userExperienceAnalyticsAnomalyDevice() {
        return new UserExperienceAnalyticsAnomalyDeviceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthApplicationPerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthApplicationPerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthApplicationPerformanceRequestBuilder userExperienceAnalyticsAppHealthApplicationPerformance() {
        return new UserExperienceAnalyticsAppHealthApplicationPerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersion property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionRequestBuilder userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersion() {
        return new UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetails property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetailsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetailsRequestBuilder userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetails() {
        return new UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetailsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceId property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceIdRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceIdRequestBuilder userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceId() {
        return new UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceIdRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthApplicationPerformanceByOSVersion property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthApplicationPerformanceByOSVersionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthApplicationPerformanceByOSVersionRequestBuilder userExperienceAnalyticsAppHealthApplicationPerformanceByOSVersion() {
        return new UserExperienceAnalyticsAppHealthApplicationPerformanceByOSVersionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthDeviceModelPerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthDeviceModelPerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthDeviceModelPerformanceRequestBuilder userExperienceAnalyticsAppHealthDeviceModelPerformance() {
        return new UserExperienceAnalyticsAppHealthDeviceModelPerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthDevicePerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthDevicePerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthDevicePerformanceRequestBuilder userExperienceAnalyticsAppHealthDevicePerformance() {
        return new UserExperienceAnalyticsAppHealthDevicePerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthDevicePerformanceDetails property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthDevicePerformanceDetailsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthDevicePerformanceDetailsRequestBuilder userExperienceAnalyticsAppHealthDevicePerformanceDetails() {
        return new UserExperienceAnalyticsAppHealthDevicePerformanceDetailsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthOSVersionPerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthOSVersionPerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthOSVersionPerformanceRequestBuilder userExperienceAnalyticsAppHealthOSVersionPerformance() {
        return new UserExperienceAnalyticsAppHealthOSVersionPerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsAppHealthOverview property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsAppHealthOverviewRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsAppHealthOverviewRequestBuilder userExperienceAnalyticsAppHealthOverview() {
        return new UserExperienceAnalyticsAppHealthOverviewRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsBaselines property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsBaselinesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsBaselinesRequestBuilder userExperienceAnalyticsBaselines() {
        return new UserExperienceAnalyticsBaselinesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsBatteryHealthAppImpact property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsBatteryHealthAppImpactRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsBatteryHealthAppImpactRequestBuilder userExperienceAnalyticsBatteryHealthAppImpact() {
        return new UserExperienceAnalyticsBatteryHealthAppImpactRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsBatteryHealthCapacityDetails property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsBatteryHealthCapacityDetailsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsBatteryHealthCapacityDetailsRequestBuilder userExperienceAnalyticsBatteryHealthCapacityDetails() {
        return new UserExperienceAnalyticsBatteryHealthCapacityDetailsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsBatteryHealthDeviceAppImpact property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsBatteryHealthDeviceAppImpactRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsBatteryHealthDeviceAppImpactRequestBuilder userExperienceAnalyticsBatteryHealthDeviceAppImpact() {
        return new UserExperienceAnalyticsBatteryHealthDeviceAppImpactRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsBatteryHealthDevicePerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsBatteryHealthDevicePerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsBatteryHealthDevicePerformanceRequestBuilder userExperienceAnalyticsBatteryHealthDevicePerformance() {
        return new UserExperienceAnalyticsBatteryHealthDevicePerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsBatteryHealthDeviceRuntimeHistory property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsBatteryHealthDeviceRuntimeHistoryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsBatteryHealthDeviceRuntimeHistoryRequestBuilder userExperienceAnalyticsBatteryHealthDeviceRuntimeHistory() {
        return new UserExperienceAnalyticsBatteryHealthDeviceRuntimeHistoryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsBatteryHealthModelPerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsBatteryHealthModelPerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsBatteryHealthModelPerformanceRequestBuilder userExperienceAnalyticsBatteryHealthModelPerformance() {
        return new UserExperienceAnalyticsBatteryHealthModelPerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsBatteryHealthOsPerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsBatteryHealthOsPerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsBatteryHealthOsPerformanceRequestBuilder userExperienceAnalyticsBatteryHealthOsPerformance() {
        return new UserExperienceAnalyticsBatteryHealthOsPerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsBatteryHealthRuntimeDetails property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsBatteryHealthRuntimeDetailsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsBatteryHealthRuntimeDetailsRequestBuilder userExperienceAnalyticsBatteryHealthRuntimeDetails() {
        return new UserExperienceAnalyticsBatteryHealthRuntimeDetailsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsCategories property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsCategoriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsCategoriesRequestBuilder userExperienceAnalyticsCategories() {
        return new UserExperienceAnalyticsCategoriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDeviceMetricHistory property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDeviceMetricHistoryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDeviceMetricHistoryRequestBuilder userExperienceAnalyticsDeviceMetricHistory() {
        return new UserExperienceAnalyticsDeviceMetricHistoryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDevicePerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDevicePerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDevicePerformanceRequestBuilder userExperienceAnalyticsDevicePerformance() {
        return new UserExperienceAnalyticsDevicePerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDeviceScope property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDeviceScopeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDeviceScopeRequestBuilder userExperienceAnalyticsDeviceScope() {
        return new UserExperienceAnalyticsDeviceScopeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDeviceScopes property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDeviceScopesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDeviceScopesRequestBuilder userExperienceAnalyticsDeviceScopes() {
        return new UserExperienceAnalyticsDeviceScopesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDeviceScores property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDeviceScoresRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDeviceScoresRequestBuilder userExperienceAnalyticsDeviceScores() {
        return new UserExperienceAnalyticsDeviceScoresRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDeviceStartupHistory property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDeviceStartupHistoryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDeviceStartupHistoryRequestBuilder userExperienceAnalyticsDeviceStartupHistory() {
        return new UserExperienceAnalyticsDeviceStartupHistoryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDeviceStartupProcesses property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDeviceStartupProcessesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDeviceStartupProcessesRequestBuilder userExperienceAnalyticsDeviceStartupProcesses() {
        return new UserExperienceAnalyticsDeviceStartupProcessesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDeviceStartupProcessPerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDeviceStartupProcessPerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDeviceStartupProcessPerformanceRequestBuilder userExperienceAnalyticsDeviceStartupProcessPerformance() {
        return new UserExperienceAnalyticsDeviceStartupProcessPerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDevicesWithoutCloudIdentity property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDevicesWithoutCloudIdentityRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDevicesWithoutCloudIdentityRequestBuilder userExperienceAnalyticsDevicesWithoutCloudIdentity() {
        return new UserExperienceAnalyticsDevicesWithoutCloudIdentityRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsDeviceTimelineEvent property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsDeviceTimelineEventRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsDeviceTimelineEventRequestBuilder userExperienceAnalyticsDeviceTimelineEvent() {
        return new UserExperienceAnalyticsDeviceTimelineEventRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsImpactingProcess property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsImpactingProcessRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsImpactingProcessRequestBuilder userExperienceAnalyticsImpactingProcess() {
        return new UserExperienceAnalyticsImpactingProcessRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsMetricHistory property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsMetricHistoryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsMetricHistoryRequestBuilder userExperienceAnalyticsMetricHistory() {
        return new UserExperienceAnalyticsMetricHistoryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsModelScores property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsModelScoresRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsModelScoresRequestBuilder userExperienceAnalyticsModelScores() {
        return new UserExperienceAnalyticsModelScoresRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsNotAutopilotReadyDevice property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsNotAutopilotReadyDeviceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsNotAutopilotReadyDeviceRequestBuilder userExperienceAnalyticsNotAutopilotReadyDevice() {
        return new UserExperienceAnalyticsNotAutopilotReadyDeviceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsOverview property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsOverviewRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsOverviewRequestBuilder userExperienceAnalyticsOverview() {
        return new UserExperienceAnalyticsOverviewRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsRemoteConnection property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsRemoteConnectionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsRemoteConnectionRequestBuilder userExperienceAnalyticsRemoteConnection() {
        return new UserExperienceAnalyticsRemoteConnectionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsResourcePerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsResourcePerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsResourcePerformanceRequestBuilder userExperienceAnalyticsResourcePerformance() {
        return new UserExperienceAnalyticsResourcePerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsScoreHistory property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsScoreHistoryRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsScoreHistoryRequestBuilder userExperienceAnalyticsScoreHistory() {
        return new UserExperienceAnalyticsScoreHistoryRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the userExperienceAnalyticsSummarizedDeviceScopes method.
     * @return a {@link UserExperienceAnalyticsSummarizedDeviceScopesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsSummarizedDeviceScopesRequestBuilder userExperienceAnalyticsSummarizedDeviceScopes() {
        return new UserExperienceAnalyticsSummarizedDeviceScopesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to call the userExperienceAnalyticsSummarizeWorkFromAnywhereDevices method.
     * @return a {@link UserExperienceAnalyticsSummarizeWorkFromAnywhereDevicesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsSummarizeWorkFromAnywhereDevicesRequestBuilder userExperienceAnalyticsSummarizeWorkFromAnywhereDevices() {
        return new UserExperienceAnalyticsSummarizeWorkFromAnywhereDevicesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsWorkFromAnywhereHardwareReadinessMetric property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsWorkFromAnywhereHardwareReadinessMetricRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsWorkFromAnywhereHardwareReadinessMetricRequestBuilder userExperienceAnalyticsWorkFromAnywhereHardwareReadinessMetric() {
        return new UserExperienceAnalyticsWorkFromAnywhereHardwareReadinessMetricRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsWorkFromAnywhereMetrics property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsWorkFromAnywhereMetricsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsWorkFromAnywhereMetricsRequestBuilder userExperienceAnalyticsWorkFromAnywhereMetrics() {
        return new UserExperienceAnalyticsWorkFromAnywhereMetricsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userExperienceAnalyticsWorkFromAnywhereModelPerformance property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserExperienceAnalyticsWorkFromAnywhereModelPerformanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserExperienceAnalyticsWorkFromAnywhereModelPerformanceRequestBuilder userExperienceAnalyticsWorkFromAnywhereModelPerformance() {
        return new UserExperienceAnalyticsWorkFromAnywhereModelPerformanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the userPfxCertificates property of the microsoft.graph.deviceManagement entity.
     * @return a {@link UserPfxCertificatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserPfxCertificatesRequestBuilder userPfxCertificates() {
        return new UserPfxCertificatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the virtualEndpoint property of the microsoft.graph.deviceManagement entity.
     * @return a {@link VirtualEndpointRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public VirtualEndpointRequestBuilder virtualEndpoint() {
        return new VirtualEndpointRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsAutopilotDeploymentProfiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsAutopilotDeploymentProfilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsAutopilotDeploymentProfilesRequestBuilder windowsAutopilotDeploymentProfiles() {
        return new WindowsAutopilotDeploymentProfilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsAutopilotDeviceIdentities property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsAutopilotDeviceIdentitiesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsAutopilotDeviceIdentitiesRequestBuilder windowsAutopilotDeviceIdentities() {
        return new WindowsAutopilotDeviceIdentitiesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsAutopilotSettings property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsAutopilotSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsAutopilotSettingsRequestBuilder windowsAutopilotSettings() {
        return new WindowsAutopilotSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsDriverUpdateProfiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsDriverUpdateProfilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsDriverUpdateProfilesRequestBuilder windowsDriverUpdateProfiles() {
        return new WindowsDriverUpdateProfilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsFeatureUpdateProfiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsFeatureUpdateProfilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsFeatureUpdateProfilesRequestBuilder windowsFeatureUpdateProfiles() {
        return new WindowsFeatureUpdateProfilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsInformationProtectionAppLearningSummaries property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsInformationProtectionAppLearningSummariesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsInformationProtectionAppLearningSummariesRequestBuilder windowsInformationProtectionAppLearningSummaries() {
        return new WindowsInformationProtectionAppLearningSummariesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsInformationProtectionNetworkLearningSummaries property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsInformationProtectionNetworkLearningSummariesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsInformationProtectionNetworkLearningSummariesRequestBuilder windowsInformationProtectionNetworkLearningSummaries() {
        return new WindowsInformationProtectionNetworkLearningSummariesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsMalwareInformation property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsMalwareInformationRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsMalwareInformationRequestBuilder windowsMalwareInformation() {
        return new WindowsMalwareInformationRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsQualityUpdatePolicies property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsQualityUpdatePoliciesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsQualityUpdatePoliciesRequestBuilder windowsQualityUpdatePolicies() {
        return new WindowsQualityUpdatePoliciesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsQualityUpdateProfiles property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsQualityUpdateProfilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsQualityUpdateProfilesRequestBuilder windowsQualityUpdateProfiles() {
        return new WindowsQualityUpdateProfilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the windowsUpdateCatalogItems property of the microsoft.graph.deviceManagement entity.
     * @return a {@link WindowsUpdateCatalogItemsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WindowsUpdateCatalogItemsRequestBuilder windowsUpdateCatalogItems() {
        return new WindowsUpdateCatalogItemsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the zebraFotaArtifacts property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ZebraFotaArtifactsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ZebraFotaArtifactsRequestBuilder zebraFotaArtifacts() {
        return new ZebraFotaArtifactsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the zebraFotaConnector property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ZebraFotaConnectorRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ZebraFotaConnectorRequestBuilder zebraFotaConnector() {
        return new ZebraFotaConnectorRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Provides operations to manage the zebraFotaDeployments property of the microsoft.graph.deviceManagement entity.
     * @return a {@link ZebraFotaDeploymentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ZebraFotaDeploymentsRequestBuilder zebraFotaDeployments() {
        return new ZebraFotaDeploymentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link DeviceManagementRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DeviceManagementRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/deviceManagement{?%24expand,%24select}", pathParameters);
    }
    /**
     * Instantiates a new {@link DeviceManagementRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DeviceManagementRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/deviceManagement{?%24expand,%24select}", rawUrl);
    }
    /**
     * Get deviceManagement
     * @return a {@link DeviceManagement}
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public DeviceManagement get() {
        return get(null);
    }
    /**
     * Get deviceManagement
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link DeviceManagement}
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public DeviceManagement get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, DeviceManagement::createFromDiscriminatorValue);
    }
    /**
     * Provides operations to call the getEffectivePermissions method.
     * @param scope Usage: scope=&apos;{scope}&apos;
     * @return a {@link GetEffectivePermissionsWithScopeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GetEffectivePermissionsWithScopeRequestBuilder getEffectivePermissionsWithScope(@jakarta.annotation.Nonnull final String scope) {
        Objects.requireNonNull(scope);
        return new GetEffectivePermissionsWithScopeRequestBuilder(pathParameters, requestAdapter, scope);
    }
    /**
     * Provides operations to call the getRoleScopeTagsByIds method.
     * @param ids Usage: ids={ids}
     * @return a {@link GetRoleScopeTagsByIdsWithIdsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GetRoleScopeTagsByIdsWithIdsRequestBuilder getRoleScopeTagsByIdsWithIds(@jakarta.annotation.Nonnull final String ids) {
        Objects.requireNonNull(ids);
        return new GetRoleScopeTagsByIdsWithIdsRequestBuilder(pathParameters, requestAdapter, ids);
    }
    /**
     * Provides operations to call the getRoleScopeTagsByResource method.
     * @param resource Usage: resource=&apos;{resource}&apos;
     * @return a {@link GetRoleScopeTagsByResourceWithResourceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GetRoleScopeTagsByResourceWithResourceRequestBuilder getRoleScopeTagsByResourceWithResource(@jakarta.annotation.Nonnull final String resource) {
        Objects.requireNonNull(resource);
        return new GetRoleScopeTagsByResourceWithResourceRequestBuilder(pathParameters, requestAdapter, resource);
    }
    /**
     * Provides operations to call the getSuggestedEnrollmentLimit method.
     * @param enrollmentType Usage: enrollmentType=&apos;{enrollmentType}&apos;
     * @return a {@link GetSuggestedEnrollmentLimitWithEnrollmentTypeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GetSuggestedEnrollmentLimitWithEnrollmentTypeRequestBuilder getSuggestedEnrollmentLimitWithEnrollmentType(@jakarta.annotation.Nonnull final String enrollmentType) {
        Objects.requireNonNull(enrollmentType);
        return new GetSuggestedEnrollmentLimitWithEnrollmentTypeRequestBuilder(pathParameters, requestAdapter, enrollmentType);
    }
    /**
     * Update deviceManagement
     * @param body The request body
     * @return a {@link DeviceManagement}
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public DeviceManagement patch(@jakarta.annotation.Nonnull final DeviceManagement body) {
        return patch(body, null);
    }
    /**
     * Update deviceManagement
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link DeviceManagement}
     * @throws ODataError When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public DeviceManagement patch(@jakarta.annotation.Nonnull final DeviceManagement body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPatchRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, DeviceManagement::createFromDiscriminatorValue);
    }
    /**
     * Provides operations to call the retrieveUserRoleDetail method.
     * @param userid Usage: userid=&apos;{userid}&apos;
     * @return a {@link RetrieveUserRoleDetailWithUseridRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RetrieveUserRoleDetailWithUseridRequestBuilder retrieveUserRoleDetailWithUserid(@jakarta.annotation.Nonnull final String userid) {
        Objects.requireNonNull(userid);
        return new RetrieveUserRoleDetailWithUseridRequestBuilder(pathParameters, requestAdapter, userid);
    }
    /**
     * Provides operations to call the scopedForResource method.
     * @param resource Usage: resource=&apos;{resource}&apos;
     * @return a {@link ScopedForResourceWithResourceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ScopedForResourceWithResourceRequestBuilder scopedForResourceWithResource(@jakarta.annotation.Nonnull final String resource) {
        Objects.requireNonNull(resource);
        return new ScopedForResourceWithResourceRequestBuilder(pathParameters, requestAdapter, resource);
    }
    /**
     * Get deviceManagement
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Get deviceManagement
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new, x -> x.queryParameters);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Update deviceManagement
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final DeviceManagement body) {
        return toPatchRequestInformation(body, null);
    }
    /**
     * Update deviceManagement
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final DeviceManagement body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.PATCH, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PatchRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Provides operations to call the verifyWindowsEnrollmentAutoDiscovery method.
     * @param domainName Usage: domainName=&apos;{domainName}&apos;
     * @return a {@link VerifyWindowsEnrollmentAutoDiscoveryWithDomainNameRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public VerifyWindowsEnrollmentAutoDiscoveryWithDomainNameRequestBuilder verifyWindowsEnrollmentAutoDiscoveryWithDomainName(@jakarta.annotation.Nonnull final String domainName) {
        Objects.requireNonNull(domainName);
        return new VerifyWindowsEnrollmentAutoDiscoveryWithDomainNameRequestBuilder(pathParameters, requestAdapter, domainName);
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link DeviceManagementRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceManagementRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new DeviceManagementRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Get deviceManagement
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Expand related entities
         */
        @jakarta.annotation.Nullable
        public String[] expand;
        /**
         * Select properties to be returned
         */
        @jakarta.annotation.Nullable
        public String[] select;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("%24expand", expand);
            allQueryParams.put("%24select", select);
            return allQueryParams;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
        /**
         * Request query parameters
         */
        @jakarta.annotation.Nullable
        public GetQueryParameters queryParameters = new GetQueryParameters();
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PatchRequestConfiguration extends BaseRequestConfiguration {
    }
}
