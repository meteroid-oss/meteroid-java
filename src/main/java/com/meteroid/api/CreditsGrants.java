// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateCreditGrant;
import com.meteroid.models.CustomerCreditGrant;
import com.meteroid.models.CustomerCreditGrantList;
import com.meteroid.models.GrantStatus;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code credits.grants} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class CreditsGrants {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CreditsGrants(MeteroidHttpClient client) {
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
     * List a customer's credit grants
     *
     * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a grant
     * recorded meanwhile is on the first page, and shifts none of the others.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditsGrantsListPage list(final String idOrExternalId) {
        return list(idOrExternalId, CreditsGrantsListOptions.none(), RequestOptions.none());
    }

    /**
     * List a customer's credit grants
     *
     * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a grant
     * recorded meanwhile is on the first page, and shifts none of the others.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditsGrantsListPage list(
            final String idOrExternalId, final CreditsGrantsListOptions options) {
        return list(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List a customer's credit grants
     *
     * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a grant
     * recorded meanwhile is on the first page, and shifts none of the others.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditsGrantsListPage list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return list(idOrExternalId, CreditsGrantsListOptions.none(), requestOptions);
    }

    /**
     * List a customer's credit grants
     *
     * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a grant
     * recorded meanwhile is on the first page, and shifts none of the others.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditsGrantsListPage list(
            final String idOrExternalId,
            final CreditsGrantsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(idOrExternalId, options, requestOptions).send(),
                idOrExternalId,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<CustomerCreditGrantList> exchangeList(
            final String idOrExternalId,
            final CreditsGrantsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("credit-grants");
        String value1 = options.currency().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("currency", value1);
        }
        String value2 = options.creditUnit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("credit_unit", value2);
        }
        List<GrantStatus> value3 = options.status().orElse(null);
        if (value3 != null) {
            Utils.addExplodedQueryParameter(url, "status", value3);
        }
        String value4 = options.subscription().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("subscription", value4);
        }
        Integer value5 = options.limit().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value5));
        }
        String value6 = options.after().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("after", value6);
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
                .returning(CustomerCreditGrantList.class);
    }

    private CreditsGrantsListPage pageOfList(
            CustomerCreditGrantList response,
            final String idOrExternalId,
            final CreditsGrantsListOptions options,
            final RequestOptions requestOptions) {
        List<CustomerCreditGrant> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new CreditsGrantsListPage(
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

    static List<CustomerCreditGrant> itemsOfList(CustomerCreditGrantList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            CustomerCreditGrantList response, List<CustomerCreditGrant> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Grant credit
     *
     * <p>Credit given (<code>promotional</code>), or paid for outside of Meteroid (<code>paid
     * </code>), without charging or invoicing. Credit pays usage from when it takes effect: usage
     * of a period that ended before it, back-billed later, stays due (back-billed fixed fees are
     * paid). An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createCreditGrant the request body
     * @return the response body
     */
    public CustomerCreditGrant create(
            final String idOrExternalId,
            final String idempotencyKey,
            final CreateCreditGrant createCreditGrant) {
        return create(idOrExternalId, idempotencyKey, createCreditGrant, RequestOptions.none());
    }

    /**
     * Grant credit
     *
     * <p>Credit given (<code>promotional</code>), or paid for outside of Meteroid (<code>paid
     * </code>), without charging or invoicing. Credit pays usage from when it takes effect: usage
     * of a period that ended before it, back-billed later, stays due (back-billed fixed fees are
     * paid). An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createCreditGrant the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomerCreditGrant create(
            final String idOrExternalId,
            final String idempotencyKey,
            final CreateCreditGrant createCreditGrant,
            final RequestOptions requestOptions) {
        return exchangeCreate(idOrExternalId, idempotencyKey, createCreditGrant, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<CustomerCreditGrant> exchangeCreate(
            final String idOrExternalId,
            final String idempotencyKey,
            final CreateCreditGrant createCreditGrant,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(createCreditGrant, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("credit-grants")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(createCreditGrant)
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
                .returning(CustomerCreditGrant.class);
    }

    /**
     * Get a customer's credit grant
     *
     * <p>As the customer's credit grants list it: what is left of it, its state now, what it pays.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CustomerCreditGrant retrieve(final String idOrExternalId, final String id) {
        return retrieve(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Get a customer's credit grant
     *
     * <p>As the customer's credit grants list it: what is left of it, its state now, what it pays.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomerCreditGrant retrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CustomerCreditGrant> exchangeRetrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("credit-grants")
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
                .returning(CustomerCreditGrant.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's credit grants
         *
         * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a
         * grant recorded meanwhile is on the first page, and shifts none of the others.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<CreditsGrantsListPage> list(final String idOrExternalId) {
            return list(idOrExternalId, CreditsGrantsListOptions.none(), RequestOptions.none());
        }

        /**
         * List a customer's credit grants
         *
         * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a
         * grant recorded meanwhile is on the first page, and shifts none of the others.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<CreditsGrantsListPage> list(
                final String idOrExternalId, final CreditsGrantsListOptions options) {
            return list(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List a customer's credit grants
         *
         * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a
         * grant recorded meanwhile is on the first page, and shifts none of the others.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CreditsGrantsListPage> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return list(idOrExternalId, CreditsGrantsListOptions.none(), requestOptions);
        }

        /**
         * List a customer's credit grants
         *
         * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a
         * grant recorded meanwhile is on the first page, and shifts none of the others.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CreditsGrantsListPage> list(
                final String idOrExternalId,
                final CreditsGrantsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<CustomerCreditGrantList> response =
                    exchangeList(idOrExternalId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), idOrExternalId, options, requestOptions));
        }

        /**
         * Grant credit
         *
         * <p>Credit given (<code>promotional</code>), or paid for outside of Meteroid (<code>paid
         * </code>), without charging or invoicing. Credit pays usage from when it takes effect:
         * usage of a period that ended before it, back-billed later, stays due (back-billed fixed
         * fees are paid). An <code>Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createCreditGrant the request body
         * @return the status, headers and body
         */
        public ApiResponse<CustomerCreditGrant> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final CreateCreditGrant createCreditGrant) {
            return create(idOrExternalId, idempotencyKey, createCreditGrant, RequestOptions.none());
        }

        /**
         * Grant credit
         *
         * <p>Credit given (<code>promotional</code>), or paid for outside of Meteroid (<code>paid
         * </code>), without charging or invoicing. Credit pays usage from when it takes effect:
         * usage of a period that ended before it, back-billed later, stays due (back-billed fixed
         * fees are paid). An <code>Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createCreditGrant the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomerCreditGrant> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final CreateCreditGrant createCreditGrant,
                final RequestOptions requestOptions) {
            return CreditsGrants.this
                    .exchangeCreate(
                            idOrExternalId, idempotencyKey, createCreditGrant, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a customer's credit grant
         *
         * <p>As the customer's credit grants list it: what is left of it, its state now, what it
         * pays.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomerCreditGrant> retrieve(
                final String idOrExternalId, final String id) {
            return retrieve(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Get a customer's credit grant
         *
         * <p>As the customer's credit grants list it: what is left of it, its state now, what it
         * pays.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomerCreditGrant> retrieve(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return CreditsGrants.this
                    .exchangeRetrieve(idOrExternalId, id, requestOptions)
                    .sendRaw();
        }
    }
}
