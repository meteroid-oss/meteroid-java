// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateOffer;
import com.meteroid.models.Offer;
import com.meteroid.models.OfferList;
import com.meteroid.models.UpdateOffer;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code offers} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class OffersAsync {
    private final Offers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OffersAsync(Offers sync) {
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
     * List offers
     *
     * <p>Plan feature.
     *
     * <p>The catalog's offers, newest first unless <code>order=asc</code>. A plan's own start offer
     * is not listed.
     *
     * @return the page, once received
     */
    public CompletableFuture<OffersListAsyncPage> list() {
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
     * @return the page, once received
     */
    public CompletableFuture<OffersListAsyncPage> list(final OffersListOptions options) {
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
     * @return the page, once received
     */
    public CompletableFuture<OffersListAsyncPage> list(final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<OffersListAsyncPage> list(
            final OffersListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private OffersListAsyncPage pageOfList(
            OfferList response,
            final OffersListOptions options,
            final RequestOptions requestOptions) {
        List<Offer> items = Offers.itemsOfList(response);
        String next = Offers.nextOfList(response, items, options.after().orElse(null));
        return new OffersListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> create(final CreateOffer createOffer) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> create(
            final CreateOffer createOffer, final OffersCreateOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> create(
            final CreateOffer createOffer, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> create(
            final CreateOffer createOffer,
            final OffersCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createOffer, options, requestOptions).sendAsync();
    }

    /**
     * Get an offer
     *
     * <p>Plan feature.
     *
     * <p>A catalog offer, or a plan's or a discount coupon's own (<code>catalog: false</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Offer> retrieve(final String idOrCode) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> update(final String idOrCode, final UpdateOffer updateOffer) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> update(
            final String idOrCode,
            final UpdateOffer updateOffer,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateOffer, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> archive(final String idOrCode) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> archive(
            final String idOrCode, final OffersArchiveOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> archive(
            final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> archive(
            final String idOrCode,
            final OffersArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> unarchive(final String idOrCode) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> unarchive(
            final String idOrCode, final OffersUnarchiveOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> unarchive(
            final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Offer> unarchive(
            final String idOrCode,
            final OffersUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OffersListAsyncPage>> list() {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OffersListAsyncPage>> list(
                final OffersListOptions options) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OffersListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OffersListAsyncPage>> list(
                final OffersListOptions options, final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(response.body(), options, requestOptions)));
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> create(final CreateOffer createOffer) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> create(
                final CreateOffer createOffer,
                final OffersCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createOffer, options, requestOptions).sendRawAsync();
        }

        /**
         * Get an offer
         *
         * <p>Plan feature.
         *
         * <p>A catalog offer, or a plan's or a discount coupon's own (<code>catalog: false</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> retrieve(final String idOrCode) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> update(
                final String idOrCode, final UpdateOffer updateOffer) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> update(
                final String idOrCode,
                final UpdateOffer updateOffer,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateOffer, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> archive(final String idOrCode) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> archive(
                final String idOrCode,
                final OffersArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> unarchive(final String idOrCode) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Offer>> unarchive(
                final String idOrCode,
                final OffersUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
