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
     * <p>For LiteLLM's generic API logger (<code>callbacks: ["generic_api"]</code>): a JSON array (
     * <code>json_array</code>), one payload (<code>single</code>) or NDJSON. Each successful call
     * becomes one <code>llm_tokens</code> event per token class, <code>event_id</code> <code>
     * &lt;litellm_call_id&gt;:&lt;class&gt;</code>, so a resent batch bills once. <code>
     * Meteroid-Customer-From</code> names where the customer's external id is (default <code>
     * customer_org_alias,end_user,team_alias</code>; also <code>customer_member_id</code>, <code>
     * team_id</code>, <code>user_id</code>, <code>key_alias</code>); <code>Meteroid-Event-Code
     * </code> sets the event code. Payloads with no known customer are in <code>rejected</code>.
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
     * <p>For LiteLLM's generic API logger (<code>callbacks: ["generic_api"]</code>): a JSON array (
     * <code>json_array</code>), one payload (<code>single</code>) or NDJSON. Each successful call
     * becomes one <code>llm_tokens</code> event per token class, <code>event_id</code> <code>
     * &lt;litellm_call_id&gt;:&lt;class&gt;</code>, so a resent batch bills once. <code>
     * Meteroid-Customer-From</code> names where the customer's external id is (default <code>
     * customer_org_alias,end_user,team_alias</code>; also <code>customer_member_id</code>, <code>
     * team_id</code>, <code>user_id</code>, <code>key_alias</code>); <code>Meteroid-Event-Code
     * </code> sets the event code. Payloads with no known customer are in <code>rejected</code>.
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
     * <p>For LiteLLM's generic API logger (<code>callbacks: ["generic_api"]</code>): a JSON array (
     * <code>json_array</code>), one payload (<code>single</code>) or NDJSON. Each successful call
     * becomes one <code>llm_tokens</code> event per token class, <code>event_id</code> <code>
     * &lt;litellm_call_id&gt;:&lt;class&gt;</code>, so a resent batch bills once. <code>
     * Meteroid-Customer-From</code> names where the customer's external id is (default <code>
     * customer_org_alias,end_user,team_alias</code>; also <code>customer_member_id</code>, <code>
     * team_id</code>, <code>user_id</code>, <code>key_alias</code>); <code>Meteroid-Event-Code
     * </code> sets the event code. Payloads with no known customer are in <code>rejected</code>.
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
     * <p>For LiteLLM's generic API logger (<code>callbacks: ["generic_api"]</code>): a JSON array (
     * <code>json_array</code>), one payload (<code>single</code>) or NDJSON. Each successful call
     * becomes one <code>llm_tokens</code> event per token class, <code>event_id</code> <code>
     * &lt;litellm_call_id&gt;:&lt;class&gt;</code>, so a resent batch bills once. <code>
     * Meteroid-Customer-From</code> names where the customer's external id is (default <code>
     * customer_org_alias,end_user,team_alias</code>; also <code>customer_member_id</code>, <code>
     * team_id</code>, <code>user_id</code>, <code>key_alias</code>); <code>Meteroid-Event-Code
     * </code> sets the event code. Payloads with no known customer are in <code>rejected</code>.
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
     * <p>Bills the LLM calls in an AI gateway's OTLP/HTTP trace export (endpoint <code>
     * /api/v2/events/otlp</code>): protobuf or JSON, gzipped or not, answered in kind. Each span
     * with <code>gen_ai.usage.*</code> token attributes becomes one <code>llm_tokens</code> event
     * per token class, <code>event_id</code> <code>&lt;request id&gt;:&lt;class&gt;</code>, so a
     * resent batch bills once. Other spans are ignored.
     *
     * <p>- <code>Meteroid-Customer-From</code>: attributes holding the customer's external id
     * (default <code>meteroid.customer</code>, then LiteLLM's organization alias, end user and team
     * alias). - <code>Meteroid-Request-Id-From</code>: default <code>litellm.call_id</code>, <code>
     * gen_ai.request.id</code>, else <code>&lt;trace id&gt;-</code>. - <code>Meteroid-Event-Code
     * </code>: another event code. - <code>Meteroid-Input-Excludes-Cache</code>: providers (<code>
     * gen_ai.provider.name</code>, <code>*</code> for all) whose input tokens exclude the cache.
     *
     * <p>Spans with no known customer are counted in <code>partialSuccess.rejectedSpans</code>.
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
     * <p>Bills the LLM calls in an AI gateway's OTLP/HTTP trace export (endpoint <code>
     * /api/v2/events/otlp</code>): protobuf or JSON, gzipped or not, answered in kind. Each span
     * with <code>gen_ai.usage.*</code> token attributes becomes one <code>llm_tokens</code> event
     * per token class, <code>event_id</code> <code>&lt;request id&gt;:&lt;class&gt;</code>, so a
     * resent batch bills once. Other spans are ignored.
     *
     * <p>- <code>Meteroid-Customer-From</code>: attributes holding the customer's external id
     * (default <code>meteroid.customer</code>, then LiteLLM's organization alias, end user and team
     * alias). - <code>Meteroid-Request-Id-From</code>: default <code>litellm.call_id</code>, <code>
     * gen_ai.request.id</code>, else <code>&lt;trace id&gt;-</code>. - <code>Meteroid-Event-Code
     * </code>: another event code. - <code>Meteroid-Input-Excludes-Cache</code>: providers (<code>
     * gen_ai.provider.name</code>, <code>*</code> for all) whose input tokens exclude the cache.
     *
     * <p>Spans with no known customer are counted in <code>partialSuccess.rejectedSpans</code>.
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
     * <p>Bills the LLM calls in an AI gateway's OTLP/HTTP trace export (endpoint <code>
     * /api/v2/events/otlp</code>): protobuf or JSON, gzipped or not, answered in kind. Each span
     * with <code>gen_ai.usage.*</code> token attributes becomes one <code>llm_tokens</code> event
     * per token class, <code>event_id</code> <code>&lt;request id&gt;:&lt;class&gt;</code>, so a
     * resent batch bills once. Other spans are ignored.
     *
     * <p>- <code>Meteroid-Customer-From</code>: attributes holding the customer's external id
     * (default <code>meteroid.customer</code>, then LiteLLM's organization alias, end user and team
     * alias). - <code>Meteroid-Request-Id-From</code>: default <code>litellm.call_id</code>, <code>
     * gen_ai.request.id</code>, else <code>&lt;trace id&gt;-</code>. - <code>Meteroid-Event-Code
     * </code>: another event code. - <code>Meteroid-Input-Excludes-Cache</code>: providers (<code>
     * gen_ai.provider.name</code>, <code>*</code> for all) whose input tokens exclude the cache.
     *
     * <p>Spans with no known customer are counted in <code>partialSuccess.rejectedSpans</code>.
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
     * <p>Bills the LLM calls in an AI gateway's OTLP/HTTP trace export (endpoint <code>
     * /api/v2/events/otlp</code>): protobuf or JSON, gzipped or not, answered in kind. Each span
     * with <code>gen_ai.usage.*</code> token attributes becomes one <code>llm_tokens</code> event
     * per token class, <code>event_id</code> <code>&lt;request id&gt;:&lt;class&gt;</code>, so a
     * resent batch bills once. Other spans are ignored.
     *
     * <p>- <code>Meteroid-Customer-From</code>: attributes holding the customer's external id
     * (default <code>meteroid.customer</code>, then LiteLLM's organization alias, end user and team
     * alias). - <code>Meteroid-Request-Id-From</code>: default <code>litellm.call_id</code>, <code>
     * gen_ai.request.id</code>, else <code>&lt;trace id&gt;-</code>. - <code>Meteroid-Event-Code
     * </code>: another event code. - <code>Meteroid-Input-Excludes-Cache</code>: providers (<code>
     * gen_ai.provider.name</code>, <code>*</code> for all) whose input tokens exclude the cache.
     *
     * <p>Spans with no known customer are counted in <code>partialSuccess.rejectedSpans</code>.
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
         * <p>For LiteLLM's generic API logger (<code>callbacks: ["generic_api"]</code>): a JSON
         * array (<code>json_array</code>), one payload (<code>single</code>) or NDJSON. Each
         * successful call becomes one <code>llm_tokens</code> event per token class, <code>event_id
         * </code> <code>&lt;litellm_call_id&gt;:&lt;class&gt;</code>, so a resent batch bills once.
         * <code>Meteroid-Customer-From</code> names where the customer's external id is (default
         * <code>customer_org_alias,end_user,team_alias</code>; also <code>customer_member_id</code>
         * , <code>team_id</code>, <code>user_id</code>, <code>key_alias</code>); <code>
         * Meteroid-Event-Code</code> sets the event code. Payloads with no known customer are in
         * <code>rejected</code>.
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
         * <p>For LiteLLM's generic API logger (<code>callbacks: ["generic_api"]</code>): a JSON
         * array (<code>json_array</code>), one payload (<code>single</code>) or NDJSON. Each
         * successful call becomes one <code>llm_tokens</code> event per token class, <code>event_id
         * </code> <code>&lt;litellm_call_id&gt;:&lt;class&gt;</code>, so a resent batch bills once.
         * <code>Meteroid-Customer-From</code> names where the customer's external id is (default
         * <code>customer_org_alias,end_user,team_alias</code>; also <code>customer_member_id</code>
         * , <code>team_id</code>, <code>user_id</code>, <code>key_alias</code>); <code>
         * Meteroid-Event-Code</code> sets the event code. Payloads with no known customer are in
         * <code>rejected</code>.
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
         * <p>For LiteLLM's generic API logger (<code>callbacks: ["generic_api"]</code>): a JSON
         * array (<code>json_array</code>), one payload (<code>single</code>) or NDJSON. Each
         * successful call becomes one <code>llm_tokens</code> event per token class, <code>event_id
         * </code> <code>&lt;litellm_call_id&gt;:&lt;class&gt;</code>, so a resent batch bills once.
         * <code>Meteroid-Customer-From</code> names where the customer's external id is (default
         * <code>customer_org_alias,end_user,team_alias</code>; also <code>customer_member_id</code>
         * , <code>team_id</code>, <code>user_id</code>, <code>key_alias</code>); <code>
         * Meteroid-Event-Code</code> sets the event code. Payloads with no known customer are in
         * <code>rejected</code>.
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
         * <p>For LiteLLM's generic API logger (<code>callbacks: ["generic_api"]</code>): a JSON
         * array (<code>json_array</code>), one payload (<code>single</code>) or NDJSON. Each
         * successful call becomes one <code>llm_tokens</code> event per token class, <code>event_id
         * </code> <code>&lt;litellm_call_id&gt;:&lt;class&gt;</code>, so a resent batch bills once.
         * <code>Meteroid-Customer-From</code> names where the customer's external id is (default
         * <code>customer_org_alias,end_user,team_alias</code>; also <code>customer_member_id</code>
         * , <code>team_id</code>, <code>user_id</code>, <code>key_alias</code>); <code>
         * Meteroid-Event-Code</code> sets the event code. Payloads with no known customer are in
         * <code>rejected</code>.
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
         * <p>Bills the LLM calls in an AI gateway's OTLP/HTTP trace export (endpoint <code>
         * /api/v2/events/otlp</code>): protobuf or JSON, gzipped or not, answered in kind. Each
         * span with <code>gen_ai.usage.*</code> token attributes becomes one <code>llm_tokens
         * </code> event per token class, <code>event_id</code> <code>
         * &lt;request id&gt;:&lt;class&gt;</code>, so a resent batch bills once. Other spans are
         * ignored.
         *
         * <p>- <code>Meteroid-Customer-From</code>: attributes holding the customer's external id
         * (default <code>meteroid.customer</code>, then LiteLLM's organization alias, end user and
         * team alias). - <code>Meteroid-Request-Id-From</code>: default <code>litellm.call_id
         * </code>, <code>gen_ai.request.id</code>, else <code>&lt;trace id&gt;-</code>. - <code>
         * Meteroid-Event-Code</code>: another event code. - <code>Meteroid-Input-Excludes-Cache
         * </code>: providers (<code>gen_ai.provider.name</code>, <code>*</code> for all) whose
         * input tokens exclude the cache.
         *
         * <p>Spans with no known customer are counted in <code>partialSuccess.rejectedSpans</code>.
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
         * <p>Bills the LLM calls in an AI gateway's OTLP/HTTP trace export (endpoint <code>
         * /api/v2/events/otlp</code>): protobuf or JSON, gzipped or not, answered in kind. Each
         * span with <code>gen_ai.usage.*</code> token attributes becomes one <code>llm_tokens
         * </code> event per token class, <code>event_id</code> <code>
         * &lt;request id&gt;:&lt;class&gt;</code>, so a resent batch bills once. Other spans are
         * ignored.
         *
         * <p>- <code>Meteroid-Customer-From</code>: attributes holding the customer's external id
         * (default <code>meteroid.customer</code>, then LiteLLM's organization alias, end user and
         * team alias). - <code>Meteroid-Request-Id-From</code>: default <code>litellm.call_id
         * </code>, <code>gen_ai.request.id</code>, else <code>&lt;trace id&gt;-</code>. - <code>
         * Meteroid-Event-Code</code>: another event code. - <code>Meteroid-Input-Excludes-Cache
         * </code>: providers (<code>gen_ai.provider.name</code>, <code>*</code> for all) whose
         * input tokens exclude the cache.
         *
         * <p>Spans with no known customer are counted in <code>partialSuccess.rejectedSpans</code>.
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
         * <p>Bills the LLM calls in an AI gateway's OTLP/HTTP trace export (endpoint <code>
         * /api/v2/events/otlp</code>): protobuf or JSON, gzipped or not, answered in kind. Each
         * span with <code>gen_ai.usage.*</code> token attributes becomes one <code>llm_tokens
         * </code> event per token class, <code>event_id</code> <code>
         * &lt;request id&gt;:&lt;class&gt;</code>, so a resent batch bills once. Other spans are
         * ignored.
         *
         * <p>- <code>Meteroid-Customer-From</code>: attributes holding the customer's external id
         * (default <code>meteroid.customer</code>, then LiteLLM's organization alias, end user and
         * team alias). - <code>Meteroid-Request-Id-From</code>: default <code>litellm.call_id
         * </code>, <code>gen_ai.request.id</code>, else <code>&lt;trace id&gt;-</code>. - <code>
         * Meteroid-Event-Code</code>: another event code. - <code>Meteroid-Input-Excludes-Cache
         * </code>: providers (<code>gen_ai.provider.name</code>, <code>*</code> for all) whose
         * input tokens exclude the cache.
         *
         * <p>Spans with no known customer are counted in <code>partialSuccess.rejectedSpans</code>.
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
         * <p>Bills the LLM calls in an AI gateway's OTLP/HTTP trace export (endpoint <code>
         * /api/v2/events/otlp</code>): protobuf or JSON, gzipped or not, answered in kind. Each
         * span with <code>gen_ai.usage.*</code> token attributes becomes one <code>llm_tokens
         * </code> event per token class, <code>event_id</code> <code>
         * &lt;request id&gt;:&lt;class&gt;</code>, so a resent batch bills once. Other spans are
         * ignored.
         *
         * <p>- <code>Meteroid-Customer-From</code>: attributes holding the customer's external id
         * (default <code>meteroid.customer</code>, then LiteLLM's organization alias, end user and
         * team alias). - <code>Meteroid-Request-Id-From</code>: default <code>litellm.call_id
         * </code>, <code>gen_ai.request.id</code>, else <code>&lt;trace id&gt;-</code>. - <code>
         * Meteroid-Event-Code</code>: another event code. - <code>Meteroid-Input-Excludes-Cache
         * </code>: providers (<code>gen_ai.provider.name</code>, <code>*</code> for all) whose
         * input tokens exclude the cache.
         *
         * <p>Spans with no known customer are counted in <code>partialSuccess.rejectedSpans</code>.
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
