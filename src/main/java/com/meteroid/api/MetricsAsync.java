// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.AttributionPreview;
import com.meteroid.models.CreateMetric;
import com.meteroid.models.Metric;
import com.meteroid.models.MetricList;
import com.meteroid.models.PreviewAttribution;
import com.meteroid.models.UpdateMetric;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code metrics} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MetricsAsync {
    private final Metrics sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MetricsAsync(Metrics sync) {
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
     * List metrics
     *
     * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor; archived
     * ones only with <code>include_archived</code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<MetricsListAsyncPage> list() {
        return list(MetricsListOptions.none(), RequestOptions.none());
    }

    /**
     * List metrics
     *
     * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor; archived
     * ones only with <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<MetricsListAsyncPage> list(final MetricsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List metrics
     *
     * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor; archived
     * ones only with <code>include_archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<MetricsListAsyncPage> list(final RequestOptions requestOptions) {
        return list(MetricsListOptions.none(), requestOptions);
    }

    /**
     * List metrics
     *
     * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor; archived
     * ones only with <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<MetricsListAsyncPage> list(
            final MetricsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private MetricsListAsyncPage pageOfList(
            MetricList response,
            final MetricsListOptions options,
            final RequestOptions requestOptions) {
        List<Metric> items = Metrics.itemsOfList(response);
        String next = Metrics.nextOfList(response, items, options.after().orElse(null));
        return new MetricsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a metric
     *
     * <p>Answers the metric created. Its <code>code</code>, <code>event_code</code>, <code>
     * aggregation</code>, <code>group_by</code>, family and product never change after. A taken
     * <code>code</code> is refused (<code>409 code_taken</code>), as is a <code>breakdown_by</code>
     * the organization's plan does not include (<code>403</code>).
     *
     * @param createMetric the request body
     * @return the response body, once received
     */
    public CompletableFuture<Metric> create(final CreateMetric createMetric) {
        return create(createMetric, MetricsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a metric
     *
     * <p>Answers the metric created. Its <code>code</code>, <code>event_code</code>, <code>
     * aggregation</code>, <code>group_by</code>, family and product never change after. A taken
     * <code>code</code> is refused (<code>409 code_taken</code>), as is a <code>breakdown_by</code>
     * the organization's plan does not include (<code>403</code>).
     *
     * @param createMetric the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Metric> create(
            final CreateMetric createMetric, final MetricsCreateOptions options) {
        return create(createMetric, options, RequestOptions.none());
    }

    /**
     * Create a metric
     *
     * <p>Answers the metric created. Its <code>code</code>, <code>event_code</code>, <code>
     * aggregation</code>, <code>group_by</code>, family and product never change after. A taken
     * <code>code</code> is refused (<code>409 code_taken</code>), as is a <code>breakdown_by</code>
     * the organization's plan does not include (<code>403</code>).
     *
     * @param createMetric the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Metric> create(
            final CreateMetric createMetric, final RequestOptions requestOptions) {
        return create(createMetric, MetricsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a metric
     *
     * <p>Answers the metric created. Its <code>code</code>, <code>event_code</code>, <code>
     * aggregation</code>, <code>group_by</code>, family and product never change after. A taken
     * <code>code</code> is refused (<code>409 code_taken</code>), as is a <code>breakdown_by</code>
     * the organization's plan does not include (<code>403</code>).
     *
     * @param createMetric the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Metric> create(
            final CreateMetric createMetric,
            final MetricsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createMetric, options, requestOptions).sendAsync();
    }

    /**
     * Get a metric
     *
     * <p>By id or code (its own, not its event code).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Metric> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a metric
     *
     * <p>By id or code (its own, not its event code).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Metric> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
    }

    /**
     * Update a metric
     *
     * <p>A JSON merge patch. The code, event code, aggregation, group, family and product never
     * change; the attribution changes the periods not yet finalized.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateMetric the request body
     * @return the response body, once received
     */
    public CompletableFuture<Metric> update(
            final String idOrCode, final UpdateMetric updateMetric) {
        return update(idOrCode, updateMetric, RequestOptions.none());
    }

    /**
     * Update a metric
     *
     * <p>A JSON merge patch. The code, event code, aggregation, group, family and product never
     * change; the attribution changes the periods not yet finalized.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateMetric the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Metric> update(
            final String idOrCode,
            final UpdateMetric updateMetric,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateMetric, requestOptions).sendAsync();
    }

    /**
     * Archive a metric
     *
     * <p>Its code stays taken. Archiving an archived metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Metric> archive(final String idOrCode) {
        return archive(idOrCode, MetricsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a metric
     *
     * <p>Its code stays taken. Archiving an archived metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Metric> archive(
            final String idOrCode, final MetricsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a metric
     *
     * <p>Its code stays taken. Archiving an archived metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Metric> archive(
            final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, MetricsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a metric
     *
     * <p>Its code stays taken. Archiving an archived metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Metric> archive(
            final String idOrCode,
            final MetricsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Preview a metric's attribution
     *
     * <p>Where the last 7 days of its usage would go under <code>attributed_to</code>, sampled over
     * 20 customers with subscriptions for a resource, and the draft invoices the change would
     * recompute. Nothing is written.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param previewAttribution the request body
     * @return the response body, once received
     */
    public CompletableFuture<AttributionPreview> previewAttribution(
            final String idOrCode, final PreviewAttribution previewAttribution) {
        return previewAttribution(idOrCode, previewAttribution, RequestOptions.none());
    }

    /**
     * Preview a metric's attribution
     *
     * <p>Where the last 7 days of its usage would go under <code>attributed_to</code>, sampled over
     * 20 customers with subscriptions for a resource, and the draft invoices the change would
     * recompute. Nothing is written.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param previewAttribution the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AttributionPreview> previewAttribution(
            final String idOrCode,
            final PreviewAttribution previewAttribution,
            final RequestOptions requestOptions) {
        return sync.exchangePreviewAttribution(idOrCode, previewAttribution, requestOptions)
                .sendAsync();
    }

    /**
     * Unarchive a metric
     *
     * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Metric> unarchive(final String idOrCode) {
        return unarchive(idOrCode, MetricsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a metric
     *
     * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Metric> unarchive(
            final String idOrCode, final MetricsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a metric
     *
     * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Metric> unarchive(
            final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, MetricsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a metric
     *
     * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Metric> unarchive(
            final String idOrCode,
            final MetricsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List metrics
         *
         * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones only with <code>include_archived</code>.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<MetricsListAsyncPage>> list() {
            return list(MetricsListOptions.none(), RequestOptions.none());
        }

        /**
         * List metrics
         *
         * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones only with <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<MetricsListAsyncPage>> list(
                final MetricsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List metrics
         *
         * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones only with <code>include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<MetricsListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(MetricsListOptions.none(), requestOptions);
        }

        /**
         * List metrics
         *
         * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones only with <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<MetricsListAsyncPage>> list(
                final MetricsListOptions options, final RequestOptions requestOptions) {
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
         * Create a metric
         *
         * <p>Answers the metric created. Its <code>code</code>, <code>event_code</code>, <code>
         * aggregation</code>, <code>group_by</code>, family and product never change after. A taken
         * <code>code</code> is refused (<code>409 code_taken</code>), as is a <code>breakdown_by
         * </code> the organization's plan does not include (<code>403</code>).
         *
         * @param createMetric the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> create(final CreateMetric createMetric) {
            return create(createMetric, MetricsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a metric
         *
         * <p>Answers the metric created. Its <code>code</code>, <code>event_code</code>, <code>
         * aggregation</code>, <code>group_by</code>, family and product never change after. A taken
         * <code>code</code> is refused (<code>409 code_taken</code>), as is a <code>breakdown_by
         * </code> the organization's plan does not include (<code>403</code>).
         *
         * @param createMetric the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> create(
                final CreateMetric createMetric, final MetricsCreateOptions options) {
            return create(createMetric, options, RequestOptions.none());
        }

        /**
         * Create a metric
         *
         * <p>Answers the metric created. Its <code>code</code>, <code>event_code</code>, <code>
         * aggregation</code>, <code>group_by</code>, family and product never change after. A taken
         * <code>code</code> is refused (<code>409 code_taken</code>), as is a <code>breakdown_by
         * </code> the organization's plan does not include (<code>403</code>).
         *
         * @param createMetric the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> create(
                final CreateMetric createMetric, final RequestOptions requestOptions) {
            return create(createMetric, MetricsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a metric
         *
         * <p>Answers the metric created. Its <code>code</code>, <code>event_code</code>, <code>
         * aggregation</code>, <code>group_by</code>, family and product never change after. A taken
         * <code>code</code> is refused (<code>409 code_taken</code>), as is a <code>breakdown_by
         * </code> the organization's plan does not include (<code>403</code>).
         *
         * @param createMetric the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> create(
                final CreateMetric createMetric,
                final MetricsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createMetric, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a metric
         *
         * <p>By id or code (its own, not its event code).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a metric
         *
         * <p>By id or code (its own, not its event code).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
        }

        /**
         * Update a metric
         *
         * <p>A JSON merge patch. The code, event code, aggregation, group, family and product never
         * change; the attribution changes the periods not yet finalized.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateMetric the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> update(
                final String idOrCode, final UpdateMetric updateMetric) {
            return update(idOrCode, updateMetric, RequestOptions.none());
        }

        /**
         * Update a metric
         *
         * <p>A JSON merge patch. The code, event code, aggregation, group, family and product never
         * change; the attribution changes the periods not yet finalized.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateMetric the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> update(
                final String idOrCode,
                final UpdateMetric updateMetric,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateMetric, requestOptions).sendRawAsync();
        }

        /**
         * Archive a metric
         *
         * <p>Its code stays taken. Archiving an archived metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> archive(final String idOrCode) {
            return archive(idOrCode, MetricsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a metric
         *
         * <p>Its code stays taken. Archiving an archived metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> archive(
                final String idOrCode, final MetricsArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a metric
         *
         * <p>Its code stays taken. Archiving an archived metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, MetricsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a metric
         *
         * <p>Its code stays taken. Archiving an archived metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> archive(
                final String idOrCode,
                final MetricsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Preview a metric's attribution
         *
         * <p>Where the last 7 days of its usage would go under <code>attributed_to</code>, sampled
         * over 20 customers with subscriptions for a resource, and the draft invoices the change
         * would recompute. Nothing is written.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param previewAttribution the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AttributionPreview>> previewAttribution(
                final String idOrCode, final PreviewAttribution previewAttribution) {
            return previewAttribution(idOrCode, previewAttribution, RequestOptions.none());
        }

        /**
         * Preview a metric's attribution
         *
         * <p>Where the last 7 days of its usage would go under <code>attributed_to</code>, sampled
         * over 20 customers with subscriptions for a resource, and the draft invoices the change
         * would recompute. Nothing is written.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param previewAttribution the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AttributionPreview>> previewAttribution(
                final String idOrCode,
                final PreviewAttribution previewAttribution,
                final RequestOptions requestOptions) {
            return sync.exchangePreviewAttribution(idOrCode, previewAttribution, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Unarchive a metric
         *
         * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> unarchive(final String idOrCode) {
            return unarchive(idOrCode, MetricsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a metric
         *
         * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> unarchive(
                final String idOrCode, final MetricsUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a metric
         *
         * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, MetricsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a metric
         *
         * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Metric>> unarchive(
                final String idOrCode,
                final MetricsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
