// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.PricingPage;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code pricing_pages} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class PricingPages {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PricingPages(MeteroidHttpClient client) {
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
     * Get a pricing page
     *
     * <p>The product family's self-serve ladder priced in one currency and one option, card by
     * card. A plan is on it once it has a <code>listing.self_serve_rank</code> (<code>
     * PATCH /api/v2/plans/{id}</code>), a published version and is not archived; one with no price
     * in the page's currency is left out, unless sales-led. With no plan ranked, <code>cards</code>
     * is empty.
     *
     * @param family the {@code family} path parameter
     * @return the response body
     */
    public PricingPage retrieve(final String family) {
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
     * @return the response body
     */
    public PricingPage retrieve(final String family, final PricingPagesRetrieveOptions options) {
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
     * @return the response body
     */
    public PricingPage retrieve(final String family, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public PricingPage retrieve(
            final String family,
            final PricingPagesRetrieveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(family, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<PricingPage> exchangeRetrieve(
            final String family,
            final PricingPagesRetrieveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(family, "family");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/pricing-pages")
                        .addPathSegment(Utils.pathSegment("family", family));
        String value1 = options.currency().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("currency", value1);
        }
        String value2 = options.option().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("option", value2);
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
                .returning(PricingPage.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<PricingPage> retrieve(final String family) {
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
         * @return the status, headers and body
         */
        public ApiResponse<PricingPage> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<PricingPage> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<PricingPage> retrieve(
                final String family,
                final PricingPagesRetrieveOptions options,
                final RequestOptions requestOptions) {
            return PricingPages.this.exchangeRetrieve(family, options, requestOptions).sendRaw();
        }
    }
}
