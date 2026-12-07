// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateRetentionReason;
import com.meteroid.models.ReorderRetentionReasons;
import com.meteroid.models.RetentionReason;
import com.meteroid.models.RetentionReasonList;
import com.meteroid.models.UpdateRetentionReason;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code cancellation_flow.retention_reasons} operations, without blocking: each method returns
 * a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CancellationFlowRetentionReasonsAsync {
    private final CancellationFlowRetentionReasons sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CancellationFlowRetentionReasonsAsync(CancellationFlowRetentionReasons sync) {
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
     * List retention reasons
     *
     * <p>Plan feature.
     *
     * <p>The reasons the cancel flow asks, in its order; the archived too, after them, with <code>
     * include_archived=true</code>.
     *
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReasonList> list() {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReasonList> list(
            final CancellationFlowRetentionReasonsListOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReasonList> list(final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReasonList> list(
            final CancellationFlowRetentionReasonsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions).sendAsync();
    }

    /**
     * Create a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
     *
     * @param createRetentionReason the request body
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> create(
            final CreateRetentionReason createRetentionReason,
            final CancellationFlowRetentionReasonsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createRetentionReason, options, requestOptions).sendAsync();
    }

    /**
     * Reorder retention reasons
     *
     * <p>Plan feature.
     *
     * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
     *
     * @param reorderRetentionReasons the request body
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReasonList> reorder(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReasonList> reorder(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReasonList> reorder(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReasonList> reorder(
            final ReorderRetentionReasons reorderRetentionReasons,
            final CancellationFlowRetentionReasonsReorderOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeReorder(reorderRetentionReasons, options, requestOptions).sendAsync();
    }

    /**
     * Get a retention reason
     *
     * <p>Plan feature.
     *
     * <p>A reason of the cancel flow, archived or not.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> retrieve(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> update(
            final String id,
            final UpdateRetentionReason updateRetentionReason,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, updateRetentionReason, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> archive(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> archive(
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> archive(
            final String id, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<RetentionReason> archive(
            final String id,
            final CancellationFlowRetentionReasonsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(id, options, requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReasonList>> list() {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReasonList>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReasonList>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReasonList>> list(
                final CancellationFlowRetentionReasonsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions).sendRawAsync();
        }

        /**
         * Create a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A reason the cancel flow asks, last in its order, with the offer it makes for it.
         *
         * @param createRetentionReason the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> create(
                final CreateRetentionReason createRetentionReason,
                final CancellationFlowRetentionReasonsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createRetentionReason, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Reorder retention reasons
         *
         * <p>Plan feature.
         *
         * <p>Sets the order the flow asks its live reasons in: every live reason, each once.
         *
         * @param reorderRetentionReasons the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReasonList>> reorder(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReasonList>> reorder(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReasonList>> reorder(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReasonList>> reorder(
                final ReorderRetentionReasons reorderRetentionReasons,
                final CancellationFlowRetentionReasonsReorderOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeReorder(reorderRetentionReasons, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a retention reason
         *
         * <p>Plan feature.
         *
         * <p>A reason of the cancel flow, archived or not.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> retrieve(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> update(
                final String id,
                final UpdateRetentionReason updateRetentionReason,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, updateRetentionReason, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> archive(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RetentionReason>> archive(
                final String id,
                final CancellationFlowRetentionReasonsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(id, options, requestOptions).sendRawAsync();
        }
    }
}
