// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.Granularity;
import com.meteroid.models.UsageCosts;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code usage.costs} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class UsageCostsApi {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public UsageCostsApi(MeteroidHttpClient client) {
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
     * Get a customer's usage costs
     *
     * <p>Plan feature.
     *
     * <p>One metric's usage and cost per hour, day or month, split by an event property when asked,
     * summed across the subscriptions billing it. Per-unit prices and rates by dimension cost
     * exactly; a price depending on the whole period's usage gives what each bucket adds to it (
     * <code>exact: false</code>). At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param granularity the {@code granularity} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body
     */
    public UsageCosts listForCustomer(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to) {
        return listForCustomer(
                idOrExternalId,
                metric,
                granularity,
                from,
                to,
                UsageCostsApiListForCustomerOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get a customer's usage costs
     *
     * <p>Plan feature.
     *
     * <p>One metric's usage and cost per hour, day or month, split by an event property when asked,
     * summed across the subscriptions billing it. Per-unit prices and rates by dimension cost
     * exactly; a price depending on the whole period's usage gives what each bucket adds to it (
     * <code>exact: false</code>). At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param granularity the {@code granularity} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public UsageCosts listForCustomer(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final UsageCostsApiListForCustomerOptions options) {
        return listForCustomer(
                idOrExternalId, metric, granularity, from, to, options, RequestOptions.none());
    }

    /**
     * Get a customer's usage costs
     *
     * <p>Plan feature.
     *
     * <p>One metric's usage and cost per hour, day or month, split by an event property when asked,
     * summed across the subscriptions billing it. Per-unit prices and rates by dimension cost
     * exactly; a price depending on the whole period's usage gives what each bucket adds to it (
     * <code>exact: false</code>). At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param granularity the {@code granularity} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UsageCosts listForCustomer(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        return listForCustomer(
                idOrExternalId,
                metric,
                granularity,
                from,
                to,
                UsageCostsApiListForCustomerOptions.none(),
                requestOptions);
    }

    /**
     * Get a customer's usage costs
     *
     * <p>Plan feature.
     *
     * <p>One metric's usage and cost per hour, day or month, split by an event property when asked,
     * summed across the subscriptions billing it. Per-unit prices and rates by dimension cost
     * exactly; a price depending on the whole period's usage gives what each bucket adds to it (
     * <code>exact: false</code>). At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param granularity the {@code granularity} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UsageCosts listForCustomer(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final UsageCostsApiListForCustomerOptions options,
            final RequestOptions requestOptions) {
        return exchangeListForCustomer(
                        idOrExternalId, metric, granularity, from, to, options, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<UsageCosts> exchangeListForCustomer(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final UsageCostsApiListForCustomerOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(metric, "metric");
        Objects.requireNonNull(granularity, "granularity");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("usage/costs");
        url.addQueryParameter("metric", metric);
        url.addQueryParameter("granularity", Utils.serializeQueryParam(granularity));
        url.addQueryParameter("from", from);
        url.addQueryParameter("to", to);
        String value5 = options.groupBy().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("group_by", value5);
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
                .returning(UsageCosts.class);
    }

    /**
     * Get a subscription's usage costs
     *
     * <p>Plan feature.
     *
     * <p>As a customer's, counting only the events the subscription bills (for a subscription for a
     * resource, those attributed to it) and only its own billing periods. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param granularity the {@code granularity} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body
     */
    public UsageCosts listForSubscription(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to) {
        return listForSubscription(
                idOrExternalId,
                metric,
                granularity,
                from,
                to,
                UsageCostsApiListForSubscriptionOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get a subscription's usage costs
     *
     * <p>Plan feature.
     *
     * <p>As a customer's, counting only the events the subscription bills (for a subscription for a
     * resource, those attributed to it) and only its own billing periods. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param granularity the {@code granularity} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public UsageCosts listForSubscription(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final UsageCostsApiListForSubscriptionOptions options) {
        return listForSubscription(
                idOrExternalId, metric, granularity, from, to, options, RequestOptions.none());
    }

    /**
     * Get a subscription's usage costs
     *
     * <p>Plan feature.
     *
     * <p>As a customer's, counting only the events the subscription bills (for a subscription for a
     * resource, those attributed to it) and only its own billing periods. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param granularity the {@code granularity} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UsageCosts listForSubscription(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        return listForSubscription(
                idOrExternalId,
                metric,
                granularity,
                from,
                to,
                UsageCostsApiListForSubscriptionOptions.none(),
                requestOptions);
    }

    /**
     * Get a subscription's usage costs
     *
     * <p>Plan feature.
     *
     * <p>As a customer's, counting only the events the subscription bills (for a subscription for a
     * resource, those attributed to it) and only its own billing periods. At most 93 days.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param granularity the {@code granularity} required parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public UsageCosts listForSubscription(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final UsageCostsApiListForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        return exchangeListForSubscription(
                        idOrExternalId, metric, granularity, from, to, options, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<UsageCosts> exchangeListForSubscription(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final UsageCostsApiListForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(metric, "metric");
        Objects.requireNonNull(granularity, "granularity");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("usage/costs");
        url.addQueryParameter("metric", metric);
        url.addQueryParameter("granularity", Utils.serializeQueryParam(granularity));
        url.addQueryParameter("from", from);
        url.addQueryParameter("to", to);
        String value5 = options.groupBy().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("group_by", value5);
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
                .returning(UsageCosts.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get a customer's usage costs
         *
         * <p>Plan feature.
         *
         * <p>One metric's usage and cost per hour, day or month, split by an event property when
         * asked, summed across the subscriptions billing it. Per-unit prices and rates by dimension
         * cost exactly; a price depending on the whole period's usage gives what each bucket adds
         * to it (<code>exact: false</code>). At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param granularity the {@code granularity} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<UsageCosts> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to) {
            return listForCustomer(
                    idOrExternalId,
                    metric,
                    granularity,
                    from,
                    to,
                    UsageCostsApiListForCustomerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get a customer's usage costs
         *
         * <p>Plan feature.
         *
         * <p>One metric's usage and cost per hour, day or month, split by an event property when
         * asked, summed across the subscriptions billing it. Per-unit prices and rates by dimension
         * cost exactly; a price depending on the whole period's usage gives what each bucket adds
         * to it (<code>exact: false</code>). At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param granularity the {@code granularity} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<UsageCosts> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to,
                final UsageCostsApiListForCustomerOptions options) {
            return listForCustomer(
                    idOrExternalId, metric, granularity, from, to, options, RequestOptions.none());
        }

        /**
         * Get a customer's usage costs
         *
         * <p>Plan feature.
         *
         * <p>One metric's usage and cost per hour, day or month, split by an event property when
         * asked, summed across the subscriptions billing it. Per-unit prices and rates by dimension
         * cost exactly; a price depending on the whole period's usage gives what each bucket adds
         * to it (<code>exact: false</code>). At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param granularity the {@code granularity} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UsageCosts> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to,
                final RequestOptions requestOptions) {
            return listForCustomer(
                    idOrExternalId,
                    metric,
                    granularity,
                    from,
                    to,
                    UsageCostsApiListForCustomerOptions.none(),
                    requestOptions);
        }

        /**
         * Get a customer's usage costs
         *
         * <p>Plan feature.
         *
         * <p>One metric's usage and cost per hour, day or month, split by an event property when
         * asked, summed across the subscriptions billing it. Per-unit prices and rates by dimension
         * cost exactly; a price depending on the whole period's usage gives what each bucket adds
         * to it (<code>exact: false</code>). At most 93 days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param granularity the {@code granularity} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UsageCosts> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to,
                final UsageCostsApiListForCustomerOptions options,
                final RequestOptions requestOptions) {
            return UsageCostsApi.this
                    .exchangeListForCustomer(
                            idOrExternalId, metric, granularity, from, to, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a subscription's usage costs
         *
         * <p>Plan feature.
         *
         * <p>As a customer's, counting only the events the subscription bills (for a subscription
         * for a resource, those attributed to it) and only its own billing periods. At most 93
         * days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param granularity the {@code granularity} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<UsageCosts> listForSubscription(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to) {
            return listForSubscription(
                    idOrExternalId,
                    metric,
                    granularity,
                    from,
                    to,
                    UsageCostsApiListForSubscriptionOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get a subscription's usage costs
         *
         * <p>Plan feature.
         *
         * <p>As a customer's, counting only the events the subscription bills (for a subscription
         * for a resource, those attributed to it) and only its own billing periods. At most 93
         * days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param granularity the {@code granularity} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<UsageCosts> listForSubscription(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to,
                final UsageCostsApiListForSubscriptionOptions options) {
            return listForSubscription(
                    idOrExternalId, metric, granularity, from, to, options, RequestOptions.none());
        }

        /**
         * Get a subscription's usage costs
         *
         * <p>Plan feature.
         *
         * <p>As a customer's, counting only the events the subscription bills (for a subscription
         * for a resource, those attributed to it) and only its own billing periods. At most 93
         * days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param granularity the {@code granularity} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UsageCosts> listForSubscription(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to,
                final RequestOptions requestOptions) {
            return listForSubscription(
                    idOrExternalId,
                    metric,
                    granularity,
                    from,
                    to,
                    UsageCostsApiListForSubscriptionOptions.none(),
                    requestOptions);
        }

        /**
         * Get a subscription's usage costs
         *
         * <p>Plan feature.
         *
         * <p>As a customer's, counting only the events the subscription bills (for a subscription
         * for a resource, those attributed to it) and only its own billing periods. At most 93
         * days.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param granularity the {@code granularity} required parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<UsageCosts> listForSubscription(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to,
                final UsageCostsApiListForSubscriptionOptions options,
                final RequestOptions requestOptions) {
            return UsageCostsApi.this
                    .exchangeListForSubscription(
                            idOrExternalId, metric, granularity, from, to, options, requestOptions)
                    .sendRaw();
        }
    }
}
