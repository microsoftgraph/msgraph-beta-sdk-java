package com.microsoft.graph.beta.tenantrelationships.delegatedadmincustomers.filterbycurrentuser;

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
 * Provides operations to call the filterByCurrentUser method.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FilterByCurrentUserRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link FilterByCurrentUserRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public FilterByCurrentUserRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/tenantRelationships/delegatedAdminCustomers/filterByCurrentUser(){?%24count,%24expand,%24filter,%24orderby,%24search,%24select,%24skip,%24top}", pathParameters);
    }
    /**
     * Instantiates a new {@link FilterByCurrentUserRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public FilterByCurrentUserRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/tenantRelationships/delegatedAdminCustomers/filterByCurrentUser(){?%24count,%24expand,%24filter,%24orderby,%24search,%24select,%24skip,%24top}", rawUrl);
    }
    /**
     * Get the delegatedAdminCustomer objects that the signed-in organizational user can administer through Granular Delegated Admin Privileges (GDAP). Optionally select viewpoint to retrieve the user&apos;s distinct assigned role definition IDs for each customer. The function includes customers with qualifying active, unexpired GDAP relationships and active access assignments through the user&apos;s security-group membership. Each customer appears once, with its existing customer resource id, not a user-specific access ID. Results are eventually consistent discovery, not proof of authorization for a downstream customer operation. Changes to group membership, relationships, or assignments might not be reflected immediately. Results don&apos;t provide snapshot consistency or an immediate-revocation guarantee.
     * @return a {@link FilterByCurrentUserGetResponse}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/delegatedadmincustomer-filterbycurrentuser?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public FilterByCurrentUserGetResponse get() {
        return get(null);
    }
    /**
     * Get the delegatedAdminCustomer objects that the signed-in organizational user can administer through Granular Delegated Admin Privileges (GDAP). Optionally select viewpoint to retrieve the user&apos;s distinct assigned role definition IDs for each customer. The function includes customers with qualifying active, unexpired GDAP relationships and active access assignments through the user&apos;s security-group membership. Each customer appears once, with its existing customer resource id, not a user-specific access ID. Results are eventually consistent discovery, not proof of authorization for a downstream customer operation. Changes to group membership, relationships, or assignments might not be reflected immediately. Results don&apos;t provide snapshot consistency or an immediate-revocation guarantee.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link FilterByCurrentUserGetResponse}
     * @throws ODataError When receiving a 4XX or 5XX status code
     * @see <a href="https://learn.microsoft.com/graph/api/delegatedadmincustomer-filterbycurrentuser?view=graph-rest-beta">Find more info here</a>
     */
    @jakarta.annotation.Nullable
    public FilterByCurrentUserGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", ODataError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, FilterByCurrentUserGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Get the delegatedAdminCustomer objects that the signed-in organizational user can administer through Granular Delegated Admin Privileges (GDAP). Optionally select viewpoint to retrieve the user&apos;s distinct assigned role definition IDs for each customer. The function includes customers with qualifying active, unexpired GDAP relationships and active access assignments through the user&apos;s security-group membership. Each customer appears once, with its existing customer resource id, not a user-specific access ID. Results are eventually consistent discovery, not proof of authorization for a downstream customer operation. Changes to group membership, relationships, or assignments might not be reflected immediately. Results don&apos;t provide snapshot consistency or an immediate-revocation guarantee.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Get the delegatedAdminCustomer objects that the signed-in organizational user can administer through Granular Delegated Admin Privileges (GDAP). Optionally select viewpoint to retrieve the user&apos;s distinct assigned role definition IDs for each customer. The function includes customers with qualifying active, unexpired GDAP relationships and active access assignments through the user&apos;s security-group membership. Each customer appears once, with its existing customer resource id, not a user-specific access ID. Results are eventually consistent discovery, not proof of authorization for a downstream customer operation. Changes to group membership, relationships, or assignments might not be reflected immediately. Results don&apos;t provide snapshot consistency or an immediate-revocation guarantee.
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
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link FilterByCurrentUserRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public FilterByCurrentUserRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new FilterByCurrentUserRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Get the delegatedAdminCustomer objects that the signed-in organizational user can administer through Granular Delegated Admin Privileges (GDAP). Optionally select viewpoint to retrieve the user&apos;s distinct assigned role definition IDs for each customer. The function includes customers with qualifying active, unexpired GDAP relationships and active access assignments through the user&apos;s security-group membership. Each customer appears once, with its existing customer resource id, not a user-specific access ID. Results are eventually consistent discovery, not proof of authorization for a downstream customer operation. Changes to group membership, relationships, or assignments might not be reflected immediately. Results don&apos;t provide snapshot consistency or an immediate-revocation guarantee.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Include count of items
         */
        @jakarta.annotation.Nullable
        public Boolean count;
        /**
         * Expand related entities
         */
        @jakarta.annotation.Nullable
        public String[] expand;
        /**
         * Filter items by property values
         */
        @jakarta.annotation.Nullable
        public String filter;
        /**
         * Order items by property values
         */
        @jakarta.annotation.Nullable
        public String[] orderby;
        /**
         * Search items by search phrases
         */
        @jakarta.annotation.Nullable
        public String search;
        /**
         * Select properties to be returned
         */
        @jakarta.annotation.Nullable
        public String[] select;
        /**
         * Skip the first n items
         */
        @jakarta.annotation.Nullable
        public Integer skip;
        /**
         * Show only the first n items
         */
        @jakarta.annotation.Nullable
        public Integer top;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("%24count", count);
            allQueryParams.put("%24filter", filter);
            allQueryParams.put("%24search", search);
            allQueryParams.put("%24skip", skip);
            allQueryParams.put("%24top", top);
            allQueryParams.put("%24expand", expand);
            allQueryParams.put("%24orderby", orderby);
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
}
