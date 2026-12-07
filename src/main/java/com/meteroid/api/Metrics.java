// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.AttributionPreview;
import com.meteroid.models.CreateMetric;
import com.meteroid.models.Metric;
import com.meteroid.models.MetricList;
import com.meteroid.models.Order;
import com.meteroid.models.PreviewAttribution;
import com.meteroid.models.UpdateMetric;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code metrics} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Metrics {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Metrics(MeteroidHttpClient client) {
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
     * List metrics
     *
     * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor; archived
     * ones only with <code>include_archived</code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public MetricsListPage list() {
        return list(MetricsListOptions.none(), RequestOptions.none());
    }

    /**
     * List metrics
     *
     * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor; archived
     * ones only with <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public MetricsListPage list(final MetricsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List metrics
     *
     * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor; archived
     * ones only with <code>include_archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public MetricsListPage list(final RequestOptions requestOptions) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public MetricsListPage list(
            final MetricsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<MetricList> exchangeList(
            final MetricsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/metrics");
        String value1 = options.family().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("family", value1);
        }
        Boolean value2 = options.includeArchived().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value2));
        }
        Integer value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        String value4 = options.after().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("after", value4);
        }
        Order value5 = options.order().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value5));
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
                .returning(MetricList.class);
    }

    private MetricsListPage pageOfList(
            MetricList response,
            final MetricsListOptions options,
            final RequestOptions requestOptions) {
        List<Metric> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new MetricsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Metric> itemsOfList(MetricList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(MetricList response, List<Metric> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public Metric create(final CreateMetric createMetric) {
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
     * @return the response body
     */
    public Metric create(final CreateMetric createMetric, final MetricsCreateOptions options) {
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
     * @return the response body
     */
    public Metric create(final CreateMetric createMetric, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public Metric create(
            final CreateMetric createMetric,
            final MetricsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createMetric, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Metric> exchangeCreate(
            final CreateMetric createMetric,
            final MetricsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createMetric, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/metrics").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createMetric)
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
                .returning(Metric.class);
    }

    /**
     * Get a metric
     *
     * <p>By id or code (its own, not its event code).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Metric retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a metric
     *
     * <p>By id or code (its own, not its event code).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Metric retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Metric> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/metrics")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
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
                .returning(Metric.class);
    }

    /**
     * Update a metric
     *
     * <p>A JSON merge patch. The code, event code, aggregation, group, family and product never
     * change; the attribution changes the periods not yet finalized.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateMetric the request body
     * @return the response body
     */
    public Metric update(final String idOrCode, final UpdateMetric updateMetric) {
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
     * @return the response body
     */
    public Metric update(
            final String idOrCode,
            final UpdateMetric updateMetric,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateMetric, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Metric> exchangeUpdate(
            final String idOrCode,
            final UpdateMetric updateMetric,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateMetric, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/metrics")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateMetric)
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
                .returning(Metric.class);
    }

    /**
     * Archive a metric
     *
     * <p>Its code stays taken. Archiving an archived metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Metric archive(final String idOrCode) {
        return archive(idOrCode, MetricsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a metric
     *
     * <p>Its code stays taken. Archiving an archived metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Metric archive(final String idOrCode, final MetricsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a metric
     *
     * <p>Its code stays taken. Archiving an archived metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Metric archive(final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public Metric archive(
            final String idOrCode,
            final MetricsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Metric> exchangeArchive(
            final String idOrCode,
            final MetricsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/metrics")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("archive")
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
                .returning(Metric.class);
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
     * @return the response body
     */
    public AttributionPreview previewAttribution(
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
     * @return the response body
     */
    public AttributionPreview previewAttribution(
            final String idOrCode,
            final PreviewAttribution previewAttribution,
            final RequestOptions requestOptions) {
        return exchangePreviewAttribution(idOrCode, previewAttribution, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<AttributionPreview> exchangePreviewAttribution(
            final String idOrCode,
            final PreviewAttribution previewAttribution,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(previewAttribution, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/metrics")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("attribution/preview")
                        .build();
        return client.call("POST", url)
                .json(previewAttribution)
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
                .returning(AttributionPreview.class);
    }

    /**
     * Unarchive a metric
     *
     * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Metric unarchive(final String idOrCode) {
        return unarchive(idOrCode, MetricsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a metric
     *
     * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Metric unarchive(final String idOrCode, final MetricsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a metric
     *
     * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Metric unarchive(final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public Metric unarchive(
            final String idOrCode,
            final MetricsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Metric> exchangeUnarchive(
            final String idOrCode,
            final MetricsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/metrics")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("unarchive")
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
                .returning(Metric.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<MetricsListPage> list() {
            return list(MetricsListOptions.none(), RequestOptions.none());
        }

        /**
         * List metrics
         *
         * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones only with <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<MetricsListPage> list(final MetricsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List metrics
         *
         * <p>The tenant's metrics newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones only with <code>include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<MetricsListPage> list(final RequestOptions requestOptions) {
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
         * @return the status, headers and page
         */
        public ApiResponse<MetricsListPage> list(
                final MetricsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<MetricList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<Metric> create(final CreateMetric createMetric) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Metric> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Metric> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Metric> create(
                final CreateMetric createMetric,
                final MetricsCreateOptions options,
                final RequestOptions requestOptions) {
            return Metrics.this.exchangeCreate(createMetric, options, requestOptions).sendRaw();
        }

        /**
         * Get a metric
         *
         * <p>By id or code (its own, not its event code).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Metric> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a metric
         *
         * <p>By id or code (its own, not its event code).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Metric> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return Metrics.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update a metric
         *
         * <p>A JSON merge patch. The code, event code, aggregation, group, family and product never
         * change; the attribution changes the periods not yet finalized.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateMetric the request body
         * @return the status, headers and body
         */
        public ApiResponse<Metric> update(final String idOrCode, final UpdateMetric updateMetric) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Metric> update(
                final String idOrCode,
                final UpdateMetric updateMetric,
                final RequestOptions requestOptions) {
            return Metrics.this.exchangeUpdate(idOrCode, updateMetric, requestOptions).sendRaw();
        }

        /**
         * Archive a metric
         *
         * <p>Its code stays taken. Archiving an archived metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Metric> archive(final String idOrCode) {
            return archive(idOrCode, MetricsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a metric
         *
         * <p>Its code stays taken. Archiving an archived metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Metric> archive(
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
         * @return the status, headers and body
         */
        public ApiResponse<Metric> archive(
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
         * @return the status, headers and body
         */
        public ApiResponse<Metric> archive(
                final String idOrCode,
                final MetricsArchiveOptions options,
                final RequestOptions requestOptions) {
            return Metrics.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<AttributionPreview> previewAttribution(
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
         * @return the status, headers and body
         */
        public ApiResponse<AttributionPreview> previewAttribution(
                final String idOrCode,
                final PreviewAttribution previewAttribution,
                final RequestOptions requestOptions) {
            return Metrics.this
                    .exchangePreviewAttribution(idOrCode, previewAttribution, requestOptions)
                    .sendRaw();
        }

        /**
         * Unarchive a metric
         *
         * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Metric> unarchive(final String idOrCode) {
            return unarchive(idOrCode, MetricsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a metric
         *
         * <p>Puts it back on the catalog for new uses. Unarchiving a live metric changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Metric> unarchive(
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
         * @return the status, headers and body
         */
        public ApiResponse<Metric> unarchive(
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
         * @return the status, headers and body
         */
        public ApiResponse<Metric> unarchive(
                final String idOrCode,
                final MetricsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return Metrics.this.exchangeUnarchive(idOrCode, options, requestOptions).sendRaw();
        }
    }
}
