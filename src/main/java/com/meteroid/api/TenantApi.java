// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.models.Tenant;
import com.meteroid.models.UpdateTenant;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code tenant_api} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class TenantApi {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public TenantApi(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * Get the tenant
     *
     * <p>The tenant the credentials act on: its environment, reporting currency and the currencies
     * it bills in.
     *
     * @return the response body
     */
    public Tenant retrieve() {
        return retrieve(RequestOptions.none());
    }

    /**
     * Get the tenant
     *
     * <p>The tenant the credentials act on: its environment, reporting currency and the currencies
     * it bills in.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Tenant retrieve(final RequestOptions requestOptions) {
        return exchangeRetrieve(requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Tenant> exchangeRetrieve(final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/tenant").build();
        return client.call("GET", url)
                .errors(com.meteroid.models.Problem.class, "400", "401", "403", "429", "500", "503")
                .options(requestOptions)
                .returning(Tenant.class);
    }

    /**
     * Update the tenant
     *
     * <p>A JSON merge patch: <code>available_currencies</code>, replaced whole. A customer in a new
     * currency can be created as soon as it is added.
     *
     * @param updateTenant the request body
     * @return the response body
     */
    public Tenant update(final UpdateTenant updateTenant) {
        return update(updateTenant, RequestOptions.none());
    }

    /**
     * Update the tenant
     *
     * <p>A JSON merge patch: <code>available_currencies</code>, replaced whole. A customer in a new
     * currency can be created as soon as it is added.
     *
     * @param updateTenant the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Tenant update(final UpdateTenant updateTenant, final RequestOptions requestOptions) {
        return exchangeUpdate(updateTenant, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Tenant> exchangeUpdate(
            final UpdateTenant updateTenant, final RequestOptions requestOptions) {
        Objects.requireNonNull(updateTenant, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/tenant").build();
        return client.call("PATCH", url)
                .json(updateTenant)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Tenant.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get the tenant
         *
         * <p>The tenant the credentials act on: its environment, reporting currency and the
         * currencies it bills in.
         *
         * @return the status, headers and body
         */
        public ApiResponse<Tenant> retrieve() {
            return retrieve(RequestOptions.none());
        }

        /**
         * Get the tenant
         *
         * <p>The tenant the credentials act on: its environment, reporting currency and the
         * currencies it bills in.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Tenant> retrieve(final RequestOptions requestOptions) {
            return TenantApi.this.exchangeRetrieve(requestOptions).sendRaw();
        }

        /**
         * Update the tenant
         *
         * <p>A JSON merge patch: <code>available_currencies</code>, replaced whole. A customer in a
         * new currency can be created as soon as it is added.
         *
         * @param updateTenant the request body
         * @return the status, headers and body
         */
        public ApiResponse<Tenant> update(final UpdateTenant updateTenant) {
            return update(updateTenant, RequestOptions.none());
        }

        /**
         * Update the tenant
         *
         * <p>A JSON merge patch: <code>available_currencies</code>, replaced whole. A customer in a
         * new currency can be created as soon as it is added.
         *
         * @param updateTenant the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Tenant> update(
                final UpdateTenant updateTenant, final RequestOptions requestOptions) {
            return TenantApi.this.exchangeUpdate(updateTenant, requestOptions).sendRaw();
        }
    }
}
