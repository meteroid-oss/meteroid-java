// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.AcceptFeatureRequest;
import com.meteroid.models.CreateFeatureRequest;
import com.meteroid.models.DeclineFeatureRequest;
import com.meteroid.models.FeatureRequest;
import com.meteroid.models.FeatureRequestList;
import com.meteroid.models.FeatureRequestStatus;
import com.meteroid.models.Order;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code feature_requests} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class FeatureRequests {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FeatureRequests(MeteroidHttpClient client) {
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
     * List feature requests
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>; filter by status, customer or feature.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public FeatureRequestsListPage list() {
        return list(FeatureRequestsListOptions.none(), RequestOptions.none());
    }

    /**
     * List feature requests
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>; filter by status, customer or feature.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public FeatureRequestsListPage list(final FeatureRequestsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List feature requests
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>; filter by status, customer or feature.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FeatureRequestsListPage list(final RequestOptions requestOptions) {
        return list(FeatureRequestsListOptions.none(), requestOptions);
    }

    /**
     * List feature requests
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>; filter by status, customer or feature.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FeatureRequestsListPage list(
            final FeatureRequestsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<FeatureRequestList> exchangeList(
            final FeatureRequestsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/feature-requests");
        List<FeatureRequestStatus> value1 = options.status().orElse(null);
        if (value1 != null) {
            Utils.addExplodedQueryParameter(url, "status", value1);
        }
        String value2 = options.customer().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("customer", value2);
        }
        String value3 = options.feature().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("feature", value3);
        }
        String value4 = options.plan().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("plan", value4);
        }
        String value5 = options.addOn().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("add_on", value5);
        }
        String value6 = options.product().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("product", value6);
        }
        Integer value7 = options.limit().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value7));
        }
        String value8 = options.after().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("after", value8);
        }
        Order value9 = options.order().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value9));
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
                .returning(FeatureRequestList.class);
    }

    private FeatureRequestsListPage pageOfList(
            FeatureRequestList response,
            final FeatureRequestsListOptions options,
            final RequestOptions requestOptions) {
        List<FeatureRequest> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new FeatureRequestsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<FeatureRequest> itemsOfList(FeatureRequestList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            FeatureRequestList response, List<FeatureRequest> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a feature request
     *
     * <p>Plan feature.
     *
     * <p>A customer asks for features (access, a trial with <code>trial_days</code>, or more of a
     * limit with <code>value</code>), a plan, an add-on or a product. It lands on the customer,
     * open, and sends <code>feature_request.created</code>.
     *
     * @param createFeatureRequest the request body
     * @return the response body
     */
    public FeatureRequest create(final CreateFeatureRequest createFeatureRequest) {
        return create(
                createFeatureRequest, FeatureRequestsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a feature request
     *
     * <p>Plan feature.
     *
     * <p>A customer asks for features (access, a trial with <code>trial_days</code>, or more of a
     * limit with <code>value</code>), a plan, an add-on or a product. It lands on the customer,
     * open, and sends <code>feature_request.created</code>.
     *
     * @param createFeatureRequest the request body
     * @param options the optional parameters
     * @return the response body
     */
    public FeatureRequest create(
            final CreateFeatureRequest createFeatureRequest,
            final FeatureRequestsCreateOptions options) {
        return create(createFeatureRequest, options, RequestOptions.none());
    }

    /**
     * Create a feature request
     *
     * <p>Plan feature.
     *
     * <p>A customer asks for features (access, a trial with <code>trial_days</code>, or more of a
     * limit with <code>value</code>), a plan, an add-on or a product. It lands on the customer,
     * open, and sends <code>feature_request.created</code>.
     *
     * @param createFeatureRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FeatureRequest create(
            final CreateFeatureRequest createFeatureRequest, final RequestOptions requestOptions) {
        return create(createFeatureRequest, FeatureRequestsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a feature request
     *
     * <p>Plan feature.
     *
     * <p>A customer asks for features (access, a trial with <code>trial_days</code>, or more of a
     * limit with <code>value</code>), a plan, an add-on or a product. It lands on the customer,
     * open, and sends <code>feature_request.created</code>.
     *
     * @param createFeatureRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FeatureRequest create(
            final CreateFeatureRequest createFeatureRequest,
            final FeatureRequestsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createFeatureRequest, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<FeatureRequest> exchangeCreate(
            final CreateFeatureRequest createFeatureRequest,
            final FeatureRequestsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createFeatureRequest, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/feature-requests").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createFeatureRequest)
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
                .returning(FeatureRequest.class);
    }

    /**
     * Get a feature request
     *
     * <p>Plan feature.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public FeatureRequest retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a feature request
     *
     * <p>Plan feature.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FeatureRequest retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<FeatureRequest> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/feature-requests")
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
                .returning(FeatureRequest.class);
    }

    /**
     * Accept a feature request
     *
     * <p>Plan feature.
     *
     * <p>Grants a customer override per feature in <code>grants</code> (every feature as asked when
     * left out) and sends <code>feature_request.resolved</code>. The customer is emailed only with
     * <code>notify_customer</code>.
     *
     * @param id the {@code id} path parameter
     * @param acceptFeatureRequest the request body
     * @return the response body
     */
    public FeatureRequest accept(final String id, final AcceptFeatureRequest acceptFeatureRequest) {
        return accept(
                id,
                acceptFeatureRequest,
                FeatureRequestsAcceptOptions.none(),
                RequestOptions.none());
    }

    /**
     * Accept a feature request
     *
     * <p>Plan feature.
     *
     * <p>Grants a customer override per feature in <code>grants</code> (every feature as asked when
     * left out) and sends <code>feature_request.resolved</code>. The customer is emailed only with
     * <code>notify_customer</code>.
     *
     * @param id the {@code id} path parameter
     * @param acceptFeatureRequest the request body
     * @param options the optional parameters
     * @return the response body
     */
    public FeatureRequest accept(
            final String id,
            final AcceptFeatureRequest acceptFeatureRequest,
            final FeatureRequestsAcceptOptions options) {
        return accept(id, acceptFeatureRequest, options, RequestOptions.none());
    }

    /**
     * Accept a feature request
     *
     * <p>Plan feature.
     *
     * <p>Grants a customer override per feature in <code>grants</code> (every feature as asked when
     * left out) and sends <code>feature_request.resolved</code>. The customer is emailed only with
     * <code>notify_customer</code>.
     *
     * @param id the {@code id} path parameter
     * @param acceptFeatureRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FeatureRequest accept(
            final String id,
            final AcceptFeatureRequest acceptFeatureRequest,
            final RequestOptions requestOptions) {
        return accept(
                id, acceptFeatureRequest, FeatureRequestsAcceptOptions.none(), requestOptions);
    }

    /**
     * Accept a feature request
     *
     * <p>Plan feature.
     *
     * <p>Grants a customer override per feature in <code>grants</code> (every feature as asked when
     * left out) and sends <code>feature_request.resolved</code>. The customer is emailed only with
     * <code>notify_customer</code>.
     *
     * @param id the {@code id} path parameter
     * @param acceptFeatureRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FeatureRequest accept(
            final String id,
            final AcceptFeatureRequest acceptFeatureRequest,
            final FeatureRequestsAcceptOptions options,
            final RequestOptions requestOptions) {
        return exchangeAccept(id, acceptFeatureRequest, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<FeatureRequest> exchangeAccept(
            final String id,
            final AcceptFeatureRequest acceptFeatureRequest,
            final FeatureRequestsAcceptOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(acceptFeatureRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/feature-requests")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("accept")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(acceptFeatureRequest)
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
                .returning(FeatureRequest.class);
    }

    /**
     * Decline a feature request
     *
     * <p>Plan feature.
     *
     * <p>Sends <code>feature_request.resolved</code>. The customer is emailed only with <code>
     * notify_customer</code>.
     *
     * @param id the {@code id} path parameter
     * @param declineFeatureRequest the request body
     * @return the response body
     */
    public FeatureRequest decline(
            final String id, final DeclineFeatureRequest declineFeatureRequest) {
        return decline(
                id,
                declineFeatureRequest,
                FeatureRequestsDeclineOptions.none(),
                RequestOptions.none());
    }

    /**
     * Decline a feature request
     *
     * <p>Plan feature.
     *
     * <p>Sends <code>feature_request.resolved</code>. The customer is emailed only with <code>
     * notify_customer</code>.
     *
     * @param id the {@code id} path parameter
     * @param declineFeatureRequest the request body
     * @param options the optional parameters
     * @return the response body
     */
    public FeatureRequest decline(
            final String id,
            final DeclineFeatureRequest declineFeatureRequest,
            final FeatureRequestsDeclineOptions options) {
        return decline(id, declineFeatureRequest, options, RequestOptions.none());
    }

    /**
     * Decline a feature request
     *
     * <p>Plan feature.
     *
     * <p>Sends <code>feature_request.resolved</code>. The customer is emailed only with <code>
     * notify_customer</code>.
     *
     * @param id the {@code id} path parameter
     * @param declineFeatureRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FeatureRequest decline(
            final String id,
            final DeclineFeatureRequest declineFeatureRequest,
            final RequestOptions requestOptions) {
        return decline(
                id, declineFeatureRequest, FeatureRequestsDeclineOptions.none(), requestOptions);
    }

    /**
     * Decline a feature request
     *
     * <p>Plan feature.
     *
     * <p>Sends <code>feature_request.resolved</code>. The customer is emailed only with <code>
     * notify_customer</code>.
     *
     * @param id the {@code id} path parameter
     * @param declineFeatureRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FeatureRequest decline(
            final String id,
            final DeclineFeatureRequest declineFeatureRequest,
            final FeatureRequestsDeclineOptions options,
            final RequestOptions requestOptions) {
        return exchangeDecline(id, declineFeatureRequest, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<FeatureRequest> exchangeDecline(
            final String id,
            final DeclineFeatureRequest declineFeatureRequest,
            final FeatureRequestsDeclineOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(declineFeatureRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/feature-requests")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("decline")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(declineFeatureRequest)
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
                .returning(FeatureRequest.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List feature requests
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>; filter by status, customer or feature.
         *
         * @return the status, headers and page
         */
        public ApiResponse<FeatureRequestsListPage> list() {
            return list(FeatureRequestsListOptions.none(), RequestOptions.none());
        }

        /**
         * List feature requests
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>; filter by status, customer or feature.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<FeatureRequestsListPage> list(final FeatureRequestsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List feature requests
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>; filter by status, customer or feature.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FeatureRequestsListPage> list(final RequestOptions requestOptions) {
            return list(FeatureRequestsListOptions.none(), requestOptions);
        }

        /**
         * List feature requests
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>; filter by status, customer or feature.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FeatureRequestsListPage> list(
                final FeatureRequestsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<FeatureRequestList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a feature request
         *
         * <p>Plan feature.
         *
         * <p>A customer asks for features (access, a trial with <code>trial_days</code>, or more of
         * a limit with <code>value</code>), a plan, an add-on or a product. It lands on the
         * customer, open, and sends <code>feature_request.created</code>.
         *
         * @param createFeatureRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> create(final CreateFeatureRequest createFeatureRequest) {
            return create(
                    createFeatureRequest,
                    FeatureRequestsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a feature request
         *
         * <p>Plan feature.
         *
         * <p>A customer asks for features (access, a trial with <code>trial_days</code>, or more of
         * a limit with <code>value</code>), a plan, an add-on or a product. It lands on the
         * customer, open, and sends <code>feature_request.created</code>.
         *
         * @param createFeatureRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> create(
                final CreateFeatureRequest createFeatureRequest,
                final FeatureRequestsCreateOptions options) {
            return create(createFeatureRequest, options, RequestOptions.none());
        }

        /**
         * Create a feature request
         *
         * <p>Plan feature.
         *
         * <p>A customer asks for features (access, a trial with <code>trial_days</code>, or more of
         * a limit with <code>value</code>), a plan, an add-on or a product. It lands on the
         * customer, open, and sends <code>feature_request.created</code>.
         *
         * @param createFeatureRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> create(
                final CreateFeatureRequest createFeatureRequest,
                final RequestOptions requestOptions) {
            return create(
                    createFeatureRequest, FeatureRequestsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a feature request
         *
         * <p>Plan feature.
         *
         * <p>A customer asks for features (access, a trial with <code>trial_days</code>, or more of
         * a limit with <code>value</code>), a plan, an add-on or a product. It lands on the
         * customer, open, and sends <code>feature_request.created</code>.
         *
         * @param createFeatureRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> create(
                final CreateFeatureRequest createFeatureRequest,
                final FeatureRequestsCreateOptions options,
                final RequestOptions requestOptions) {
            return FeatureRequests.this
                    .exchangeCreate(createFeatureRequest, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a feature request
         *
         * <p>Plan feature.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a feature request
         *
         * <p>Plan feature.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> retrieve(
                final String id, final RequestOptions requestOptions) {
            return FeatureRequests.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * Accept a feature request
         *
         * <p>Plan feature.
         *
         * <p>Grants a customer override per feature in <code>grants</code> (every feature as asked
         * when left out) and sends <code>feature_request.resolved</code>. The customer is emailed
         * only with <code>notify_customer</code>.
         *
         * @param id the {@code id} path parameter
         * @param acceptFeatureRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> accept(
                final String id, final AcceptFeatureRequest acceptFeatureRequest) {
            return accept(
                    id,
                    acceptFeatureRequest,
                    FeatureRequestsAcceptOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Accept a feature request
         *
         * <p>Plan feature.
         *
         * <p>Grants a customer override per feature in <code>grants</code> (every feature as asked
         * when left out) and sends <code>feature_request.resolved</code>. The customer is emailed
         * only with <code>notify_customer</code>.
         *
         * @param id the {@code id} path parameter
         * @param acceptFeatureRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> accept(
                final String id,
                final AcceptFeatureRequest acceptFeatureRequest,
                final FeatureRequestsAcceptOptions options) {
            return accept(id, acceptFeatureRequest, options, RequestOptions.none());
        }

        /**
         * Accept a feature request
         *
         * <p>Plan feature.
         *
         * <p>Grants a customer override per feature in <code>grants</code> (every feature as asked
         * when left out) and sends <code>feature_request.resolved</code>. The customer is emailed
         * only with <code>notify_customer</code>.
         *
         * @param id the {@code id} path parameter
         * @param acceptFeatureRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> accept(
                final String id,
                final AcceptFeatureRequest acceptFeatureRequest,
                final RequestOptions requestOptions) {
            return accept(
                    id, acceptFeatureRequest, FeatureRequestsAcceptOptions.none(), requestOptions);
        }

        /**
         * Accept a feature request
         *
         * <p>Plan feature.
         *
         * <p>Grants a customer override per feature in <code>grants</code> (every feature as asked
         * when left out) and sends <code>feature_request.resolved</code>. The customer is emailed
         * only with <code>notify_customer</code>.
         *
         * @param id the {@code id} path parameter
         * @param acceptFeatureRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> accept(
                final String id,
                final AcceptFeatureRequest acceptFeatureRequest,
                final FeatureRequestsAcceptOptions options,
                final RequestOptions requestOptions) {
            return FeatureRequests.this
                    .exchangeAccept(id, acceptFeatureRequest, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Decline a feature request
         *
         * <p>Plan feature.
         *
         * <p>Sends <code>feature_request.resolved</code>. The customer is emailed only with <code>
         * notify_customer</code>.
         *
         * @param id the {@code id} path parameter
         * @param declineFeatureRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> decline(
                final String id, final DeclineFeatureRequest declineFeatureRequest) {
            return decline(
                    id,
                    declineFeatureRequest,
                    FeatureRequestsDeclineOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Decline a feature request
         *
         * <p>Plan feature.
         *
         * <p>Sends <code>feature_request.resolved</code>. The customer is emailed only with <code>
         * notify_customer</code>.
         *
         * @param id the {@code id} path parameter
         * @param declineFeatureRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> decline(
                final String id,
                final DeclineFeatureRequest declineFeatureRequest,
                final FeatureRequestsDeclineOptions options) {
            return decline(id, declineFeatureRequest, options, RequestOptions.none());
        }

        /**
         * Decline a feature request
         *
         * <p>Plan feature.
         *
         * <p>Sends <code>feature_request.resolved</code>. The customer is emailed only with <code>
         * notify_customer</code>.
         *
         * @param id the {@code id} path parameter
         * @param declineFeatureRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> decline(
                final String id,
                final DeclineFeatureRequest declineFeatureRequest,
                final RequestOptions requestOptions) {
            return decline(
                    id,
                    declineFeatureRequest,
                    FeatureRequestsDeclineOptions.none(),
                    requestOptions);
        }

        /**
         * Decline a feature request
         *
         * <p>Plan feature.
         *
         * <p>Sends <code>feature_request.resolved</code>. The customer is emailed only with <code>
         * notify_customer</code>.
         *
         * @param id the {@code id} path parameter
         * @param declineFeatureRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FeatureRequest> decline(
                final String id,
                final DeclineFeatureRequest declineFeatureRequest,
                final FeatureRequestsDeclineOptions options,
                final RequestOptions requestOptions) {
            return FeatureRequests.this
                    .exchangeDecline(id, declineFeatureRequest, options, requestOptions)
                    .sendRaw();
        }
    }
}
