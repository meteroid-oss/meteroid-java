// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreatePlanEntitlement;
import com.meteroid.models.Entitlement;
import com.meteroid.models.PlanEntitlementList;
import com.meteroid.models.UpdatePlanEntitlement;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code plans.entitlements} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PlansEntitlementsAsync {
    private final PlansEntitlements sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PlansEntitlementsAsync(PlansEntitlements sync) {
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
     * List a plan's entitlements for all versions
     *
     * <p>The open rows of the plan itself, which apply to every version, newest first unless <code>
     * order=asc</code>. A version's own rows read in the version (<code>GET /plans/{id_or_code}
     * </code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the page, once received
     */
    public CompletableFuture<PlansEntitlementsListAsyncPage> list(final String idOrCode) {
        return list(idOrCode, PlansEntitlementsListOptions.none(), RequestOptions.none());
    }

    /**
     * List a plan's entitlements for all versions
     *
     * <p>The open rows of the plan itself, which apply to every version, newest first unless <code>
     * order=asc</code>. A version's own rows read in the version (<code>GET /plans/{id_or_code}
     * </code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<PlansEntitlementsListAsyncPage> list(
            final String idOrCode, final PlansEntitlementsListOptions options) {
        return list(idOrCode, options, RequestOptions.none());
    }

    /**
     * List a plan's entitlements for all versions
     *
     * <p>The open rows of the plan itself, which apply to every version, newest first unless <code>
     * order=asc</code>. A version's own rows read in the version (<code>GET /plans/{id_or_code}
     * </code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<PlansEntitlementsListAsyncPage> list(
            final String idOrCode, final RequestOptions requestOptions) {
        return list(idOrCode, PlansEntitlementsListOptions.none(), requestOptions);
    }

    /**
     * List a plan's entitlements for all versions
     *
     * <p>The open rows of the plan itself, which apply to every version, newest first unless <code>
     * order=asc</code>. A version's own rows read in the version (<code>GET /plans/{id_or_code}
     * </code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<PlansEntitlementsListAsyncPage> list(
            final String idOrCode,
            final PlansEntitlementsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(idOrCode, options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, idOrCode, options, requestOptions));
    }

    private PlansEntitlementsListAsyncPage pageOfList(
            PlanEntitlementList response,
            final String idOrCode,
            final PlansEntitlementsListOptions options,
            final RequestOptions requestOptions) {
        List<Entitlement> items = PlansEntitlements.itemsOfList(response);
        String next = PlansEntitlements.nextOfList(response, items, options.after().orElse(null));
        return new PlansEntitlementsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        idOrCode,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * Create a plan's entitlement for all versions
     *
     * <p>A row of the plan itself: it applies at once to every version, published ones included,
     * and to the subscriptions on them, without a new version. A version's own row of the feature
     * wins over it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param createPlanEntitlement the request body
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> create(
            final String idOrCode, final CreatePlanEntitlement createPlanEntitlement) {
        return create(
                idOrCode,
                createPlanEntitlement,
                PlansEntitlementsCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a plan's entitlement for all versions
     *
     * <p>A row of the plan itself: it applies at once to every version, published ones included,
     * and to the subscriptions on them, without a new version. A version's own row of the feature
     * wins over it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param createPlanEntitlement the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> create(
            final String idOrCode,
            final CreatePlanEntitlement createPlanEntitlement,
            final PlansEntitlementsCreateOptions options) {
        return create(idOrCode, createPlanEntitlement, options, RequestOptions.none());
    }

    /**
     * Create a plan's entitlement for all versions
     *
     * <p>A row of the plan itself: it applies at once to every version, published ones included,
     * and to the subscriptions on them, without a new version. A version's own row of the feature
     * wins over it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param createPlanEntitlement the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> create(
            final String idOrCode,
            final CreatePlanEntitlement createPlanEntitlement,
            final RequestOptions requestOptions) {
        return create(
                idOrCode,
                createPlanEntitlement,
                PlansEntitlementsCreateOptions.none(),
                requestOptions);
    }

    /**
     * Create a plan's entitlement for all versions
     *
     * <p>A row of the plan itself: it applies at once to every version, published ones included,
     * and to the subscriptions on them, without a new version. A version's own row of the feature
     * wins over it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param createPlanEntitlement the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> create(
            final String idOrCode,
            final CreatePlanEntitlement createPlanEntitlement,
            final PlansEntitlementsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(idOrCode, createPlanEntitlement, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get a plan's entitlement for all versions
     *
     * <p>One of the plan's open rows, by id; a revoked one is <code>404</code>, its history kept (
     * <code>GET /entitlements/{id}/history</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> retrieve(final String idOrCode, final String id) {
        return retrieve(idOrCode, id, RequestOptions.none());
    }

    /**
     * Get a plan's entitlement for all versions
     *
     * <p>One of the plan's open rows, by id; a revoked one is <code>404</code>, its history kept (
     * <code>GET /entitlements/{id}/history</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> retrieve(
            final String idOrCode, final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, id, requestOptions).sendAsync();
    }

    /**
     * Revoke a plan's entitlement for all versions
     *
     * <p>The row stops applying now, on every version; its history is kept (<code>
     * GET /entitlements/{id}/history</code>). Revoking it again answers <code>204</code> too.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final String idOrCode, final String id) {
        return delete(idOrCode, id, RequestOptions.none());
    }

    /**
     * Revoke a plan's entitlement for all versions
     *
     * <p>The row stops applying now, on every version; its history is kept (<code>
     * GET /entitlements/{id}/history</code>). Revoking it again answers <code>204</code> too.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final String idOrCode, final String id, final RequestOptions requestOptions) {
        return sync.exchangeDelete(idOrCode, id, requestOptions).sendAsync();
    }

    /**
     * Update a plan's entitlement for all versions
     *
     * <p>A merge patch: the row is revoked and its successor written under the same id, its history
     * kept. A concurrent edit of the same row is <code>409</code>: read it again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param id the {@code id} path parameter
     * @param updatePlanEntitlement the request body
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> update(
            final String idOrCode,
            final String id,
            final UpdatePlanEntitlement updatePlanEntitlement) {
        return update(idOrCode, id, updatePlanEntitlement, RequestOptions.none());
    }

    /**
     * Update a plan's entitlement for all versions
     *
     * <p>A merge patch: the row is revoked and its successor written under the same id, its history
     * kept. A concurrent edit of the same row is <code>409</code>: read it again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param id the {@code id} path parameter
     * @param updatePlanEntitlement the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> update(
            final String idOrCode,
            final String id,
            final UpdatePlanEntitlement updatePlanEntitlement,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, id, updatePlanEntitlement, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a plan's entitlements for all versions
         *
         * <p>The open rows of the plan itself, which apply to every version, newest first unless
         * <code>order=asc</code>. A version's own rows read in the version (<code>
         * GET /plans/{id_or_code}</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansEntitlementsListAsyncPage>> list(
                final String idOrCode) {
            return list(idOrCode, PlansEntitlementsListOptions.none(), RequestOptions.none());
        }

        /**
         * List a plan's entitlements for all versions
         *
         * <p>The open rows of the plan itself, which apply to every version, newest first unless
         * <code>order=asc</code>. A version's own rows read in the version (<code>
         * GET /plans/{id_or_code}</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansEntitlementsListAsyncPage>> list(
                final String idOrCode, final PlansEntitlementsListOptions options) {
            return list(idOrCode, options, RequestOptions.none());
        }

        /**
         * List a plan's entitlements for all versions
         *
         * <p>The open rows of the plan itself, which apply to every version, newest first unless
         * <code>order=asc</code>. A version's own rows read in the version (<code>
         * GET /plans/{id_or_code}</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansEntitlementsListAsyncPage>> list(
                final String idOrCode, final RequestOptions requestOptions) {
            return list(idOrCode, PlansEntitlementsListOptions.none(), requestOptions);
        }

        /**
         * List a plan's entitlements for all versions
         *
         * <p>The open rows of the plan itself, which apply to every version, newest first unless
         * <code>order=asc</code>. A version's own rows read in the version (<code>
         * GET /plans/{id_or_code}</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansEntitlementsListAsyncPage>> list(
                final String idOrCode,
                final PlansEntitlementsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(idOrCode, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    idOrCode,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Create a plan's entitlement for all versions
         *
         * <p>A row of the plan itself: it applies at once to every version, published ones
         * included, and to the subscriptions on them, without a new version. A version's own row of
         * the feature wins over it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param createPlanEntitlement the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> create(
                final String idOrCode, final CreatePlanEntitlement createPlanEntitlement) {
            return create(
                    idOrCode,
                    createPlanEntitlement,
                    PlansEntitlementsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a plan's entitlement for all versions
         *
         * <p>A row of the plan itself: it applies at once to every version, published ones
         * included, and to the subscriptions on them, without a new version. A version's own row of
         * the feature wins over it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param createPlanEntitlement the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> create(
                final String idOrCode,
                final CreatePlanEntitlement createPlanEntitlement,
                final PlansEntitlementsCreateOptions options) {
            return create(idOrCode, createPlanEntitlement, options, RequestOptions.none());
        }

        /**
         * Create a plan's entitlement for all versions
         *
         * <p>A row of the plan itself: it applies at once to every version, published ones
         * included, and to the subscriptions on them, without a new version. A version's own row of
         * the feature wins over it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param createPlanEntitlement the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> create(
                final String idOrCode,
                final CreatePlanEntitlement createPlanEntitlement,
                final RequestOptions requestOptions) {
            return create(
                    idOrCode,
                    createPlanEntitlement,
                    PlansEntitlementsCreateOptions.none(),
                    requestOptions);
        }

        /**
         * Create a plan's entitlement for all versions
         *
         * <p>A row of the plan itself: it applies at once to every version, published ones
         * included, and to the subscriptions on them, without a new version. A version's own row of
         * the feature wins over it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param createPlanEntitlement the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> create(
                final String idOrCode,
                final CreatePlanEntitlement createPlanEntitlement,
                final PlansEntitlementsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(idOrCode, createPlanEntitlement, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a plan's entitlement for all versions
         *
         * <p>One of the plan's open rows, by id; a revoked one is <code>404</code>, its history
         * kept (<code>GET /entitlements/{id}/history</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> retrieve(
                final String idOrCode, final String id) {
            return retrieve(idOrCode, id, RequestOptions.none());
        }

        /**
         * Get a plan's entitlement for all versions
         *
         * <p>One of the plan's open rows, by id; a revoked one is <code>404</code>, its history
         * kept (<code>GET /entitlements/{id}/history</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> retrieve(
                final String idOrCode, final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, id, requestOptions).sendRawAsync();
        }

        /**
         * Revoke a plan's entitlement for all versions
         *
         * <p>The row stops applying now, on every version; its history is kept (<code>
         * GET /entitlements/{id}/history</code>). Revoking it again answers <code>204</code> too.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final String idOrCode, final String id) {
            return delete(idOrCode, id, RequestOptions.none());
        }

        /**
         * Revoke a plan's entitlement for all versions
         *
         * <p>The row stops applying now, on every version; its history is kept (<code>
         * GET /entitlements/{id}/history</code>). Revoking it again answers <code>204</code> too.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String idOrCode, final String id, final RequestOptions requestOptions) {
            return sync.exchangeDelete(idOrCode, id, requestOptions).sendRawAsync();
        }

        /**
         * Update a plan's entitlement for all versions
         *
         * <p>A merge patch: the row is revoked and its successor written under the same id, its
         * history kept. A concurrent edit of the same row is <code>409</code>: read it again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param id the {@code id} path parameter
         * @param updatePlanEntitlement the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> update(
                final String idOrCode,
                final String id,
                final UpdatePlanEntitlement updatePlanEntitlement) {
            return update(idOrCode, id, updatePlanEntitlement, RequestOptions.none());
        }

        /**
         * Update a plan's entitlement for all versions
         *
         * <p>A merge patch: the row is revoked and its successor written under the same id, its
         * history kept. A concurrent edit of the same row is <code>409</code>: read it again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param id the {@code id} path parameter
         * @param updatePlanEntitlement the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> update(
                final String idOrCode,
                final String id,
                final UpdatePlanEntitlement updatePlanEntitlement,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, id, updatePlanEntitlement, requestOptions)
                    .sendRawAsync();
        }
    }
}
