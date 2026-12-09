// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.Tenant;
import com.meteroid.models.UpdateTenant;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code tenant_api} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class TenantApiAsync {
    private final TenantApi sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public TenantApiAsync(TenantApi sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<Tenant> retrieve() {
        return retrieve(RequestOptions.none());
    }

    /**
     * Get the tenant
     *
     * <p>The tenant the credentials act on: its environment, reporting currency and the currencies
     * it bills in.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Tenant> retrieve(final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(requestOptions).sendAsync();
    }

    /**
     * Update the tenant
     *
     * <p>A JSON merge patch: <code>available_currencies</code>, replaced whole. A customer in a new
     * currency can be created as soon as it is added.
     *
     * @param updateTenant the request body
     * @return the response body, once received
     */
    public CompletableFuture<Tenant> update(final UpdateTenant updateTenant) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Tenant> update(
            final UpdateTenant updateTenant, final RequestOptions requestOptions) {
        return sync.exchangeUpdate(updateTenant, requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Tenant>> retrieve() {
            return retrieve(RequestOptions.none());
        }

        /**
         * Get the tenant
         *
         * <p>The tenant the credentials act on: its environment, reporting currency and the
         * currencies it bills in.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Tenant>> retrieve(
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(requestOptions).sendRawAsync();
        }

        /**
         * Update the tenant
         *
         * <p>A JSON merge patch: <code>available_currencies</code>, replaced whole. A customer in a
         * new currency can be created as soon as it is added.
         *
         * @param updateTenant the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Tenant>> update(final UpdateTenant updateTenant) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Tenant>> update(
                final UpdateTenant updateTenant, final RequestOptions requestOptions) {
            return sync.exchangeUpdate(updateTenant, requestOptions).sendRawAsync();
        }
    }
}
