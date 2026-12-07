// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.AddOn;
import com.meteroid.models.AddOnList;
import com.meteroid.models.CreateAddOn;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateAddOn;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code add_ons} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AddOns {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AddOns(MeteroidHttpClient client) {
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
     * List add-ons
     *
     * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
     * with its charge and what it grants. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public AddOnsListPage list() {
        return list(AddOnsListOptions.none(), RequestOptions.none());
    }

    /**
     * List add-ons
     *
     * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
     * with its charge and what it grants. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public AddOnsListPage list(final AddOnsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List add-ons
     *
     * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
     * with its charge and what it grants. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public AddOnsListPage list(final RequestOptions requestOptions) {
        return list(AddOnsListOptions.none(), requestOptions);
    }

    /**
     * List add-ons
     *
     * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
     * with its charge and what it grants. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public AddOnsListPage list(
            final AddOnsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<AddOnList> exchangeList(
            final AddOnsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/add-ons");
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
                .returning(AddOnList.class);
    }

    private AddOnsListPage pageOfList(
            AddOnList response,
            final AddOnsListOptions options,
            final RequestOptions requestOptions) {
        List<AddOn> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new AddOnsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<AddOn> itemsOfList(AddOnList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(AddOnList response, List<AddOn> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create an add-on
     *
     * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
     * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a charge
     * without a quantity, a preset or a price is refused.
     *
     * @param createAddOn the request body
     * @return the response body
     */
    public AddOn create(final CreateAddOn createAddOn) {
        return create(createAddOn, AddOnsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create an add-on
     *
     * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
     * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a charge
     * without a quantity, a preset or a price is refused.
     *
     * @param createAddOn the request body
     * @param options the optional parameters
     * @return the response body
     */
    public AddOn create(final CreateAddOn createAddOn, final AddOnsCreateOptions options) {
        return create(createAddOn, options, RequestOptions.none());
    }

    /**
     * Create an add-on
     *
     * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
     * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a charge
     * without a quantity, a preset or a price is refused.
     *
     * @param createAddOn the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AddOn create(final CreateAddOn createAddOn, final RequestOptions requestOptions) {
        return create(createAddOn, AddOnsCreateOptions.none(), requestOptions);
    }

    /**
     * Create an add-on
     *
     * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
     * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a charge
     * without a quantity, a preset or a price is refused.
     *
     * @param createAddOn the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AddOn create(
            final CreateAddOn createAddOn,
            final AddOnsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createAddOn, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<AddOn> exchangeCreate(
            final CreateAddOn createAddOn,
            final AddOnsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createAddOn, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/add-ons").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createAddOn)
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
                .returning(AddOn.class);
    }

    /**
     * Get an add-on
     *
     * <p>By id or code, archived or not, with its charge and what it grants.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public AddOn retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get an add-on
     *
     * <p>By id or code, archived or not, with its charge and what it grants.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AddOn retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<AddOn> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/add-ons")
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
                .returning(AddOn.class);
    }

    /**
     * Update an add-on
     *
     * <p>A JSON merge patch of its live fields; <code>prices</code> replaces every price of its
     * charge. How the charge bills its product is fixed once created.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateAddOn the request body
     * @return the response body
     */
    public AddOn update(final String idOrCode, final UpdateAddOn updateAddOn) {
        return update(idOrCode, updateAddOn, RequestOptions.none());
    }

    /**
     * Update an add-on
     *
     * <p>A JSON merge patch of its live fields; <code>prices</code> replaces every price of its
     * charge. How the charge bills its product is fixed once created.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateAddOn the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AddOn update(
            final String idOrCode,
            final UpdateAddOn updateAddOn,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateAddOn, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<AddOn> exchangeUpdate(
            final String idOrCode,
            final UpdateAddOn updateAddOn,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateAddOn, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/add-ons")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateAddOn)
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
                .returning(AddOn.class);
    }

    /**
     * Archive an add-on
     *
     * <p>No longer sold; the subscriptions holding it keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public AddOn archive(final String idOrCode) {
        return archive(idOrCode, AddOnsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive an add-on
     *
     * <p>No longer sold; the subscriptions holding it keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public AddOn archive(final String idOrCode, final AddOnsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive an add-on
     *
     * <p>No longer sold; the subscriptions holding it keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AddOn archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, AddOnsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive an add-on
     *
     * <p>No longer sold; the subscriptions holding it keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AddOn archive(
            final String idOrCode,
            final AddOnsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<AddOn> exchangeArchive(
            final String idOrCode,
            final AddOnsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/add-ons")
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
                .returning(AddOn.class);
    }

    /**
     * Unarchive an add-on
     *
     * <p>Sold again. Unarchiving a live add-on changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public AddOn unarchive(final String idOrCode) {
        return unarchive(idOrCode, AddOnsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive an add-on
     *
     * <p>Sold again. Unarchiving a live add-on changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public AddOn unarchive(final String idOrCode, final AddOnsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive an add-on
     *
     * <p>Sold again. Unarchiving a live add-on changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AddOn unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, AddOnsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive an add-on
     *
     * <p>Sold again. Unarchiving a live add-on changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AddOn unarchive(
            final String idOrCode,
            final AddOnsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<AddOn> exchangeUnarchive(
            final String idOrCode,
            final AddOnsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/add-ons")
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
                .returning(AddOn.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List add-ons
         *
         * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
         * with its charge and what it grants. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @return the status, headers and page
         */
        public ApiResponse<AddOnsListPage> list() {
            return list(AddOnsListOptions.none(), RequestOptions.none());
        }

        /**
         * List add-ons
         *
         * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
         * with its charge and what it grants. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<AddOnsListPage> list(final AddOnsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List add-ons
         *
         * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
         * with its charge and what it grants. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<AddOnsListPage> list(final RequestOptions requestOptions) {
            return list(AddOnsListOptions.none(), requestOptions);
        }

        /**
         * List add-ons
         *
         * <p>The tenant's add-ons newest first unless <code>order=asc</code>, paged by cursor, each
         * with its charge and what it grants. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<AddOnsListPage> list(
                final AddOnsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<AddOnList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create an add-on
         *
         * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
         * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a
         * charge without a quantity, a preset or a price is refused.
         *
         * @param createAddOn the request body
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> create(final CreateAddOn createAddOn) {
            return create(createAddOn, AddOnsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create an add-on
         *
         * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
         * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a
         * charge without a quantity, a preset or a price is refused.
         *
         * @param createAddOn the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> create(
                final CreateAddOn createAddOn, final AddOnsCreateOptions options) {
            return create(createAddOn, options, RequestOptions.none());
        }

        /**
         * Create an add-on
         *
         * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
         * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a
         * charge without a quantity, a preset or a price is refused.
         *
         * @param createAddOn the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> create(
                final CreateAddOn createAddOn, final RequestOptions requestOptions) {
            return create(createAddOn, AddOnsCreateOptions.none(), requestOptions);
        }

        /**
         * Create an add-on
         *
         * <p>A priced charge of an existing product, sold beside plans whose versions offer it. Its
         * prices are per currency and cadence, each <code>*</code> (an add-on has no options); a
         * charge without a quantity, a preset or a price is refused.
         *
         * @param createAddOn the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> create(
                final CreateAddOn createAddOn,
                final AddOnsCreateOptions options,
                final RequestOptions requestOptions) {
            return AddOns.this.exchangeCreate(createAddOn, options, requestOptions).sendRaw();
        }

        /**
         * Get an add-on
         *
         * <p>By id or code, archived or not, with its charge and what it grants.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get an add-on
         *
         * <p>By id or code, archived or not, with its charge and what it grants.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return AddOns.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update an add-on
         *
         * <p>A JSON merge patch of its live fields; <code>prices</code> replaces every price of its
         * charge. How the charge bills its product is fixed once created.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateAddOn the request body
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> update(final String idOrCode, final UpdateAddOn updateAddOn) {
            return update(idOrCode, updateAddOn, RequestOptions.none());
        }

        /**
         * Update an add-on
         *
         * <p>A JSON merge patch of its live fields; <code>prices</code> replaces every price of its
         * charge. How the charge bills its product is fixed once created.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateAddOn the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> update(
                final String idOrCode,
                final UpdateAddOn updateAddOn,
                final RequestOptions requestOptions) {
            return AddOns.this.exchangeUpdate(idOrCode, updateAddOn, requestOptions).sendRaw();
        }

        /**
         * Archive an add-on
         *
         * <p>No longer sold; the subscriptions holding it keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> archive(final String idOrCode) {
            return archive(idOrCode, AddOnsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive an add-on
         *
         * <p>No longer sold; the subscriptions holding it keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> archive(
                final String idOrCode, final AddOnsArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive an add-on
         *
         * <p>No longer sold; the subscriptions holding it keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, AddOnsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive an add-on
         *
         * <p>No longer sold; the subscriptions holding it keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> archive(
                final String idOrCode,
                final AddOnsArchiveOptions options,
                final RequestOptions requestOptions) {
            return AddOns.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Unarchive an add-on
         *
         * <p>Sold again. Unarchiving a live add-on changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> unarchive(final String idOrCode) {
            return unarchive(idOrCode, AddOnsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive an add-on
         *
         * <p>Sold again. Unarchiving a live add-on changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> unarchive(
                final String idOrCode, final AddOnsUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive an add-on
         *
         * <p>Sold again. Unarchiving a live add-on changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, AddOnsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive an add-on
         *
         * <p>Sold again. Unarchiving a live add-on changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AddOn> unarchive(
                final String idOrCode,
                final AddOnsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return AddOns.this.exchangeUnarchive(idOrCode, options, requestOptions).sendRaw();
        }
    }
}
