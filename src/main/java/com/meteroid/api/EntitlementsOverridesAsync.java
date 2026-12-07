// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateEntitlementOverride;
import com.meteroid.models.Entitlement;
import com.meteroid.models.EntitlementOverrideList;
import com.meteroid.models.UpdateEntitlementOverride;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code entitlements.overrides} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class EntitlementsOverridesAsync {
    private final EntitlementsOverrides sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public EntitlementsOverridesAsync(EntitlementsOverrides sync) {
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
     * List a customer's overrides
     *
     * <p>The open rows on the customer and on its stored resources, newest first unless <code>
     * order=asc</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<EntitlementsOverridesListAsyncPage> list(final String idOrExternalId) {
        return list(idOrExternalId, EntitlementsOverridesListOptions.none(), RequestOptions.none());
    }

    /**
     * List a customer's overrides
     *
     * <p>The open rows on the customer and on its stored resources, newest first unless <code>
     * order=asc</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<EntitlementsOverridesListAsyncPage> list(
            final String idOrExternalId, final EntitlementsOverridesListOptions options) {
        return list(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List a customer's overrides
     *
     * <p>The open rows on the customer and on its stored resources, newest first unless <code>
     * order=asc</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<EntitlementsOverridesListAsyncPage> list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return list(idOrExternalId, EntitlementsOverridesListOptions.none(), requestOptions);
    }

    /**
     * List a customer's overrides
     *
     * <p>The open rows on the customer and on its stored resources, newest first unless <code>
     * order=asc</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<EntitlementsOverridesListAsyncPage> list(
            final String idOrExternalId,
            final EntitlementsOverridesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(idOrExternalId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, idOrExternalId, options, requestOptions));
    }

    private EntitlementsOverridesListAsyncPage pageOfList(
            EntitlementOverrideList response,
            final String idOrExternalId,
            final EntitlementsOverridesListOptions options,
            final RequestOptions requestOptions) {
        List<Entitlement> items = EntitlementsOverrides.itemsOfList(response);
        String next =
                EntitlementsOverrides.nextOfList(response, items, options.after().orElse(null));
        return new EntitlementsOverridesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        idOrExternalId,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * Create a customer's override
     *
     * <p>A row on the customer, or with <code>resource</code> for one of its stored resources only.
     * <code>effect</code> is <code>raise_to</code> by default: the customer gets at least this
     * value, and a plan granting more still wins. <code>set</code> replaces what the plans give;
     * <code>cap_at</code> limits it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createEntitlementOverride the request body
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> create(
            final String idOrExternalId,
            final CreateEntitlementOverride createEntitlementOverride) {
        return create(
                idOrExternalId,
                createEntitlementOverride,
                EntitlementsOverridesCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a customer's override
     *
     * <p>A row on the customer, or with <code>resource</code> for one of its stored resources only.
     * <code>effect</code> is <code>raise_to</code> by default: the customer gets at least this
     * value, and a plan granting more still wins. <code>set</code> replaces what the plans give;
     * <code>cap_at</code> limits it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createEntitlementOverride the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> create(
            final String idOrExternalId,
            final CreateEntitlementOverride createEntitlementOverride,
            final EntitlementsOverridesCreateOptions options) {
        return create(idOrExternalId, createEntitlementOverride, options, RequestOptions.none());
    }

    /**
     * Create a customer's override
     *
     * <p>A row on the customer, or with <code>resource</code> for one of its stored resources only.
     * <code>effect</code> is <code>raise_to</code> by default: the customer gets at least this
     * value, and a plan granting more still wins. <code>set</code> replaces what the plans give;
     * <code>cap_at</code> limits it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createEntitlementOverride the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> create(
            final String idOrExternalId,
            final CreateEntitlementOverride createEntitlementOverride,
            final RequestOptions requestOptions) {
        return create(
                idOrExternalId,
                createEntitlementOverride,
                EntitlementsOverridesCreateOptions.none(),
                requestOptions);
    }

    /**
     * Create a customer's override
     *
     * <p>A row on the customer, or with <code>resource</code> for one of its stored resources only.
     * <code>effect</code> is <code>raise_to</code> by default: the customer gets at least this
     * value, and a plan granting more still wins. <code>set</code> replaces what the plans give;
     * <code>cap_at</code> limits it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createEntitlementOverride the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> create(
            final String idOrExternalId,
            final CreateEntitlementOverride createEntitlementOverride,
            final EntitlementsOverridesCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        idOrExternalId, createEntitlementOverride, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get a customer's override
     *
     * <p>One of the customer's open override rows, by id; a revoked one is <code>404</code>, its
     * history kept (<code>GET /entitlements/{id}/history</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> retrieve(final String idOrExternalId, final String id) {
        return retrieve(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Get a customer's override
     *
     * <p>One of the customer's open override rows, by id; a revoked one is <code>404</code>, its
     * history kept (<code>GET /entitlements/{id}/history</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> retrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, id, requestOptions).sendAsync();
    }

    /**
     * Revoke a customer's override
     *
     * <p>The row stops applying now; its history is kept (<code>GET /entitlements/{id}/history
     * </code>). Revoking it again answers <code>204</code> too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final String idOrExternalId, final String id) {
        return delete(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Revoke a customer's override
     *
     * <p>The row stops applying now; its history is kept (<code>GET /entitlements/{id}/history
     * </code>). Revoking it again answers <code>204</code> too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return sync.exchangeDelete(idOrExternalId, id, requestOptions).sendAsync();
    }

    /**
     * Update a customer's override
     *
     * <p>A merge patch: the row is revoked and its successor written under the same id, its history
     * kept. A concurrent edit of the same row is <code>409</code>: read it again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateEntitlementOverride the request body
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> update(
            final String idOrExternalId,
            final String id,
            final UpdateEntitlementOverride updateEntitlementOverride) {
        return update(idOrExternalId, id, updateEntitlementOverride, RequestOptions.none());
    }

    /**
     * Update a customer's override
     *
     * <p>A merge patch: the row is revoked and its successor written under the same id, its history
     * kept. A concurrent edit of the same row is <code>409</code>: read it again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateEntitlementOverride the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> update(
            final String idOrExternalId,
            final String id,
            final UpdateEntitlementOverride updateEntitlementOverride,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrExternalId, id, updateEntitlementOverride, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's overrides
         *
         * <p>The open rows on the customer and on its stored resources, newest first unless <code>
         * order=asc</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<EntitlementsOverridesListAsyncPage>> list(
                final String idOrExternalId) {
            return list(
                    idOrExternalId, EntitlementsOverridesListOptions.none(), RequestOptions.none());
        }

        /**
         * List a customer's overrides
         *
         * <p>The open rows on the customer and on its stored resources, newest first unless <code>
         * order=asc</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<EntitlementsOverridesListAsyncPage>> list(
                final String idOrExternalId, final EntitlementsOverridesListOptions options) {
            return list(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List a customer's overrides
         *
         * <p>The open rows on the customer and on its stored resources, newest first unless <code>
         * order=asc</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<EntitlementsOverridesListAsyncPage>> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return list(idOrExternalId, EntitlementsOverridesListOptions.none(), requestOptions);
        }

        /**
         * List a customer's overrides
         *
         * <p>The open rows on the customer and on its stored resources, newest first unless <code>
         * order=asc</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<EntitlementsOverridesListAsyncPage>> list(
                final String idOrExternalId,
                final EntitlementsOverridesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(idOrExternalId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    idOrExternalId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Create a customer's override
         *
         * <p>A row on the customer, or with <code>resource</code> for one of its stored resources
         * only. <code>effect</code> is <code>raise_to</code> by default: the customer gets at least
         * this value, and a plan granting more still wins. <code>set</code> replaces what the plans
         * give; <code>cap_at</code> limits it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createEntitlementOverride the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> create(
                final String idOrExternalId,
                final CreateEntitlementOverride createEntitlementOverride) {
            return create(
                    idOrExternalId,
                    createEntitlementOverride,
                    EntitlementsOverridesCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a customer's override
         *
         * <p>A row on the customer, or with <code>resource</code> for one of its stored resources
         * only. <code>effect</code> is <code>raise_to</code> by default: the customer gets at least
         * this value, and a plan granting more still wins. <code>set</code> replaces what the plans
         * give; <code>cap_at</code> limits it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createEntitlementOverride the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> create(
                final String idOrExternalId,
                final CreateEntitlementOverride createEntitlementOverride,
                final EntitlementsOverridesCreateOptions options) {
            return create(
                    idOrExternalId, createEntitlementOverride, options, RequestOptions.none());
        }

        /**
         * Create a customer's override
         *
         * <p>A row on the customer, or with <code>resource</code> for one of its stored resources
         * only. <code>effect</code> is <code>raise_to</code> by default: the customer gets at least
         * this value, and a plan granting more still wins. <code>set</code> replaces what the plans
         * give; <code>cap_at</code> limits it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createEntitlementOverride the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> create(
                final String idOrExternalId,
                final CreateEntitlementOverride createEntitlementOverride,
                final RequestOptions requestOptions) {
            return create(
                    idOrExternalId,
                    createEntitlementOverride,
                    EntitlementsOverridesCreateOptions.none(),
                    requestOptions);
        }

        /**
         * Create a customer's override
         *
         * <p>A row on the customer, or with <code>resource</code> for one of its stored resources
         * only. <code>effect</code> is <code>raise_to</code> by default: the customer gets at least
         * this value, and a plan granting more still wins. <code>set</code> replaces what the plans
         * give; <code>cap_at</code> limits it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createEntitlementOverride the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> create(
                final String idOrExternalId,
                final CreateEntitlementOverride createEntitlementOverride,
                final EntitlementsOverridesCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            idOrExternalId, createEntitlementOverride, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a customer's override
         *
         * <p>One of the customer's open override rows, by id; a revoked one is <code>404</code>,
         * its history kept (<code>GET /entitlements/{id}/history</code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> retrieve(
                final String idOrExternalId, final String id) {
            return retrieve(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Get a customer's override
         *
         * <p>One of the customer's open override rows, by id; a revoked one is <code>404</code>,
         * its history kept (<code>GET /entitlements/{id}/history</code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> retrieve(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, id, requestOptions).sendRawAsync();
        }

        /**
         * Revoke a customer's override
         *
         * <p>The row stops applying now; its history is kept (<code>GET /entitlements/{id}/history
         * </code>). Revoking it again answers <code>204</code> too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String idOrExternalId, final String id) {
            return delete(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Revoke a customer's override
         *
         * <p>The row stops applying now; its history is kept (<code>GET /entitlements/{id}/history
         * </code>). Revoking it again answers <code>204</code> too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return sync.exchangeDelete(idOrExternalId, id, requestOptions).sendRawAsync();
        }

        /**
         * Update a customer's override
         *
         * <p>A merge patch: the row is revoked and its successor written under the same id, its
         * history kept. A concurrent edit of the same row is <code>409</code>: read it again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param updateEntitlementOverride the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> update(
                final String idOrExternalId,
                final String id,
                final UpdateEntitlementOverride updateEntitlementOverride) {
            return update(idOrExternalId, id, updateEntitlementOverride, RequestOptions.none());
        }

        /**
         * Update a customer's override
         *
         * <p>A merge patch: the row is revoked and its successor written under the same id, its
         * history kept. A concurrent edit of the same row is <code>409</code>: read it again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param updateEntitlementOverride the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> update(
                final String idOrExternalId,
                final String id,
                final UpdateEntitlementOverride updateEntitlementOverride,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            idOrExternalId, id, updateEntitlementOverride, requestOptions)
                    .sendRawAsync();
        }
    }
}
