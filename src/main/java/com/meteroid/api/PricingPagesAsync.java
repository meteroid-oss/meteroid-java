// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.PricingPage;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code pricing_pages} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PricingPagesAsync {
    private final PricingPages sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PricingPagesAsync(PricingPages sync) {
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
     * Get a pricing page
     *
     * <p>The product family's self-serve ladder priced in one currency and one option, card by
     * card. A plan is on it once it has a <code>listing.self_serve_rank</code> (<code>
     * PATCH /api/v2/plans/{id}</code>), a published version and is not archived; one with no price
     * in the page's currency is left out, unless sales-led. With no plan ranked, <code>cards</code>
     * is empty.
     *
     * @param family the {@code family} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PricingPage> retrieve(final String family) {
        return retrieve(family, PricingPagesRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * Get a pricing page
     *
     * <p>The product family's self-serve ladder priced in one currency and one option, card by
     * card. A plan is on it once it has a <code>listing.self_serve_rank</code> (<code>
     * PATCH /api/v2/plans/{id}</code>), a published version and is not archived; one with no price
     * in the page's currency is left out, unless sales-led. With no plan ranked, <code>cards</code>
     * is empty.
     *
     * @param family the {@code family} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PricingPage> retrieve(
            final String family, final PricingPagesRetrieveOptions options) {
        return retrieve(family, options, RequestOptions.none());
    }

    /**
     * Get a pricing page
     *
     * <p>The product family's self-serve ladder priced in one currency and one option, card by
     * card. A plan is on it once it has a <code>listing.self_serve_rank</code> (<code>
     * PATCH /api/v2/plans/{id}</code>), a published version and is not archived; one with no price
     * in the page's currency is left out, unless sales-led. With no plan ranked, <code>cards</code>
     * is empty.
     *
     * @param family the {@code family} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PricingPage> retrieve(
            final String family, final RequestOptions requestOptions) {
        return retrieve(family, PricingPagesRetrieveOptions.none(), requestOptions);
    }

    /**
     * Get a pricing page
     *
     * <p>The product family's self-serve ladder priced in one currency and one option, card by
     * card. A plan is on it once it has a <code>listing.self_serve_rank</code> (<code>
     * PATCH /api/v2/plans/{id}</code>), a published version and is not archived; one with no price
     * in the page's currency is left out, unless sales-led. With no plan ranked, <code>cards</code>
     * is empty.
     *
     * @param family the {@code family} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PricingPage> retrieve(
            final String family,
            final PricingPagesRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(family, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get a pricing page
         *
         * <p>The product family's self-serve ladder priced in one currency and one option, card by
         * card. A plan is on it once it has a <code>listing.self_serve_rank</code> (<code>
         * PATCH /api/v2/plans/{id}</code>), a published version and is not archived; one with no
         * price in the page's currency is left out, unless sales-led. With no plan ranked, <code>
         * cards</code> is empty.
         *
         * @param family the {@code family} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PricingPage>> retrieve(final String family) {
            return retrieve(family, PricingPagesRetrieveOptions.none(), RequestOptions.none());
        }

        /**
         * Get a pricing page
         *
         * <p>The product family's self-serve ladder priced in one currency and one option, card by
         * card. A plan is on it once it has a <code>listing.self_serve_rank</code> (<code>
         * PATCH /api/v2/plans/{id}</code>), a published version and is not archived; one with no
         * price in the page's currency is left out, unless sales-led. With no plan ranked, <code>
         * cards</code> is empty.
         *
         * @param family the {@code family} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PricingPage>> retrieve(
                final String family, final PricingPagesRetrieveOptions options) {
            return retrieve(family, options, RequestOptions.none());
        }

        /**
         * Get a pricing page
         *
         * <p>The product family's self-serve ladder priced in one currency and one option, card by
         * card. A plan is on it once it has a <code>listing.self_serve_rank</code> (<code>
         * PATCH /api/v2/plans/{id}</code>), a published version and is not archived; one with no
         * price in the page's currency is left out, unless sales-led. With no plan ranked, <code>
         * cards</code> is empty.
         *
         * @param family the {@code family} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PricingPage>> retrieve(
                final String family, final RequestOptions requestOptions) {
            return retrieve(family, PricingPagesRetrieveOptions.none(), requestOptions);
        }

        /**
         * Get a pricing page
         *
         * <p>The product family's self-serve ladder priced in one currency and one option, card by
         * card. A plan is on it once it has a <code>listing.self_serve_rank</code> (<code>
         * PATCH /api/v2/plans/{id}</code>), a published version and is not archived; one with no
         * price in the page's currency is left out, unless sales-led. With no plan ranked, <code>
         * cards</code> is empty.
         *
         * @param family the {@code family} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PricingPage>> retrieve(
                final String family,
                final PricingPagesRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(family, options, requestOptions).sendRawAsync();
        }
    }
}
