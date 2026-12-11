// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.UsageEvent;
import com.meteroid.models.UsageEventList;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code usage.events} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UsageEventsAsync {
    private final UsageEvents sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UsageEventsAsync(UsageEvents sync) {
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
     * List a customer's usage events
     *
     * <p>Plan feature.
     *
     * <p>One metric's events, oldest first, paged by cursor, each with the units it adds and its
     * cost at the price in force. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the page, once received
     */
    public CompletableFuture<UsageEventsListForCustomerAsyncPage> listForCustomer(
            final String idOrExternalId, final String metric, final String from, final String to) {
        return listForCustomer(
                idOrExternalId,
                metric,
                from,
                to,
                UsageEventsListForCustomerOptions.none(),
                RequestOptions.none());
    }

    /**
     * List a customer's usage events
     *
     * <p>Plan feature.
     *
     * <p>One metric's events, oldest first, paged by cursor, each with the units it adds and its
     * cost at the price in force. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<UsageEventsListForCustomerAsyncPage> listForCustomer(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForCustomerOptions options) {
        return listForCustomer(idOrExternalId, metric, from, to, options, RequestOptions.none());
    }

    /**
     * List a customer's usage events
     *
     * <p>Plan feature.
     *
     * <p>One metric's events, oldest first, paged by cursor, each with the units it adds and its
     * cost at the price in force. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<UsageEventsListForCustomerAsyncPage> listForCustomer(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        return listForCustomer(
                idOrExternalId,
                metric,
                from,
                to,
                UsageEventsListForCustomerOptions.none(),
                requestOptions);
    }

    /**
     * List a customer's usage events
     *
     * <p>Plan feature.
     *
     * <p>One metric's events, oldest first, paged by cursor, each with the units it adds and its
     * cost at the price in force. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<UsageEventsListForCustomerAsyncPage> listForCustomer(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForCustomerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListForCustomer(
                        idOrExternalId, metric, from, to, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListForCustomer(
                                        response,
                                        idOrExternalId,
                                        metric,
                                        from,
                                        to,
                                        options,
                                        requestOptions));
    }

    private UsageEventsListForCustomerAsyncPage pageOfListForCustomer(
            UsageEventList response,
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForCustomerOptions options,
            final RequestOptions requestOptions) {
        List<UsageEvent> items = UsageEvents.itemsOfListForCustomer(response);
        String next =
                UsageEvents.nextOfListForCustomer(response, items, options.after().orElse(null));
        return new UsageEventsListForCustomerAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listForCustomer(
                                        idOrExternalId,
                                        metric,
                                        from,
                                        to,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * List a subscription's usage events
     *
     * <p>Plan feature.
     *
     * <p>The events of one metric the subscription bills, oldest first, paged by cursor: with a
     * usage filter, the customer's events matching it; without, those no other subscription's
     * filter claims. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the page, once received
     */
    public CompletableFuture<UsageEventsListForSubscriptionAsyncPage> listForSubscription(
            final String idOrExternalId, final String metric, final String from, final String to) {
        return listForSubscription(
                idOrExternalId,
                metric,
                from,
                to,
                UsageEventsListForSubscriptionOptions.none(),
                RequestOptions.none());
    }

    /**
     * List a subscription's usage events
     *
     * <p>Plan feature.
     *
     * <p>The events of one metric the subscription bills, oldest first, paged by cursor: with a
     * usage filter, the customer's events matching it; without, those no other subscription's
     * filter claims. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<UsageEventsListForSubscriptionAsyncPage> listForSubscription(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForSubscriptionOptions options) {
        return listForSubscription(
                idOrExternalId, metric, from, to, options, RequestOptions.none());
    }

    /**
     * List a subscription's usage events
     *
     * <p>Plan feature.
     *
     * <p>The events of one metric the subscription bills, oldest first, paged by cursor: with a
     * usage filter, the customer's events matching it; without, those no other subscription's
     * filter claims. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<UsageEventsListForSubscriptionAsyncPage> listForSubscription(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        return listForSubscription(
                idOrExternalId,
                metric,
                from,
                to,
                UsageEventsListForSubscriptionOptions.none(),
                requestOptions);
    }

    /**
     * List a subscription's usage events
     *
     * <p>Plan feature.
     *
     * <p>The events of one metric the subscription bills, oldest first, paged by cursor: with a
     * usage filter, the customer's events matching it; without, those no other subscription's
     * filter claims. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<UsageEventsListForSubscriptionAsyncPage> listForSubscription(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListForSubscription(
                        idOrExternalId, metric, from, to, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListForSubscription(
                                        response,
                                        idOrExternalId,
                                        metric,
                                        from,
                                        to,
                                        options,
                                        requestOptions));
    }

    private UsageEventsListForSubscriptionAsyncPage pageOfListForSubscription(
            UsageEventList response,
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        List<UsageEvent> items = UsageEvents.itemsOfListForSubscription(response);
        String next =
                UsageEvents.nextOfListForSubscription(
                        response, items, options.after().orElse(null));
        return new UsageEventsListForSubscriptionAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listForSubscription(
                                        idOrExternalId,
                                        metric,
                                        from,
                                        to,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's usage events
         *
         * <p>Plan feature.
         *
         * <p>One metric's events, oldest first, paged by cursor, each with the units it adds and
         * its cost at the price in force. At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<UsageEventsListForCustomerAsyncPage>> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final String from,
                final String to) {
            return listForCustomer(
                    idOrExternalId,
                    metric,
                    from,
                    to,
                    UsageEventsListForCustomerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List a customer's usage events
         *
         * <p>Plan feature.
         *
         * <p>One metric's events, oldest first, paged by cursor, each with the units it adds and
         * its cost at the price in force. At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<UsageEventsListForCustomerAsyncPage>> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final String from,
                final String to,
                final UsageEventsListForCustomerOptions options) {
            return listForCustomer(
                    idOrExternalId, metric, from, to, options, RequestOptions.none());
        }

        /**
         * List a customer's usage events
         *
         * <p>Plan feature.
         *
         * <p>One metric's events, oldest first, paged by cursor, each with the units it adds and
         * its cost at the price in force. At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<UsageEventsListForCustomerAsyncPage>> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final String from,
                final String to,
                final RequestOptions requestOptions) {
            return listForCustomer(
                    idOrExternalId,
                    metric,
                    from,
                    to,
                    UsageEventsListForCustomerOptions.none(),
                    requestOptions);
        }

        /**
         * List a customer's usage events
         *
         * <p>Plan feature.
         *
         * <p>One metric's events, oldest first, paged by cursor, each with the units it adds and
         * its cost at the price in force. At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<UsageEventsListForCustomerAsyncPage>> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final String from,
                final String to,
                final UsageEventsListForCustomerOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListForCustomer(
                            idOrExternalId, metric, from, to, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListForCustomer(
                                                    response.body(),
                                                    idOrExternalId,
                                                    metric,
                                                    from,
                                                    to,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * List a subscription's usage events
         *
         * <p>Plan feature.
         *
         * <p>The events of one metric the subscription bills, oldest first, paged by cursor: with a
         * usage filter, the customer's events matching it; without, those no other subscription's
         * filter claims. At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<UsageEventsListForSubscriptionAsyncPage>>
                listForSubscription(
                        final String idOrExternalId,
                        final String metric,
                        final String from,
                        final String to) {
            return listForSubscription(
                    idOrExternalId,
                    metric,
                    from,
                    to,
                    UsageEventsListForSubscriptionOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List a subscription's usage events
         *
         * <p>Plan feature.
         *
         * <p>The events of one metric the subscription bills, oldest first, paged by cursor: with a
         * usage filter, the customer's events matching it; without, those no other subscription's
         * filter claims. At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<UsageEventsListForSubscriptionAsyncPage>>
                listForSubscription(
                        final String idOrExternalId,
                        final String metric,
                        final String from,
                        final String to,
                        final UsageEventsListForSubscriptionOptions options) {
            return listForSubscription(
                    idOrExternalId, metric, from, to, options, RequestOptions.none());
        }

        /**
         * List a subscription's usage events
         *
         * <p>Plan feature.
         *
         * <p>The events of one metric the subscription bills, oldest first, paged by cursor: with a
         * usage filter, the customer's events matching it; without, those no other subscription's
         * filter claims. At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<UsageEventsListForSubscriptionAsyncPage>>
                listForSubscription(
                        final String idOrExternalId,
                        final String metric,
                        final String from,
                        final String to,
                        final RequestOptions requestOptions) {
            return listForSubscription(
                    idOrExternalId,
                    metric,
                    from,
                    to,
                    UsageEventsListForSubscriptionOptions.none(),
                    requestOptions);
        }

        /**
         * List a subscription's usage events
         *
         * <p>Plan feature.
         *
         * <p>The events of one metric the subscription bills, oldest first, paged by cursor: with a
         * usage filter, the customer's events matching it; without, those no other subscription's
         * filter claims. At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<UsageEventsListForSubscriptionAsyncPage>>
                listForSubscription(
                        final String idOrExternalId,
                        final String metric,
                        final String from,
                        final String to,
                        final UsageEventsListForSubscriptionOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListForSubscription(
                            idOrExternalId, metric, from, to, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListForSubscription(
                                                    response.body(),
                                                    idOrExternalId,
                                                    metric,
                                                    from,
                                                    to,
                                                    options,
                                                    requestOptions)));
        }
    }
}
