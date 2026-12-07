// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateWebhookEndpoint;
import com.meteroid.models.CreatedWebhookEndpoint;
import com.meteroid.models.UpdateWebhookEndpoint;
import com.meteroid.models.WebhookDelivery;
import com.meteroid.models.WebhookDeliveryList;
import com.meteroid.models.WebhookEndpoint;
import com.meteroid.models.WebhookEndpointList;
import com.meteroid.models.WebhookSecret;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code webhooks.endpoints} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class WebhooksEndpointsAsync {
    private final WebhooksEndpoints sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public WebhooksEndpointsAsync(WebhooksEndpoints sync) {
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
     * List webhook endpoints
     *
     * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
     * tenant has 50 at most).
     *
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEndpointsListAsyncPage> list() {
        return list(WebhooksEndpointsListOptions.none(), RequestOptions.none());
    }

    /**
     * List webhook endpoints
     *
     * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
     * tenant has 50 at most).
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEndpointsListAsyncPage> list(
            final WebhooksEndpointsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List webhook endpoints
     *
     * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
     * tenant has 50 at most).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEndpointsListAsyncPage> list(
            final RequestOptions requestOptions) {
        return list(WebhooksEndpointsListOptions.none(), requestOptions);
    }

    /**
     * List webhook endpoints
     *
     * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
     * tenant has 50 at most).
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEndpointsListAsyncPage> list(
            final WebhooksEndpointsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private WebhooksEndpointsListAsyncPage pageOfList(
            WebhookEndpointList response,
            final WebhooksEndpointsListOptions options,
            final RequestOptions requestOptions) {
        List<WebhookEndpoint> items = WebhooksEndpoints.itemsOfList(response);
        String next = WebhooksEndpoints.nextOfList(response, items, options.after().orElse(null));
        return new WebhooksEndpointsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a webhook endpoint
     *
     * <p>Answers the endpoint with its signing secret. A retry under the same <code>Idempotency-Key
     * </code> does not create another, and answers <code>409 idempotency_response_not_kept</code>
     * naming it, never the secret again: read it with <code>GET …/secret</code>. Its <code>
     * api_version</code> is the request's <code>Meteroid-Version</code>, or the latest version when
     * the request sends none: its payloads keep that shape until it is changed.
     *
     * @param createWebhookEndpoint the request body
     * @return the response body, once received
     */
    public CompletableFuture<CreatedWebhookEndpoint> create(
            final CreateWebhookEndpoint createWebhookEndpoint) {
        return create(
                createWebhookEndpoint,
                WebhooksEndpointsCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a webhook endpoint
     *
     * <p>Answers the endpoint with its signing secret. A retry under the same <code>Idempotency-Key
     * </code> does not create another, and answers <code>409 idempotency_response_not_kept</code>
     * naming it, never the secret again: read it with <code>GET …/secret</code>. Its <code>
     * api_version</code> is the request's <code>Meteroid-Version</code>, or the latest version when
     * the request sends none: its payloads keep that shape until it is changed.
     *
     * @param createWebhookEndpoint the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CreatedWebhookEndpoint> create(
            final CreateWebhookEndpoint createWebhookEndpoint,
            final WebhooksEndpointsCreateOptions options) {
        return create(createWebhookEndpoint, options, RequestOptions.none());
    }

    /**
     * Create a webhook endpoint
     *
     * <p>Answers the endpoint with its signing secret. A retry under the same <code>Idempotency-Key
     * </code> does not create another, and answers <code>409 idempotency_response_not_kept</code>
     * naming it, never the secret again: read it with <code>GET …/secret</code>. Its <code>
     * api_version</code> is the request's <code>Meteroid-Version</code>, or the latest version when
     * the request sends none: its payloads keep that shape until it is changed.
     *
     * @param createWebhookEndpoint the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreatedWebhookEndpoint> create(
            final CreateWebhookEndpoint createWebhookEndpoint,
            final RequestOptions requestOptions) {
        return create(createWebhookEndpoint, WebhooksEndpointsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a webhook endpoint
     *
     * <p>Answers the endpoint with its signing secret. A retry under the same <code>Idempotency-Key
     * </code> does not create another, and answers <code>409 idempotency_response_not_kept</code>
     * naming it, never the secret again: read it with <code>GET …/secret</code>. Its <code>
     * api_version</code> is the request's <code>Meteroid-Version</code>, or the latest version when
     * the request sends none: its payloads keep that shape until it is changed.
     *
     * @param createWebhookEndpoint the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreatedWebhookEndpoint> create(
            final CreateWebhookEndpoint createWebhookEndpoint,
            final WebhooksEndpointsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createWebhookEndpoint, options, requestOptions).sendAsync();
    }

    /**
     * Get a webhook endpoint
     *
     * <p>An archived endpoint is not found. Its signing secret is read with <code>GET …/secret
     * </code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEndpoint> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a webhook endpoint
     *
     * <p>An archived endpoint is not found. Its signing secret is read with <code>GET …/secret
     * </code>.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEndpoint> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * Update a webhook endpoint
     *
     * <p>A JSON merge patch. Enabling an endpoint again (<code>disabled: false</code>) resets its
     * failure count; one whose sensitive header has no value cannot be enabled. <code>api_version
     * </code> pins its payloads to another published version: the events after the patch are
     * rendered at it, those already queued keep the shape they were rendered in.
     *
     * @param id the {@code id} path parameter
     * @param updateWebhookEndpoint the request body
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEndpoint> update(
            final String id, final UpdateWebhookEndpoint updateWebhookEndpoint) {
        return update(id, updateWebhookEndpoint, RequestOptions.none());
    }

    /**
     * Update a webhook endpoint
     *
     * <p>A JSON merge patch. Enabling an endpoint again (<code>disabled: false</code>) resets its
     * failure count; one whose sensitive header has no value cannot be enabled. <code>api_version
     * </code> pins its payloads to another published version: the events after the patch are
     * rendered at it, those already queued keep the shape they were rendered in.
     *
     * @param id the {@code id} path parameter
     * @param updateWebhookEndpoint the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEndpoint> update(
            final String id,
            final UpdateWebhookEndpoint updateWebhookEndpoint,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, updateWebhookEndpoint, requestOptions).sendAsync();
    }

    /**
     * Archive a webhook endpoint
     *
     * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
     * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
     * archiving is final.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEndpoint> archive(final String id) {
        return archive(id, WebhooksEndpointsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a webhook endpoint
     *
     * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
     * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
     * archiving is final.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEndpoint> archive(
            final String id, final WebhooksEndpointsArchiveOptions options) {
        return archive(id, options, RequestOptions.none());
    }

    /**
     * Archive a webhook endpoint
     *
     * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
     * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
     * archiving is final.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEndpoint> archive(
            final String id, final RequestOptions requestOptions) {
        return archive(id, WebhooksEndpointsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a webhook endpoint
     *
     * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
     * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
     * archiving is final.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookEndpoint> archive(
            final String id,
            final WebhooksEndpointsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(id, options, requestOptions).sendAsync();
    }

    /**
     * List a webhook endpoint's deliveries
     *
     * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
     *
     * @param id the {@code id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEndpointsListDeliveriesAsyncPage> listDeliveries(
            final String id) {
        return listDeliveries(
                id, WebhooksEndpointsListDeliveriesOptions.none(), RequestOptions.none());
    }

    /**
     * List a webhook endpoint's deliveries
     *
     * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEndpointsListDeliveriesAsyncPage> listDeliveries(
            final String id, final WebhooksEndpointsListDeliveriesOptions options) {
        return listDeliveries(id, options, RequestOptions.none());
    }

    /**
     * List a webhook endpoint's deliveries
     *
     * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEndpointsListDeliveriesAsyncPage> listDeliveries(
            final String id, final RequestOptions requestOptions) {
        return listDeliveries(id, WebhooksEndpointsListDeliveriesOptions.none(), requestOptions);
    }

    /**
     * List a webhook endpoint's deliveries
     *
     * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<WebhooksEndpointsListDeliveriesAsyncPage> listDeliveries(
            final String id,
            final WebhooksEndpointsListDeliveriesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDeliveries(id, options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfListDeliveries(response, id, options, requestOptions));
    }

    private WebhooksEndpointsListDeliveriesAsyncPage pageOfListDeliveries(
            WebhookDeliveryList response,
            final String id,
            final WebhooksEndpointsListDeliveriesOptions options,
            final RequestOptions requestOptions) {
        List<WebhookDelivery> items = WebhooksEndpoints.itemsOfListDeliveries(response);
        String next =
                WebhooksEndpoints.nextOfListDeliveries(
                        response, items, options.after().orElse(null));
        return new WebhooksEndpointsListDeliveriesAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listDeliveries(
                                        id,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * Rotate a webhook endpoint's signing secret
     *
     * <p>The secret it replaces signs beside the new one for 24 hours, as does every secret rotated
     * out within those 24 hours, so a consumer rolls over without dropping events however often it
     * rotates (10 such secrets at most: past that, rotate again once the oldest expires). A retry
     * under the same <code>Idempotency-Key</code> rotates once and does not answer the secret
     * again: read it with <code>GET …/secret</code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WebhookSecret> rotateSecret(final String id) {
        return rotateSecret(id, WebhooksEndpointsRotateSecretOptions.none(), RequestOptions.none());
    }

    /**
     * Rotate a webhook endpoint's signing secret
     *
     * <p>The secret it replaces signs beside the new one for 24 hours, as does every secret rotated
     * out within those 24 hours, so a consumer rolls over without dropping events however often it
     * rotates (10 such secrets at most: past that, rotate again once the oldest expires). A retry
     * under the same <code>Idempotency-Key</code> rotates once and does not answer the secret
     * again: read it with <code>GET …/secret</code>.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<WebhookSecret> rotateSecret(
            final String id, final WebhooksEndpointsRotateSecretOptions options) {
        return rotateSecret(id, options, RequestOptions.none());
    }

    /**
     * Rotate a webhook endpoint's signing secret
     *
     * <p>The secret it replaces signs beside the new one for 24 hours, as does every secret rotated
     * out within those 24 hours, so a consumer rolls over without dropping events however often it
     * rotates (10 such secrets at most: past that, rotate again once the oldest expires). A retry
     * under the same <code>Idempotency-Key</code> rotates once and does not answer the secret
     * again: read it with <code>GET …/secret</code>.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookSecret> rotateSecret(
            final String id, final RequestOptions requestOptions) {
        return rotateSecret(id, WebhooksEndpointsRotateSecretOptions.none(), requestOptions);
    }

    /**
     * Rotate a webhook endpoint's signing secret
     *
     * <p>The secret it replaces signs beside the new one for 24 hours, as does every secret rotated
     * out within those 24 hours, so a consumer rolls over without dropping events however often it
     * rotates (10 such secrets at most: past that, rotate again once the oldest expires). A retry
     * under the same <code>Idempotency-Key</code> rotates once and does not answer the secret
     * again: read it with <code>GET …/secret</code>.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookSecret> rotateSecret(
            final String id,
            final WebhooksEndpointsRotateSecretOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRotateSecret(id, options, requestOptions).sendAsync();
    }

    /**
     * Get a webhook endpoint's signing secret
     *
     * <p>The current secret, the one a delivery's first signature is made with. A secret rotated
     * out within the last 24 hours still signs beside it but is not read back.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WebhookSecret> retrieveSecret(final String id) {
        return retrieveSecret(id, RequestOptions.none());
    }

    /**
     * Get a webhook endpoint's signing secret
     *
     * <p>The current secret, the one a delivery's first signature is made with. A secret rotated
     * out within the last 24 hours still signs beside it but is not read back.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookSecret> retrieveSecret(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSecret(id, requestOptions).sendAsync();
    }

    /**
     * Send a test event
     *
     * <p>Queues one <code>webhook.test</code> event for the endpoint at once, signed as every
     * delivery is: in v2's envelope <code>{id, type, created_at, api_version, data: {endpoint}}
     * </code> for an endpoint at a v2 version, in v1's payload for one created through v1. Its
     * delivery is <code>manual</code>, read and resent as any other; it is never listed among the
     * events. Refused while the endpoint is disabled.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> test(final String id) {
        return test(id, WebhooksEndpointsTestOptions.none(), RequestOptions.none());
    }

    /**
     * Send a test event
     *
     * <p>Queues one <code>webhook.test</code> event for the endpoint at once, signed as every
     * delivery is: in v2's envelope <code>{id, type, created_at, api_version, data: {endpoint}}
     * </code> for an endpoint at a v2 version, in v1's payload for one created through v1. Its
     * delivery is <code>manual</code>, read and resent as any other; it is never listed among the
     * events. Refused while the endpoint is disabled.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> test(
            final String id, final WebhooksEndpointsTestOptions options) {
        return test(id, options, RequestOptions.none());
    }

    /**
     * Send a test event
     *
     * <p>Queues one <code>webhook.test</code> event for the endpoint at once, signed as every
     * delivery is: in v2's envelope <code>{id, type, created_at, api_version, data: {endpoint}}
     * </code> for an endpoint at a v2 version, in v1's payload for one created through v1. Its
     * delivery is <code>manual</code>, read and resent as any other; it is never listed among the
     * events. Refused while the endpoint is disabled.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> test(
            final String id, final RequestOptions requestOptions) {
        return test(id, WebhooksEndpointsTestOptions.none(), requestOptions);
    }

    /**
     * Send a test event
     *
     * <p>Queues one <code>webhook.test</code> event for the endpoint at once, signed as every
     * delivery is: in v2's envelope <code>{id, type, created_at, api_version, data: {endpoint}}
     * </code> for an endpoint at a v2 version, in v1's payload for one created through v1. Its
     * delivery is <code>manual</code>, read and resent as any other; it is never listed among the
     * events. Refused while the endpoint is disabled.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WebhookDelivery> test(
            final String id,
            final WebhooksEndpointsTestOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeTest(id, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List webhook endpoints
         *
         * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
         * tenant has 50 at most).
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEndpointsListAsyncPage>> list() {
            return list(WebhooksEndpointsListOptions.none(), RequestOptions.none());
        }

        /**
         * List webhook endpoints
         *
         * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
         * tenant has 50 at most).
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEndpointsListAsyncPage>> list(
                final WebhooksEndpointsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List webhook endpoints
         *
         * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
         * tenant has 50 at most).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEndpointsListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(WebhooksEndpointsListOptions.none(), requestOptions);
        }

        /**
         * List webhook endpoints
         *
         * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
         * tenant has 50 at most).
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEndpointsListAsyncPage>> list(
                final WebhooksEndpointsListOptions options, final RequestOptions requestOptions) {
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
         * Create a webhook endpoint
         *
         * <p>Answers the endpoint with its signing secret. A retry under the same <code>
         * Idempotency-Key</code> does not create another, and answers <code>
         * 409 idempotency_response_not_kept</code> naming it, never the secret again: read it with
         * <code>GET …/secret</code>. Its <code>api_version</code> is the request's <code>
         * Meteroid-Version</code>, or the latest version when the request sends none: its payloads
         * keep that shape until it is changed.
         *
         * @param createWebhookEndpoint the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedWebhookEndpoint>> create(
                final CreateWebhookEndpoint createWebhookEndpoint) {
            return create(
                    createWebhookEndpoint,
                    WebhooksEndpointsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a webhook endpoint
         *
         * <p>Answers the endpoint with its signing secret. A retry under the same <code>
         * Idempotency-Key</code> does not create another, and answers <code>
         * 409 idempotency_response_not_kept</code> naming it, never the secret again: read it with
         * <code>GET …/secret</code>. Its <code>api_version</code> is the request's <code>
         * Meteroid-Version</code>, or the latest version when the request sends none: its payloads
         * keep that shape until it is changed.
         *
         * @param createWebhookEndpoint the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedWebhookEndpoint>> create(
                final CreateWebhookEndpoint createWebhookEndpoint,
                final WebhooksEndpointsCreateOptions options) {
            return create(createWebhookEndpoint, options, RequestOptions.none());
        }

        /**
         * Create a webhook endpoint
         *
         * <p>Answers the endpoint with its signing secret. A retry under the same <code>
         * Idempotency-Key</code> does not create another, and answers <code>
         * 409 idempotency_response_not_kept</code> naming it, never the secret again: read it with
         * <code>GET …/secret</code>. Its <code>api_version</code> is the request's <code>
         * Meteroid-Version</code>, or the latest version when the request sends none: its payloads
         * keep that shape until it is changed.
         *
         * @param createWebhookEndpoint the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedWebhookEndpoint>> create(
                final CreateWebhookEndpoint createWebhookEndpoint,
                final RequestOptions requestOptions) {
            return create(
                    createWebhookEndpoint, WebhooksEndpointsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a webhook endpoint
         *
         * <p>Answers the endpoint with its signing secret. A retry under the same <code>
         * Idempotency-Key</code> does not create another, and answers <code>
         * 409 idempotency_response_not_kept</code> naming it, never the secret again: read it with
         * <code>GET …/secret</code>. Its <code>api_version</code> is the request's <code>
         * Meteroid-Version</code>, or the latest version when the request sends none: its payloads
         * keep that shape until it is changed.
         *
         * @param createWebhookEndpoint the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedWebhookEndpoint>> create(
                final CreateWebhookEndpoint createWebhookEndpoint,
                final WebhooksEndpointsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createWebhookEndpoint, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a webhook endpoint
         *
         * <p>An archived endpoint is not found. Its signing secret is read with <code>GET …/secret
         * </code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEndpoint>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a webhook endpoint
         *
         * <p>An archived endpoint is not found. Its signing secret is read with <code>GET …/secret
         * </code>.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEndpoint>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * Update a webhook endpoint
         *
         * <p>A JSON merge patch. Enabling an endpoint again (<code>disabled: false</code>) resets
         * its failure count; one whose sensitive header has no value cannot be enabled. <code>
         * api_version</code> pins its payloads to another published version: the events after the
         * patch are rendered at it, those already queued keep the shape they were rendered in.
         *
         * @param id the {@code id} path parameter
         * @param updateWebhookEndpoint the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEndpoint>> update(
                final String id, final UpdateWebhookEndpoint updateWebhookEndpoint) {
            return update(id, updateWebhookEndpoint, RequestOptions.none());
        }

        /**
         * Update a webhook endpoint
         *
         * <p>A JSON merge patch. Enabling an endpoint again (<code>disabled: false</code>) resets
         * its failure count; one whose sensitive header has no value cannot be enabled. <code>
         * api_version</code> pins its payloads to another published version: the events after the
         * patch are rendered at it, those already queued keep the shape they were rendered in.
         *
         * @param id the {@code id} path parameter
         * @param updateWebhookEndpoint the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEndpoint>> update(
                final String id,
                final UpdateWebhookEndpoint updateWebhookEndpoint,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, updateWebhookEndpoint, requestOptions).sendRawAsync();
        }

        /**
         * Archive a webhook endpoint
         *
         * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
         * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
         * archiving is final.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEndpoint>> archive(final String id) {
            return archive(id, WebhooksEndpointsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a webhook endpoint
         *
         * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
         * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
         * archiving is final.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEndpoint>> archive(
                final String id, final WebhooksEndpointsArchiveOptions options) {
            return archive(id, options, RequestOptions.none());
        }

        /**
         * Archive a webhook endpoint
         *
         * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
         * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
         * archiving is final.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEndpoint>> archive(
                final String id, final RequestOptions requestOptions) {
            return archive(id, WebhooksEndpointsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a webhook endpoint
         *
         * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
         * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
         * archiving is final.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookEndpoint>> archive(
                final String id,
                final WebhooksEndpointsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(id, options, requestOptions).sendRawAsync();
        }

        /**
         * List a webhook endpoint's deliveries
         *
         * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEndpointsListDeliveriesAsyncPage>>
                listDeliveries(final String id) {
            return listDeliveries(
                    id, WebhooksEndpointsListDeliveriesOptions.none(), RequestOptions.none());
        }

        /**
         * List a webhook endpoint's deliveries
         *
         * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEndpointsListDeliveriesAsyncPage>>
                listDeliveries(
                        final String id, final WebhooksEndpointsListDeliveriesOptions options) {
            return listDeliveries(id, options, RequestOptions.none());
        }

        /**
         * List a webhook endpoint's deliveries
         *
         * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEndpointsListDeliveriesAsyncPage>>
                listDeliveries(final String id, final RequestOptions requestOptions) {
            return listDeliveries(
                    id, WebhooksEndpointsListDeliveriesOptions.none(), requestOptions);
        }

        /**
         * List a webhook endpoint's deliveries
         *
         * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<WebhooksEndpointsListDeliveriesAsyncPage>>
                listDeliveries(
                        final String id,
                        final WebhooksEndpointsListDeliveriesOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListDeliveries(id, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListDeliveries(
                                                    response.body(), id, options, requestOptions)));
        }

        /**
         * Rotate a webhook endpoint's signing secret
         *
         * <p>The secret it replaces signs beside the new one for 24 hours, as does every secret
         * rotated out within those 24 hours, so a consumer rolls over without dropping events
         * however often it rotates (10 such secrets at most: past that, rotate again once the
         * oldest expires). A retry under the same <code>Idempotency-Key</code> rotates once and
         * does not answer the secret again: read it with <code>GET …/secret</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookSecret>> rotateSecret(final String id) {
            return rotateSecret(
                    id, WebhooksEndpointsRotateSecretOptions.none(), RequestOptions.none());
        }

        /**
         * Rotate a webhook endpoint's signing secret
         *
         * <p>The secret it replaces signs beside the new one for 24 hours, as does every secret
         * rotated out within those 24 hours, so a consumer rolls over without dropping events
         * however often it rotates (10 such secrets at most: past that, rotate again once the
         * oldest expires). A retry under the same <code>Idempotency-Key</code> rotates once and
         * does not answer the secret again: read it with <code>GET …/secret</code>.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookSecret>> rotateSecret(
                final String id, final WebhooksEndpointsRotateSecretOptions options) {
            return rotateSecret(id, options, RequestOptions.none());
        }

        /**
         * Rotate a webhook endpoint's signing secret
         *
         * <p>The secret it replaces signs beside the new one for 24 hours, as does every secret
         * rotated out within those 24 hours, so a consumer rolls over without dropping events
         * however often it rotates (10 such secrets at most: past that, rotate again once the
         * oldest expires). A retry under the same <code>Idempotency-Key</code> rotates once and
         * does not answer the secret again: read it with <code>GET …/secret</code>.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookSecret>> rotateSecret(
                final String id, final RequestOptions requestOptions) {
            return rotateSecret(id, WebhooksEndpointsRotateSecretOptions.none(), requestOptions);
        }

        /**
         * Rotate a webhook endpoint's signing secret
         *
         * <p>The secret it replaces signs beside the new one for 24 hours, as does every secret
         * rotated out within those 24 hours, so a consumer rolls over without dropping events
         * however often it rotates (10 such secrets at most: past that, rotate again once the
         * oldest expires). A retry under the same <code>Idempotency-Key</code> rotates once and
         * does not answer the secret again: read it with <code>GET …/secret</code>.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookSecret>> rotateSecret(
                final String id,
                final WebhooksEndpointsRotateSecretOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRotateSecret(id, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a webhook endpoint's signing secret
         *
         * <p>The current secret, the one a delivery's first signature is made with. A secret
         * rotated out within the last 24 hours still signs beside it but is not read back.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookSecret>> retrieveSecret(final String id) {
            return retrieveSecret(id, RequestOptions.none());
        }

        /**
         * Get a webhook endpoint's signing secret
         *
         * <p>The current secret, the one a delivery's first signature is made with. A secret
         * rotated out within the last 24 hours still signs beside it but is not read back.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookSecret>> retrieveSecret(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSecret(id, requestOptions).sendRawAsync();
        }

        /**
         * Send a test event
         *
         * <p>Queues one <code>webhook.test</code> event for the endpoint at once, signed as every
         * delivery is: in v2's envelope <code>{id, type, created_at, api_version, data: {endpoint}}
         * </code> for an endpoint at a v2 version, in v1's payload for one created through v1. Its
         * delivery is <code>manual</code>, read and resent as any other; it is never listed among
         * the events. Refused while the endpoint is disabled.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> test(final String id) {
            return test(id, WebhooksEndpointsTestOptions.none(), RequestOptions.none());
        }

        /**
         * Send a test event
         *
         * <p>Queues one <code>webhook.test</code> event for the endpoint at once, signed as every
         * delivery is: in v2's envelope <code>{id, type, created_at, api_version, data: {endpoint}}
         * </code> for an endpoint at a v2 version, in v1's payload for one created through v1. Its
         * delivery is <code>manual</code>, read and resent as any other; it is never listed among
         * the events. Refused while the endpoint is disabled.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> test(
                final String id, final WebhooksEndpointsTestOptions options) {
            return test(id, options, RequestOptions.none());
        }

        /**
         * Send a test event
         *
         * <p>Queues one <code>webhook.test</code> event for the endpoint at once, signed as every
         * delivery is: in v2's envelope <code>{id, type, created_at, api_version, data: {endpoint}}
         * </code> for an endpoint at a v2 version, in v1's payload for one created through v1. Its
         * delivery is <code>manual</code>, read and resent as any other; it is never listed among
         * the events. Refused while the endpoint is disabled.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> test(
                final String id, final RequestOptions requestOptions) {
            return test(id, WebhooksEndpointsTestOptions.none(), requestOptions);
        }

        /**
         * Send a test event
         *
         * <p>Queues one <code>webhook.test</code> event for the endpoint at once, signed as every
         * delivery is: in v2's envelope <code>{id, type, created_at, api_version, data: {endpoint}}
         * </code> for an endpoint at a v2 version, in v1's payload for one created through v1. Its
         * delivery is <code>manual</code>, read and resent as any other; it is never listed among
         * the events. Refused while the endpoint is disabled.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WebhookDelivery>> test(
                final String id,
                final WebhooksEndpointsTestOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeTest(id, options, requestOptions).sendRawAsync();
        }
    }
}
