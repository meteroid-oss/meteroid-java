// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.UsageEvent;
import com.meteroid.models.UsageEventList;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code usage.events} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class UsageEvents {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UsageEvents(MeteroidHttpClient client) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public UsageEventsListForCustomerPage listForCustomer(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public UsageEventsListForCustomerPage listForCustomer(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public UsageEventsListForCustomerPage listForCustomer(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public UsageEventsListForCustomerPage listForCustomer(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForCustomerOptions options,
            final RequestOptions requestOptions) {
        return pageOfListForCustomer(
                exchangeListForCustomer(idOrExternalId, metric, from, to, options, requestOptions)
                        .send(),
                idOrExternalId,
                metric,
                from,
                to,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<UsageEventList> exchangeListForCustomer(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForCustomerOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(metric, "metric");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("usage/events");
        url.addQueryParameter("metric", metric);
        url.addQueryParameter("from", from);
        url.addQueryParameter("to", to);
        Integer value4 = options.limit().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value4));
        }
        String value5 = options.after().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("after", value5);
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
                .returning(UsageEventList.class);
    }

    private UsageEventsListForCustomerPage pageOfListForCustomer(
            UsageEventList response,
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForCustomerOptions options,
            final RequestOptions requestOptions) {
        List<UsageEvent> items = itemsOfListForCustomer(response);
        String next = nextOfListForCustomer(response, items, options.after().orElse(null));
        return new UsageEventsListForCustomerPage(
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

    static List<UsageEvent> itemsOfListForCustomer(UsageEventList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListForCustomer(
            UsageEventList response, List<UsageEvent> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public UsageEventsListForSubscriptionPage listForSubscription(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public UsageEventsListForSubscriptionPage listForSubscription(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public UsageEventsListForSubscriptionPage listForSubscription(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public UsageEventsListForSubscriptionPage listForSubscription(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        return pageOfListForSubscription(
                exchangeListForSubscription(
                                idOrExternalId, metric, from, to, options, requestOptions)
                        .send(),
                idOrExternalId,
                metric,
                from,
                to,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<UsageEventList> exchangeListForSubscription(
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(metric, "metric");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("usage/events");
        url.addQueryParameter("metric", metric);
        url.addQueryParameter("from", from);
        url.addQueryParameter("to", to);
        Integer value4 = options.limit().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value4));
        }
        String value5 = options.after().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("after", value5);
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
                .returning(UsageEventList.class);
    }

    private UsageEventsListForSubscriptionPage pageOfListForSubscription(
            UsageEventList response,
            final String idOrExternalId,
            final String metric,
            final String from,
            final String to,
            final UsageEventsListForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        List<UsageEvent> items = itemsOfListForSubscription(response);
        String next = nextOfListForSubscription(response, items, options.after().orElse(null));
        return new UsageEventsListForSubscriptionPage(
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

    static List<UsageEvent> itemsOfListForSubscription(UsageEventList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListForSubscription(
            UsageEventList response, List<UsageEvent> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
         * @return the status, headers and page
         */
        public ApiResponse<UsageEventsListForCustomerPage> listForCustomer(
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
         * @return the status, headers and page
         */
        public ApiResponse<UsageEventsListForCustomerPage> listForCustomer(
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
         * @return the status, headers and page
         */
        public ApiResponse<UsageEventsListForCustomerPage> listForCustomer(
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
         * @return the status, headers and page
         */
        public ApiResponse<UsageEventsListForCustomerPage> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final String from,
                final String to,
                final UsageEventsListForCustomerOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<UsageEventList> response =
                    exchangeListForCustomer(
                                    idOrExternalId, metric, from, to, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListForCustomer(
                            response.body(),
                            idOrExternalId,
                            metric,
                            from,
                            to,
                            options,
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
         * @return the status, headers and page
         */
        public ApiResponse<UsageEventsListForSubscriptionPage> listForSubscription(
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
         * @return the status, headers and page
         */
        public ApiResponse<UsageEventsListForSubscriptionPage> listForSubscription(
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
         * @return the status, headers and page
         */
        public ApiResponse<UsageEventsListForSubscriptionPage> listForSubscription(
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
         * @return the status, headers and page
         */
        public ApiResponse<UsageEventsListForSubscriptionPage> listForSubscription(
                final String idOrExternalId,
                final String metric,
                final String from,
                final String to,
                final UsageEventsListForSubscriptionOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<UsageEventList> response =
                    exchangeListForSubscription(
                                    idOrExternalId, metric, from, to, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListForSubscription(
                            response.body(),
                            idOrExternalId,
                            metric,
                            from,
                            to,
                            options,
                            requestOptions));
        }
    }
}
