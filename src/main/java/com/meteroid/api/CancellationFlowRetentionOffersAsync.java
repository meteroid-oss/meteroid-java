// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateRetentionOffer;
import com.meteroid.models.RetentionOfferDefinition;
import com.meteroid.models.RetentionOfferList;
import com.meteroid.models.UpdateRetentionOffer;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code cancellation_flow.retention_offers} operations, without blocking: each method returns
 * a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CancellationFlowRetentionOffersAsync {
    private final CancellationFlowRetentionOffers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CancellationFlowRetentionOffersAsync(CancellationFlowRetentionOffers sync) {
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
     * List retention offers
     *
     * <p>Plan feature.
     *
     * <p>The offers the cancel flow can make, newest first; the archived too with <code>
     * include_archived=true</code>.
     *
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferList> list() {
        return list(CancellationFlowRetentionOffersListOptions.none(), RequestOptions.none());
    }

    /**
     * List retention offers
     *
     * <p>Plan feature.
     *
     * <p>The offers the cancel flow can make, newest first; the archived too with <code>
     * include_archived=true</code>.
     *
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferList> list(
            final CancellationFlowRetentionOffersListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List retention offers
     *
     * <p>Plan feature.
     *
     * <p>The offers the cancel flow can make, newest first; the archived too with <code>
     * include_archived=true</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferList> list(final RequestOptions requestOptions) {
        return list(CancellationFlowRetentionOffersListOptions.none(), requestOptions);
    }

    /**
     * List retention offers
     *
     * <p>Plan feature.
     *
     * <p>The offers the cancel flow can make, newest first; the archived too with <code>
     * include_archived=true</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferList> list(
            final CancellationFlowRetentionOffersListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions).sendAsync();
    }

    /**
     * Create a retention offer
     *
     * <p>Plan feature.
     *
     * <p>An offer the cancel flow makes for the reasons naming it: a discount coupon, a plan
     * change, an offer of the catalog, or a call from the team.
     *
     * @param createRetentionOffer the request body
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> create(
            final CreateRetentionOffer createRetentionOffer) {
        return create(
                createRetentionOffer,
                CancellationFlowRetentionOffersCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a retention offer
     *
     * <p>Plan feature.
     *
     * <p>An offer the cancel flow makes for the reasons naming it: a discount coupon, a plan
     * change, an offer of the catalog, or a call from the team.
     *
     * @param createRetentionOffer the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> create(
            final CreateRetentionOffer createRetentionOffer,
            final CancellationFlowRetentionOffersCreateOptions options) {
        return create(createRetentionOffer, options, RequestOptions.none());
    }

    /**
     * Create a retention offer
     *
     * <p>Plan feature.
     *
     * <p>An offer the cancel flow makes for the reasons naming it: a discount coupon, a plan
     * change, an offer of the catalog, or a call from the team.
     *
     * @param createRetentionOffer the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> create(
            final CreateRetentionOffer createRetentionOffer, final RequestOptions requestOptions) {
        return create(
                createRetentionOffer,
                CancellationFlowRetentionOffersCreateOptions.none(),
                requestOptions);
    }

    /**
     * Create a retention offer
     *
     * <p>Plan feature.
     *
     * <p>An offer the cancel flow makes for the reasons naming it: a discount coupon, a plan
     * change, an offer of the catalog, or a call from the team.
     *
     * @param createRetentionOffer the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> create(
            final CreateRetentionOffer createRetentionOffer,
            final CancellationFlowRetentionOffersCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createRetentionOffer, options, requestOptions).sendAsync();
    }

    /**
     * Get a retention offer
     *
     * <p>Plan feature.
     *
     * <p>An offer of the cancel flow, archived or not.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a retention offer
     *
     * <p>Plan feature.
     *
     * <p>An offer of the cancel flow, archived or not.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * Update a retention offer
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of a live offer; its kind is fixed. The reasons naming it make it as edited.
     *
     * @param id the {@code id} path parameter
     * @param updateRetentionOffer the request body
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> update(
            final String id, final UpdateRetentionOffer updateRetentionOffer) {
        return update(id, updateRetentionOffer, RequestOptions.none());
    }

    /**
     * Update a retention offer
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of a live offer; its kind is fixed. The reasons naming it make it as edited.
     *
     * @param id the {@code id} path parameter
     * @param updateRetentionOffer the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> update(
            final String id,
            final UpdateRetentionOffer updateRetentionOffer,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, updateRetentionOffer, requestOptions).sendAsync();
    }

    /**
     * Archive a retention offer
     *
     * <p>Plan feature.
     *
     * <p>The flow makes it no more: the reasons naming it make none. Repeating it changes nothing.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> archive(final String id) {
        return archive(
                id, CancellationFlowRetentionOffersArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a retention offer
     *
     * <p>Plan feature.
     *
     * <p>The flow makes it no more: the reasons naming it make none. Repeating it changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> archive(
            final String id, final CancellationFlowRetentionOffersArchiveOptions options) {
        return archive(id, options, RequestOptions.none());
    }

    /**
     * Archive a retention offer
     *
     * <p>Plan feature.
     *
     * <p>The flow makes it no more: the reasons naming it make none. Repeating it changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> archive(
            final String id, final RequestOptions requestOptions) {
        return archive(id, CancellationFlowRetentionOffersArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a retention offer
     *
     * <p>Plan feature.
     *
     * <p>The flow makes it no more: the reasons naming it make none. Repeating it changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RetentionOfferDefinition> archive(
            final String id,
            final CancellationFlowRetentionOffersArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(id, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List retention offers
         *
         * <p>Plan feature.
         *
         * <p>The offers the cancel flow can make, newest first; the archived too with <code>
         * include_archived=true</code>.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferList>> list() {
            return list(CancellationFlowRetentionOffersListOptions.none(), RequestOptions.none());
        }

        /**
         * List retention offers
         *
         * <p>Plan feature.
         *
         * <p>The offers the cancel flow can make, newest first; the archived too with <code>
         * include_archived=true</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferList>> list(
                final CancellationFlowRetentionOffersListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List retention offers
         *
         * <p>Plan feature.
         *
         * <p>The offers the cancel flow can make, newest first; the archived too with <code>
         * include_archived=true</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferList>> list(
                final RequestOptions requestOptions) {
            return list(CancellationFlowRetentionOffersListOptions.none(), requestOptions);
        }

        /**
         * List retention offers
         *
         * <p>Plan feature.
         *
         * <p>The offers the cancel flow can make, newest first; the archived too with <code>
         * include_archived=true</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferList>> list(
                final CancellationFlowRetentionOffersListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions).sendRawAsync();
        }

        /**
         * Create a retention offer
         *
         * <p>Plan feature.
         *
         * <p>An offer the cancel flow makes for the reasons naming it: a discount coupon, a plan
         * change, an offer of the catalog, or a call from the team.
         *
         * @param createRetentionOffer the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> create(
                final CreateRetentionOffer createRetentionOffer) {
            return create(
                    createRetentionOffer,
                    CancellationFlowRetentionOffersCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a retention offer
         *
         * <p>Plan feature.
         *
         * <p>An offer the cancel flow makes for the reasons naming it: a discount coupon, a plan
         * change, an offer of the catalog, or a call from the team.
         *
         * @param createRetentionOffer the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> create(
                final CreateRetentionOffer createRetentionOffer,
                final CancellationFlowRetentionOffersCreateOptions options) {
            return create(createRetentionOffer, options, RequestOptions.none());
        }

        /**
         * Create a retention offer
         *
         * <p>Plan feature.
         *
         * <p>An offer the cancel flow makes for the reasons naming it: a discount coupon, a plan
         * change, an offer of the catalog, or a call from the team.
         *
         * @param createRetentionOffer the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> create(
                final CreateRetentionOffer createRetentionOffer,
                final RequestOptions requestOptions) {
            return create(
                    createRetentionOffer,
                    CancellationFlowRetentionOffersCreateOptions.none(),
                    requestOptions);
        }

        /**
         * Create a retention offer
         *
         * <p>Plan feature.
         *
         * <p>An offer the cancel flow makes for the reasons naming it: a discount coupon, a plan
         * change, an offer of the catalog, or a call from the team.
         *
         * @param createRetentionOffer the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> create(
                final CreateRetentionOffer createRetentionOffer,
                final CancellationFlowRetentionOffersCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createRetentionOffer, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a retention offer
         *
         * <p>Plan feature.
         *
         * <p>An offer of the cancel flow, archived or not.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a retention offer
         *
         * <p>Plan feature.
         *
         * <p>An offer of the cancel flow, archived or not.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * Update a retention offer
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of a live offer; its kind is fixed. The reasons naming it make it as
         * edited.
         *
         * @param id the {@code id} path parameter
         * @param updateRetentionOffer the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> update(
                final String id, final UpdateRetentionOffer updateRetentionOffer) {
            return update(id, updateRetentionOffer, RequestOptions.none());
        }

        /**
         * Update a retention offer
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of a live offer; its kind is fixed. The reasons naming it make it as
         * edited.
         *
         * @param id the {@code id} path parameter
         * @param updateRetentionOffer the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> update(
                final String id,
                final UpdateRetentionOffer updateRetentionOffer,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, updateRetentionOffer, requestOptions).sendRawAsync();
        }

        /**
         * Archive a retention offer
         *
         * <p>Plan feature.
         *
         * <p>The flow makes it no more: the reasons naming it make none. Repeating it changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> archive(final String id) {
            return archive(
                    id,
                    CancellationFlowRetentionOffersArchiveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Archive a retention offer
         *
         * <p>Plan feature.
         *
         * <p>The flow makes it no more: the reasons naming it make none. Repeating it changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> archive(
                final String id, final CancellationFlowRetentionOffersArchiveOptions options) {
            return archive(id, options, RequestOptions.none());
        }

        /**
         * Archive a retention offer
         *
         * <p>Plan feature.
         *
         * <p>The flow makes it no more: the reasons naming it make none. Repeating it changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> archive(
                final String id, final RequestOptions requestOptions) {
            return archive(
                    id, CancellationFlowRetentionOffersArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a retention offer
         *
         * <p>Plan feature.
         *
         * <p>The flow makes it no more: the reasons naming it make none. Repeating it changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionOfferDefinition>> archive(
                final String id,
                final CancellationFlowRetentionOffersArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(id, options, requestOptions).sendRawAsync();
        }
    }
}
