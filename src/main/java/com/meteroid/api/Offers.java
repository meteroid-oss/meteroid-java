// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateOffer;
import com.meteroid.models.Offer;
import com.meteroid.models.OfferList;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateOffer;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code offers} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Offers {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Offers(MeteroidHttpClient client) {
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
     * List offers
     *
     * <p>Plan feature.
     *
     * <p>The catalog's offers, newest first unless <code>order=asc</code>. A plan's own start offer
     * is not listed.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public OffersListPage list() {
        return list(OffersListOptions.none(), RequestOptions.none());
    }

    /**
     * List offers
     *
     * <p>Plan feature.
     *
     * <p>The catalog's offers, newest first unless <code>order=asc</code>. A plan's own start offer
     * is not listed.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public OffersListPage list(final OffersListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List offers
     *
     * <p>Plan feature.
     *
     * <p>The catalog's offers, newest first unless <code>order=asc</code>. A plan's own start offer
     * is not listed.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public OffersListPage list(final RequestOptions requestOptions) {
        return list(OffersListOptions.none(), requestOptions);
    }

    /**
     * List offers
     *
     * <p>Plan feature.
     *
     * <p>The catalog's offers, newest first unless <code>order=asc</code>. A plan's own start offer
     * is not listed.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public OffersListPage list(
            final OffersListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<OfferList> exchangeList(
            final OffersListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/offers");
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
                .returning(OfferList.class);
    }

    private OffersListPage pageOfList(
            OfferList response,
            final OffersListOptions options,
            final RequestOptions requestOptions) {
        List<Offer> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new OffersListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Offer> itemsOfList(OfferList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(OfferList response, List<Offer> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create an offer
     *
     * <p>Plan feature.
     *
     * <p>A catalog offer: a trial, grants or both, given at a subscription's creation (<code>offer
     * </code>), as a plan's start offer, by a coupon's code or to a running subscription.
     *
     * @param createOffer the request body
     * @return the response body
     */
    public Offer create(final CreateOffer createOffer) {
        return create(createOffer, OffersCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create an offer
     *
     * <p>Plan feature.
     *
     * <p>A catalog offer: a trial, grants or both, given at a subscription's creation (<code>offer
     * </code>), as a plan's start offer, by a coupon's code or to a running subscription.
     *
     * @param createOffer the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Offer create(final CreateOffer createOffer, final OffersCreateOptions options) {
        return create(createOffer, options, RequestOptions.none());
    }

    /**
     * Create an offer
     *
     * <p>Plan feature.
     *
     * <p>A catalog offer: a trial, grants or both, given at a subscription's creation (<code>offer
     * </code>), as a plan's start offer, by a coupon's code or to a running subscription.
     *
     * @param createOffer the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Offer create(final CreateOffer createOffer, final RequestOptions requestOptions) {
        return create(createOffer, OffersCreateOptions.none(), requestOptions);
    }

    /**
     * Create an offer
     *
     * <p>Plan feature.
     *
     * <p>A catalog offer: a trial, grants or both, given at a subscription's creation (<code>offer
     * </code>), as a plan's start offer, by a coupon's code or to a running subscription.
     *
     * @param createOffer the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Offer create(
            final CreateOffer createOffer,
            final OffersCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createOffer, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Offer> exchangeCreate(
            final CreateOffer createOffer,
            final OffersCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createOffer, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/offers").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createOffer)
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
                .returning(Offer.class);
    }

    /**
     * Get an offer
     *
     * <p>Plan feature.
     *
     * <p>A catalog offer, or a plan's or a discount coupon's own (<code>catalog: false</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Offer retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get an offer
     *
     * <p>Plan feature.
     *
     * <p>A catalog offer, or a plan's or a discount coupon's own (<code>catalog: false</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Offer retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Offer> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/offers")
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
                .returning(Offer.class);
    }

    /**
     * Update an offer
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of a catalog offer; <code>grants</code> sent replaces them all.
     * Subscriptions given it keep what they were given; those given it later get the new terms. A
     * plan's own start offer is edited on its plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateOffer the request body
     * @return the response body
     */
    public Offer update(final String idOrCode, final UpdateOffer updateOffer) {
        return update(idOrCode, updateOffer, RequestOptions.none());
    }

    /**
     * Update an offer
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of a catalog offer; <code>grants</code> sent replaces them all.
     * Subscriptions given it keep what they were given; those given it later get the new terms. A
     * plan's own start offer is edited on its plan.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateOffer the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Offer update(
            final String idOrCode,
            final UpdateOffer updateOffer,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateOffer, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Offer> exchangeUpdate(
            final String idOrCode,
            final UpdateOffer updateOffer,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateOffer, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/offers")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateOffer)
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
                .returning(Offer.class);
    }

    /**
     * Archive an offer
     *
     * <p>Plan feature.
     *
     * <p>It is given no more, nor any plan's start offer (those plans then have none); its coupons'
     * codes are refused until it is unarchived; subscriptions given it keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Offer archive(final String idOrCode) {
        return archive(idOrCode, OffersArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive an offer
     *
     * <p>Plan feature.
     *
     * <p>It is given no more, nor any plan's start offer (those plans then have none); its coupons'
     * codes are refused until it is unarchived; subscriptions given it keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Offer archive(final String idOrCode, final OffersArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive an offer
     *
     * <p>Plan feature.
     *
     * <p>It is given no more, nor any plan's start offer (those plans then have none); its coupons'
     * codes are refused until it is unarchived; subscriptions given it keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Offer archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, OffersArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive an offer
     *
     * <p>Plan feature.
     *
     * <p>It is given no more, nor any plan's start offer (those plans then have none); its coupons'
     * codes are refused until it is unarchived; subscriptions given it keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Offer archive(
            final String idOrCode,
            final OffersArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Offer> exchangeArchive(
            final String idOrCode,
            final OffersArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/offers")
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
                .returning(Offer.class);
    }

    /**
     * Unarchive an offer
     *
     * <p>Plan feature.
     *
     * <p>It is given again and its coupons' codes redeem it again; plans that named it before it
     * was archived do not name it again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Offer unarchive(final String idOrCode) {
        return unarchive(idOrCode, OffersUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive an offer
     *
     * <p>Plan feature.
     *
     * <p>It is given again and its coupons' codes redeem it again; plans that named it before it
     * was archived do not name it again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Offer unarchive(final String idOrCode, final OffersUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive an offer
     *
     * <p>Plan feature.
     *
     * <p>It is given again and its coupons' codes redeem it again; plans that named it before it
     * was archived do not name it again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Offer unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, OffersUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive an offer
     *
     * <p>Plan feature.
     *
     * <p>It is given again and its coupons' codes redeem it again; plans that named it before it
     * was archived do not name it again.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Offer unarchive(
            final String idOrCode,
            final OffersUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Offer> exchangeUnarchive(
            final String idOrCode,
            final OffersUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/offers")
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
                .returning(Offer.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List offers
         *
         * <p>Plan feature.
         *
         * <p>The catalog's offers, newest first unless <code>order=asc</code>. A plan's own start
         * offer is not listed.
         *
         * @return the status, headers and page
         */
        public ApiResponse<OffersListPage> list() {
            return list(OffersListOptions.none(), RequestOptions.none());
        }

        /**
         * List offers
         *
         * <p>Plan feature.
         *
         * <p>The catalog's offers, newest first unless <code>order=asc</code>. A plan's own start
         * offer is not listed.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<OffersListPage> list(final OffersListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List offers
         *
         * <p>Plan feature.
         *
         * <p>The catalog's offers, newest first unless <code>order=asc</code>. A plan's own start
         * offer is not listed.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<OffersListPage> list(final RequestOptions requestOptions) {
            return list(OffersListOptions.none(), requestOptions);
        }

        /**
         * List offers
         *
         * <p>Plan feature.
         *
         * <p>The catalog's offers, newest first unless <code>order=asc</code>. A plan's own start
         * offer is not listed.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<OffersListPage> list(
                final OffersListOptions options, final RequestOptions requestOptions) {
            ApiResponse<OfferList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create an offer
         *
         * <p>Plan feature.
         *
         * <p>A catalog offer: a trial, grants or both, given at a subscription's creation (<code>
         * offer</code>), as a plan's start offer, by a coupon's code or to a running subscription.
         *
         * @param createOffer the request body
         * @return the status, headers and body
         */
        public ApiResponse<Offer> create(final CreateOffer createOffer) {
            return create(createOffer, OffersCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create an offer
         *
         * <p>Plan feature.
         *
         * <p>A catalog offer: a trial, grants or both, given at a subscription's creation (<code>
         * offer</code>), as a plan's start offer, by a coupon's code or to a running subscription.
         *
         * @param createOffer the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Offer> create(
                final CreateOffer createOffer, final OffersCreateOptions options) {
            return create(createOffer, options, RequestOptions.none());
        }

        /**
         * Create an offer
         *
         * <p>Plan feature.
         *
         * <p>A catalog offer: a trial, grants or both, given at a subscription's creation (<code>
         * offer</code>), as a plan's start offer, by a coupon's code or to a running subscription.
         *
         * @param createOffer the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Offer> create(
                final CreateOffer createOffer, final RequestOptions requestOptions) {
            return create(createOffer, OffersCreateOptions.none(), requestOptions);
        }

        /**
         * Create an offer
         *
         * <p>Plan feature.
         *
         * <p>A catalog offer: a trial, grants or both, given at a subscription's creation (<code>
         * offer</code>), as a plan's start offer, by a coupon's code or to a running subscription.
         *
         * @param createOffer the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Offer> create(
                final CreateOffer createOffer,
                final OffersCreateOptions options,
                final RequestOptions requestOptions) {
            return Offers.this.exchangeCreate(createOffer, options, requestOptions).sendRaw();
        }

        /**
         * Get an offer
         *
         * <p>Plan feature.
         *
         * <p>A catalog offer, or a plan's or a discount coupon's own (<code>catalog: false</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Offer> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get an offer
         *
         * <p>Plan feature.
         *
         * <p>A catalog offer, or a plan's or a discount coupon's own (<code>catalog: false</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Offer> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return Offers.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update an offer
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of a catalog offer; <code>grants</code> sent replaces them all.
         * Subscriptions given it keep what they were given; those given it later get the new terms.
         * A plan's own start offer is edited on its plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateOffer the request body
         * @return the status, headers and body
         */
        public ApiResponse<Offer> update(final String idOrCode, final UpdateOffer updateOffer) {
            return update(idOrCode, updateOffer, RequestOptions.none());
        }

        /**
         * Update an offer
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of a catalog offer; <code>grants</code> sent replaces them all.
         * Subscriptions given it keep what they were given; those given it later get the new terms.
         * A plan's own start offer is edited on its plan.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateOffer the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Offer> update(
                final String idOrCode,
                final UpdateOffer updateOffer,
                final RequestOptions requestOptions) {
            return Offers.this.exchangeUpdate(idOrCode, updateOffer, requestOptions).sendRaw();
        }

        /**
         * Archive an offer
         *
         * <p>Plan feature.
         *
         * <p>It is given no more, nor any plan's start offer (those plans then have none); its
         * coupons' codes are refused until it is unarchived; subscriptions given it keep what they
         * were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Offer> archive(final String idOrCode) {
            return archive(idOrCode, OffersArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive an offer
         *
         * <p>Plan feature.
         *
         * <p>It is given no more, nor any plan's start offer (those plans then have none); its
         * coupons' codes are refused until it is unarchived; subscriptions given it keep what they
         * were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Offer> archive(
                final String idOrCode, final OffersArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive an offer
         *
         * <p>Plan feature.
         *
         * <p>It is given no more, nor any plan's start offer (those plans then have none); its
         * coupons' codes are refused until it is unarchived; subscriptions given it keep what they
         * were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Offer> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, OffersArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive an offer
         *
         * <p>Plan feature.
         *
         * <p>It is given no more, nor any plan's start offer (those plans then have none); its
         * coupons' codes are refused until it is unarchived; subscriptions given it keep what they
         * were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Offer> archive(
                final String idOrCode,
                final OffersArchiveOptions options,
                final RequestOptions requestOptions) {
            return Offers.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Unarchive an offer
         *
         * <p>Plan feature.
         *
         * <p>It is given again and its coupons' codes redeem it again; plans that named it before
         * it was archived do not name it again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Offer> unarchive(final String idOrCode) {
            return unarchive(idOrCode, OffersUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive an offer
         *
         * <p>Plan feature.
         *
         * <p>It is given again and its coupons' codes redeem it again; plans that named it before
         * it was archived do not name it again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Offer> unarchive(
                final String idOrCode, final OffersUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive an offer
         *
         * <p>Plan feature.
         *
         * <p>It is given again and its coupons' codes redeem it again; plans that named it before
         * it was archived do not name it again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Offer> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, OffersUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive an offer
         *
         * <p>Plan feature.
         *
         * <p>It is given again and its coupons' codes redeem it again; plans that named it before
         * it was archived do not name it again.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Offer> unarchive(
                final String idOrCode,
                final OffersUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return Offers.this.exchangeUnarchive(idOrCode, options, requestOptions).sendRaw();
        }
    }
}
