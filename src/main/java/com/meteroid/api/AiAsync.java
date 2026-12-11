// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.LitellmIngestResult;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ai} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class AiAsync {
    private final Ai sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AiAsync(Ai sync) {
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
     * Ingest LiteLLM logs
     *
     * <p>Plan feature.
     *
     * <p>Bills the calls LiteLLM's generic API logger sends, one <code>llm_tokens</code> event per
     * token class, keyed by call id and start time so a resent batch bills once. <code>
     * Meteroid-Customer-From</code> picks the customer's identity, <code>customer_org_alias,team_id
     * </code> by default.
     *
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<LitellmIngestResult> ingestLitellmLogs(
            final List<Map<String, Object>> body) {
        return ingestLitellmLogs(body, AiIngestLitellmLogsOptions.none(), RequestOptions.none());
    }

    /**
     * Ingest LiteLLM logs
     *
     * <p>Plan feature.
     *
     * <p>Bills the calls LiteLLM's generic API logger sends, one <code>llm_tokens</code> event per
     * token class, keyed by call id and start time so a resent batch bills once. <code>
     * Meteroid-Customer-From</code> picks the customer's identity, <code>customer_org_alias,team_id
     * </code> by default.
     *
     * @param body the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<LitellmIngestResult> ingestLitellmLogs(
            final List<Map<String, Object>> body, final AiIngestLitellmLogsOptions options) {
        return ingestLitellmLogs(body, options, RequestOptions.none());
    }

    /**
     * Ingest LiteLLM logs
     *
     * <p>Plan feature.
     *
     * <p>Bills the calls LiteLLM's generic API logger sends, one <code>llm_tokens</code> event per
     * token class, keyed by call id and start time so a resent batch bills once. <code>
     * Meteroid-Customer-From</code> picks the customer's identity, <code>customer_org_alias,team_id
     * </code> by default.
     *
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LitellmIngestResult> ingestLitellmLogs(
            final List<Map<String, Object>> body, final RequestOptions requestOptions) {
        return ingestLitellmLogs(body, AiIngestLitellmLogsOptions.none(), requestOptions);
    }

    /**
     * Ingest LiteLLM logs
     *
     * <p>Plan feature.
     *
     * <p>Bills the calls LiteLLM's generic API logger sends, one <code>llm_tokens</code> event per
     * token class, keyed by call id and start time so a resent batch bills once. <code>
     * Meteroid-Customer-From</code> picks the customer's identity, <code>customer_org_alias,team_id
     * </code> by default.
     *
     * @param body the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LitellmIngestResult> ingestLitellmLogs(
            final List<Map<String, Object>> body,
            final AiIngestLitellmLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeIngestLitellmLogs(body, options, requestOptions).sendAsync();
    }

    /**
     * Export OTLP traces
     *
     * <p>Plan feature.
     *
     * <p>Bills the LLM spans of an OTLP/HTTP trace export, one <code>llm_tokens</code> event per
     * token class, keyed by request id and span start so a resent batch bills once. The <code>
     * Meteroid-*</code> headers choose where the customer and request id are read, by default
     * <code>meteroid.customer</code>, then LiteLLM's organization alias and team id.
     *
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<String> exportTraces(final String body) {
        return exportTraces(body, AiExportTracesOptions.none(), RequestOptions.none());
    }

    /**
     * Export OTLP traces
     *
     * <p>Plan feature.
     *
     * <p>Bills the LLM spans of an OTLP/HTTP trace export, one <code>llm_tokens</code> event per
     * token class, keyed by request id and span start so a resent batch bills once. The <code>
     * Meteroid-*</code> headers choose where the customer and request id are read, by default
     * <code>meteroid.customer</code>, then LiteLLM's organization alias and team id.
     *
     * @param body the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<String> exportTraces(
            final String body, final AiExportTracesOptions options) {
        return exportTraces(body, options, RequestOptions.none());
    }

    /**
     * Export OTLP traces
     *
     * <p>Plan feature.
     *
     * <p>Bills the LLM spans of an OTLP/HTTP trace export, one <code>llm_tokens</code> event per
     * token class, keyed by request id and span start so a resent batch bills once. The <code>
     * Meteroid-*</code> headers choose where the customer and request id are read, by default
     * <code>meteroid.customer</code>, then LiteLLM's organization alias and team id.
     *
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> exportTraces(
            final String body, final RequestOptions requestOptions) {
        return exportTraces(body, AiExportTracesOptions.none(), requestOptions);
    }

    /**
     * Export OTLP traces
     *
     * <p>Plan feature.
     *
     * <p>Bills the LLM spans of an OTLP/HTTP trace export, one <code>llm_tokens</code> event per
     * token class, keyed by request id and span start so a resent batch bills once. The <code>
     * Meteroid-*</code> headers choose where the customer and request id are read, by default
     * <code>meteroid.customer</code>, then LiteLLM's organization alias and team id.
     *
     * @param body the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> exportTraces(
            final String body,
            final AiExportTracesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeExportTraces(body, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Ingest LiteLLM logs
         *
         * <p>Plan feature.
         *
         * <p>Bills the calls LiteLLM's generic API logger sends, one <code>llm_tokens</code> event
         * per token class, keyed by call id and start time so a resent batch bills once. <code>
         * Meteroid-Customer-From</code> picks the customer's identity, <code>
         * customer_org_alias,team_id</code> by default.
         *
         * @param body the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LitellmIngestResult>> ingestLitellmLogs(
                final List<Map<String, Object>> body) {
            return ingestLitellmLogs(
                    body, AiIngestLitellmLogsOptions.none(), RequestOptions.none());
        }

        /**
         * Ingest LiteLLM logs
         *
         * <p>Plan feature.
         *
         * <p>Bills the calls LiteLLM's generic API logger sends, one <code>llm_tokens</code> event
         * per token class, keyed by call id and start time so a resent batch bills once. <code>
         * Meteroid-Customer-From</code> picks the customer's identity, <code>
         * customer_org_alias,team_id</code> by default.
         *
         * @param body the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LitellmIngestResult>> ingestLitellmLogs(
                final List<Map<String, Object>> body, final AiIngestLitellmLogsOptions options) {
            return ingestLitellmLogs(body, options, RequestOptions.none());
        }

        /**
         * Ingest LiteLLM logs
         *
         * <p>Plan feature.
         *
         * <p>Bills the calls LiteLLM's generic API logger sends, one <code>llm_tokens</code> event
         * per token class, keyed by call id and start time so a resent batch bills once. <code>
         * Meteroid-Customer-From</code> picks the customer's identity, <code>
         * customer_org_alias,team_id</code> by default.
         *
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LitellmIngestResult>> ingestLitellmLogs(
                final List<Map<String, Object>> body, final RequestOptions requestOptions) {
            return ingestLitellmLogs(body, AiIngestLitellmLogsOptions.none(), requestOptions);
        }

        /**
         * Ingest LiteLLM logs
         *
         * <p>Plan feature.
         *
         * <p>Bills the calls LiteLLM's generic API logger sends, one <code>llm_tokens</code> event
         * per token class, keyed by call id and start time so a resent batch bills once. <code>
         * Meteroid-Customer-From</code> picks the customer's identity, <code>
         * customer_org_alias,team_id</code> by default.
         *
         * @param body the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LitellmIngestResult>> ingestLitellmLogs(
                final List<Map<String, Object>> body,
                final AiIngestLitellmLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeIngestLitellmLogs(body, options, requestOptions).sendRawAsync();
        }

        /**
         * Export OTLP traces
         *
         * <p>Plan feature.
         *
         * <p>Bills the LLM spans of an OTLP/HTTP trace export, one <code>llm_tokens</code> event
         * per token class, keyed by request id and span start so a resent batch bills once. The
         * <code>Meteroid-*</code> headers choose where the customer and request id are read, by
         * default <code>meteroid.customer</code>, then LiteLLM's organization alias and team id.
         *
         * @param body the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> exportTraces(final String body) {
            return exportTraces(body, AiExportTracesOptions.none(), RequestOptions.none());
        }

        /**
         * Export OTLP traces
         *
         * <p>Plan feature.
         *
         * <p>Bills the LLM spans of an OTLP/HTTP trace export, one <code>llm_tokens</code> event
         * per token class, keyed by request id and span start so a resent batch bills once. The
         * <code>Meteroid-*</code> headers choose where the customer and request id are read, by
         * default <code>meteroid.customer</code>, then LiteLLM's organization alias and team id.
         *
         * @param body the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> exportTraces(
                final String body, final AiExportTracesOptions options) {
            return exportTraces(body, options, RequestOptions.none());
        }

        /**
         * Export OTLP traces
         *
         * <p>Plan feature.
         *
         * <p>Bills the LLM spans of an OTLP/HTTP trace export, one <code>llm_tokens</code> event
         * per token class, keyed by request id and span start so a resent batch bills once. The
         * <code>Meteroid-*</code> headers choose where the customer and request id are read, by
         * default <code>meteroid.customer</code>, then LiteLLM's organization alias and team id.
         *
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> exportTraces(
                final String body, final RequestOptions requestOptions) {
            return exportTraces(body, AiExportTracesOptions.none(), requestOptions);
        }

        /**
         * Export OTLP traces
         *
         * <p>Plan feature.
         *
         * <p>Bills the LLM spans of an OTLP/HTTP trace export, one <code>llm_tokens</code> event
         * per token class, keyed by request id and span start so a resent batch bills once. The
         * <code>Meteroid-*</code> headers choose where the customer and request id are read, by
         * default <code>meteroid.customer</code>, then LiteLLM's organization alias and team id.
         *
         * @param body the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> exportTraces(
                final String body,
                final AiExportTracesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeExportTraces(body, options, requestOptions).sendRawAsync();
        }
    }
}
