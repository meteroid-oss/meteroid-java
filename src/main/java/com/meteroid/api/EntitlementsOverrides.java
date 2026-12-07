// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateEntitlementOverride;
import com.meteroid.models.Entitlement;
import com.meteroid.models.EntitlementOverrideList;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateEntitlementOverride;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code entitlements.overrides} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class EntitlementsOverrides {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public EntitlementsOverrides(MeteroidHttpClient client) {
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
     * List a customer's overrides
     *
     * <p>The open rows on the customer and on its stored resources, newest first unless <code>
     * order=asc</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public EntitlementsOverridesListPage list(final String idOrExternalId) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public EntitlementsOverridesListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public EntitlementsOverridesListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public EntitlementsOverridesListPage list(
            final String idOrExternalId,
            final EntitlementsOverridesListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(idOrExternalId, options, requestOptions).send(),
                idOrExternalId,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<EntitlementOverrideList> exchangeList(
            final String idOrExternalId,
            final EntitlementsOverridesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlement-overrides");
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
                .returning(EntitlementOverrideList.class);
    }

    private EntitlementsOverridesListPage pageOfList(
            EntitlementOverrideList response,
            final String idOrExternalId,
            final EntitlementsOverridesListOptions options,
            final RequestOptions requestOptions) {
        List<Entitlement> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new EntitlementsOverridesListPage(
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

    static List<Entitlement> itemsOfList(EntitlementOverrideList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            EntitlementOverrideList response, List<Entitlement> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public Entitlement create(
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
     * @return the response body
     */
    public Entitlement create(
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
     * @return the response body
     */
    public Entitlement create(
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
     * @return the response body
     */
    public Entitlement create(
            final String idOrExternalId,
            final CreateEntitlementOverride createEntitlementOverride,
            final EntitlementsOverridesCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(idOrExternalId, createEntitlementOverride, options, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<Entitlement> exchangeCreate(
            final String idOrExternalId,
            final CreateEntitlementOverride createEntitlementOverride,
            final EntitlementsOverridesCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createEntitlementOverride, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlement-overrides")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createEntitlementOverride)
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
     * Get a customer's override
     *
     * <p>One of the customer's open override rows, by id; a revoked one is <code>404</code>, its
     * history kept (<code>GET /entitlements/{id}/history</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Entitlement retrieve(final String idOrExternalId, final String id) {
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
     * @return the response body
     */
    public Entitlement retrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Entitlement> exchangeRetrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlement-overrides")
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
     * Revoke a customer's override
     *
     * <p>The row stops applying now; its history is kept (<code>GET /entitlements/{id}/history
     * </code>). Revoking it again answers <code>204</code> too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     */
    public void delete(final String idOrExternalId, final String id) {
        delete(idOrExternalId, id, RequestOptions.none());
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
     */
    public void delete(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        exchangeDelete(idOrExternalId, id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Void> exchangeDelete(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlement-overrides")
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
     * Update a customer's override
     *
     * <p>A merge patch: the row is revoked and its successor written under the same id, its history
     * kept. A concurrent edit of the same row is <code>409</code>: read it again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateEntitlementOverride the request body
     * @return the response body
     */
    public Entitlement update(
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
     * @return the response body
     */
    public Entitlement update(
            final String idOrExternalId,
            final String id,
            final UpdateEntitlementOverride updateEntitlementOverride,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrExternalId, id, updateEntitlementOverride, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Entitlement> exchangeUpdate(
            final String idOrExternalId,
            final String id,
            final UpdateEntitlementOverride updateEntitlementOverride,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateEntitlementOverride, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlement-overrides")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PATCH", url)
                .json(updateEntitlementOverride)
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
         * List a customer's overrides
         *
         * <p>The open rows on the customer and on its stored resources, newest first unless <code>
         * order=asc</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<EntitlementsOverridesListPage> list(final String idOrExternalId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<EntitlementsOverridesListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<EntitlementsOverridesListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<EntitlementsOverridesListPage> list(
                final String idOrExternalId,
                final EntitlementsOverridesListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<EntitlementOverrideList> response =
                    exchangeList(idOrExternalId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), idOrExternalId, options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> create(
                final String idOrExternalId,
                final CreateEntitlementOverride createEntitlementOverride,
                final EntitlementsOverridesCreateOptions options,
                final RequestOptions requestOptions) {
            return EntitlementsOverrides.this
                    .exchangeCreate(
                            idOrExternalId, createEntitlementOverride, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a customer's override
         *
         * <p>One of the customer's open override rows, by id; a revoked one is <code>404</code>,
         * its history kept (<code>GET /entitlements/{id}/history</code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> retrieve(final String idOrExternalId, final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> retrieve(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return EntitlementsOverrides.this
                    .exchangeRetrieve(idOrExternalId, id, requestOptions)
                    .sendRaw();
        }

        /**
         * Revoke a customer's override
         *
         * <p>The row stops applying now; its history is kept (<code>GET /entitlements/{id}/history
         * </code>). Revoking it again answers <code>204</code> too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final String idOrExternalId, final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return EntitlementsOverrides.this
                    .exchangeDelete(idOrExternalId, id, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> update(
                final String idOrExternalId,
                final String id,
                final UpdateEntitlementOverride updateEntitlementOverride,
                final RequestOptions requestOptions) {
            return EntitlementsOverrides.this
                    .exchangeUpdate(idOrExternalId, id, updateEntitlementOverride, requestOptions)
                    .sendRaw();
        }
    }
}
