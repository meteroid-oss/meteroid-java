// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.ConnectedAccount;
import com.meteroid.models.ConnectedAccountList;
import com.meteroid.models.CreateConnectedAccount;
import com.meteroid.models.CreateOnboardingLink;
import com.meteroid.models.CreatedConnectedAccount;
import com.meteroid.models.OnboardingLink;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code connected_accounts} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ConnectedAccountsAsync {
    private final ConnectedAccounts sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ConnectedAccountsAsync(ConnectedAccounts sync) {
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
     * List connected accounts
     *
     * <p>Plan feature.
     *
     * <p>The platform's accounts newest first unless <code>order=asc</code>, paged in SQL.
     *
     * @return the page, once received
     */
    public CompletableFuture<ConnectedAccountsListAsyncPage> list() {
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
     * @return the page, once received
     */
    public CompletableFuture<ConnectedAccountsListAsyncPage> list(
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
     * @return the page, once received
     */
    public CompletableFuture<ConnectedAccountsListAsyncPage> list(
            final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<ConnectedAccountsListAsyncPage> list(
            final ConnectedAccountsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private ConnectedAccountsListAsyncPage pageOfList(
            ConnectedAccountList response,
            final ConnectedAccountsListOptions options,
            final RequestOptions requestOptions) {
        List<ConnectedAccount> items = ConnectedAccounts.itemsOfList(response);
        String next = ConnectedAccounts.nextOfList(response, items, options.after().orElse(null));
        return new ConnectedAccountsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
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
     * @return the response body, once received
     */
    public CompletableFuture<CreatedConnectedAccount> create(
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
     * organization. The link is a credential: a retry under the same <code>Idempotency-Key</code>
     * creates no other account and does not answer the link again; make a new one with <code>
     * POST …/onboarding-links</code>.
     *
     * @param createConnectedAccount the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CreatedConnectedAccount> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<CreatedConnectedAccount> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<CreatedConnectedAccount> create(
            final CreateConnectedAccount createConnectedAccount,
            final ConnectedAccountsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createConnectedAccount, options, requestOptions).sendAsync();
    }

    /**
     * Get a connected account
     *
     * <p>Plan feature.
     *
     * <p>One of the platform's accounts, by id, revoked ones included.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ConnectedAccount> retrieve(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ConnectedAccount> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> disconnect(final String id) {
        return disconnect(id, RequestOptions.none());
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> disconnect(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeDisconnect(id, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<OnboardingLink> createOnboardingLink(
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
     * @return the response body, once received
     */
    public CompletableFuture<OnboardingLink> createOnboardingLink(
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
     * @return the response body, once received
     */
    public CompletableFuture<OnboardingLink> createOnboardingLink(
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
     * @return the response body, once received
     */
    public CompletableFuture<OnboardingLink> createOnboardingLink(
            final String id,
            final CreateOnboardingLink createOnboardingLink,
            final ConnectedAccountsCreateOnboardingLinkOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOnboardingLink(id, createOnboardingLink, options, requestOptions)
                .sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ConnectedAccountsListAsyncPage>> list() {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ConnectedAccountsListAsyncPage>> list(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ConnectedAccountsListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ConnectedAccountsListAsyncPage>> list(
                final ConnectedAccountsListOptions options, final RequestOptions requestOptions) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedConnectedAccount>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedConnectedAccount>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedConnectedAccount>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreatedConnectedAccount>> create(
                final CreateConnectedAccount createConnectedAccount,
                final ConnectedAccountsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createConnectedAccount, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a connected account
         *
         * <p>Plan feature.
         *
         * <p>One of the platform's accounts, by id, revoked ones included.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ConnectedAccount>> retrieve(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ConnectedAccount>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> disconnect(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> disconnect(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeDisconnect(id, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OnboardingLink>> createOnboardingLink(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OnboardingLink>> createOnboardingLink(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OnboardingLink>> createOnboardingLink(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OnboardingLink>> createOnboardingLink(
                final String id,
                final CreateOnboardingLink createOnboardingLink,
                final ConnectedAccountsCreateOnboardingLinkOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOnboardingLink(
                            id, createOnboardingLink, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
