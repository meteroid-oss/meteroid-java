// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreatePlanEntitlement;
import com.meteroid.models.Entitlement;
import com.meteroid.models.Order;
import com.meteroid.models.PlanEntitlementList;
import com.meteroid.models.UpdatePlanEntitlement;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code plans.entitlements} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class PlansEntitlements {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PlansEntitlements(MeteroidHttpClient client) {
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
     * List a plan's entitlements for all versions
     *
     * <p>The open rows of the plan itself, which apply to every version, newest first unless <code>
     * order=asc</code>. A version's own rows read in the version (<code>GET /plans/{id_or_code}
     * </code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansEntitlementsListPage list(final String idOrCode) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansEntitlementsListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansEntitlementsListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansEntitlementsListPage list(
            final String idOrCode,
            final PlansEntitlementsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(idOrCode, options, requestOptions).send(),
                idOrCode,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<PlanEntitlementList> exchangeList(
            final String idOrCode,
            final PlansEntitlementsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("entitlements");
        String value1 = options.feature().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("feature", value1);
        }
        Integer value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.after().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("after", value3);
        }
        Order value4 = options.order().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(PlanEntitlementList.class);
    }

    private PlansEntitlementsListPage pageOfList(
            PlanEntitlementList response,
            final String idOrCode,
            final PlansEntitlementsListOptions options,
            final RequestOptions requestOptions) {
        List<Entitlement> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new PlansEntitlementsListPage(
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

    static List<Entitlement> itemsOfList(PlanEntitlementList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            PlanEntitlementList response, List<Entitlement> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public Entitlement create(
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
     * @return the response body
     */
    public Entitlement create(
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
     * @return the response body
     */
    public Entitlement create(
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
     * @return the response body
     */
    public Entitlement create(
            final String idOrCode,
            final CreatePlanEntitlement createPlanEntitlement,
            final PlansEntitlementsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(idOrCode, createPlanEntitlement, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Entitlement> exchangeCreate(
            final String idOrCode,
            final CreatePlanEntitlement createPlanEntitlement,
            final PlansEntitlementsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createPlanEntitlement, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("entitlements")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createPlanEntitlement)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Entitlement.class);
    }

    /**
     * Get a plan's entitlement for all versions
     *
     * <p>One of the plan's open rows, by id; a revoked one is <code>404</code>, its history kept (
     * <code>GET /entitlements/{id}/history</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Entitlement retrieve(final String idOrCode, final String id) {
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
     * @return the response body
     */
    public Entitlement retrieve(
            final String idOrCode, final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Entitlement> exchangeRetrieve(
            final String idOrCode, final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("entitlements")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("GET", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Entitlement.class);
    }

    /**
     * Revoke a plan's entitlement for all versions
     *
     * <p>The row stops applying now, on every version; its history is kept (<code>
     * GET /entitlements/{id}/history</code>). Revoking it again answers <code>204</code> too.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param id the {@code id} path parameter
     */
    public void delete(final String idOrCode, final String id) {
        delete(idOrCode, id, RequestOptions.none());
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
     */
    public void delete(
            final String idOrCode, final String id, final RequestOptions requestOptions) {
        exchangeDelete(idOrCode, id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Void> exchangeDelete(
            final String idOrCode, final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("entitlements")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("DELETE", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returningNothing();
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
     * @return the response body
     */
    public Entitlement update(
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
     * @return the response body
     */
    public Entitlement update(
            final String idOrCode,
            final String id,
            final UpdatePlanEntitlement updatePlanEntitlement,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, id, updatePlanEntitlement, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Entitlement> exchangeUpdate(
            final String idOrCode,
            final String id,
            final UpdatePlanEntitlement updatePlanEntitlement,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updatePlanEntitlement, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("entitlements")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PATCH", url)
                .json(updatePlanEntitlement)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Entitlement.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<PlansEntitlementsListPage> list(final String idOrCode) {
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
         * @return the status, headers and page
         */
        public ApiResponse<PlansEntitlementsListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<PlansEntitlementsListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<PlansEntitlementsListPage> list(
                final String idOrCode,
                final PlansEntitlementsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<PlanEntitlementList> response =
                    exchangeList(idOrCode, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), idOrCode, options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> create(
                final String idOrCode,
                final CreatePlanEntitlement createPlanEntitlement,
                final PlansEntitlementsCreateOptions options,
                final RequestOptions requestOptions) {
            return PlansEntitlements.this
                    .exchangeCreate(idOrCode, createPlanEntitlement, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a plan's entitlement for all versions
         *
         * <p>One of the plan's open rows, by id; a revoked one is <code>404</code>, its history
         * kept (<code>GET /entitlements/{id}/history</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> retrieve(final String idOrCode, final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> retrieve(
                final String idOrCode, final String id, final RequestOptions requestOptions) {
            return PlansEntitlements.this.exchangeRetrieve(idOrCode, id, requestOptions).sendRaw();
        }

        /**
         * Revoke a plan's entitlement for all versions
         *
         * <p>The row stops applying now, on every version; its history is kept (<code>
         * GET /entitlements/{id}/history</code>). Revoking it again answers <code>204</code> too.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final String idOrCode, final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final String idOrCode, final String id, final RequestOptions requestOptions) {
            return PlansEntitlements.this.exchangeDelete(idOrCode, id, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> update(
                final String idOrCode,
                final String id,
                final UpdatePlanEntitlement updatePlanEntitlement,
                final RequestOptions requestOptions) {
            return PlansEntitlements.this
                    .exchangeUpdate(idOrCode, id, updatePlanEntitlement, requestOptions)
                    .sendRaw();
        }
    }
}
