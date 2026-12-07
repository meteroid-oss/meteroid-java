// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateTopUp;
import com.meteroid.models.LedgerEntry;
import com.meteroid.models.LedgerEntryList;
import com.meteroid.models.TopUp;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code credits} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CreditsAsync {
    private final Credits sync;
    private final WithRawResponse withRawResponse;

    private final CreditsGrantsAsync grants;

    private final CreditsWalletsAsync wallets;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CreditsAsync(Credits sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.grants = new CreditsGrantsAsync(sync.grants());

        this.wallets = new CreditsWalletsAsync(sync.wallets());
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
     * The {@code grants} operations.
     *
     * @return the operations
     */
    public CreditsGrantsAsync grants() {
        return grants;
    }

    /**
     * The {@code wallets} operations.
     *
     * @return the operations
     */
    public CreditsWalletsAsync wallets() {
        return wallets;
    }

    /**
     * List a customer's credit ledger
     *
     * <p>Every movement of the customer's credit in one currency or credit unit, newest first (by
     * when it took effect, then when it was recorded), with the credit on account after it. Paged
     * by cursor: a movement recorded meanwhile with an earlier date shows on the page its date puts
     * it on, and no page skips or repeats one.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<CreditsListLedgerAsyncPage> listLedger(final String idOrExternalId) {
        return listLedger(idOrExternalId, CreditsListLedgerOptions.none(), RequestOptions.none());
    }

    /**
     * List a customer's credit ledger
     *
     * <p>Every movement of the customer's credit in one currency or credit unit, newest first (by
     * when it took effect, then when it was recorded), with the credit on account after it. Paged
     * by cursor: a movement recorded meanwhile with an earlier date shows on the page its date puts
     * it on, and no page skips or repeats one.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<CreditsListLedgerAsyncPage> listLedger(
            final String idOrExternalId, final CreditsListLedgerOptions options) {
        return listLedger(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List a customer's credit ledger
     *
     * <p>Every movement of the customer's credit in one currency or credit unit, newest first (by
     * when it took effect, then when it was recorded), with the credit on account after it. Paged
     * by cursor: a movement recorded meanwhile with an earlier date shows on the page its date puts
     * it on, and no page skips or repeats one.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CreditsListLedgerAsyncPage> listLedger(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return listLedger(idOrExternalId, CreditsListLedgerOptions.none(), requestOptions);
    }

    /**
     * List a customer's credit ledger
     *
     * <p>Every movement of the customer's credit in one currency or credit unit, newest first (by
     * when it took effect, then when it was recorded), with the credit on account after it. Paged
     * by cursor: a movement recorded meanwhile with an earlier date shows on the page its date puts
     * it on, and no page skips or repeats one.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CreditsListLedgerAsyncPage> listLedger(
            final String idOrExternalId,
            final CreditsListLedgerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLedger(idOrExternalId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListLedger(
                                        response, idOrExternalId, options, requestOptions));
    }

    private CreditsListLedgerAsyncPage pageOfListLedger(
            LedgerEntryList response,
            final String idOrExternalId,
            final CreditsListLedgerOptions options,
            final RequestOptions requestOptions) {
        List<LedgerEntry> items = Credits.itemsOfListLedger(response);
        String next = Credits.nextOfListLedger(response, items, options.after().orElse(null));
        return new CreditsListLedgerAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listLedger(
                                        idOrExternalId,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * Top up a wallet
     *
     * <p>Sells credit: <code>charge</code> bills a saved payment method now (or answers a <code>
     * checkout_url</code> without one), <code>send_invoice</code> grants it once the invoice is
     * paid. Credit pays usage from when it takes effect: usage of a period that ended before it,
     * back-billed later, stays due (back-billed fixed fees are paid). An <code>Idempotency-Key
     * </code> is required. A credit unit is sold once it has a <code>product</code> (<code>
     * PATCH /api/v2/credit-units/{id_or_code}</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createTopUp the request body
     * @return the response body, once received
     */
    public CompletableFuture<TopUp> createTopUp(
            final String idOrExternalId,
            final String idempotencyKey,
            final CreateTopUp createTopUp) {
        return createTopUp(idOrExternalId, idempotencyKey, createTopUp, RequestOptions.none());
    }

    /**
     * Top up a wallet
     *
     * <p>Sells credit: <code>charge</code> bills a saved payment method now (or answers a <code>
     * checkout_url</code> without one), <code>send_invoice</code> grants it once the invoice is
     * paid. Credit pays usage from when it takes effect: usage of a period that ended before it,
     * back-billed later, stays due (back-billed fixed fees are paid). An <code>Idempotency-Key
     * </code> is required. A credit unit is sold once it has a <code>product</code> (<code>
     * PATCH /api/v2/credit-units/{id_or_code}</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createTopUp the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TopUp> createTopUp(
            final String idOrExternalId,
            final String idempotencyKey,
            final CreateTopUp createTopUp,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateTopUp(idOrExternalId, idempotencyKey, createTopUp, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code grants} operations.
         *
         * @return the operations
         */
        public CreditsGrantsAsync.WithRawResponse grants() {
            return CreditsAsync.this.grants.withRawResponse();
        }

        /**
         * The {@code wallets} operations.
         *
         * @return the operations
         */
        public CreditsWalletsAsync.WithRawResponse wallets() {
            return CreditsAsync.this.wallets.withRawResponse();
        }

        /**
         * List a customer's credit ledger
         *
         * <p>Every movement of the customer's credit in one currency or credit unit, newest first
         * (by when it took effect, then when it was recorded), with the credit on account after it.
         * Paged by cursor: a movement recorded meanwhile with an earlier date shows on the page its
         * date puts it on, and no page skips or repeats one.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditsListLedgerAsyncPage>> listLedger(
                final String idOrExternalId) {
            return listLedger(
                    idOrExternalId, CreditsListLedgerOptions.none(), RequestOptions.none());
        }

        /**
         * List a customer's credit ledger
         *
         * <p>Every movement of the customer's credit in one currency or credit unit, newest first
         * (by when it took effect, then when it was recorded), with the credit on account after it.
         * Paged by cursor: a movement recorded meanwhile with an earlier date shows on the page its
         * date puts it on, and no page skips or repeats one.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditsListLedgerAsyncPage>> listLedger(
                final String idOrExternalId, final CreditsListLedgerOptions options) {
            return listLedger(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List a customer's credit ledger
         *
         * <p>Every movement of the customer's credit in one currency or credit unit, newest first
         * (by when it took effect, then when it was recorded), with the credit on account after it.
         * Paged by cursor: a movement recorded meanwhile with an earlier date shows on the page its
         * date puts it on, and no page skips or repeats one.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditsListLedgerAsyncPage>> listLedger(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return listLedger(idOrExternalId, CreditsListLedgerOptions.none(), requestOptions);
        }

        /**
         * List a customer's credit ledger
         *
         * <p>Every movement of the customer's credit in one currency or credit unit, newest first
         * (by when it took effect, then when it was recorded), with the credit on account after it.
         * Paged by cursor: a movement recorded meanwhile with an earlier date shows on the page its
         * date puts it on, and no page skips or repeats one.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditsListLedgerAsyncPage>> listLedger(
                final String idOrExternalId,
                final CreditsListLedgerOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLedger(idOrExternalId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListLedger(
                                                    response.body(),
                                                    idOrExternalId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Top up a wallet
         *
         * <p>Sells credit: <code>charge</code> bills a saved payment method now (or answers a
         * <code>checkout_url</code> without one), <code>send_invoice</code> grants it once the
         * invoice is paid. Credit pays usage from when it takes effect: usage of a period that
         * ended before it, back-billed later, stays due (back-billed fixed fees are paid). An
         * <code>Idempotency-Key</code> is required. A credit unit is sold once it has a <code>
         * product</code> (<code>PATCH /api/v2/credit-units/{id_or_code}</code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createTopUp the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TopUp>> createTopUp(
                final String idOrExternalId,
                final String idempotencyKey,
                final CreateTopUp createTopUp) {
            return createTopUp(idOrExternalId, idempotencyKey, createTopUp, RequestOptions.none());
        }

        /**
         * Top up a wallet
         *
         * <p>Sells credit: <code>charge</code> bills a saved payment method now (or answers a
         * <code>checkout_url</code> without one), <code>send_invoice</code> grants it once the
         * invoice is paid. Credit pays usage from when it takes effect: usage of a period that
         * ended before it, back-billed later, stays due (back-billed fixed fees are paid). An
         * <code>Idempotency-Key</code> is required. A credit unit is sold once it has a <code>
         * product</code> (<code>PATCH /api/v2/credit-units/{id_or_code}</code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createTopUp the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TopUp>> createTopUp(
                final String idOrExternalId,
                final String idempotencyKey,
                final CreateTopUp createTopUp,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateTopUp(
                            idOrExternalId, idempotencyKey, createTopUp, requestOptions)
                    .sendRawAsync();
        }
    }
}
