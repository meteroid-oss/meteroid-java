// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.ConnectedAccount;
import com.meteroid.models.ConnectedAccountList;
import com.meteroid.models.ConnectionStatus;
import com.meteroid.models.CreateConnectedAccount;
import com.meteroid.models.CreateOnboardingLink;
import com.meteroid.models.CreatedConnectedAccount;
import com.meteroid.models.OnboardingLink;
import com.meteroid.models.Order;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code connected_accounts} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ConnectedAccounts {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ConnectedAccounts(MeteroidHttpClient client) {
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
     * List connected accounts
     *
     * <p>Plan feature.
     *
     * <p>The platform's accounts newest first unless <code>order=asc</code>, paged in SQL.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public ConnectedAccountsListPage list() {
        return list(ConnectedAccountsListOptions.none(), RequestOptions.none());
    }

    /**
     * List connected accounts
     *
     * <p>Plan feature.
     *
     * <p>The platform's accounts newest first unless <code>order=asc</code>, paged in SQL.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public ConnectedAccountsListPage list(final ConnectedAccountsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List connected accounts
     *
     * <p>Plan feature.
     *
     * <p>The platform's accounts newest first unless <code>order=asc</code>, paged in SQL.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ConnectedAccountsListPage list(final RequestOptions requestOptions) {
        return list(ConnectedAccountsListOptions.none(), requestOptions);
    }

    /**
     * List connected accounts
     *
     * <p>Plan feature.
     *
     * <p>The platform's accounts newest first unless <code>order=asc</code>, paged in SQL.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ConnectedAccountsListPage list(
            final ConnectedAccountsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<ConnectedAccountList> exchangeList(
            final ConnectedAccountsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/connected-accounts");
        List<ConnectionStatus> value1 = options.status().orElse(null);
        if (value1 != null) {
            Utils.addExplodedQueryParameter(url, "status", value1);
        }
        Integer value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.after().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("after", value3);
        }
        Order value4 = options.order().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value4));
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
                .returning(ConnectedAccountList.class);
    }

    private ConnectedAccountsListPage pageOfList(
            ConnectedAccountList response,
            final ConnectedAccountsListOptions options,
            final RequestOptions requestOptions) {
        List<ConnectedAccount> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new ConnectedAccountsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<ConnectedAccount> itemsOfList(ConnectedAccountList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            ConnectedAccountList response, List<ConnectedAccount> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a connected account
     *
     * <p>Plan feature.
     *
     * <p>A pending express account and the link its owner onboards with, which creates its
     * organization. The link is a credential: a retry under the same <code>Idempotency-Key</code>
     * creates no other account and does not answer the link again; make a new one with <code>
     * POST …/onboarding-links</code>.
     *
     * @param createConnectedAccount the request body
     * @return the response body
     */
    public CreatedConnectedAccount create(final CreateConnectedAccount createConnectedAccount) {
        return create(
                createConnectedAccount,
                ConnectedAccountsCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a connected account
     *
     * <p>Plan feature.
     *
     * <p>A pending express account and the link its owner onboards with, which creates its
     * organization. The link is a credential: a retry under the same <code>Idempotency-Key</code>
     * creates no other account and does not answer the link again; make a new one with <code>
     * POST …/onboarding-links</code>.
     *
     * @param createConnectedAccount the request body
     * @param options the optional parameters
     * @return the response body
     */
    public CreatedConnectedAccount create(
            final CreateConnectedAccount createConnectedAccount,
            final ConnectedAccountsCreateOptions options) {
        return create(createConnectedAccount, options, RequestOptions.none());
    }

    /**
     * Create a connected account
     *
     * <p>Plan feature.
     *
     * <p>A pending express account and the link its owner onboards with, which creates its
     * organization. The link is a credential: a retry under the same <code>Idempotency-Key</code>
     * creates no other account and does not answer the link again; make a new one with <code>
     * POST …/onboarding-links</code>.
     *
     * @param createConnectedAccount the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreatedConnectedAccount create(
            final CreateConnectedAccount createConnectedAccount,
            final RequestOptions requestOptions) {
        return create(
                createConnectedAccount, ConnectedAccountsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a connected account
     *
     * <p>Plan feature.
     *
     * <p>A pending express account and the link its owner onboards with, which creates its
     * organization. The link is a credential: a retry under the same <code>Idempotency-Key</code>
     * creates no other account and does not answer the link again; make a new one with <code>
     * POST …/onboarding-links</code>.
     *
     * @param createConnectedAccount the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreatedConnectedAccount create(
            final CreateConnectedAccount createConnectedAccount,
            final ConnectedAccountsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createConnectedAccount, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreatedConnectedAccount> exchangeCreate(
            final CreateConnectedAccount createConnectedAccount,
            final ConnectedAccountsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createConnectedAccount, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/connected-accounts").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createConnectedAccount)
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
                .returning(CreatedConnectedAccount.class);
    }

    /**
     * Get a connected account
     *
     * <p>Plan feature.
     *
     * <p>One of the platform's accounts, by id, revoked ones included.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public ConnectedAccount retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a connected account
     *
     * <p>Plan feature.
     *
     * <p>One of the platform's accounts, by id, revoked ones included.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ConnectedAccount retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ConnectedAccount> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/connected-accounts")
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
                .returning(ConnectedAccount.class);
    }

    /**
     * Disconnect a connected account
     *
     * <p>Plan feature.
     *
     * <p>The account is revoked and every token issued for its organization stops working; it still
     * reads, <code>revoked</code>. Disconnecting a revoked account answers <code>204</code> again.
     *
     * @param id the {@code id} path parameter
     */
    public void disconnect(final String id) {
        disconnect(id, RequestOptions.none());
    }

    /**
     * Disconnect a connected account
     *
     * <p>Plan feature.
     *
     * <p>The account is revoked and every token issued for its organization stops working; it still
     * reads, <code>revoked</code>. Disconnecting a revoked account answers <code>204</code> again.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void disconnect(final String id, final RequestOptions requestOptions) {
        exchangeDisconnect(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Void> exchangeDisconnect(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/connected-accounts")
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
     * Create an onboarding link
     *
     * <p>Plan feature.
     *
     * <p>A new link for the account's owner; any unused one stops working. The body is optional.
     *
     * @param id the {@code id} path parameter
     * @param createOnboardingLink the request body
     * @return the response body
     */
    public OnboardingLink createOnboardingLink(
            final String id, final CreateOnboardingLink createOnboardingLink) {
        return createOnboardingLink(
                id,
                createOnboardingLink,
                ConnectedAccountsCreateOnboardingLinkOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create an onboarding link
     *
     * <p>Plan feature.
     *
     * <p>A new link for the account's owner; any unused one stops working. The body is optional.
     *
     * @param id the {@code id} path parameter
     * @param createOnboardingLink the request body
     * @param options the optional parameters
     * @return the response body
     */
    public OnboardingLink createOnboardingLink(
            final String id,
            final CreateOnboardingLink createOnboardingLink,
            final ConnectedAccountsCreateOnboardingLinkOptions options) {
        return createOnboardingLink(id, createOnboardingLink, options, RequestOptions.none());
    }

    /**
     * Create an onboarding link
     *
     * <p>Plan feature.
     *
     * <p>A new link for the account's owner; any unused one stops working. The body is optional.
     *
     * @param id the {@code id} path parameter
     * @param createOnboardingLink the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OnboardingLink createOnboardingLink(
            final String id,
            final CreateOnboardingLink createOnboardingLink,
            final RequestOptions requestOptions) {
        return createOnboardingLink(
                id,
                createOnboardingLink,
                ConnectedAccountsCreateOnboardingLinkOptions.none(),
                requestOptions);
    }

    /**
     * Create an onboarding link
     *
     * <p>Plan feature.
     *
     * <p>A new link for the account's owner; any unused one stops working. The body is optional.
     *
     * @param id the {@code id} path parameter
     * @param createOnboardingLink the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OnboardingLink createOnboardingLink(
            final String id,
            final CreateOnboardingLink createOnboardingLink,
            final ConnectedAccountsCreateOnboardingLinkOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreateOnboardingLink(id, createOnboardingLink, options, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<OnboardingLink> exchangeCreateOnboardingLink(
            final String id,
            final CreateOnboardingLink createOnboardingLink,
            final ConnectedAccountsCreateOnboardingLinkOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createOnboardingLink, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/connected-accounts")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("onboarding-links")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createOnboardingLink)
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
                .returning(OnboardingLink.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List connected accounts
         *
         * <p>Plan feature.
         *
         * <p>The platform's accounts newest first unless <code>order=asc</code>, paged in SQL.
         *
         * @return the status, headers and page
         */
        public ApiResponse<ConnectedAccountsListPage> list() {
            return list(ConnectedAccountsListOptions.none(), RequestOptions.none());
        }

        /**
         * List connected accounts
         *
         * <p>Plan feature.
         *
         * <p>The platform's accounts newest first unless <code>order=asc</code>, paged in SQL.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<ConnectedAccountsListPage> list(
                final ConnectedAccountsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List connected accounts
         *
         * <p>Plan feature.
         *
         * <p>The platform's accounts newest first unless <code>order=asc</code>, paged in SQL.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ConnectedAccountsListPage> list(final RequestOptions requestOptions) {
            return list(ConnectedAccountsListOptions.none(), requestOptions);
        }

        /**
         * List connected accounts
         *
         * <p>Plan feature.
         *
         * <p>The platform's accounts newest first unless <code>order=asc</code>, paged in SQL.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ConnectedAccountsListPage> list(
                final ConnectedAccountsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<ConnectedAccountList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a connected account
         *
         * <p>Plan feature.
         *
         * <p>A pending express account and the link its owner onboards with, which creates its
         * organization. The link is a credential: a retry under the same <code>Idempotency-Key
         * </code> creates no other account and does not answer the link again; make a new one with
         * <code>POST …/onboarding-links</code>.
         *
         * @param createConnectedAccount the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreatedConnectedAccount> create(
                final CreateConnectedAccount createConnectedAccount) {
            return create(
                    createConnectedAccount,
                    ConnectedAccountsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a connected account
         *
         * <p>Plan feature.
         *
         * <p>A pending express account and the link its owner onboards with, which creates its
         * organization. The link is a credential: a retry under the same <code>Idempotency-Key
         * </code> creates no other account and does not answer the link again; make a new one with
         * <code>POST …/onboarding-links</code>.
         *
         * @param createConnectedAccount the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CreatedConnectedAccount> create(
                final CreateConnectedAccount createConnectedAccount,
                final ConnectedAccountsCreateOptions options) {
            return create(createConnectedAccount, options, RequestOptions.none());
        }

        /**
         * Create a connected account
         *
         * <p>Plan feature.
         *
         * <p>A pending express account and the link its owner onboards with, which creates its
         * organization. The link is a credential: a retry under the same <code>Idempotency-Key
         * </code> creates no other account and does not answer the link again; make a new one with
         * <code>POST …/onboarding-links</code>.
         *
         * @param createConnectedAccount the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreatedConnectedAccount> create(
                final CreateConnectedAccount createConnectedAccount,
                final RequestOptions requestOptions) {
            return create(
                    createConnectedAccount, ConnectedAccountsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a connected account
         *
         * <p>Plan feature.
         *
         * <p>A pending express account and the link its owner onboards with, which creates its
         * organization. The link is a credential: a retry under the same <code>Idempotency-Key
         * </code> creates no other account and does not answer the link again; make a new one with
         * <code>POST …/onboarding-links</code>.
         *
         * @param createConnectedAccount the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreatedConnectedAccount> create(
                final CreateConnectedAccount createConnectedAccount,
                final ConnectedAccountsCreateOptions options,
                final RequestOptions requestOptions) {
            return ConnectedAccounts.this
                    .exchangeCreate(createConnectedAccount, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a connected account
         *
         * <p>Plan feature.
         *
         * <p>One of the platform's accounts, by id, revoked ones included.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ConnectedAccount> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a connected account
         *
         * <p>Plan feature.
         *
         * <p>One of the platform's accounts, by id, revoked ones included.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ConnectedAccount> retrieve(
                final String id, final RequestOptions requestOptions) {
            return ConnectedAccounts.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * Disconnect a connected account
         *
         * <p>Plan feature.
         *
         * <p>The account is revoked and every token issued for its organization stops working; it
         * still reads, <code>revoked</code>. Disconnecting a revoked account answers <code>204
         * </code> again.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> disconnect(final String id) {
            return disconnect(id, RequestOptions.none());
        }

        /**
         * Disconnect a connected account
         *
         * <p>Plan feature.
         *
         * <p>The account is revoked and every token issued for its organization stops working; it
         * still reads, <code>revoked</code>. Disconnecting a revoked account answers <code>204
         * </code> again.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> disconnect(final String id, final RequestOptions requestOptions) {
            return ConnectedAccounts.this.exchangeDisconnect(id, requestOptions).sendRaw();
        }

        /**
         * Create an onboarding link
         *
         * <p>Plan feature.
         *
         * <p>A new link for the account's owner; any unused one stops working. The body is
         * optional.
         *
         * @param id the {@code id} path parameter
         * @param createOnboardingLink the request body
         * @return the status, headers and body
         */
        public ApiResponse<OnboardingLink> createOnboardingLink(
                final String id, final CreateOnboardingLink createOnboardingLink) {
            return createOnboardingLink(
                    id,
                    createOnboardingLink,
                    ConnectedAccountsCreateOnboardingLinkOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create an onboarding link
         *
         * <p>Plan feature.
         *
         * <p>A new link for the account's owner; any unused one stops working. The body is
         * optional.
         *
         * @param id the {@code id} path parameter
         * @param createOnboardingLink the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<OnboardingLink> createOnboardingLink(
                final String id,
                final CreateOnboardingLink createOnboardingLink,
                final ConnectedAccountsCreateOnboardingLinkOptions options) {
            return createOnboardingLink(id, createOnboardingLink, options, RequestOptions.none());
        }

        /**
         * Create an onboarding link
         *
         * <p>Plan feature.
         *
         * <p>A new link for the account's owner; any unused one stops working. The body is
         * optional.
         *
         * @param id the {@code id} path parameter
         * @param createOnboardingLink the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OnboardingLink> createOnboardingLink(
                final String id,
                final CreateOnboardingLink createOnboardingLink,
                final RequestOptions requestOptions) {
            return createOnboardingLink(
                    id,
                    createOnboardingLink,
                    ConnectedAccountsCreateOnboardingLinkOptions.none(),
                    requestOptions);
        }

        /**
         * Create an onboarding link
         *
         * <p>Plan feature.
         *
         * <p>A new link for the account's owner; any unused one stops working. The body is
         * optional.
         *
         * @param id the {@code id} path parameter
         * @param createOnboardingLink the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OnboardingLink> createOnboardingLink(
                final String id,
                final CreateOnboardingLink createOnboardingLink,
                final ConnectedAccountsCreateOnboardingLinkOptions options,
                final RequestOptions requestOptions) {
            return ConnectedAccounts.this
                    .exchangeCreateOnboardingLink(id, createOnboardingLink, options, requestOptions)
                    .sendRaw();
        }
    }
}
