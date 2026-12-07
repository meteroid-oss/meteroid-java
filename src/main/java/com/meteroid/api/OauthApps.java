// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateOAuthApp;
import com.meteroid.models.CreatedOAuthApp;
import com.meteroid.models.OAuthApp;
import com.meteroid.models.OAuthAppList;
import com.meteroid.models.OAuthAppSecret;
import com.meteroid.models.Order;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code oauth_apps} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class OauthApps {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OauthApps(MeteroidHttpClient client) {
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
     * List OAuth apps
     *
     * <p>Plan feature.
     *
     * <p>The platform's apps, newest first unless <code>order=asc</code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public OauthAppsListPage list() {
        return list(OauthAppsListOptions.none(), RequestOptions.none());
    }

    /**
     * List OAuth apps
     *
     * <p>Plan feature.
     *
     * <p>The platform's apps, newest first unless <code>order=asc</code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public OauthAppsListPage list(final OauthAppsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List OAuth apps
     *
     * <p>Plan feature.
     *
     * <p>The platform's apps, newest first unless <code>order=asc</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public OauthAppsListPage list(final RequestOptions requestOptions) {
        return list(OauthAppsListOptions.none(), requestOptions);
    }

    /**
     * List OAuth apps
     *
     * <p>Plan feature.
     *
     * <p>The platform's apps, newest first unless <code>order=asc</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public OauthAppsListPage list(
            final OauthAppsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<OAuthAppList> exchangeList(
            final OauthAppsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/oauth-apps");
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
                .returning(OAuthAppList.class);
    }

    private OauthAppsListPage pageOfList(
            OAuthAppList response,
            final OauthAppsListOptions options,
            final RequestOptions requestOptions) {
        List<OAuthApp> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new OauthAppsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<OAuthApp> itemsOfList(OAuthAppList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(OAuthAppList response, List<OAuthApp> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>Answers the app with its client secret, shown this once. A retry under the same <code>
     * Idempotency-Key</code> creates no other app and does not answer the secret again: rotate it.
     *
     * @param createOAuthApp the request body
     * @return the response body
     */
    public CreatedOAuthApp create(final CreateOAuthApp createOAuthApp) {
        return create(createOAuthApp, OauthAppsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>Answers the app with its client secret, shown this once. A retry under the same <code>
     * Idempotency-Key</code> creates no other app and does not answer the secret again: rotate it.
     *
     * @param createOAuthApp the request body
     * @param options the optional parameters
     * @return the response body
     */
    public CreatedOAuthApp create(
            final CreateOAuthApp createOAuthApp, final OauthAppsCreateOptions options) {
        return create(createOAuthApp, options, RequestOptions.none());
    }

    /**
     * Create an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>Answers the app with its client secret, shown this once. A retry under the same <code>
     * Idempotency-Key</code> creates no other app and does not answer the secret again: rotate it.
     *
     * @param createOAuthApp the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreatedOAuthApp create(
            final CreateOAuthApp createOAuthApp, final RequestOptions requestOptions) {
        return create(createOAuthApp, OauthAppsCreateOptions.none(), requestOptions);
    }

    /**
     * Create an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>Answers the app with its client secret, shown this once. A retry under the same <code>
     * Idempotency-Key</code> creates no other app and does not answer the secret again: rotate it.
     *
     * @param createOAuthApp the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreatedOAuthApp create(
            final CreateOAuthApp createOAuthApp,
            final OauthAppsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createOAuthApp, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreatedOAuthApp> exchangeCreate(
            final CreateOAuthApp createOAuthApp,
            final OauthAppsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createOAuthApp, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/oauth-apps").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createOAuthApp)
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
                .returning(CreatedOAuthApp.class);
    }

    /**
     * Get an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>One of the platform's apps, by id, without its client secret (only its hint).
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public OAuthApp retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>One of the platform's apps, by id, without its client secret (only its hint).
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OAuthApp retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<OAuthApp> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/oauth-apps")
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
                .returning(OAuthApp.class);
    }

    /**
     * Delete an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>The tokens issued to it stop working.
     *
     * @param id the {@code id} path parameter
     */
    public void delete(final String id) {
        delete(id, RequestOptions.none());
    }

    /**
     * Delete an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>The tokens issued to it stop working.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final String id, final RequestOptions requestOptions) {
        exchangeDelete(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Void> exchangeDelete(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/oauth-apps")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("DELETE", url)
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
                .returningNothing();
    }

    /**
     * Rotate an OAuth app's client secret
     *
     * <p>Plan feature.
     *
     * <p>The previous secret stops working at once. Answered this once: a retry under the same
     * <code>Idempotency-Key</code> rotates nothing and does not answer the secret again.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public OAuthAppSecret rotateSecret(final String id) {
        return rotateSecret(id, OauthAppsRotateSecretOptions.none(), RequestOptions.none());
    }

    /**
     * Rotate an OAuth app's client secret
     *
     * <p>Plan feature.
     *
     * <p>The previous secret stops working at once. Answered this once: a retry under the same
     * <code>Idempotency-Key</code> rotates nothing and does not answer the secret again.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public OAuthAppSecret rotateSecret(
            final String id, final OauthAppsRotateSecretOptions options) {
        return rotateSecret(id, options, RequestOptions.none());
    }

    /**
     * Rotate an OAuth app's client secret
     *
     * <p>Plan feature.
     *
     * <p>The previous secret stops working at once. Answered this once: a retry under the same
     * <code>Idempotency-Key</code> rotates nothing and does not answer the secret again.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OAuthAppSecret rotateSecret(final String id, final RequestOptions requestOptions) {
        return rotateSecret(id, OauthAppsRotateSecretOptions.none(), requestOptions);
    }

    /**
     * Rotate an OAuth app's client secret
     *
     * <p>Plan feature.
     *
     * <p>The previous secret stops working at once. Answered this once: a retry under the same
     * <code>Idempotency-Key</code> rotates nothing and does not answer the secret again.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OAuthAppSecret rotateSecret(
            final String id,
            final OauthAppsRotateSecretOptions options,
            final RequestOptions requestOptions) {
        return exchangeRotateSecret(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<OAuthAppSecret> exchangeRotateSecret(
            final String id,
            final OauthAppsRotateSecretOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/oauth-apps")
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
                .returning(OAuthAppSecret.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List OAuth apps
         *
         * <p>Plan feature.
         *
         * <p>The platform's apps, newest first unless <code>order=asc</code>.
         *
         * @return the status, headers and page
         */
        public ApiResponse<OauthAppsListPage> list() {
            return list(OauthAppsListOptions.none(), RequestOptions.none());
        }

        /**
         * List OAuth apps
         *
         * <p>Plan feature.
         *
         * <p>The platform's apps, newest first unless <code>order=asc</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<OauthAppsListPage> list(final OauthAppsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List OAuth apps
         *
         * <p>Plan feature.
         *
         * <p>The platform's apps, newest first unless <code>order=asc</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<OauthAppsListPage> list(final RequestOptions requestOptions) {
            return list(OauthAppsListOptions.none(), requestOptions);
        }

        /**
         * List OAuth apps
         *
         * <p>Plan feature.
         *
         * <p>The platform's apps, newest first unless <code>order=asc</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<OauthAppsListPage> list(
                final OauthAppsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<OAuthAppList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>Answers the app with its client secret, shown this once. A retry under the same <code>
         * Idempotency-Key</code> creates no other app and does not answer the secret again: rotate
         * it.
         *
         * @param createOAuthApp the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreatedOAuthApp> create(final CreateOAuthApp createOAuthApp) {
            return create(createOAuthApp, OauthAppsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>Answers the app with its client secret, shown this once. A retry under the same <code>
         * Idempotency-Key</code> creates no other app and does not answer the secret again: rotate
         * it.
         *
         * @param createOAuthApp the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CreatedOAuthApp> create(
                final CreateOAuthApp createOAuthApp, final OauthAppsCreateOptions options) {
            return create(createOAuthApp, options, RequestOptions.none());
        }

        /**
         * Create an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>Answers the app with its client secret, shown this once. A retry under the same <code>
         * Idempotency-Key</code> creates no other app and does not answer the secret again: rotate
         * it.
         *
         * @param createOAuthApp the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreatedOAuthApp> create(
                final CreateOAuthApp createOAuthApp, final RequestOptions requestOptions) {
            return create(createOAuthApp, OauthAppsCreateOptions.none(), requestOptions);
        }

        /**
         * Create an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>Answers the app with its client secret, shown this once. A retry under the same <code>
         * Idempotency-Key</code> creates no other app and does not answer the secret again: rotate
         * it.
         *
         * @param createOAuthApp the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreatedOAuthApp> create(
                final CreateOAuthApp createOAuthApp,
                final OauthAppsCreateOptions options,
                final RequestOptions requestOptions) {
            return OauthApps.this.exchangeCreate(createOAuthApp, options, requestOptions).sendRaw();
        }

        /**
         * Get an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>One of the platform's apps, by id, without its client secret (only its hint).
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OAuthApp> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>One of the platform's apps, by id, without its client secret (only its hint).
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OAuthApp> retrieve(
                final String id, final RequestOptions requestOptions) {
            return OauthApps.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * Delete an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>The tokens issued to it stop working.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final String id) {
            return delete(id, RequestOptions.none());
        }

        /**
         * Delete an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>The tokens issued to it stop working.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final String id, final RequestOptions requestOptions) {
            return OauthApps.this.exchangeDelete(id, requestOptions).sendRaw();
        }

        /**
         * Rotate an OAuth app's client secret
         *
         * <p>Plan feature.
         *
         * <p>The previous secret stops working at once. Answered this once: a retry under the same
         * <code>Idempotency-Key</code> rotates nothing and does not answer the secret again.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OAuthAppSecret> rotateSecret(final String id) {
            return rotateSecret(id, OauthAppsRotateSecretOptions.none(), RequestOptions.none());
        }

        /**
         * Rotate an OAuth app's client secret
         *
         * <p>Plan feature.
         *
         * <p>The previous secret stops working at once. Answered this once: a retry under the same
         * <code>Idempotency-Key</code> rotates nothing and does not answer the secret again.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<OAuthAppSecret> rotateSecret(
                final String id, final OauthAppsRotateSecretOptions options) {
            return rotateSecret(id, options, RequestOptions.none());
        }

        /**
         * Rotate an OAuth app's client secret
         *
         * <p>Plan feature.
         *
         * <p>The previous secret stops working at once. Answered this once: a retry under the same
         * <code>Idempotency-Key</code> rotates nothing and does not answer the secret again.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OAuthAppSecret> rotateSecret(
                final String id, final RequestOptions requestOptions) {
            return rotateSecret(id, OauthAppsRotateSecretOptions.none(), requestOptions);
        }

        /**
         * Rotate an OAuth app's client secret
         *
         * <p>Plan feature.
         *
         * <p>The previous secret stops working at once. Answered this once: a retry under the same
         * <code>Idempotency-Key</code> rotates nothing and does not answer the secret again.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OAuthAppSecret> rotateSecret(
                final String id,
                final OauthAppsRotateSecretOptions options,
                final RequestOptions requestOptions) {
            return OauthApps.this.exchangeRotateSecret(id, options, requestOptions).sendRaw();
        }
    }
}
