// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateManagedQuantity;
import com.meteroid.models.ManagedQuantity;
import com.meteroid.models.ManagedQuantityList;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateManagedQuantity;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code managed_quantities} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ManagedQuantities {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedQuantities(MeteroidHttpClient client) {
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
     * List managed quantities
     *
     * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
     * cursor. Archived ones are left out unless <code>include_archived</code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public ManagedQuantitiesListPage list() {
        return list(ManagedQuantitiesListOptions.none(), RequestOptions.none());
    }

    /**
     * List managed quantities
     *
     * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
     * cursor. Archived ones are left out unless <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public ManagedQuantitiesListPage list(final ManagedQuantitiesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List managed quantities
     *
     * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
     * cursor. Archived ones are left out unless <code>include_archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ManagedQuantitiesListPage list(final RequestOptions requestOptions) {
        return list(ManagedQuantitiesListOptions.none(), requestOptions);
    }

    /**
     * List managed quantities
     *
     * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
     * cursor. Archived ones are left out unless <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ManagedQuantitiesListPage list(
            final ManagedQuantitiesListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<ManagedQuantityList> exchangeList(
            final ManagedQuantitiesListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/managed-quantities");
        Boolean value1 = options.includeArchived().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value1));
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
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ManagedQuantityList.class);
    }

    private ManagedQuantitiesListPage pageOfList(
            ManagedQuantityList response,
            final ManagedQuantitiesListOptions options,
            final RequestOptions requestOptions) {
        List<ManagedQuantity> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new ManagedQuantitiesListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<ManagedQuantity> itemsOfList(ManagedQuantityList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            ManagedQuantityList response, List<ManagedQuantity> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a managed quantity
     *
     * <p>A count charges can bill per unit of (seats), its code chosen: charges and subscriptions
     * name it by it. Each subscription sets its own starting count.
     *
     * @param createManagedQuantity the request body
     * @return the response body
     */
    public ManagedQuantity create(final CreateManagedQuantity createManagedQuantity) {
        return create(
                createManagedQuantity,
                ManagedQuantitiesCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a managed quantity
     *
     * <p>A count charges can bill per unit of (seats), its code chosen: charges and subscriptions
     * name it by it. Each subscription sets its own starting count.
     *
     * @param createManagedQuantity the request body
     * @param options the optional parameters
     * @return the response body
     */
    public ManagedQuantity create(
            final CreateManagedQuantity createManagedQuantity,
            final ManagedQuantitiesCreateOptions options) {
        return create(createManagedQuantity, options, RequestOptions.none());
    }

    /**
     * Create a managed quantity
     *
     * <p>A count charges can bill per unit of (seats), its code chosen: charges and subscriptions
     * name it by it. Each subscription sets its own starting count.
     *
     * @param createManagedQuantity the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedQuantity create(
            final CreateManagedQuantity createManagedQuantity,
            final RequestOptions requestOptions) {
        return create(createManagedQuantity, ManagedQuantitiesCreateOptions.none(), requestOptions);
    }

    /**
     * Create a managed quantity
     *
     * <p>A count charges can bill per unit of (seats), its code chosen: charges and subscriptions
     * name it by it. Each subscription sets its own starting count.
     *
     * @param createManagedQuantity the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedQuantity create(
            final CreateManagedQuantity createManagedQuantity,
            final ManagedQuantitiesCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createManagedQuantity, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ManagedQuantity> exchangeCreate(
            final CreateManagedQuantity createManagedQuantity,
            final ManagedQuantitiesCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createManagedQuantity, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/managed-quantities").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createManagedQuantity)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ManagedQuantity.class);
    }

    /**
     * Get a managed quantity
     *
     * <p>By id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public ManagedQuantity retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a managed quantity
     *
     * <p>By id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedQuantity retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ManagedQuantity> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/managed-quantities")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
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
                .returning(ManagedQuantity.class);
    }

    /**
     * Update a managed quantity
     *
     * <p>A JSON merge patch of its name and when changes take effect; the code never changes. A new
     * <code>on_increase</code> or <code>on_decrease</code> applies to every subscription counting
     * it, from its next change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateManagedQuantity the request body
     * @return the response body
     */
    public ManagedQuantity update(
            final String idOrCode, final UpdateManagedQuantity updateManagedQuantity) {
        return update(idOrCode, updateManagedQuantity, RequestOptions.none());
    }

    /**
     * Update a managed quantity
     *
     * <p>A JSON merge patch of its name and when changes take effect; the code never changes. A new
     * <code>on_increase</code> or <code>on_decrease</code> applies to every subscription counting
     * it, from its next change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateManagedQuantity the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedQuantity update(
            final String idOrCode,
            final UpdateManagedQuantity updateManagedQuantity,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateManagedQuantity, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ManagedQuantity> exchangeUpdate(
            final String idOrCode,
            final UpdateManagedQuantity updateManagedQuantity,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateManagedQuantity, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/managed-quantities")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateManagedQuantity)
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
                .returning(ManagedQuantity.class);
    }

    /**
     * Archive a managed quantity
     *
     * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own charge
     * naming it is refused); the plans and subscriptions counting it keep billing, and a
     * subscription's count of it can still change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public ManagedQuantity archive(final String idOrCode) {
        return archive(idOrCode, ManagedQuantitiesArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a managed quantity
     *
     * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own charge
     * naming it is refused); the plans and subscriptions counting it keep billing, and a
     * subscription's count of it can still change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ManagedQuantity archive(
            final String idOrCode, final ManagedQuantitiesArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a managed quantity
     *
     * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own charge
     * naming it is refused); the plans and subscriptions counting it keep billing, and a
     * subscription's count of it can still change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedQuantity archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, ManagedQuantitiesArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a managed quantity
     *
     * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own charge
     * naming it is refused); the plans and subscriptions counting it keep billing, and a
     * subscription's count of it can still change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedQuantity archive(
            final String idOrCode,
            final ManagedQuantitiesArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ManagedQuantity> exchangeArchive(
            final String idOrCode,
            final ManagedQuantitiesArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/managed-quantities")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("archive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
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
                .returning(ManagedQuantity.class);
    }

    /**
     * Unarchive a managed quantity
     *
     * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public ManagedQuantity unarchive(final String idOrCode) {
        return unarchive(idOrCode, ManagedQuantitiesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a managed quantity
     *
     * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ManagedQuantity unarchive(
            final String idOrCode, final ManagedQuantitiesUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a managed quantity
     *
     * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedQuantity unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, ManagedQuantitiesUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a managed quantity
     *
     * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedQuantity unarchive(
            final String idOrCode,
            final ManagedQuantitiesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ManagedQuantity> exchangeUnarchive(
            final String idOrCode,
            final ManagedQuantitiesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/managed-quantities")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("unarchive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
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
                .returning(ManagedQuantity.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List managed quantities
         *
         * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @return the status, headers and page
         */
        public ApiResponse<ManagedQuantitiesListPage> list() {
            return list(ManagedQuantitiesListOptions.none(), RequestOptions.none());
        }

        /**
         * List managed quantities
         *
         * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<ManagedQuantitiesListPage> list(
                final ManagedQuantitiesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List managed quantities
         *
         * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ManagedQuantitiesListPage> list(final RequestOptions requestOptions) {
            return list(ManagedQuantitiesListOptions.none(), requestOptions);
        }

        /**
         * List managed quantities
         *
         * <p>The tenant's managed quantities newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ManagedQuantitiesListPage> list(
                final ManagedQuantitiesListOptions options, final RequestOptions requestOptions) {
            ApiResponse<ManagedQuantityList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a managed quantity
         *
         * <p>A count charges can bill per unit of (seats), its code chosen: charges and
         * subscriptions name it by it. Each subscription sets its own starting count.
         *
         * @param createManagedQuantity the request body
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> create(
                final CreateManagedQuantity createManagedQuantity) {
            return create(
                    createManagedQuantity,
                    ManagedQuantitiesCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a managed quantity
         *
         * <p>A count charges can bill per unit of (seats), its code chosen: charges and
         * subscriptions name it by it. Each subscription sets its own starting count.
         *
         * @param createManagedQuantity the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> create(
                final CreateManagedQuantity createManagedQuantity,
                final ManagedQuantitiesCreateOptions options) {
            return create(createManagedQuantity, options, RequestOptions.none());
        }

        /**
         * Create a managed quantity
         *
         * <p>A count charges can bill per unit of (seats), its code chosen: charges and
         * subscriptions name it by it. Each subscription sets its own starting count.
         *
         * @param createManagedQuantity the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> create(
                final CreateManagedQuantity createManagedQuantity,
                final RequestOptions requestOptions) {
            return create(
                    createManagedQuantity, ManagedQuantitiesCreateOptions.none(), requestOptions);
        }

        /**
         * Create a managed quantity
         *
         * <p>A count charges can bill per unit of (seats), its code chosen: charges and
         * subscriptions name it by it. Each subscription sets its own starting count.
         *
         * @param createManagedQuantity the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> create(
                final CreateManagedQuantity createManagedQuantity,
                final ManagedQuantitiesCreateOptions options,
                final RequestOptions requestOptions) {
            return ManagedQuantities.this
                    .exchangeCreate(createManagedQuantity, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a managed quantity
         *
         * <p>By id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a managed quantity
         *
         * <p>By id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return ManagedQuantities.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update a managed quantity
         *
         * <p>A JSON merge patch of its name and when changes take effect; the code never changes. A
         * new <code>on_increase</code> or <code>on_decrease</code> applies to every subscription
         * counting it, from its next change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateManagedQuantity the request body
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> update(
                final String idOrCode, final UpdateManagedQuantity updateManagedQuantity) {
            return update(idOrCode, updateManagedQuantity, RequestOptions.none());
        }

        /**
         * Update a managed quantity
         *
         * <p>A JSON merge patch of its name and when changes take effect; the code never changes. A
         * new <code>on_increase</code> or <code>on_decrease</code> applies to every subscription
         * counting it, from its next change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateManagedQuantity the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> update(
                final String idOrCode,
                final UpdateManagedQuantity updateManagedQuantity,
                final RequestOptions requestOptions) {
            return ManagedQuantities.this
                    .exchangeUpdate(idOrCode, updateManagedQuantity, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a managed quantity
         *
         * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own
         * charge naming it is refused); the plans and subscriptions counting it keep billing, and a
         * subscription's count of it can still change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> archive(final String idOrCode) {
            return archive(idOrCode, ManagedQuantitiesArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a managed quantity
         *
         * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own
         * charge naming it is refused); the plans and subscriptions counting it keep billing, and a
         * subscription's count of it can still change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> archive(
                final String idOrCode, final ManagedQuantitiesArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a managed quantity
         *
         * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own
         * charge naming it is refused); the plans and subscriptions counting it keep billing, and a
         * subscription's count of it can still change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, ManagedQuantitiesArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a managed quantity
         *
         * <p>Off the catalog for new charges (a plan draft, an add-on or a subscription's own
         * charge naming it is refused); the plans and subscriptions counting it keep billing, and a
         * subscription's count of it can still change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> archive(
                final String idOrCode,
                final ManagedQuantitiesArchiveOptions options,
                final RequestOptions requestOptions) {
            return ManagedQuantities.this
                    .exchangeArchive(idOrCode, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Unarchive a managed quantity
         *
         * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> unarchive(final String idOrCode) {
            return unarchive(
                    idOrCode, ManagedQuantitiesUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a managed quantity
         *
         * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> unarchive(
                final String idOrCode, final ManagedQuantitiesUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a managed quantity
         *
         * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, ManagedQuantitiesUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a managed quantity
         *
         * <p>New charges may count it again. Unarchiving a live quantity changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ManagedQuantity> unarchive(
                final String idOrCode,
                final ManagedQuantitiesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return ManagedQuantities.this
                    .exchangeUnarchive(idOrCode, options, requestOptions)
                    .sendRaw();
        }
    }
}
