// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CheckoutSession;
import com.meteroid.models.CheckoutSessionList;
import com.meteroid.models.CheckoutStatus;
import com.meteroid.models.CreateCheckoutSession;
import com.meteroid.models.Order;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code checkout_sessions} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CheckoutSessions {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CheckoutSessions(MeteroidHttpClient client) {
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
     * List checkout sessions
     *
     * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by cursor,
     * without their page (<code>url</code>, read on a single one). Top-up checkouts are not listed.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public CheckoutSessionsListPage list() {
        return list(CheckoutSessionsListOptions.none(), RequestOptions.none());
    }

    /**
     * List checkout sessions
     *
     * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by cursor,
     * without their page (<code>url</code>, read on a single one). Top-up checkouts are not listed.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public CheckoutSessionsListPage list(final CheckoutSessionsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List checkout sessions
     *
     * <p>The tenant's plan checkouts, newest first unless <code>order=asc</code>, paged by cursor,
     * without their page (<code>url</code>, read on a single one). Top-up checkouts are not listed.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CheckoutSessionsListPage list(final RequestOptions requestOptions) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public CheckoutSessionsListPage list(
            final CheckoutSessionsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<CheckoutSessionList> exchangeList(
            final CheckoutSessionsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/checkout-sessions");
        Integer value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        String value2 = options.after().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("after", value2);
        }
        Order value3 = options.order().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value3));
        }
        String value4 = options.customer().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("customer", value4);
        }
        String value5 = options.subscription().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("subscription", value5);
        }
        List<CheckoutStatus> value6 = options.status().orElse(null);
        if (value6 != null) {
            Utils.addExplodedQueryParameter(url, "status", value6);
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
                .returning(CheckoutSessionList.class);
    }

    private CheckoutSessionsListPage pageOfList(
            CheckoutSessionList response,
            final CheckoutSessionsListOptions options,
            final RequestOptions requestOptions) {
        List<CheckoutSession> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new CheckoutSessionsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<CheckoutSession> itemsOfList(CheckoutSessionList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            CheckoutSessionList response, List<CheckoutSession> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a checkout session
     *
     * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions</code>
     * checks a subscription. The customer pays on <code>url</code>, which creates the subscription.
     * Expires in an hour unless <code>expires_in_hours</code> says otherwise.
     *
     * @param createCheckoutSession the request body
     * @return the response body
     */
    public CheckoutSession create(final CreateCheckoutSession createCheckoutSession) {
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
     * @return the response body
     */
    public CheckoutSession create(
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
     * @return the response body
     */
    public CheckoutSession create(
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
     * @return the response body
     */
    public CheckoutSession create(
            final CreateCheckoutSession createCheckoutSession,
            final CheckoutSessionsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createCheckoutSession, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CheckoutSession> exchangeCreate(
            final CreateCheckoutSession createCheckoutSession,
            final CheckoutSessionsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createCheckoutSession, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/checkout-sessions").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createCheckoutSession)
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
                .returning(CheckoutSession.class);
    }

    /**
     * Get a checkout session
     *
     * <p>With its hosted page while the customer can pay.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CheckoutSession retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a checkout session
     *
     * <p>With its hosted page while the customer can pay.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CheckoutSession retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CheckoutSession> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/checkout-sessions")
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
                .returning(CheckoutSession.class);
    }

    /**
     * Cancel a checkout session
     *
     * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
     * </code>); its page then refuses the payment.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CheckoutSession cancel(final String id) {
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
     * @return the response body
     */
    public CheckoutSession cancel(final String id, final CheckoutSessionsCancelOptions options) {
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
     * @return the response body
     */
    public CheckoutSession cancel(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public CheckoutSession cancel(
            final String id,
            final CheckoutSessionsCancelOptions options,
            final RequestOptions requestOptions) {
        return exchangeCancel(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CheckoutSession> exchangeCancel(
            final String id,
            final CheckoutSessionsCancelOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/checkout-sessions")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("cancel")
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
                .returning(CheckoutSession.class);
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
     * @return the response body
     */
    public CheckoutSession complete(final String id) {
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
     * @return the response body
     */
    public CheckoutSession complete(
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
     * @return the response body
     */
    public CheckoutSession complete(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public CheckoutSession complete(
            final String id,
            final CheckoutSessionsCompleteOptions options,
            final RequestOptions requestOptions) {
        return exchangeComplete(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CheckoutSession> exchangeComplete(
            final String id,
            final CheckoutSessionsCompleteOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/checkout-sessions")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("complete")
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
                .returning(CheckoutSession.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<CheckoutSessionsListPage> list() {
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
         * @return the status, headers and page
         */
        public ApiResponse<CheckoutSessionsListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<CheckoutSessionsListPage> list(final RequestOptions requestOptions) {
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
         * @return the status, headers and page
         */
        public ApiResponse<CheckoutSessionsListPage> list(
                final CheckoutSessionsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<CheckoutSessionList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a checkout session
         *
         * <p>A hosted checkout of a plan for a customer, checked as <code>POST /subscriptions
         * </code> checks a subscription. The customer pays on <code>url</code>, which creates the
         * subscription. Expires in an hour unless <code>expires_in_hours</code> says otherwise.
         *
         * @param createCheckoutSession the request body
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> create(
                final CreateCheckoutSession createCheckoutSession,
                final CheckoutSessionsCreateOptions options,
                final RequestOptions requestOptions) {
            return CheckoutSessions.this
                    .exchangeCreate(createCheckoutSession, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a checkout session
         *
         * <p>With its hosted page while the customer can pay.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a checkout session
         *
         * <p>With its hosted page while the customer can pay.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> retrieve(
                final String id, final RequestOptions requestOptions) {
            return CheckoutSessions.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * Cancel a checkout session
         *
         * <p>Only while the customer has not paid (<code>created</code> or <code>awaiting_payment
         * </code>); its page then refuses the payment.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> cancel(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> cancel(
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> cancel(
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> cancel(
                final String id,
                final CheckoutSessionsCancelOptions options,
                final RequestOptions requestOptions) {
            return CheckoutSessions.this.exchangeCancel(id, options, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> complete(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> complete(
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> complete(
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
         * @return the status, headers and body
         */
        public ApiResponse<CheckoutSession> complete(
                final String id,
                final CheckoutSessionsCompleteOptions options,
                final RequestOptions requestOptions) {
            return CheckoutSessions.this.exchangeComplete(id, options, requestOptions).sendRaw();
        }
    }
}
