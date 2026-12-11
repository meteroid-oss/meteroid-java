// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.EstimateUsage;
import com.meteroid.models.UnattributedUsage;
import com.meteroid.models.UsageEstimate;
import com.meteroid.models.UsageReport;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code usage} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Usage {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final UsageCostsApi costs;

    private final UsageEvents events;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Usage(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.costs = new UsageCostsApi(client);

        this.events = new UsageEvents(client);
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
    public UsageCostsApi costs() {
        return costs;
    }

    /**
     * The {@code events} operations.
     *
     * @return the operations
     */
    public UsageEvents events() {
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
     * @return the response body
     */
    public UsageReport retrieveForCustomer(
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
     * @return the response body
     */
    public UsageReport retrieveForCustomer(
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
     * @return the response body
     */
    public UsageReport retrieveForCustomer(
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
     * @return the response body
     */
    public UsageReport retrieveForCustomer(
            final String idOrExternalId,
            final String from,
            final String to,
            final UsageRetrieveForCustomerOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveForCustomer(idOrExternalId, from, to, options, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<UsageReport> exchangeRetrieveForCustomer(
            final String idOrExternalId,
            final String from,
            final String to,
            final UsageRetrieveForCustomerOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("usage");
        url.addQueryParameter("from", from);
        url.addQueryParameter("to", to);
        String value3 = options.metric().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("metric", value3);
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
                .returning(UsageReport.class);
    }

    /**
     * Get a customer's unattributed usage
     *
     * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
     * (none for the customer itself), the events attributed to none of their resources.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public UnattributedUsage retrieveUnattributed(final String idOrExternalId) {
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
     * @return the response body
     */
    public UnattributedUsage retrieveUnattributed(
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
     * @return the response body
     */
    public UnattributedUsage retrieveUnattributed(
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
     * @return the response body
     */
    public UnattributedUsage retrieveUnattributed(
            final String idOrExternalId,
            final UsageRetrieveUnattributedOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveUnattributed(idOrExternalId, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<UnattributedUsage> exchangeRetrieveUnattributed(
            final String idOrExternalId,
            final UsageRetrieveUnattributedOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("usage/unattributed");
        String value1 = options.from().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("from", value1);
        }
        String value2 = options.to().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("to", value2);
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
                .returning(UnattributedUsage.class);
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
     * @return the response body
     */
    public UsageReport retrieveForSubscription(final String idOrExternalId) {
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
     * @return the response body
     */
    public UsageReport retrieveForSubscription(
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
     * @return the response body
     */
    public UsageReport retrieveForSubscription(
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
     * @return the response body
     */
    public UsageReport retrieveForSubscription(
            final String idOrExternalId,
            final UsageRetrieveForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveForSubscription(idOrExternalId, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<UsageReport> exchangeRetrieveForSubscription(
            final String idOrExternalId,
            final UsageRetrieveForSubscriptionOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("usage");
        String value1 = options.from().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("from", value1);
        }
        String value2 = options.to().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("to", value2);
        }
        String value3 = options.metric().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("metric", value3);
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
                .returning(UsageReport.class);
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
     * @return the response body
     */
    public UsageEstimate estimate(final String idOrExternalId, final EstimateUsage estimateUsage) {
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
     * @return the response body
     */
    public UsageEstimate estimate(
            final String idOrExternalId,
            final EstimateUsage estimateUsage,
            final RequestOptions requestOptions) {
        return exchangeEstimate(idOrExternalId, estimateUsage, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<UsageEstimate> exchangeEstimate(
            final String idOrExternalId,
            final EstimateUsage estimateUsage,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(estimateUsage, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("usage/estimate")
                        .build();
        return client.call("POST", url)
                .json(estimateUsage)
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
                .returning(UsageEstimate.class);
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
     * @return the response body
     */
    public UsageReport retrieveSummary(final String from, final String to) {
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
     * @return the response body
     */
    public UsageReport retrieveSummary(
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
     * @return the response body
     */
    public UsageReport retrieveSummary(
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
     * @return the response body
     */
    public UsageReport retrieveSummary(
            final String from,
            final String to,
            final UsageRetrieveSummaryOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveSummary(from, to, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<UsageReport> exchangeRetrieveSummary(
            final String from,
            final String to,
            final UsageRetrieveSummaryOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/usage/summary");
        url.addQueryParameter("from", from);
        url.addQueryParameter("to", to);
        String value3 = options.metric().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("metric", value3);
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
                .returning(UsageReport.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code costs} operations.
         *
         * @return the operations
         */
        public UsageCostsApi.WithRawResponse costs() {
            return Usage.this.costs.withRawResponse();
        }

        /**
         * The {@code events} operations.
         *
         * @return the operations
         */
        public UsageEvents.WithRawResponse events() {
            return Usage.this.events.withRawResponse();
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveForCustomer(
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveForCustomer(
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveForCustomer(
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveForCustomer(
                final String idOrExternalId,
                final String from,
                final String to,
                final UsageRetrieveForCustomerOptions options,
                final RequestOptions requestOptions) {
            return Usage.this
                    .exchangeRetrieveForCustomer(idOrExternalId, from, to, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a customer's unattributed usage
         *
         * <p>Its usage no subscription bills: while only subscriptions for resources price a metric
         * (none for the customer itself), the events attributed to none of their resources.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<UnattributedUsage> retrieveUnattributed(final String idOrExternalId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<UnattributedUsage> retrieveUnattributed(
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
         * @return the status, headers and body
         */
        public ApiResponse<UnattributedUsage> retrieveUnattributed(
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
         * @return the status, headers and body
         */
        public ApiResponse<UnattributedUsage> retrieveUnattributed(
                final String idOrExternalId,
                final UsageRetrieveUnattributedOptions options,
                final RequestOptions requestOptions) {
            return Usage.this
                    .exchangeRetrieveUnattributed(idOrExternalId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveForSubscription(final String idOrExternalId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveForSubscription(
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveForSubscription(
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveForSubscription(
                final String idOrExternalId,
                final UsageRetrieveForSubscriptionOptions options,
                final RequestOptions requestOptions) {
            return Usage.this
                    .exchangeRetrieveForSubscription(idOrExternalId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageEstimate> estimate(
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageEstimate> estimate(
                final String idOrExternalId,
                final EstimateUsage estimateUsage,
                final RequestOptions requestOptions) {
            return Usage.this
                    .exchangeEstimate(idOrExternalId, estimateUsage, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveSummary(final String from, final String to) {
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveSummary(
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveSummary(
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
         * @return the status, headers and body
         */
        public ApiResponse<UsageReport> retrieveSummary(
                final String from,
                final String to,
                final UsageRetrieveSummaryOptions options,
                final RequestOptions requestOptions) {
            return Usage.this.exchangeRetrieveSummary(from, to, options, requestOptions).sendRaw();
        }
    }
}
