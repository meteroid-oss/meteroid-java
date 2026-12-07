// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.UpdateWallet;
import com.meteroid.models.Wallet;
import com.meteroid.models.WalletCheck;
import com.meteroid.models.WalletList;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code credits.wallets} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CreditsWalletsAsync {
    private final CreditsWallets sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CreditsWalletsAsync(CreditsWallets sync) {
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
     * List a customer's wallets
     *
     * <p>The customer's credit per currency and credit unit: on account, upcoming, its balance
     * after the usage not invoiced yet, with each wallet's alerts and automatic top-up. Credit pays
     * usage from when it takes effect: usage of a period that ended before it, back-billed later,
     * stays due (back-billed fixed fees are paid).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WalletList> list(final String idOrExternalId) {
        return list(idOrExternalId, RequestOptions.none());
    }

    /**
     * List a customer's wallets
     *
     * <p>The customer's credit per currency and credit unit: on account, upcoming, its balance
     * after the usage not invoiced yet, with each wallet's alerts and automatic top-up. Credit pays
     * usage from when it takes effect: usage of a period that ended before it, back-billed later,
     * stays due (back-billed fixed fees are paid).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WalletList> list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangeList(idOrExternalId, requestOptions).sendAsync();
    }

    /**
     * Check a customer's wallet
     *
     * <p>Plan feature.
     *
     * <p>Whether the customer's prepaid credit still covers them, net of uninvoiced usage. Refuses
     * only when usage stops at zero credit; otherwise <code>exhausted</code> flags an empty
     * balance. Pass <code>subscription</code> if the customer has several: credit is per
     * subscription. Lags usage by up to a minute (seconds near zero) and is cached a second: gate
     * access with it, never bill from it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<WalletCheck> check(final String idOrExternalId) {
        return check(idOrExternalId, CreditsWalletsCheckOptions.none(), RequestOptions.none());
    }

    /**
     * Check a customer's wallet
     *
     * <p>Plan feature.
     *
     * <p>Whether the customer's prepaid credit still covers them, net of uninvoiced usage. Refuses
     * only when usage stops at zero credit; otherwise <code>exhausted</code> flags an empty
     * balance. Pass <code>subscription</code> if the customer has several: credit is per
     * subscription. Lags usage by up to a minute (seconds near zero) and is cached a second: gate
     * access with it, never bill from it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<WalletCheck> check(
            final String idOrExternalId, final CreditsWalletsCheckOptions options) {
        return check(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Check a customer's wallet
     *
     * <p>Plan feature.
     *
     * <p>Whether the customer's prepaid credit still covers them, net of uninvoiced usage. Refuses
     * only when usage stops at zero credit; otherwise <code>exhausted</code> flags an empty
     * balance. Pass <code>subscription</code> if the customer has several: credit is per
     * subscription. Lags usage by up to a minute (seconds near zero) and is cached a second: gate
     * access with it, never bill from it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WalletCheck> check(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return check(idOrExternalId, CreditsWalletsCheckOptions.none(), requestOptions);
    }

    /**
     * Check a customer's wallet
     *
     * <p>Plan feature.
     *
     * <p>Whether the customer's prepaid credit still covers them, net of uninvoiced usage. Refuses
     * only when usage stops at zero credit; otherwise <code>exhausted</code> flags an empty
     * balance. Pass <code>subscription</code> if the customer has several: credit is per
     * subscription. Lags usage by up to a minute (seconds near zero) and is cached a second: gate
     * access with it, never bill from it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<WalletCheck> check(
            final String idOrExternalId,
            final CreditsWalletsCheckOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCheck(idOrExternalId, options, requestOptions).sendAsync();
    }

    /**
     * Get a customer's wallet
     *
     * <p>The customer's credit in one currency or credit unit, as its wallets list it. The
     * customer's own currency always has one, even empty; another currency or credit unit has one
     * once credit was granted, bought or configured in it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param wallet the {@code wallet} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Wallet> retrieve(final String idOrExternalId, final String wallet) {
        return retrieve(idOrExternalId, wallet, RequestOptions.none());
    }

    /**
     * Get a customer's wallet
     *
     * <p>The customer's credit in one currency or credit unit, as its wallets list it. The
     * customer's own currency always has one, even empty; another currency or credit unit has one
     * once credit was granted, bought or configured in it.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param wallet the {@code wallet} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Wallet> retrieve(
            final String idOrExternalId, final String wallet, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, wallet, requestOptions).sendAsync();
    }

    /**
     * Configure a wallet
     *
     * <p>A merge patch of the settings of the customer's wallet in a currency or a credit unit:
     * whether usage stops once its credit is used up, the balances alerting, its automatic top-up
     * and agreed price per credit. Opens the wallet when it does not exist yet.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param wallet the {@code wallet} path parameter
     * @param updateWallet the request body
     * @return the response body, once received
     */
    public CompletableFuture<Wallet> update(
            final String idOrExternalId, final String wallet, final UpdateWallet updateWallet) {
        return update(idOrExternalId, wallet, updateWallet, RequestOptions.none());
    }

    /**
     * Configure a wallet
     *
     * <p>A merge patch of the settings of the customer's wallet in a currency or a credit unit:
     * whether usage stops once its credit is used up, the balances alerting, its automatic top-up
     * and agreed price per credit. Opens the wallet when it does not exist yet.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param wallet the {@code wallet} path parameter
     * @param updateWallet the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Wallet> update(
            final String idOrExternalId,
            final String wallet,
            final UpdateWallet updateWallet,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrExternalId, wallet, updateWallet, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's wallets
         *
         * <p>The customer's credit per currency and credit unit: on account, upcoming, its balance
         * after the usage not invoiced yet, with each wallet's alerts and automatic top-up. Credit
         * pays usage from when it takes effect: usage of a period that ended before it, back-billed
         * later, stays due (back-billed fixed fees are paid).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WalletList>> list(final String idOrExternalId) {
            return list(idOrExternalId, RequestOptions.none());
        }

        /**
         * List a customer's wallets
         *
         * <p>The customer's credit per currency and credit unit: on account, upcoming, its balance
         * after the usage not invoiced yet, with each wallet's alerts and automatic top-up. Credit
         * pays usage from when it takes effect: usage of a period that ended before it, back-billed
         * later, stays due (back-billed fixed fees are paid).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WalletList>> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangeList(idOrExternalId, requestOptions).sendRawAsync();
        }

        /**
         * Check a customer's wallet
         *
         * <p>Plan feature.
         *
         * <p>Whether the customer's prepaid credit still covers them, net of uninvoiced usage.
         * Refuses only when usage stops at zero credit; otherwise <code>exhausted</code> flags an
         * empty balance. Pass <code>subscription</code> if the customer has several: credit is per
         * subscription. Lags usage by up to a minute (seconds near zero) and is cached a second:
         * gate access with it, never bill from it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WalletCheck>> check(final String idOrExternalId) {
            return check(idOrExternalId, CreditsWalletsCheckOptions.none(), RequestOptions.none());
        }

        /**
         * Check a customer's wallet
         *
         * <p>Plan feature.
         *
         * <p>Whether the customer's prepaid credit still covers them, net of uninvoiced usage.
         * Refuses only when usage stops at zero credit; otherwise <code>exhausted</code> flags an
         * empty balance. Pass <code>subscription</code> if the customer has several: credit is per
         * subscription. Lags usage by up to a minute (seconds near zero) and is cached a second:
         * gate access with it, never bill from it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WalletCheck>> check(
                final String idOrExternalId, final CreditsWalletsCheckOptions options) {
            return check(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Check a customer's wallet
         *
         * <p>Plan feature.
         *
         * <p>Whether the customer's prepaid credit still covers them, net of uninvoiced usage.
         * Refuses only when usage stops at zero credit; otherwise <code>exhausted</code> flags an
         * empty balance. Pass <code>subscription</code> if the customer has several: credit is per
         * subscription. Lags usage by up to a minute (seconds near zero) and is cached a second:
         * gate access with it, never bill from it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WalletCheck>> check(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return check(idOrExternalId, CreditsWalletsCheckOptions.none(), requestOptions);
        }

        /**
         * Check a customer's wallet
         *
         * <p>Plan feature.
         *
         * <p>Whether the customer's prepaid credit still covers them, net of uninvoiced usage.
         * Refuses only when usage stops at zero credit; otherwise <code>exhausted</code> flags an
         * empty balance. Pass <code>subscription</code> if the customer has several: credit is per
         * subscription. Lags usage by up to a minute (seconds near zero) and is cached a second:
         * gate access with it, never bill from it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<WalletCheck>> check(
                final String idOrExternalId,
                final CreditsWalletsCheckOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCheck(idOrExternalId, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a customer's wallet
         *
         * <p>The customer's credit in one currency or credit unit, as its wallets list it. The
         * customer's own currency always has one, even empty; another currency or credit unit has
         * one once credit was granted, bought or configured in it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param wallet the {@code wallet} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Wallet>> retrieve(
                final String idOrExternalId, final String wallet) {
            return retrieve(idOrExternalId, wallet, RequestOptions.none());
        }

        /**
         * Get a customer's wallet
         *
         * <p>The customer's credit in one currency or credit unit, as its wallets list it. The
         * customer's own currency always has one, even empty; another currency or credit unit has
         * one once credit was granted, bought or configured in it.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param wallet the {@code wallet} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Wallet>> retrieve(
                final String idOrExternalId,
                final String wallet,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, wallet, requestOptions).sendRawAsync();
        }

        /**
         * Configure a wallet
         *
         * <p>A merge patch of the settings of the customer's wallet in a currency or a credit unit:
         * whether usage stops once its credit is used up, the balances alerting, its automatic
         * top-up and agreed price per credit. Opens the wallet when it does not exist yet.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param wallet the {@code wallet} path parameter
         * @param updateWallet the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Wallet>> update(
                final String idOrExternalId, final String wallet, final UpdateWallet updateWallet) {
            return update(idOrExternalId, wallet, updateWallet, RequestOptions.none());
        }

        /**
         * Configure a wallet
         *
         * <p>A merge patch of the settings of the customer's wallet in a currency or a credit unit:
         * whether usage stops once its credit is used up, the balances alerting, its automatic
         * top-up and agreed price per credit. Opens the wallet when it does not exist yet.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param wallet the {@code wallet} path parameter
         * @param updateWallet the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Wallet>> update(
                final String idOrExternalId,
                final String wallet,
                final UpdateWallet updateWallet,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrExternalId, wallet, updateWallet, requestOptions)
                    .sendRawAsync();
        }
    }
}
