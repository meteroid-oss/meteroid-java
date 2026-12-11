// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.EstimateUsage;
import com.meteroid.models.UnattributedUsage;
import com.meteroid.models.UsageEstimate;
import com.meteroid.models.UsageReport;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code usage} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class UsageAsync {
    private final Usage sync;
    private final WithRawResponse withRawResponse;

    private final UsageCostsApiAsync costs;

    private final UsageEventsAsync events;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public UsageAsync(Usage sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.costs = new UsageCostsApiAsync(sync.costs());

        this.events = new UsageEventsAsync(sync.events());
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
     * The {@code costs} operations.
     *
     * @return the operations
     */
    public UsageCostsApiAsync costs() {
        return costs;
    }

    /**
     * The {@code events} operations.
     *
     * @return the operations
     */
    public UsageEventsAsync events() {
        return events;
    }

    /**
     * Get a customer's usage
     *
     * <p>Its usage of each live metric (or of <code>metric</code>) over <code>[from, to)</code>,
     * across its subscriptions, split by the metric's dimensions; 366 days at most. Counts towards
     * the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveForCustomer(
            final String idOrExternalId, final String from, final String to) {
        return retrieveForCustomer(
                idOrExternalId,
                from,
                to,
                UsageRetrieveForCustomerOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get a customer's usage
     *
     * <p>Its usage of each live metric (or of <code>metric</code>) over <code>[from, to)</code>,
     * across its subscriptions, split by the metric's dimensions; 366 days at most. Counts towards
     * the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveForCustomer(
            final String idOrExternalId,
            final String from,
            final String to,
            final UsageRetrieveForCustomerOptions options) {
        return retrieveForCustomer(idOrExternalId, from, to, options, RequestOptions.none());
    }

    /**
     * Get a customer's usage
     *
     * <p>Its usage of each live metric (or of <code>metric</code>) over <code>[from, to)</code>,
     * across its subscriptions, split by the metric's dimensions; 366 days at most. Counts towards
     * the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveForCustomer(
            final String idOrExternalId,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        return retrieveForCustomer(
                idOrExternalId, from, to, UsageRetrieveForCustomerOptions.none(), requestOptions);
    }

    /**
     * Get a customer's usage
     *
     * <p>Its usage of each live metric (or of <code>metric</code>) over <code>[from, to)</code>,
     * across its subscriptions, split by the metric's dimensions; 366 days at most. Counts towards
     * the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveForCustomer(
            final String idOrExternalId,
            final String from,
            final String to,
            final UsageRetrieveForCustomerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveForCustomer(idOrExternalId, from, to, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get a customer's unattributed usage
     *
     * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
     * (none for the customer itself), the events attributed to none of their resources.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<UnattributedUsage> retrieveUnattributed(final String idOrExternalId) {
        return retrieveUnattributed(
                idOrExternalId, UsageRetrieveUnattributedOptions.none(), RequestOptions.none());
    }

    /**
     * Get a customer's unattributed usage
     *
     * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
     * (none for the customer itself), the events attributed to none of their resources.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<UnattributedUsage> retrieveUnattributed(
            final String idOrExternalId, final UsageRetrieveUnattributedOptions options) {
        return retrieveUnattributed(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Get a customer's unattributed usage
     *
     * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
     * (none for the customer itself), the events attributed to none of their resources.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UnattributedUsage> retrieveUnattributed(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return retrieveUnattributed(
                idOrExternalId, UsageRetrieveUnattributedOptions.none(), requestOptions);
    }

    /**
     * Get a customer's unattributed usage
     *
     * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
     * (none for the customer itself), the events attributed to none of their resources.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UnattributedUsage> retrieveUnattributed(
            final String idOrExternalId,
            final UsageRetrieveUnattributedOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveUnattributed(idOrExternalId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get a subscription's usage
     *
     * <p>Usage of each metric it bills over <code>[from, to)</code>, the current period by default.
     * For the current period it also carries, in beta, the costs so far and where the period is
     * heading (<code>projected_quantity</code>, <code>projected_costs</code>, <code>
     * projected_totals</code>). That reading, quantities included, is shared for up to 30 seconds (
     * <code>computed_at</code>); sending events drops it, but metering takes a few seconds to count
     * them. To poll for events just sent, pass <code>from</code> and <code>to</code>: a range is
     * read afresh each time. Counts towards the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveForSubscription(final String idOrExternalId) {
        return retrieveForSubscription(
                idOrExternalId, UsageRetrieveForSubscriptionOptions.none(), RequestOptions.none());
    }

    /**
     * Get a subscription's usage
     *
     * <p>Usage of each metric it bills over <code>[from, to)</code>, the current period by default.
     * For the current period it also carries, in beta, the costs so far and where the period is
     * heading (<code>projected_quantity</code>, <code>projected_costs</code>, <code>
     * projected_totals</code>). That reading, quantities included, is shared for up to 30 seconds (
     * <code>computed_at</code>); sending events drops it, but metering takes a few seconds to count
     * them. To poll for events just sent, pass <code>from</code> and <code>to</code>: a range is
     * read afresh each time. Counts towards the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveForSubscription(
            final String idOrExternalId, final UsageRetrieveForSubscriptionOptions options) {
        return retrieveForSubscription(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Get a subscription's usage
     *
     * <p>Usage of each metric it bills over <code>[from, to)</code>, the current period by default.
     * For the current period it also carries, in beta, the costs so far and where the period is
     * heading (<code>projected_quantity</code>, <code>projected_costs</code>, <code>
     * projected_totals</code>). That reading, quantities included, is shared for up to 30 seconds (
     * <code>computed_at</code>); sending events drops it, but metering takes a few seconds to count
     * them. To poll for events just sent, pass <code>from</code> and <code>to</code>: a range is
     * read afresh each time. Counts towards the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveForSubscription(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return retrieveForSubscription(
                idOrExternalId, UsageRetrieveForSubscriptionOptions.none(), requestOptions);
    }

    /**
     * Get a subscription's usage
     *
     * <p>Usage of each metric it bills over <code>[from, to)</code>, the current period by default.
     * For the current period it also carries, in beta, the costs so far and where the period is
     * heading (<code>projected_quantity</code>, <code>projected_costs</code>, <code>
     * projected_totals</code>). That reading, quantities included, is shared for up to 30 seconds (
     * <code>computed_at</code>); sending events drops it, but metering takes a few seconds to count
     * them. To poll for events just sent, pass <code>from</code> and <code>to</code>: a range is
     * read afresh each time. Counts towards the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveForSubscription(
            final String idOrExternalId,
            final UsageRetrieveForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveForSubscription(idOrExternalId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Estimate an event's fee
     *
     * <p>Plan feature.
     *
     * <p>What the event would add to the subscription's next invoice if ingested now, given this
     * period's usage; nothing is written. With tiers, volumes or packages, it is what the period's
     * price gains with the event. Before discounts, credits and tax. Counts towards the usage
     * reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param estimateUsage the request body
     * @return the response body, once received
     */
    public CompletableFuture<UsageEstimate> estimate(
            final String idOrExternalId, final EstimateUsage estimateUsage) {
        return estimate(idOrExternalId, estimateUsage, RequestOptions.none());
    }

    /**
     * Estimate an event's fee
     *
     * <p>Plan feature.
     *
     * <p>What the event would add to the subscription's next invoice if ingested now, given this
     * period's usage; nothing is written. With tiers, volumes or packages, it is what the period's
     * price gains with the event. Before discounts, credits and tax. Counts towards the usage
     * reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param estimateUsage the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageEstimate> estimate(
            final String idOrExternalId,
            final EstimateUsage estimateUsage,
            final RequestOptions requestOptions) {
        return sync.exchangeEstimate(idOrExternalId, estimateUsage, requestOptions).sendAsync();
    }

    /**
     * Get the usage summary
     *
     * <p>The tenant's usage of each live metric (or of <code>metric</code>) over <code>[from, to)
     * </code>, all customers together; 366 days at most. Counts towards the usage reads' rate
     * limit.
     *
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveSummary(final String from, final String to) {
        return retrieveSummary(from, to, UsageRetrieveSummaryOptions.none(), RequestOptions.none());
    }

    /**
     * Get the usage summary
     *
     * <p>The tenant's usage of each live metric (or of <code>metric</code>) over <code>[from, to)
     * </code>, all customers together; 366 days at most. Counts towards the usage reads' rate
     * limit.
     *
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveSummary(
            final String from, final String to, final UsageRetrieveSummaryOptions options) {
        return retrieveSummary(from, to, options, RequestOptions.none());
    }

    /**
     * Get the usage summary
     *
     * <p>The tenant's usage of each live metric (or of <code>metric</code>) over <code>[from, to)
     * </code>, all customers together; 366 days at most. Counts towards the usage reads' rate
     * limit.
     *
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveSummary(
            final String from, final String to, final RequestOptions requestOptions) {
        return retrieveSummary(from, to, UsageRetrieveSummaryOptions.none(), requestOptions);
    }

    /**
     * Get the usage summary
     *
     * <p>The tenant's usage of each live metric (or of <code>metric</code>) over <code>[from, to)
     * </code>, all customers together; 366 days at most. Counts towards the usage reads' rate
     * limit.
     *
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageReport> retrieveSummary(
            final String from,
            final String to,
            final UsageRetrieveSummaryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSummary(from, to, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code costs} operations.
         *
         * @return the operations
         */
        public UsageCostsApiAsync.WithRawResponse costs() {
            return UsageAsync.this.costs.withRawResponse();
        }

        /**
         * The {@code events} operations.
         *
         * @return the operations
         */
        public UsageEventsAsync.WithRawResponse events() {
            return UsageAsync.this.events.withRawResponse();
        }

        /**
         * Get a customer's usage
         *
         * <p>Its usage of each live metric (or of <code>metric</code>) over <code>[from, to)</code>
         * , across its subscriptions, split by the metric's dimensions; 366 days at most. Counts
         * towards the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveForCustomer(
                final String idOrExternalId, final String from, final String to) {
            return retrieveForCustomer(
                    idOrExternalId,
                    from,
                    to,
                    UsageRetrieveForCustomerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get a customer's usage
         *
         * <p>Its usage of each live metric (or of <code>metric</code>) over <code>[from, to)</code>
         * , across its subscriptions, split by the metric's dimensions; 366 days at most. Counts
         * towards the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveForCustomer(
                final String idOrExternalId,
                final String from,
                final String to,
                final UsageRetrieveForCustomerOptions options) {
            return retrieveForCustomer(idOrExternalId, from, to, options, RequestOptions.none());
        }

        /**
         * Get a customer's usage
         *
         * <p>Its usage of each live metric (or of <code>metric</code>) over <code>[from, to)</code>
         * , across its subscriptions, split by the metric's dimensions; 366 days at most. Counts
         * towards the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveForCustomer(
                final String idOrExternalId,
                final String from,
                final String to,
                final RequestOptions requestOptions) {
            return retrieveForCustomer(
                    idOrExternalId,
                    from,
                    to,
                    UsageRetrieveForCustomerOptions.none(),
                    requestOptions);
        }

        /**
         * Get a customer's usage
         *
         * <p>Its usage of each live metric (or of <code>metric</code>) over <code>[from, to)</code>
         * , across its subscriptions, split by the metric's dimensions; 366 days at most. Counts
         * towards the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveForCustomer(
                final String idOrExternalId,
                final String from,
                final String to,
                final UsageRetrieveForCustomerOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveForCustomer(
                            idOrExternalId, from, to, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a customer's unattributed usage
         *
         * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
         * (none for the customer itself), the events attributed to none of their resources.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UnattributedUsage>> retrieveUnattributed(
                final String idOrExternalId) {
            return retrieveUnattributed(
                    idOrExternalId, UsageRetrieveUnattributedOptions.none(), RequestOptions.none());
        }

        /**
         * Get a customer's unattributed usage
         *
         * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
         * (none for the customer itself), the events attributed to none of their resources.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UnattributedUsage>> retrieveUnattributed(
                final String idOrExternalId, final UsageRetrieveUnattributedOptions options) {
            return retrieveUnattributed(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Get a customer's unattributed usage
         *
         * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
         * (none for the customer itself), the events attributed to none of their resources.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UnattributedUsage>> retrieveUnattributed(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return retrieveUnattributed(
                    idOrExternalId, UsageRetrieveUnattributedOptions.none(), requestOptions);
        }

        /**
         * Get a customer's unattributed usage
         *
         * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
         * (none for the customer itself), the events attributed to none of their resources.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UnattributedUsage>> retrieveUnattributed(
                final String idOrExternalId,
                final UsageRetrieveUnattributedOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveUnattributed(idOrExternalId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a subscription's usage
         *
         * <p>Usage of each metric it bills over <code>[from, to)</code>, the current period by
         * default. For the current period it also carries, in beta, the costs so far and where the
         * period is heading (<code>projected_quantity</code>, <code>projected_costs</code>, <code>
         * projected_totals</code>). That reading, quantities included, is shared for up to 30
         * seconds (<code>computed_at</code>); sending events drops it, but metering takes a few
         * seconds to count them. To poll for events just sent, pass <code>from</code> and <code>to
         * </code>: a range is read afresh each time. Counts towards the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveForSubscription(
                final String idOrExternalId) {
            return retrieveForSubscription(
                    idOrExternalId,
                    UsageRetrieveForSubscriptionOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get a subscription's usage
         *
         * <p>Usage of each metric it bills over <code>[from, to)</code>, the current period by
         * default. For the current period it also carries, in beta, the costs so far and where the
         * period is heading (<code>projected_quantity</code>, <code>projected_costs</code>, <code>
         * projected_totals</code>). That reading, quantities included, is shared for up to 30
         * seconds (<code>computed_at</code>); sending events drops it, but metering takes a few
         * seconds to count them. To poll for events just sent, pass <code>from</code> and <code>to
         * </code>: a range is read afresh each time. Counts towards the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveForSubscription(
                final String idOrExternalId, final UsageRetrieveForSubscriptionOptions options) {
            return retrieveForSubscription(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Get a subscription's usage
         *
         * <p>Usage of each metric it bills over <code>[from, to)</code>, the current period by
         * default. For the current period it also carries, in beta, the costs so far and where the
         * period is heading (<code>projected_quantity</code>, <code>projected_costs</code>, <code>
         * projected_totals</code>). That reading, quantities included, is shared for up to 30
         * seconds (<code>computed_at</code>); sending events drops it, but metering takes a few
         * seconds to count them. To poll for events just sent, pass <code>from</code> and <code>to
         * </code>: a range is read afresh each time. Counts towards the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveForSubscription(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return retrieveForSubscription(
                    idOrExternalId, UsageRetrieveForSubscriptionOptions.none(), requestOptions);
        }

        /**
         * Get a subscription's usage
         *
         * <p>Usage of each metric it bills over <code>[from, to)</code>, the current period by
         * default. For the current period it also carries, in beta, the costs so far and where the
         * period is heading (<code>projected_quantity</code>, <code>projected_costs</code>, <code>
         * projected_totals</code>). That reading, quantities included, is shared for up to 30
         * seconds (<code>computed_at</code>); sending events drops it, but metering takes a few
         * seconds to count them. To poll for events just sent, pass <code>from</code> and <code>to
         * </code>: a range is read afresh each time. Counts towards the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveForSubscription(
                final String idOrExternalId,
                final UsageRetrieveForSubscriptionOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveForSubscription(idOrExternalId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Estimate an event's fee
         *
         * <p>Plan feature.
         *
         * <p>What the event would add to the subscription's next invoice if ingested now, given
         * this period's usage; nothing is written. With tiers, volumes or packages, it is what the
         * period's price gains with the event. Before discounts, credits and tax. Counts towards
         * the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param estimateUsage the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageEstimate>> estimate(
                final String idOrExternalId, final EstimateUsage estimateUsage) {
            return estimate(idOrExternalId, estimateUsage, RequestOptions.none());
        }

        /**
         * Estimate an event's fee
         *
         * <p>Plan feature.
         *
         * <p>What the event would add to the subscription's next invoice if ingested now, given
         * this period's usage; nothing is written. With tiers, volumes or packages, it is what the
         * period's price gains with the event. Before discounts, credits and tax. Counts towards
         * the usage reads' rate limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param estimateUsage the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageEstimate>> estimate(
                final String idOrExternalId,
                final EstimateUsage estimateUsage,
                final RequestOptions requestOptions) {
            return sync.exchangeEstimate(idOrExternalId, estimateUsage, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get the usage summary
         *
         * <p>The tenant's usage of each live metric (or of <code>metric</code>) over <code>
         * [from, to)</code>, all customers together; 366 days at most. Counts towards the usage
         * reads' rate limit.
         *
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveSummary(
                final String from, final String to) {
            return retrieveSummary(
                    from, to, UsageRetrieveSummaryOptions.none(), RequestOptions.none());
        }

        /**
         * Get the usage summary
         *
         * <p>The tenant's usage of each live metric (or of <code>metric</code>) over <code>
         * [from, to)</code>, all customers together; 366 days at most. Counts towards the usage
         * reads' rate limit.
         *
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveSummary(
                final String from, final String to, final UsageRetrieveSummaryOptions options) {
            return retrieveSummary(from, to, options, RequestOptions.none());
        }

        /**
         * Get the usage summary
         *
         * <p>The tenant's usage of each live metric (or of <code>metric</code>) over <code>
         * [from, to)</code>, all customers together; 366 days at most. Counts towards the usage
         * reads' rate limit.
         *
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveSummary(
                final String from, final String to, final RequestOptions requestOptions) {
            return retrieveSummary(from, to, UsageRetrieveSummaryOptions.none(), requestOptions);
        }

        /**
         * Get the usage summary
         *
         * <p>The tenant's usage of each live metric (or of <code>metric</code>) over <code>
         * [from, to)</code>, all customers together; 366 days at most. Counts towards the usage
         * reads' rate limit.
         *
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageReport>> retrieveSummary(
                final String from,
                final String to,
                final UsageRetrieveSummaryOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSummary(from, to, options, requestOptions).sendRawAsync();
        }
    }
}
