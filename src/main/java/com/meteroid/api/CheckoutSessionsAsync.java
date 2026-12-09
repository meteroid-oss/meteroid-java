// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CheckoutSession;
import com.meteroid.models.CheckoutSessionList;
import com.meteroid.models.CreateCheckoutSession;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code checkout_sessions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CheckoutSessionsAsync {
    private final CheckoutSessions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CheckoutSessionsAsync(CheckoutSessions sync) {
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
     * List checkout sessions
     *
     * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by cursor,
     * without their page (<code>url</code>, read on a single one). Top-up checkouts are not listed.
     *
     * @return the page, once received
     */
    public CompletableFuture<CheckoutSessionsListAsyncPage> list() {
        return list(CheckoutSessionsListOptions.none(), RequestOptions.none());
    }

    /**
     * List checkout sessions
     *
     * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by cursor,
     * without their page (<code>url</code>, read on a single one). Top-up checkouts are not listed.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<CheckoutSessionsListAsyncPage> list(
            final CheckoutSessionsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List checkout sessions
     *
     * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by cursor,
     * without their page (<code>url</code>, read on a single one). Top-up checkouts are not listed.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CheckoutSessionsListAsyncPage> list(
            final RequestOptions requestOptions) {
        return list(CheckoutSessionsListOptions.none(), requestOptions);
    }

    /**
     * List checkout sessions
     *
     * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by cursor,
     * without their page (<code>url</code>, read on a single one). Top-up checkouts are not listed.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CheckoutSessionsListAsyncPage> list(
            final CheckoutSessionsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private CheckoutSessionsListAsyncPage pageOfList(
            CheckoutSessionList response,
            final CheckoutSessionsListOptions options,
            final RequestOptions requestOptions) {
        List<CheckoutSession> items = CheckoutSessions.itemsOfList(response);
        String next = CheckoutSessions.nextOfList(response, items, options.after().orElse(null));
        return new CheckoutSessionsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a checkout session
     *
     * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions</code>
     * checks a subscription. The customer pays on <code>url</code>, which creates the subscription.
     * Expires in an hour unless <code>expires_in_hours</code> says otherwise.
     *
     * @param createCheckoutSession the request body
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> create(
            final CreateCheckoutSession createCheckoutSession) {
        return create(
                createCheckoutSession, CheckoutSessionsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a checkout session
     *
     * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions</code>
     * checks a subscription. The customer pays on <code>url</code>, which creates the subscription.
     * Expires in an hour unless <code>expires_in_hours</code> says otherwise.
     *
     * @param createCheckoutSession the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> create(
            final CreateCheckoutSession createCheckoutSession,
            final CheckoutSessionsCreateOptions options) {
        return create(createCheckoutSession, options, RequestOptions.none());
    }

    /**
     * Create a checkout session
     *
     * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions</code>
     * checks a subscription. The customer pays on <code>url</code>, which creates the subscription.
     * Expires in an hour unless <code>expires_in_hours</code> says otherwise.
     *
     * @param createCheckoutSession the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> create(
            final CreateCheckoutSession createCheckoutSession,
            final RequestOptions requestOptions) {
        return create(createCheckoutSession, CheckoutSessionsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a checkout session
     *
     * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions</code>
     * checks a subscription. The customer pays on <code>url</code>, which creates the subscription.
     * Expires in an hour unless <code>expires_in_hours</code> says otherwise.
     *
     * @param createCheckoutSession the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> create(
            final CreateCheckoutSession createCheckoutSession,
            final CheckoutSessionsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createCheckoutSession, options, requestOptions).sendAsync();
    }

    /**
     * Get a checkout session
     *
     * <p>With its hosted page while the customer can pay.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a checkout session
     *
     * <p>With its hosted page while the customer can pay.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * Cancel a checkout session
     *
     * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
     * </code>); its page then refuses the payment.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> cancel(final String id) {
        return cancel(id, CheckoutSessionsCancelOptions.none(), RequestOptions.none());
    }

    /**
     * Cancel a checkout session
     *
     * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
     * </code>); its page then refuses the payment.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> cancel(
            final String id, final CheckoutSessionsCancelOptions options) {
        return cancel(id, options, RequestOptions.none());
    }

    /**
     * Cancel a checkout session
     *
     * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
     * </code>); its page then refuses the payment.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> cancel(
            final String id, final RequestOptions requestOptions) {
        return cancel(id, CheckoutSessionsCancelOptions.none(), requestOptions);
    }

    /**
     * Cancel a checkout session
     *
     * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
     * </code>); its page then refuses the payment.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> cancel(
            final String id,
            final CheckoutSessionsCancelOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCancel(id, options, requestOptions).sendAsync();
    }

    /**
     * Complete a checkout on the test gateway
     *
     * <p>Pays a checkout as its hosted page would, with a new test card that succeeds, for the
     * amount the page shows: what the customer's payment does follows, its subscription created (
     * <code>on_checkout</code>: activated), its plan changed or its add-ons bought. For tests and
     * server-side integrations on a test instance: only a checkout whose customer pays by card on
     * the test gateway is completed this way.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> complete(final String id) {
        return complete(id, CheckoutSessionsCompleteOptions.none(), RequestOptions.none());
    }

    /**
     * Complete a checkout on the test gateway
     *
     * <p>Pays a checkout as its hosted page would, with a new test card that succeeds, for the
     * amount the page shows: what the customer's payment does follows, its subscription created (
     * <code>on_checkout</code>: activated), its plan changed or its add-ons bought. For tests and
     * server-side integrations on a test instance: only a checkout whose customer pays by card on
     * the test gateway is completed this way.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> complete(
            final String id, final CheckoutSessionsCompleteOptions options) {
        return complete(id, options, RequestOptions.none());
    }

    /**
     * Complete a checkout on the test gateway
     *
     * <p>Pays a checkout as its hosted page would, with a new test card that succeeds, for the
     * amount the page shows: what the customer's payment does follows, its subscription created (
     * <code>on_checkout</code>: activated), its plan changed or its add-ons bought. For tests and
     * server-side integrations on a test instance: only a checkout whose customer pays by card on
     * the test gateway is completed this way.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> complete(
            final String id, final RequestOptions requestOptions) {
        return complete(id, CheckoutSessionsCompleteOptions.none(), requestOptions);
    }

    /**
     * Complete a checkout on the test gateway
     *
     * <p>Pays a checkout as its hosted page would, with a new test card that succeeds, for the
     * amount the page shows: what the customer's payment does follows, its subscription created (
     * <code>on_checkout</code>: activated), its plan changed or its add-ons bought. For tests and
     * server-side integrations on a test instance: only a checkout whose customer pays by card on
     * the test gateway is completed this way.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CheckoutSession> complete(
            final String id,
            final CheckoutSessionsCompleteOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeComplete(id, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List checkout sessions
         *
         * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by
         * cursor, without their page (<code>url</code>, read on a single one). Top-up checkouts are
         * not listed.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSessionsListAsyncPage>> list() {
            return list(CheckoutSessionsListOptions.none(), RequestOptions.none());
        }

        /**
         * List checkout sessions
         *
         * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by
         * cursor, without their page (<code>url</code>, read on a single one). Top-up checkouts are
         * not listed.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSessionsListAsyncPage>> list(
                final CheckoutSessionsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List checkout sessions
         *
         * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by
         * cursor, without their page (<code>url</code>, read on a single one). Top-up checkouts are
         * not listed.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSessionsListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(CheckoutSessionsListOptions.none(), requestOptions);
        }

        /**
         * List checkout sessions
         *
         * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by
         * cursor, without their page (<code>url</code>, read on a single one). Top-up checkouts are
         * not listed.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSessionsListAsyncPage>> list(
                final CheckoutSessionsListOptions options, final RequestOptions requestOptions) {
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
         * Create a checkout session
         *
         * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions
         * </code> checks a subscription. The customer pays on <code>url</code>, which creates the
         * subscription. Expires in an hour unless <code>expires_in_hours</code> says otherwise.
         *
         * @param createCheckoutSession the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> create(
                final CreateCheckoutSession createCheckoutSession) {
            return create(
                    createCheckoutSession,
                    CheckoutSessionsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a checkout session
         *
         * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions
         * </code> checks a subscription. The customer pays on <code>url</code>, which creates the
         * subscription. Expires in an hour unless <code>expires_in_hours</code> says otherwise.
         *
         * @param createCheckoutSession the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> create(
                final CreateCheckoutSession createCheckoutSession,
                final CheckoutSessionsCreateOptions options) {
            return create(createCheckoutSession, options, RequestOptions.none());
        }

        /**
         * Create a checkout session
         *
         * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions
         * </code> checks a subscription. The customer pays on <code>url</code>, which creates the
         * subscription. Expires in an hour unless <code>expires_in_hours</code> says otherwise.
         *
         * @param createCheckoutSession the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> create(
                final CreateCheckoutSession createCheckoutSession,
                final RequestOptions requestOptions) {
            return create(
                    createCheckoutSession, CheckoutSessionsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a checkout session
         *
         * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions
         * </code> checks a subscription. The customer pays on <code>url</code>, which creates the
         * subscription. Expires in an hour unless <code>expires_in_hours</code> says otherwise.
         *
         * @param createCheckoutSession the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> create(
                final CreateCheckoutSession createCheckoutSession,
                final CheckoutSessionsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createCheckoutSession, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a checkout session
         *
         * <p>With its hosted page while the customer can pay.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a checkout session
         *
         * <p>With its hosted page while the customer can pay.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * Cancel a checkout session
         *
         * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
         * </code>); its page then refuses the payment.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> cancel(final String id) {
            return cancel(id, CheckoutSessionsCancelOptions.none(), RequestOptions.none());
        }

        /**
         * Cancel a checkout session
         *
         * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
         * </code>); its page then refuses the payment.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> cancel(
                final String id, final CheckoutSessionsCancelOptions options) {
            return cancel(id, options, RequestOptions.none());
        }

        /**
         * Cancel a checkout session
         *
         * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
         * </code>); its page then refuses the payment.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> cancel(
                final String id, final RequestOptions requestOptions) {
            return cancel(id, CheckoutSessionsCancelOptions.none(), requestOptions);
        }

        /**
         * Cancel a checkout session
         *
         * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
         * </code>); its page then refuses the payment.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> cancel(
                final String id,
                final CheckoutSessionsCancelOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCancel(id, options, requestOptions).sendRawAsync();
        }

        /**
         * Complete a checkout on the test gateway
         *
         * <p>Pays a checkout as its hosted page would, with a new test card that succeeds, for the
         * amount the page shows: what the customer's payment does follows, its subscription created
         * (<code>on_checkout</code>: activated), its plan changed or its add-ons bought. For tests
         * and server-side integrations on a test instance: only a checkout whose customer pays by
         * card on the test gateway is completed this way.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> complete(final String id) {
            return complete(id, CheckoutSessionsCompleteOptions.none(), RequestOptions.none());
        }

        /**
         * Complete a checkout on the test gateway
         *
         * <p>Pays a checkout as its hosted page would, with a new test card that succeeds, for the
         * amount the page shows: what the customer's payment does follows, its subscription created
         * (<code>on_checkout</code>: activated), its plan changed or its add-ons bought. For tests
         * and server-side integrations on a test instance: only a checkout whose customer pays by
         * card on the test gateway is completed this way.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> complete(
                final String id, final CheckoutSessionsCompleteOptions options) {
            return complete(id, options, RequestOptions.none());
        }

        /**
         * Complete a checkout on the test gateway
         *
         * <p>Pays a checkout as its hosted page would, with a new test card that succeeds, for the
         * amount the page shows: what the customer's payment does follows, its subscription created
         * (<code>on_checkout</code>: activated), its plan changed or its add-ons bought. For tests
         * and server-side integrations on a test instance: only a checkout whose customer pays by
         * card on the test gateway is completed this way.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> complete(
                final String id, final RequestOptions requestOptions) {
            return complete(id, CheckoutSessionsCompleteOptions.none(), requestOptions);
        }

        /**
         * Complete a checkout on the test gateway
         *
         * <p>Pays a checkout as its hosted page would, with a new test card that succeeds, for the
         * amount the page shows: what the customer's payment does follows, its subscription created
         * (<code>on_checkout</code>: activated), its plan changed or its add-ons bought. For tests
         * and server-side integrations on a test instance: only a checkout whose customer pays by
         * card on the test gateway is completed this way.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CheckoutSession>> complete(
                final String id,
                final CheckoutSessionsCompleteOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeComplete(id, options, requestOptions).sendRawAsync();
        }
    }
}
