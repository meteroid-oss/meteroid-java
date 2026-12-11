// this file is @generated
package com.meteroid.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.LitellmIngestResult;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The {@code ai} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Ai {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Ai(MeteroidHttpClient client) {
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
     * @return the response body
     */
    public LitellmIngestResult ingestLitellmLogs(final List<Map<String, Object>> body) {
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
     * @return the response body
     */
    public LitellmIngestResult ingestLitellmLogs(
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
     * @return the response body
     */
    public LitellmIngestResult ingestLitellmLogs(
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
     * @return the response body
     */
    public LitellmIngestResult ingestLitellmLogs(
            final List<Map<String, Object>> body,
            final AiIngestLitellmLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeIngestLitellmLogs(body, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<LitellmIngestResult> exchangeIngestLitellmLogs(
            final List<Map<String, Object>> body,
            final AiIngestLitellmLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(body, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/events/litellm").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(body)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "413",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(LitellmIngestResult.class);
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
     * @return the response body
     */
    public String exportTraces(final String body) {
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
     * @return the response body
     */
    public String exportTraces(final String body, final AiExportTracesOptions options) {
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
     * @return the response body
     */
    public String exportTraces(final String body, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public String exportTraces(
            final String body,
            final AiExportTracesOptions options,
            final RequestOptions requestOptions) {
        return exchangeExportTraces(body, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<String> exchangeExportTraces(
            final String body,
            final AiExportTracesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(body, "body");
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("api/v2/events/otlp/v1/traces").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(body)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "413",
                        "415",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(new TypeReference<String>() {});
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
         * @return the status, headers and body
         */
        public ApiResponse<LitellmIngestResult> ingestLitellmLogs(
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
         * @return the status, headers and body
         */
        public ApiResponse<LitellmIngestResult> ingestLitellmLogs(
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
         * @return the status, headers and body
         */
        public ApiResponse<LitellmIngestResult> ingestLitellmLogs(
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
         * @return the status, headers and body
         */
        public ApiResponse<LitellmIngestResult> ingestLitellmLogs(
                final List<Map<String, Object>> body,
                final AiIngestLitellmLogsOptions options,
                final RequestOptions requestOptions) {
            return Ai.this.exchangeIngestLitellmLogs(body, options, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<String> exportTraces(final String body) {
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
         * @return the status, headers and body
         */
        public ApiResponse<String> exportTraces(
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
         * @return the status, headers and body
         */
        public ApiResponse<String> exportTraces(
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
         * @return the status, headers and body
         */
        public ApiResponse<String> exportTraces(
                final String body,
                final AiExportTracesOptions options,
                final RequestOptions requestOptions) {
            return Ai.this.exchangeExportTraces(body, options, requestOptions).sendRaw();
        }
    }
}
