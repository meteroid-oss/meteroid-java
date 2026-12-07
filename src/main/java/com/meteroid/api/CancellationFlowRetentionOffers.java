// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateRetentionOffer;
import com.meteroid.models.RetentionOfferDefinition;
import com.meteroid.models.RetentionOfferList;
import com.meteroid.models.UpdateRetentionOffer;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code cancellation_flow.retention_offers} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class CancellationFlowRetentionOffers {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CancellationFlowRetentionOffers(MeteroidHttpClient client) {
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
     * List retention offers
     *
     * <p>Plan feature.
     *
     * <p>The offers the cancel flow can make, newest first; the archived too with <code>
     * include_archived=true</code>.
     *
     * @return the response body
     */
    public RetentionOfferList list() {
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
     * @return the response body
     */
    public RetentionOfferList list(final CancellationFlowRetentionOffersListOptions options) {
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
     * @return the response body
     */
    public RetentionOfferList list(final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public RetentionOfferList list(
            final CancellationFlowRetentionOffersListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionOfferList> exchangeList(
            final CancellationFlowRetentionOffersListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/retention-offers");
        Boolean value1 = options.includeArchived().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value1));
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
                .returning(RetentionOfferList.class);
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
     * @return the response body
     */
    public RetentionOfferDefinition create(final CreateRetentionOffer createRetentionOffer) {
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
     * @return the response body
     */
    public RetentionOfferDefinition create(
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
     * @return the response body
     */
    public RetentionOfferDefinition create(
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
     * @return the response body
     */
    public RetentionOfferDefinition create(
            final CreateRetentionOffer createRetentionOffer,
            final CancellationFlowRetentionOffersCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createRetentionOffer, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionOfferDefinition> exchangeCreate(
            final CreateRetentionOffer createRetentionOffer,
            final CancellationFlowRetentionOffersCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createRetentionOffer, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/retention-offers").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createRetentionOffer)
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
                .returning(RetentionOfferDefinition.class);
    }

    /**
     * Get a retention offer
     *
     * <p>Plan feature.
     *
     * <p>An offer of the cancel flow, archived or not.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public RetentionOfferDefinition retrieve(final String id) {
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
     * @return the response body
     */
    public RetentionOfferDefinition retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionOfferDefinition> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/retention-offers")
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
                .returning(RetentionOfferDefinition.class);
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
     * @return the response body
     */
    public RetentionOfferDefinition update(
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
     * @return the response body
     */
    public RetentionOfferDefinition update(
            final String id,
            final UpdateRetentionOffer updateRetentionOffer,
            final RequestOptions requestOptions) {
        return exchangeUpdate(id, updateRetentionOffer, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionOfferDefinition> exchangeUpdate(
            final String id,
            final UpdateRetentionOffer updateRetentionOffer,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateRetentionOffer, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/retention-offers")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PATCH", url)
                .json(updateRetentionOffer)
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
                .returning(RetentionOfferDefinition.class);
    }

    /**
     * Archive a retention offer
     *
     * <p>Plan feature.
     *
     * <p>The flow makes it no more: the reasons naming it make none. Repeating it changes nothing.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public RetentionOfferDefinition archive(final String id) {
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
     * @return the response body
     */
    public RetentionOfferDefinition archive(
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
     * @return the response body
     */
    public RetentionOfferDefinition archive(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public RetentionOfferDefinition archive(
            final String id,
            final CancellationFlowRetentionOffersArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionOfferDefinition> exchangeArchive(
            final String id,
            final CancellationFlowRetentionOffersArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/retention-offers")
                        .addPathSegment(Utils.pathSegment("id", id))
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
                .returning(RetentionOfferDefinition.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferList> list() {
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferList> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferList> list(final RequestOptions requestOptions) {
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferList> list(
                final CancellationFlowRetentionOffersListOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlowRetentionOffers.this
                    .exchangeList(options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> create(
                final CreateRetentionOffer createRetentionOffer,
                final CancellationFlowRetentionOffersCreateOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlowRetentionOffers.this
                    .exchangeCreate(createRetentionOffer, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a retention offer
         *
         * <p>Plan feature.
         *
         * <p>An offer of the cancel flow, archived or not.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> retrieve(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> retrieve(
                final String id, final RequestOptions requestOptions) {
            return CancellationFlowRetentionOffers.this
                    .exchangeRetrieve(id, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> update(
                final String id,
                final UpdateRetentionOffer updateRetentionOffer,
                final RequestOptions requestOptions) {
            return CancellationFlowRetentionOffers.this
                    .exchangeUpdate(id, updateRetentionOffer, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> archive(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> archive(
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> archive(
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
         * @return the status, headers and body
         */
        public ApiResponse<RetentionOfferDefinition> archive(
                final String id,
                final CancellationFlowRetentionOffersArchiveOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlowRetentionOffers.this
                    .exchangeArchive(id, options, requestOptions)
                    .sendRaw();
        }
    }
}
