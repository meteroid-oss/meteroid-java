// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.Granularity;
import com.meteroid.models.UsageCosts;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code usage.costs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class UsageCostsApiAsync {
    private final UsageCostsApi sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UsageCostsApiAsync(UsageCostsApi sync) {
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
     * @return the response body, once received
     */
    public CompletableFuture<UsageCosts> listForCustomer(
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
     * @return the response body, once received
     */
    public CompletableFuture<UsageCosts> listForCustomer(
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
     * @return the response body, once received
     */
    public CompletableFuture<UsageCosts> listForCustomer(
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
     * @return the response body, once received
     */
    public CompletableFuture<UsageCosts> listForCustomer(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final UsageCostsApiListForCustomerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListForCustomer(
                        idOrExternalId, metric, granularity, from, to, options, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<UsageCosts> listForSubscription(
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
     * @return the response body, once received
     */
    public CompletableFuture<UsageCosts> listForSubscription(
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
     * @return the response body, once received
     */
    public CompletableFuture<UsageCosts> listForSubscription(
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
     * @return the response body, once received
     */
    public CompletableFuture<UsageCosts> listForSubscription(
            final String idOrExternalId,
            final String metric,
            final Granularity granularity,
            final String from,
            final String to,
            final UsageCostsApiListForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListForSubscription(
                        idOrExternalId, metric, granularity, from, to, options, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageCosts>> listForCustomer(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageCosts>> listForCustomer(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageCosts>> listForCustomer(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageCosts>> listForCustomer(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to,
                final UsageCostsApiListForCustomerOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListForCustomer(
                            idOrExternalId, metric, granularity, from, to, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageCosts>> listForSubscription(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageCosts>> listForSubscription(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageCosts>> listForSubscription(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageCosts>> listForSubscription(
                final String idOrExternalId,
                final String metric,
                final Granularity granularity,
                final String from,
                final String to,
                final UsageCostsApiListForSubscriptionOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListForSubscription(
                            idOrExternalId, metric, granularity, from, to, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
