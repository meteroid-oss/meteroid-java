// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.AcceptFeatureRequest;
import com.meteroid.models.CreateFeatureRequest;
import com.meteroid.models.DeclineFeatureRequest;
import com.meteroid.models.FeatureRequest;
import com.meteroid.models.FeatureRequestList;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code feature_requests} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FeatureRequestsAsync {
    private final FeatureRequests sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FeatureRequestsAsync(FeatureRequests sync) {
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
     * List feature requests
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>; filter by status, customer or feature.
     *
     * @return the page, once received
     */
    public CompletableFuture<FeatureRequestsListAsyncPage> list() {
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
     * @return the page, once received
     */
    public CompletableFuture<FeatureRequestsListAsyncPage> list(
            final FeatureRequestsListOptions options) {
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
     * @return the page, once received
     */
    public CompletableFuture<FeatureRequestsListAsyncPage> list(
            final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<FeatureRequestsListAsyncPage> list(
            final FeatureRequestsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private FeatureRequestsListAsyncPage pageOfList(
            FeatureRequestList response,
            final FeatureRequestsListOptions options,
            final RequestOptions requestOptions) {
        List<FeatureRequest> items = FeatureRequests.itemsOfList(response);
        String next = FeatureRequests.nextOfList(response, items, options.after().orElse(null));
        return new FeatureRequestsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> create(
            final CreateFeatureRequest createFeatureRequest) {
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> create(
            final CreateFeatureRequest createFeatureRequest,
            final FeatureRequestsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createFeatureRequest, options, requestOptions).sendAsync();
    }

    /**
     * Get a feature request
     *
     * <p>Plan feature.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a feature request
     *
     * <p>Plan feature.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> accept(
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
     * <p>Grants a customer override per feature in <code>grants</code> (every feature as asked when
     * left out) and sends <code>feature_request.resolved</code>. The customer is emailed only with
     * <code>notify_customer</code>.
     *
     * @param id the {@code id} path parameter
     * @param acceptFeatureRequest the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> accept(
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> accept(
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> accept(
            final String id,
            final AcceptFeatureRequest acceptFeatureRequest,
            final FeatureRequestsAcceptOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeAccept(id, acceptFeatureRequest, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> decline(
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> decline(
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> decline(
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
     * @return the response body, once received
     */
    public CompletableFuture<FeatureRequest> decline(
            final String id,
            final DeclineFeatureRequest declineFeatureRequest,
            final FeatureRequestsDeclineOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDecline(id, declineFeatureRequest, options, requestOptions).sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequestsListAsyncPage>> list() {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequestsListAsyncPage>> list(
                final FeatureRequestsListOptions options) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequestsListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequestsListAsyncPage>> list(
                final FeatureRequestsListOptions options, final RequestOptions requestOptions) {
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
         * Create a feature request
         *
         * <p>Plan feature.
         *
         * <p>A customer asks for features (access, a trial with <code>trial_days</code>, or more of
         * a limit with <code>value</code>), a plan, an add-on or a product. It lands on the
         * customer, open, and sends <code>feature_request.created</code>.
         *
         * @param createFeatureRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> create(
                final CreateFeatureRequest createFeatureRequest) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> create(
                final CreateFeatureRequest createFeatureRequest,
                final FeatureRequestsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createFeatureRequest, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a feature request
         *
         * <p>Plan feature.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a feature request
         *
         * <p>Plan feature.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> accept(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> accept(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> accept(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> accept(
                final String id,
                final AcceptFeatureRequest acceptFeatureRequest,
                final FeatureRequestsAcceptOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeAccept(id, acceptFeatureRequest, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> decline(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> decline(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> decline(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FeatureRequest>> decline(
                final String id,
                final DeclineFeatureRequest declineFeatureRequest,
                final FeatureRequestsDeclineOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDecline(id, declineFeatureRequest, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
