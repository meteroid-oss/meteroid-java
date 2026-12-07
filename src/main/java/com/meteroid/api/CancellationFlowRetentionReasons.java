// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateRetentionReason;
import com.meteroid.models.ReorderRetentionReasons;
import com.meteroid.models.RetentionReason;
import com.meteroid.models.RetentionReasonList;
import com.meteroid.models.UpdateRetentionReason;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code cancellation_flow.retention_reasons} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class CancellationFlowRetentionReasons {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CancellationFlowRetentionReasons(MeteroidHttpClient client) {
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
     * List retention reasons
     *
     * <p>Plan feature.
     *
     * <p>The reasons the cancel flow asks, in its order; the archived too, after them, with <code>
     * include_archived=true</code>.
     *
     * @return the response body
     */
    public RetentionReasonList list() {
        return list(CancellationFlowRetentionReasonsListOptions.none(), RequestOptions.none());
    }

    /**
     * List retention reasons
     *
     * <p>Plan feature.
     *
     * <p>The reasons the cancel flow asks, in its order; the archived too, after them, with <code>
     * include_archived=true</code>.
     *
     * @param options the optional parameters
     * @return the response body
     */
    public RetentionReasonList list(final CancellationFlowRetentionReasonsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List retention reasons
     *
     * <p>Plan feature.
     *
     * <p>The reasons the cancel flow asks, in its order; the archived too, after them, with <code>
     * include_archived=true</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReasonList list(final RequestOptions requestOptions) {
        return list(CancellationFlowRetentionReasonsListOptions.none(), requestOptions);
    }

    /**
     * List retention reasons
     *
     * <p>Plan feature.
     *
     * <p>The reasons the cancel flow asks, in its order; the archived too, after them, with <code>
     * include_archived=true</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReasonList list(
            final CancellationFlowRetentionReasonsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionReasonList> exchangeList(
            final CancellationFlowRetentionReasonsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/retention-reasons");
        Boolean value1 = options.includeArchived().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value1));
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
                .returning(RetentionReasonList.class);
    }

    /**
     * Create a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
     *
     * @param createRetentionReason the request body
     * @return the response body
     */
    public RetentionReason create(final CreateRetentionReason createRetentionReason) {
        return create(
                createRetentionReason,
                CancellationFlowRetentionReasonsCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
     *
     * @param createRetentionReason the request body
     * @param options the optional parameters
     * @return the response body
     */
    public RetentionReason create(
            final CreateRetentionReason createRetentionReason,
            final CancellationFlowRetentionReasonsCreateOptions options) {
        return create(createRetentionReason, options, RequestOptions.none());
    }

    /**
     * Create a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
     *
     * @param createRetentionReason the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReason create(
            final CreateRetentionReason createRetentionReason,
            final RequestOptions requestOptions) {
        return create(
                createRetentionReason,
                CancellationFlowRetentionReasonsCreateOptions.none(),
                requestOptions);
    }

    /**
     * Create a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
     *
     * @param createRetentionReason the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReason create(
            final CreateRetentionReason createRetentionReason,
            final CancellationFlowRetentionReasonsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createRetentionReason, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionReason> exchangeCreate(
            final CreateRetentionReason createRetentionReason,
            final CancellationFlowRetentionReasonsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createRetentionReason, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/retention-reasons").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createRetentionReason)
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
                .returning(RetentionReason.class);
    }

    /**
     * Reorder retention reasons
     *
     * <p>Plan feature.
     *
     * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
     *
     * @param reorderRetentionReasons the request body
     * @return the response body
     */
    public RetentionReasonList reorder(final ReorderRetentionReasons reorderRetentionReasons) {
        return reorder(
                reorderRetentionReasons,
                CancellationFlowRetentionReasonsReorderOptions.none(),
                RequestOptions.none());
    }

    /**
     * Reorder retention reasons
     *
     * <p>Plan feature.
     *
     * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
     *
     * @param reorderRetentionReasons the request body
     * @param options the optional parameters
     * @return the response body
     */
    public RetentionReasonList reorder(
            final ReorderRetentionReasons reorderRetentionReasons,
            final CancellationFlowRetentionReasonsReorderOptions options) {
        return reorder(reorderRetentionReasons, options, RequestOptions.none());
    }

    /**
     * Reorder retention reasons
     *
     * <p>Plan feature.
     *
     * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
     *
     * @param reorderRetentionReasons the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReasonList reorder(
            final ReorderRetentionReasons reorderRetentionReasons,
            final RequestOptions requestOptions) {
        return reorder(
                reorderRetentionReasons,
                CancellationFlowRetentionReasonsReorderOptions.none(),
                requestOptions);
    }

    /**
     * Reorder retention reasons
     *
     * <p>Plan feature.
     *
     * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
     *
     * @param reorderRetentionReasons the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReasonList reorder(
            final ReorderRetentionReasons reorderRetentionReasons,
            final CancellationFlowRetentionReasonsReorderOptions options,
            final RequestOptions requestOptions) {
        return exchangeReorder(reorderRetentionReasons, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionReasonList> exchangeReorder(
            final ReorderRetentionReasons reorderRetentionReasons,
            final CancellationFlowRetentionReasonsReorderOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(reorderRetentionReasons, "body");
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("api/v2/retention-reasons/reorder").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(reorderRetentionReasons)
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
                .returning(RetentionReasonList.class);
    }

    /**
     * Get a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A reason of the cancel flow, archived or not.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public RetentionReason retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A reason of the cancel flow, archived or not.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReason retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionReason> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/retention-reasons")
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
                .returning(RetentionReason.class);
    }

    /**
     * Update a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of a live reason: its label, or the offer made for it.
     *
     * @param id the {@code id} path parameter
     * @param updateRetentionReason the request body
     * @return the response body
     */
    public RetentionReason update(
            final String id, final UpdateRetentionReason updateRetentionReason) {
        return update(id, updateRetentionReason, RequestOptions.none());
    }

    /**
     * Update a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of a live reason: its label, or the offer made for it.
     *
     * @param id the {@code id} path parameter
     * @param updateRetentionReason the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReason update(
            final String id,
            final UpdateRetentionReason updateRetentionReason,
            final RequestOptions requestOptions) {
        return exchangeUpdate(id, updateRetentionReason, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionReason> exchangeUpdate(
            final String id,
            final UpdateRetentionReason updateRetentionReason,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateRetentionReason, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/retention-reasons")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PATCH", url)
                .json(updateRetentionReason)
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
                .returning(RetentionReason.class);
    }

    /**
     * Archive a retention reason
     *
     * <p>Plan feature.
     *
     * <p>The flow asks it no more; the sessions that recorded it keep it. Repeating it changes
     * nothing.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public RetentionReason archive(final String id) {
        return archive(
                id, CancellationFlowRetentionReasonsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a retention reason
     *
     * <p>Plan feature.
     *
     * <p>The flow asks it no more; the sessions that recorded it keep it. Repeating it changes
     * nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public RetentionReason archive(
            final String id, final CancellationFlowRetentionReasonsArchiveOptions options) {
        return archive(id, options, RequestOptions.none());
    }

    /**
     * Archive a retention reason
     *
     * <p>Plan feature.
     *
     * <p>The flow asks it no more; the sessions that recorded it keep it. Repeating it changes
     * nothing.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReason archive(final String id, final RequestOptions requestOptions) {
        return archive(id, CancellationFlowRetentionReasonsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a retention reason
     *
     * <p>Plan feature.
     *
     * <p>The flow asks it no more; the sessions that recorded it keep it. Repeating it changes
     * nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RetentionReason archive(
            final String id,
            final CancellationFlowRetentionReasonsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RetentionReason> exchangeArchive(
            final String id,
            final CancellationFlowRetentionReasonsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/retention-reasons")
                        .addPathSegment(Utils.pathSegment("id", id))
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
                .returning(RetentionReason.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List retention reasons
         *
         * <p>Plan feature.
         *
         * <p>The reasons the cancel flow asks, in its order; the archived too, after them, with
         * <code>include_archived=true</code>.
         *
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReasonList> list() {
            return list(CancellationFlowRetentionReasonsListOptions.none(), RequestOptions.none());
        }

        /**
         * List retention reasons
         *
         * <p>Plan feature.
         *
         * <p>The reasons the cancel flow asks, in its order; the archived too, after them, with
         * <code>include_archived=true</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReasonList> list(
                final CancellationFlowRetentionReasonsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List retention reasons
         *
         * <p>Plan feature.
         *
         * <p>The reasons the cancel flow asks, in its order; the archived too, after them, with
         * <code>include_archived=true</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReasonList> list(final RequestOptions requestOptions) {
            return list(CancellationFlowRetentionReasonsListOptions.none(), requestOptions);
        }

        /**
         * List retention reasons
         *
         * <p>Plan feature.
         *
         * <p>The reasons the cancel flow asks, in its order; the archived too, after them, with
         * <code>include_archived=true</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReasonList> list(
                final CancellationFlowRetentionReasonsListOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlowRetentionReasons.this
                    .exchangeList(options, requestOptions)
                    .sendRaw();
        }

        /**
         * Create a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
         *
         * @param createRetentionReason the request body
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> create(
                final CreateRetentionReason createRetentionReason) {
            return create(
                    createRetentionReason,
                    CancellationFlowRetentionReasonsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
         *
         * @param createRetentionReason the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> create(
                final CreateRetentionReason createRetentionReason,
                final CancellationFlowRetentionReasonsCreateOptions options) {
            return create(createRetentionReason, options, RequestOptions.none());
        }

        /**
         * Create a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
         *
         * @param createRetentionReason the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> create(
                final CreateRetentionReason createRetentionReason,
                final RequestOptions requestOptions) {
            return create(
                    createRetentionReason,
                    CancellationFlowRetentionReasonsCreateOptions.none(),
                    requestOptions);
        }

        /**
         * Create a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
         *
         * @param createRetentionReason the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> create(
                final CreateRetentionReason createRetentionReason,
                final CancellationFlowRetentionReasonsCreateOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlowRetentionReasons.this
                    .exchangeCreate(createRetentionReason, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Reorder retention reasons
         *
         * <p>Plan feature.
         *
         * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
         *
         * @param reorderRetentionReasons the request body
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReasonList> reorder(
                final ReorderRetentionReasons reorderRetentionReasons) {
            return reorder(
                    reorderRetentionReasons,
                    CancellationFlowRetentionReasonsReorderOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Reorder retention reasons
         *
         * <p>Plan feature.
         *
         * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
         *
         * @param reorderRetentionReasons the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReasonList> reorder(
                final ReorderRetentionReasons reorderRetentionReasons,
                final CancellationFlowRetentionReasonsReorderOptions options) {
            return reorder(reorderRetentionReasons, options, RequestOptions.none());
        }

        /**
         * Reorder retention reasons
         *
         * <p>Plan feature.
         *
         * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
         *
         * @param reorderRetentionReasons the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReasonList> reorder(
                final ReorderRetentionReasons reorderRetentionReasons,
                final RequestOptions requestOptions) {
            return reorder(
                    reorderRetentionReasons,
                    CancellationFlowRetentionReasonsReorderOptions.none(),
                    requestOptions);
        }

        /**
         * Reorder retention reasons
         *
         * <p>Plan feature.
         *
         * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
         *
         * @param reorderRetentionReasons the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReasonList> reorder(
                final ReorderRetentionReasons reorderRetentionReasons,
                final CancellationFlowRetentionReasonsReorderOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlowRetentionReasons.this
                    .exchangeReorder(reorderRetentionReasons, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A reason of the cancel flow, archived or not.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A reason of the cancel flow, archived or not.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> retrieve(
                final String id, final RequestOptions requestOptions) {
            return CancellationFlowRetentionReasons.this
                    .exchangeRetrieve(id, requestOptions)
                    .sendRaw();
        }

        /**
         * Update a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of a live reason: its label, or the offer made for it.
         *
         * @param id the {@code id} path parameter
         * @param updateRetentionReason the request body
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> update(
                final String id, final UpdateRetentionReason updateRetentionReason) {
            return update(id, updateRetentionReason, RequestOptions.none());
        }

        /**
         * Update a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of a live reason: its label, or the offer made for it.
         *
         * @param id the {@code id} path parameter
         * @param updateRetentionReason the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> update(
                final String id,
                final UpdateRetentionReason updateRetentionReason,
                final RequestOptions requestOptions) {
            return CancellationFlowRetentionReasons.this
                    .exchangeUpdate(id, updateRetentionReason, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a retention reason
         *
         * <p>Plan feature.
         *
         * <p>The flow asks it no more; the sessions that recorded it keep it. Repeating it changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> archive(final String id) {
            return archive(
                    id,
                    CancellationFlowRetentionReasonsArchiveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Archive a retention reason
         *
         * <p>Plan feature.
         *
         * <p>The flow asks it no more; the sessions that recorded it keep it. Repeating it changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> archive(
                final String id, final CancellationFlowRetentionReasonsArchiveOptions options) {
            return archive(id, options, RequestOptions.none());
        }

        /**
         * Archive a retention reason
         *
         * <p>Plan feature.
         *
         * <p>The flow asks it no more; the sessions that recorded it keep it. Repeating it changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> archive(
                final String id, final RequestOptions requestOptions) {
            return archive(
                    id, CancellationFlowRetentionReasonsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a retention reason
         *
         * <p>Plan feature.
         *
         * <p>The flow asks it no more; the sessions that recorded it keep it. Repeating it changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RetentionReason> archive(
                final String id,
                final CancellationFlowRetentionReasonsArchiveOptions options,
                final RequestOptions requestOptions) {
            return CancellationFlowRetentionReasons.this
                    .exchangeArchive(id, options, requestOptions)
                    .sendRaw();
        }
    }
}
