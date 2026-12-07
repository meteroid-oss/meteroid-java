// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateWebhookEndpoint;
import com.meteroid.models.CreatedWebhookEndpoint;
import com.meteroid.models.DeliveryStatus;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateWebhookEndpoint;
import com.meteroid.models.WebhookDelivery;
import com.meteroid.models.WebhookDeliveryList;
import com.meteroid.models.WebhookEndpoint;
import com.meteroid.models.WebhookEndpointList;
import com.meteroid.models.WebhookSecret;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code webhooks.endpoints} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class WebhooksEndpoints {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public WebhooksEndpoints(MeteroidHttpClient client) {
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
     * List webhook endpoints
     *
     * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
     * tenant has 50 at most).
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEndpointsListPage list() {
        return list(WebhooksEndpointsListOptions.none(), RequestOptions.none());
    }

    /**
     * List webhook endpoints
     *
     * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
     * tenant has 50 at most).
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEndpointsListPage list(final WebhooksEndpointsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List webhook endpoints
     *
     * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
     * tenant has 50 at most).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEndpointsListPage list(final RequestOptions requestOptions) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEndpointsListPage list(
            final WebhooksEndpointsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<WebhookEndpointList> exchangeList(
            final WebhooksEndpointsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/webhooks/endpoints");
        Integer value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        String value2 = options.after().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("after", value2);
        }
        Order value3 = options.order().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value3));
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
                .returning(WebhookEndpointList.class);
    }

    private WebhooksEndpointsListPage pageOfList(
            WebhookEndpointList response,
            final WebhooksEndpointsListOptions options,
            final RequestOptions requestOptions) {
        List<WebhookEndpoint> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new WebhooksEndpointsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<WebhookEndpoint> itemsOfList(WebhookEndpointList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            WebhookEndpointList response, List<WebhookEndpoint> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public CreatedWebhookEndpoint create(final CreateWebhookEndpoint createWebhookEndpoint) {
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
     * @return the response body
     */
    public CreatedWebhookEndpoint create(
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
     * @return the response body
     */
    public CreatedWebhookEndpoint create(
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
     * @return the response body
     */
    public CreatedWebhookEndpoint create(
            final CreateWebhookEndpoint createWebhookEndpoint,
            final WebhooksEndpointsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createWebhookEndpoint, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreatedWebhookEndpoint> exchangeCreate(
            final CreateWebhookEndpoint createWebhookEndpoint,
            final WebhooksEndpointsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createWebhookEndpoint, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/webhooks/endpoints").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createWebhookEndpoint)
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
                .returning(CreatedWebhookEndpoint.class);
    }

    /**
     * Get a webhook endpoint
     *
     * <p>An archived endpoint is not found. Its signing secret is read with <code>GET …/secret
     * </code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public WebhookEndpoint retrieve(final String id) {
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
     * @return the response body
     */
    public WebhookEndpoint retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WebhookEndpoint> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/endpoints")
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
                .returning(WebhookEndpoint.class);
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
     * @return the response body
     */
    public WebhookEndpoint update(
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
     * @return the response body
     */
    public WebhookEndpoint update(
            final String id,
            final UpdateWebhookEndpoint updateWebhookEndpoint,
            final RequestOptions requestOptions) {
        return exchangeUpdate(id, updateWebhookEndpoint, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WebhookEndpoint> exchangeUpdate(
            final String id,
            final UpdateWebhookEndpoint updateWebhookEndpoint,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateWebhookEndpoint, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/endpoints")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PATCH", url)
                .json(updateWebhookEndpoint)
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
                .returning(WebhookEndpoint.class);
    }

    /**
     * Archive a webhook endpoint
     *
     * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
     * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
     * archiving is final.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public WebhookEndpoint archive(final String id) {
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
     * @return the response body
     */
    public WebhookEndpoint archive(final String id, final WebhooksEndpointsArchiveOptions options) {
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
     * @return the response body
     */
    public WebhookEndpoint archive(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public WebhookEndpoint archive(
            final String id,
            final WebhooksEndpointsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WebhookEndpoint> exchangeArchive(
            final String id,
            final WebhooksEndpointsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/endpoints")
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
                .returning(WebhookEndpoint.class);
    }

    /**
     * List a webhook endpoint's deliveries
     *
     * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
     *
     * @param id the {@code id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEndpointsListDeliveriesPage listDeliveries(final String id) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEndpointsListDeliveriesPage listDeliveries(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEndpointsListDeliveriesPage listDeliveries(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public WebhooksEndpointsListDeliveriesPage listDeliveries(
            final String id,
            final WebhooksEndpointsListDeliveriesOptions options,
            final RequestOptions requestOptions) {
        return pageOfListDeliveries(
                exchangeListDeliveries(id, options, requestOptions).send(),
                id,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<WebhookDeliveryList> exchangeListDeliveries(
            final String id,
            final WebhooksEndpointsListDeliveriesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/endpoints")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("deliveries");
        Integer value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        String value2 = options.after().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("after", value2);
        }
        List<DeliveryStatus> value3 = options.status().orElse(null);
        if (value3 != null) {
            Utils.addExplodedQueryParameter(url, "status", value3);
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
                .returning(WebhookDeliveryList.class);
    }

    private WebhooksEndpointsListDeliveriesPage pageOfListDeliveries(
            WebhookDeliveryList response,
            final String id,
            final WebhooksEndpointsListDeliveriesOptions options,
            final RequestOptions requestOptions) {
        List<WebhookDelivery> items = itemsOfListDeliveries(response);
        String next = nextOfListDeliveries(response, items, options.after().orElse(null));
        return new WebhooksEndpointsListDeliveriesPage(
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

    static List<WebhookDelivery> itemsOfListDeliveries(WebhookDeliveryList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListDeliveries(
            WebhookDeliveryList response, List<WebhookDelivery> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public WebhookSecret rotateSecret(final String id) {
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
     * @return the response body
     */
    public WebhookSecret rotateSecret(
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
     * @return the response body
     */
    public WebhookSecret rotateSecret(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public WebhookSecret rotateSecret(
            final String id,
            final WebhooksEndpointsRotateSecretOptions options,
            final RequestOptions requestOptions) {
        return exchangeRotateSecret(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WebhookSecret> exchangeRotateSecret(
            final String id,
            final WebhooksEndpointsRotateSecretOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/endpoints")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("rotate-secret")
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
                .returning(WebhookSecret.class);
    }

    /**
     * Get a webhook endpoint's signing secret
     *
     * <p>The current secret, the one a delivery's first signature is made with. A secret rotated
     * out within the last 24 hours still signs beside it but is not read back.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public WebhookSecret retrieveSecret(final String id) {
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
     * @return the response body
     */
    public WebhookSecret retrieveSecret(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieveSecret(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WebhookSecret> exchangeRetrieveSecret(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/endpoints")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("secret")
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
                .returning(WebhookSecret.class);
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
     * @return the response body
     */
    public WebhookDelivery test(final String id) {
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
     * @return the response body
     */
    public WebhookDelivery test(final String id, final WebhooksEndpointsTestOptions options) {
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
     * @return the response body
     */
    public WebhookDelivery test(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public WebhookDelivery test(
            final String id,
            final WebhooksEndpointsTestOptions options,
            final RequestOptions requestOptions) {
        return exchangeTest(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WebhookDelivery> exchangeTest(
            final String id,
            final WebhooksEndpointsTestOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/webhooks/endpoints")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("test")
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
                .returning(WebhookDelivery.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEndpointsListPage> list() {
            return list(WebhooksEndpointsListOptions.none(), RequestOptions.none());
        }

        /**
         * List webhook endpoints
         *
         * <p>The tenant's endpoints, newest first unless <code>order=asc</code>, paged by cursor (a
         * tenant has 50 at most).
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEndpointsListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEndpointsListPage> list(final RequestOptions requestOptions) {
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
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEndpointsListPage> list(
                final WebhooksEndpointsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<WebhookEndpointList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<CreatedWebhookEndpoint> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<CreatedWebhookEndpoint> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<CreatedWebhookEndpoint> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<CreatedWebhookEndpoint> create(
                final CreateWebhookEndpoint createWebhookEndpoint,
                final WebhooksEndpointsCreateOptions options,
                final RequestOptions requestOptions) {
            return WebhooksEndpoints.this
                    .exchangeCreate(createWebhookEndpoint, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a webhook endpoint
         *
         * <p>An archived endpoint is not found. Its signing secret is read with <code>GET …/secret
         * </code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEndpoint> retrieve(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEndpoint> retrieve(
                final String id, final RequestOptions requestOptions) {
            return WebhooksEndpoints.this.exchangeRetrieve(id, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEndpoint> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEndpoint> update(
                final String id,
                final UpdateWebhookEndpoint updateWebhookEndpoint,
                final RequestOptions requestOptions) {
            return WebhooksEndpoints.this
                    .exchangeUpdate(id, updateWebhookEndpoint, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a webhook endpoint
         *
         * <p>It receives nothing from then on: its pending deliveries are cancelled, and it is no
         * longer read, listed or counted against the tenant's 50. Answers the endpoint archived;
         * archiving is final.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEndpoint> archive(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEndpoint> archive(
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEndpoint> archive(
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookEndpoint> archive(
                final String id,
                final WebhooksEndpointsArchiveOptions options,
                final RequestOptions requestOptions) {
            return WebhooksEndpoints.this.exchangeArchive(id, options, requestOptions).sendRaw();
        }

        /**
         * List a webhook endpoint's deliveries
         *
         * <p>Newest first, paged by cursor; narrowed to some <code>status</code>es.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEndpointsListDeliveriesPage> listDeliveries(final String id) {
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
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEndpointsListDeliveriesPage> listDeliveries(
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
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEndpointsListDeliveriesPage> listDeliveries(
                final String id, final RequestOptions requestOptions) {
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
         * @return the status, headers and page
         */
        public ApiResponse<WebhooksEndpointsListDeliveriesPage> listDeliveries(
                final String id,
                final WebhooksEndpointsListDeliveriesOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<WebhookDeliveryList> response =
                    exchangeListDeliveries(id, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListDeliveries(response.body(), id, options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookSecret> rotateSecret(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookSecret> rotateSecret(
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookSecret> rotateSecret(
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookSecret> rotateSecret(
                final String id,
                final WebhooksEndpointsRotateSecretOptions options,
                final RequestOptions requestOptions) {
            return WebhooksEndpoints.this
                    .exchangeRotateSecret(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a webhook endpoint's signing secret
         *
         * <p>The current secret, the one a delivery's first signature is made with. A secret
         * rotated out within the last 24 hours still signs beside it but is not read back.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<WebhookSecret> retrieveSecret(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookSecret> retrieveSecret(
                final String id, final RequestOptions requestOptions) {
            return WebhooksEndpoints.this.exchangeRetrieveSecret(id, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> test(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> test(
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> test(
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
         * @return the status, headers and body
         */
        public ApiResponse<WebhookDelivery> test(
                final String id,
                final WebhooksEndpointsTestOptions options,
                final RequestOptions requestOptions) {
            return WebhooksEndpoints.this.exchangeTest(id, options, requestOptions).sendRaw();
        }
    }
}
