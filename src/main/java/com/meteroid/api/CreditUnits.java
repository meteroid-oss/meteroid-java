// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateCreditUnit;
import com.meteroid.models.CreditUnit;
import com.meteroid.models.CreditUnitList;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateCreditUnit;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code credit_units} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class CreditUnits {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CreditUnits(MeteroidHttpClient client) {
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
     * List credit units
     *
     * <p>Plan feature.
     *
     * <p>The tenant's credit units with their prices, newest first unless <code>order=asc</code>,
     * paged by cursor; archived ones only with <code>include_archived</code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditUnitsListPage list() {
        return list(CreditUnitsListOptions.none(), RequestOptions.none());
    }

    /**
     * List credit units
     *
     * <p>Plan feature.
     *
     * <p>The tenant's credit units with their prices, newest first unless <code>order=asc</code>,
     * paged by cursor; archived ones only with <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditUnitsListPage list(final CreditUnitsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List credit units
     *
     * <p>Plan feature.
     *
     * <p>The tenant's credit units with their prices, newest first unless <code>order=asc</code>,
     * paged by cursor; archived ones only with <code>include_archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditUnitsListPage list(final RequestOptions requestOptions) {
        return list(CreditUnitsListOptions.none(), requestOptions);
    }

    /**
     * List credit units
     *
     * <p>Plan feature.
     *
     * <p>The tenant's credit units with their prices, newest first unless <code>order=asc</code>,
     * paged by cursor; archived ones only with <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditUnitsListPage list(
            final CreditUnitsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<CreditUnitList> exchangeList(
            final CreditUnitsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/credit-units");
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
                .returning(CreditUnitList.class);
    }

    private CreditUnitsListPage pageOfList(
            CreditUnitList response,
            final CreditUnitsListOptions options,
            final RequestOptions requestOptions) {
        List<CreditUnit> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new CreditUnitsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<CreditUnit> itemsOfList(CreditUnitList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(CreditUnitList response, List<CreditUnit> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a credit unit
     *
     * <p>Plan feature.
     *
     * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit pack,
     * and sell it once it has a <code>product</code> and a price. The unit is created with its
     * product and prices at once: a refused price creates nothing.
     *
     * @param createCreditUnit the request body
     * @return the response body
     */
    public CreditUnit create(final CreateCreditUnit createCreditUnit) {
        return create(createCreditUnit, CreditUnitsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a credit unit
     *
     * <p>Plan feature.
     *
     * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit pack,
     * and sell it once it has a <code>product</code> and a price. The unit is created with its
     * product and prices at once: a refused price creates nothing.
     *
     * @param createCreditUnit the request body
     * @param options the optional parameters
     * @return the response body
     */
    public CreditUnit create(
            final CreateCreditUnit createCreditUnit, final CreditUnitsCreateOptions options) {
        return create(createCreditUnit, options, RequestOptions.none());
    }

    /**
     * Create a credit unit
     *
     * <p>Plan feature.
     *
     * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit pack,
     * and sell it once it has a <code>product</code> and a price. The unit is created with its
     * product and prices at once: a refused price creates nothing.
     *
     * @param createCreditUnit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditUnit create(
            final CreateCreditUnit createCreditUnit, final RequestOptions requestOptions) {
        return create(createCreditUnit, CreditUnitsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a credit unit
     *
     * <p>Plan feature.
     *
     * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit pack,
     * and sell it once it has a <code>product</code> and a price. The unit is created with its
     * product and prices at once: a refused price creates nothing.
     *
     * @param createCreditUnit the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditUnit create(
            final CreateCreditUnit createCreditUnit,
            final CreditUnitsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createCreditUnit, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditUnit> exchangeCreate(
            final CreateCreditUnit createCreditUnit,
            final CreditUnitsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createCreditUnit, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/credit-units").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createCreditUnit)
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
                .returning(CreditUnit.class);
    }

    /**
     * Get a credit unit
     *
     * <p>Plan feature.
     *
     * <p>By id, or by code (matched upper-cased), with its price in each currency it is sold in.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public CreditUnit retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a credit unit
     *
     * <p>Plan feature.
     *
     * <p>By id, or by code (matched upper-cased), with its price in each currency it is sold in.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditUnit retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditUnit> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/credit-units")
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
                .returning(CreditUnit.class);
    }

    /**
     * Update a credit unit
     *
     * <p>Plan feature.
     *
     * <p>A JSON merge patch; the code and the precision never change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateCreditUnit the request body
     * @return the response body
     */
    public CreditUnit update(final String idOrCode, final UpdateCreditUnit updateCreditUnit) {
        return update(idOrCode, updateCreditUnit, RequestOptions.none());
    }

    /**
     * Update a credit unit
     *
     * <p>Plan feature.
     *
     * <p>A JSON merge patch; the code and the precision never change.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateCreditUnit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditUnit update(
            final String idOrCode,
            final UpdateCreditUnit updateCreditUnit,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateCreditUnit, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditUnit> exchangeUpdate(
            final String idOrCode,
            final UpdateCreditUnit updateCreditUnit,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateCreditUnit, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/credit-units")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateCreditUnit)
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
                .returning(CreditUnit.class);
    }

    /**
     * Archive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public CreditUnit archive(final String idOrCode) {
        return archive(idOrCode, CreditUnitsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CreditUnit archive(final String idOrCode, final CreditUnitsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditUnit archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, CreditUnitsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditUnit archive(
            final String idOrCode,
            final CreditUnitsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditUnit> exchangeArchive(
            final String idOrCode,
            final CreditUnitsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/credit-units")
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
                .returning(CreditUnit.class);
    }

    /**
     * Unarchive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
     * pricing is not in the organization's plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public CreditUnit unarchive(final String idOrCode) {
        return unarchive(idOrCode, CreditUnitsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
     * pricing is not in the organization's plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CreditUnit unarchive(final String idOrCode, final CreditUnitsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
     * pricing is not in the organization's plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditUnit unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, CreditUnitsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a credit unit
     *
     * <p>Plan feature.
     *
     * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
     * pricing is not in the organization's plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditUnit unarchive(
            final String idOrCode,
            final CreditUnitsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditUnit> exchangeUnarchive(
            final String idOrCode,
            final CreditUnitsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/credit-units")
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
                .returning(CreditUnit.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List credit units
         *
         * <p>Plan feature.
         *
         * <p>The tenant's credit units with their prices, newest first unless <code>order=asc
         * </code>, paged by cursor; archived ones only with <code>include_archived</code>.
         *
         * @return the status, headers and page
         */
        public ApiResponse<CreditUnitsListPage> list() {
            return list(CreditUnitsListOptions.none(), RequestOptions.none());
        }

        /**
         * List credit units
         *
         * <p>Plan feature.
         *
         * <p>The tenant's credit units with their prices, newest first unless <code>order=asc
         * </code>, paged by cursor; archived ones only with <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<CreditUnitsListPage> list(final CreditUnitsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List credit units
         *
         * <p>Plan feature.
         *
         * <p>The tenant's credit units with their prices, newest first unless <code>order=asc
         * </code>, paged by cursor; archived ones only with <code>include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CreditUnitsListPage> list(final RequestOptions requestOptions) {
            return list(CreditUnitsListOptions.none(), requestOptions);
        }

        /**
         * List credit units
         *
         * <p>Plan feature.
         *
         * <p>The tenant's credit units with their prices, newest first unless <code>order=asc
         * </code>, paged by cursor; archived ones only with <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CreditUnitsListPage> list(
                final CreditUnitsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<CreditUnitList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a credit unit
         *
         * <p>Plan feature.
         *
         * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit
         * pack, and sell it once it has a <code>product</code> and a price. The unit is created
         * with its product and prices at once: a refused price creates nothing.
         *
         * @param createCreditUnit the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> create(final CreateCreditUnit createCreditUnit) {
            return create(createCreditUnit, CreditUnitsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a credit unit
         *
         * <p>Plan feature.
         *
         * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit
         * pack, and sell it once it has a <code>product</code> and a price. The unit is created
         * with its product and prices at once: a refused price creates nothing.
         *
         * @param createCreditUnit the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> create(
                final CreateCreditUnit createCreditUnit, final CreditUnitsCreateOptions options) {
            return create(createCreditUnit, options, RequestOptions.none());
        }

        /**
         * Create a credit unit
         *
         * <p>Plan feature.
         *
         * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit
         * pack, and sell it once it has a <code>product</code> and a price. The unit is created
         * with its product and prices at once: a refused price creates nothing.
         *
         * @param createCreditUnit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> create(
                final CreateCreditUnit createCreditUnit, final RequestOptions requestOptions) {
            return create(createCreditUnit, CreditUnitsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a credit unit
         *
         * <p>Plan feature.
         *
         * <p>Price usage in it with a charge's <code>credit_unit</code>, grant it with a credit
         * pack, and sell it once it has a <code>product</code> and a price. The unit is created
         * with its product and prices at once: a refused price creates nothing.
         *
         * @param createCreditUnit the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> create(
                final CreateCreditUnit createCreditUnit,
                final CreditUnitsCreateOptions options,
                final RequestOptions requestOptions) {
            return CreditUnits.this
                    .exchangeCreate(createCreditUnit, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a credit unit
         *
         * <p>Plan feature.
         *
         * <p>By id, or by code (matched upper-cased), with its price in each currency it is sold
         * in.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a credit unit
         *
         * <p>Plan feature.
         *
         * <p>By id, or by code (matched upper-cased), with its price in each currency it is sold
         * in.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return CreditUnits.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update a credit unit
         *
         * <p>Plan feature.
         *
         * <p>A JSON merge patch; the code and the precision never change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateCreditUnit the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> update(
                final String idOrCode, final UpdateCreditUnit updateCreditUnit) {
            return update(idOrCode, updateCreditUnit, RequestOptions.none());
        }

        /**
         * Update a credit unit
         *
         * <p>Plan feature.
         *
         * <p>A JSON merge patch; the code and the precision never change.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateCreditUnit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> update(
                final String idOrCode,
                final UpdateCreditUnit updateCreditUnit,
                final RequestOptions requestOptions) {
            return CreditUnits.this
                    .exchangeUpdate(idOrCode, updateCreditUnit, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> archive(final String idOrCode) {
            return archive(idOrCode, CreditUnitsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> archive(
                final String idOrCode, final CreditUnitsArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, CreditUnitsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>No new price, pack or grant may use it; prices, packs and wallets in it keep working.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> archive(
                final String idOrCode,
                final CreditUnitsArchiveOptions options,
                final RequestOptions requestOptions) {
            return CreditUnits.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Unarchive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
         * pricing is not in the organization's plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> unarchive(final String idOrCode) {
            return unarchive(idOrCode, CreditUnitsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
         * pricing is not in the organization's plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> unarchive(
                final String idOrCode, final CreditUnitsUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
         * pricing is not in the organization's plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, CreditUnitsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a credit unit
         *
         * <p>Plan feature.
         *
         * <p>New prices, packs and grants may use it again. Refused (<code>403</code>) when credit
         * pricing is not in the organization's plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditUnit> unarchive(
                final String idOrCode,
                final CreditUnitsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return CreditUnits.this.exchangeUnarchive(idOrCode, options, requestOptions).sendRaw();
        }
    }
}
