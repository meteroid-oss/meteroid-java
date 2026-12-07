// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateOAuthApp;
import com.meteroid.models.CreatedOAuthApp;
import com.meteroid.models.OAuthApp;
import com.meteroid.models.OAuthAppList;
import com.meteroid.models.OAuthAppSecret;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code oauth_apps} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OauthAppsAsync {
    private final OauthApps sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OauthAppsAsync(OauthApps sync) {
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
     * List OAuth apps
     *
     * <p>Plan feature.
     *
     * <p>The platform's apps, newest first unless <code>order=asc</code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<OauthAppsListAsyncPage> list() {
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
     * @return the page, once received
     */
    public CompletableFuture<OauthAppsListAsyncPage> list(final OauthAppsListOptions options) {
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
     * @return the page, once received
     */
    public CompletableFuture<OauthAppsListAsyncPage> list(final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<OauthAppsListAsyncPage> list(
            final OauthAppsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private OauthAppsListAsyncPage pageOfList(
            OAuthAppList response,
            final OauthAppsListOptions options,
            final RequestOptions requestOptions) {
        List<OAuthApp> items = OauthApps.itemsOfList(response);
        String next = OauthApps.nextOfList(response, items, options.after().orElse(null));
        return new OauthAppsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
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
     * @return the response body, once received
     */
    public CompletableFuture<CreatedOAuthApp> create(final CreateOAuthApp createOAuthApp) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CreatedOAuthApp> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<CreatedOAuthApp> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<CreatedOAuthApp> create(
            final CreateOAuthApp createOAuthApp,
            final OauthAppsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createOAuthApp, options, requestOptions).sendAsync();
    }

    /**
     * Get an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>One of the platform's apps, by id, without its client secret (only its hint).
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OAuthApp> retrieve(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<OAuthApp> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * Delete an OAuth app
     *
     * <p>Plan feature.
     *
     * <p>The tokens issued to it stop working.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final String id, final RequestOptions requestOptions) {
        return sync.exchangeDelete(id, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<OAuthAppSecret> rotateSecret(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<OAuthAppSecret> rotateSecret(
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
     * @return the response body, once received
     */
    public CompletableFuture<OAuthAppSecret> rotateSecret(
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
     * @return the response body, once received
     */
    public CompletableFuture<OAuthAppSecret> rotateSecret(
            final String id,
            final OauthAppsRotateSecretOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRotateSecret(id, options, requestOptions).sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OauthAppsListAsyncPage>> list() {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OauthAppsListAsyncPage>> list(
                final OauthAppsListOptions options) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OauthAppsListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<OauthAppsListAsyncPage>> list(
                final OauthAppsListOptions options, final RequestOptions requestOptions) {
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
         * Create an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>Answers the app with its client secret, shown this once. A retry under the same <code>
         * Idempotency-Key</code> creates no other app and does not answer the secret again: rotate
         * it.
         *
         * @param createOAuthApp the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedOAuthApp>> create(
                final CreateOAuthApp createOAuthApp) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedOAuthApp>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedOAuthApp>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedOAuthApp>> create(
                final CreateOAuthApp createOAuthApp,
                final OauthAppsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createOAuthApp, options, requestOptions).sendRawAsync();
        }

        /**
         * Get an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>One of the platform's apps, by id, without its client secret (only its hint).
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OAuthApp>> retrieve(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OAuthApp>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * Delete an OAuth app
         *
         * <p>Plan feature.
         *
         * <p>The tokens issued to it stop working.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeDelete(id, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OAuthAppSecret>> rotateSecret(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OAuthAppSecret>> rotateSecret(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OAuthAppSecret>> rotateSecret(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OAuthAppSecret>> rotateSecret(
                final String id,
                final OauthAppsRotateSecretOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRotateSecret(id, options, requestOptions).sendRawAsync();
        }
    }
}
