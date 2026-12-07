// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.UpdateWallet;
import com.meteroid.models.Wallet;
import com.meteroid.models.WalletCheck;
import com.meteroid.models.WalletList;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code credits.wallets} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class CreditsWallets {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CreditsWallets(MeteroidHttpClient client) {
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
     * List a customer's wallets
     *
     * <p>The customer's credit per currency and credit unit: on account, upcoming, its balance
     * after the usage not invoiced yet, with each wallet's alerts and automatic top-up. Credit pays
     * usage from when it takes effect: usage of a period that ended before it, back-billed later,
     * stays due (back-billed fixed fees are paid).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public WalletList list(final String idOrExternalId) {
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
     * @return the response body
     */
    public WalletList list(final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangeList(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WalletList> exchangeList(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("wallets")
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
                .returning(WalletList.class);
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
     * @return the response body
     */
    public WalletCheck check(final String idOrExternalId) {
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
     * @return the response body
     */
    public WalletCheck check(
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
     * @return the response body
     */
    public WalletCheck check(final String idOrExternalId, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public WalletCheck check(
            final String idOrExternalId,
            final CreditsWalletsCheckOptions options,
            final RequestOptions requestOptions) {
        return exchangeCheck(idOrExternalId, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<WalletCheck> exchangeCheck(
            final String idOrExternalId,
            final CreditsWalletsCheckOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("wallets/check");
        String value1 = options.currency().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("currency", value1);
        }
        String value2 = options.creditUnit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("credit_unit", value2);
        }
        String value3 = options.product().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("product", value3);
        }
        String value4 = options.subscription().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("subscription", value4);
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
                .returning(WalletCheck.class);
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
     * @return the response body
     */
    public Wallet retrieve(final String idOrExternalId, final String wallet) {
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
     * @return the response body
     */
    public Wallet retrieve(
            final String idOrExternalId, final String wallet, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, wallet, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Wallet> exchangeRetrieve(
            final String idOrExternalId, final String wallet, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(wallet, "wallet");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("wallets")
                        .addPathSegment(Utils.pathSegment("wallet", wallet))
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
                .returning(Wallet.class);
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
     * @return the response body
     */
    public Wallet update(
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
     * @return the response body
     */
    public Wallet update(
            final String idOrExternalId,
            final String wallet,
            final UpdateWallet updateWallet,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrExternalId, wallet, updateWallet, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Wallet> exchangeUpdate(
            final String idOrExternalId,
            final String wallet,
            final UpdateWallet updateWallet,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(wallet, "wallet");
        Objects.requireNonNull(updateWallet, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("wallets")
                        .addPathSegment(Utils.pathSegment("wallet", wallet))
                        .build();
        return client.call("PATCH", url)
                .json(updateWallet)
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
                .returning(Wallet.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<WalletList> list(final String idOrExternalId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WalletList> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return CreditsWallets.this.exchangeList(idOrExternalId, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<WalletCheck> check(final String idOrExternalId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<WalletCheck> check(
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
         * @return the status, headers and body
         */
        public ApiResponse<WalletCheck> check(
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
         * @return the status, headers and body
         */
        public ApiResponse<WalletCheck> check(
                final String idOrExternalId,
                final CreditsWalletsCheckOptions options,
                final RequestOptions requestOptions) {
            return CreditsWallets.this
                    .exchangeCheck(idOrExternalId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Wallet> retrieve(final String idOrExternalId, final String wallet) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Wallet> retrieve(
                final String idOrExternalId,
                final String wallet,
                final RequestOptions requestOptions) {
            return CreditsWallets.this
                    .exchangeRetrieve(idOrExternalId, wallet, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Wallet> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<Wallet> update(
                final String idOrExternalId,
                final String wallet,
                final UpdateWallet updateWallet,
                final RequestOptions requestOptions) {
            return CreditsWallets.this
                    .exchangeUpdate(idOrExternalId, wallet, updateWallet, requestOptions)
                    .sendRaw();
        }
    }
}
