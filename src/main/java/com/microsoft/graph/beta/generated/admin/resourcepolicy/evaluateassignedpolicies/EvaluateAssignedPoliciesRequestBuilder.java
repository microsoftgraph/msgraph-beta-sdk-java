package com.microsoft.graph.beta.admin.resourcepolicy.evaluateassignedpolicies;

import com.microsoft.graph.beta.models.odataerrors.ODataError;
import com.microsoft.graph.beta.models.PoliciesEvaluationResult;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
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
 * Provides operations to call the evaluateAssignedPolicies method.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EvaluateAssignedPoliciesRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link EvaluateAssignedPoliciesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public EvaluateAssignedPoliciesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/resourcePolicy/evaluateAssignedPolicies", pathParameters);
    }
    /**
     * Instantiates a new {@link EvaluateAssignedPoliciesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public EvaluateAssignedPoliciesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/admin/resourcePolicy/evaluateAssignedPolicies", rawUrl);
    }
    /**
     * Evaluate the applicable assigned policies for a supplied API request using resourcePolicyRoot. This action doesn&apos;t perform the simulated API request. The reported effect and whether the request would be blocked are returned separately. Policy loading or evaluation errors can appear in the errorDetails property of entries in the details collection even when isResultDetailed is false.
     * @param body The request body
     * @return a {@link PoliciesEvaluationResult}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/resourcepolicyroot-evaluateassignedpolicies?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public PoliciesEvaluationResult post(@jakarta.annotation.Nonnull final EvaluateAssignedPoliciesPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Evaluate the applicable assigned policies for a supplied API request using resourcePolicyRoot. This action doesn&apos;t perform the simulated API request. The reported effect and whether the request would be blocked are returned separately. Policy loading or evaluation errors can appear in the errorDetails property of entries in the details collection even when isResultDetailed is false.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link PoliciesEvaluationResult}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/resourcepolicyroot-evaluateassignedpolicies?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public PoliciesEvaluationResult post(@jakarta.annotation.Nonnull final EvaluateAssignedPoliciesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, PoliciesEvaluationResult::createFromDiscriminatorValue);
    }
    /**
     * Evaluate the applicable assigned policies for a supplied API request using resourcePolicyRoot. This action doesn&apos;t perform the simulated API request. The reported effect and whether the request would be blocked are returned separately. Policy loading or evaluation errors can appear in the errorDetails property of entries in the details collection even when isResultDetailed is false.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final EvaluateAssignedPoliciesPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Evaluate the applicable assigned policies for a supplied API request using resourcePolicyRoot. This action doesn&apos;t perform the simulated API request. The reported effect and whether the request would be blocked are returned separately. Policy loading or evaluation errors can appear in the errorDetails property of entries in the details collection even when isResultDetailed is false.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final EvaluateAssignedPoliciesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link EvaluateAssignedPoliciesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EvaluateAssignedPoliciesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new EvaluateAssignedPoliciesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
