// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateTopUp;
import com.meteroid.models.LedgerEntry;
import com.meteroid.models.LedgerEntryList;
import com.meteroid.models.TopUp;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code credits} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Credits {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final CreditsGrants grants;

    private final CreditsWallets wallets;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Credits(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.grants = new CreditsGrants(client);

        this.wallets = new CreditsWallets(client);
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
    public CreditsGrants grants() {
        return grants;
    }

    /**
     * The {@code wallets} operations.
     *
     * @return the operations
     */
    public CreditsWallets wallets() {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditsListLedgerPage listLedger(final String idOrExternalId) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditsListLedgerPage listLedger(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditsListLedgerPage listLedger(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditsListLedgerPage listLedger(
            final String idOrExternalId,
            final CreditsListLedgerOptions options,
            final RequestOptions requestOptions) {
        return pageOfListLedger(
                exchangeListLedger(idOrExternalId, options, requestOptions).send(),
                idOrExternalId,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<LedgerEntryList> exchangeListLedger(
            final String idOrExternalId,
            final CreditsListLedgerOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("credit-ledger");
        String value1 = options.currency().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("currency", value1);
        }
        String value2 = options.creditUnit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("credit_unit", value2);
        }
        Integer value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        String value4 = options.after().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("after", value4);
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
                .returning(LedgerEntryList.class);
    }

    private CreditsListLedgerPage pageOfListLedger(
            LedgerEntryList response,
            final String idOrExternalId,
            final CreditsListLedgerOptions options,
            final RequestOptions requestOptions) {
        List<LedgerEntry> items = itemsOfListLedger(response);
        String next = nextOfListLedger(response, items, options.after().orElse(null));
        return new CreditsListLedgerPage(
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

    static List<LedgerEntry> itemsOfListLedger(LedgerEntryList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListLedger(
            LedgerEntryList response, List<LedgerEntry> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public TopUp createTopUp(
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
     * @return the response body
     */
    public TopUp createTopUp(
            final String idOrExternalId,
            final String idempotencyKey,
            final CreateTopUp createTopUp,
            final RequestOptions requestOptions) {
        return exchangeCreateTopUp(idOrExternalId, idempotencyKey, createTopUp, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<TopUp> exchangeCreateTopUp(
            final String idOrExternalId,
            final String idempotencyKey,
            final CreateTopUp createTopUp,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(createTopUp, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("top-ups")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(createTopUp)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "402",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(TopUp.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code grants} operations.
         *
         * @return the operations
         */
        public CreditsGrants.WithRawResponse grants() {
            return Credits.this.grants.withRawResponse();
        }

        /**
         * The {@code wallets} operations.
         *
         * @return the operations
         */
        public CreditsWallets.WithRawResponse wallets() {
            return Credits.this.wallets.withRawResponse();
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
         * @return the status, headers and page
         */
        public ApiResponse<CreditsListLedgerPage> listLedger(final String idOrExternalId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<CreditsListLedgerPage> listLedger(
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
         * @return the status, headers and page
         */
        public ApiResponse<CreditsListLedgerPage> listLedger(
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
         * @return the status, headers and page
         */
        public ApiResponse<CreditsListLedgerPage> listLedger(
                final String idOrExternalId,
                final CreditsListLedgerOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<LedgerEntryList> response =
                    exchangeListLedger(idOrExternalId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListLedger(response.body(), idOrExternalId, options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<TopUp> createTopUp(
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
         * @return the status, headers and body
         */
        public ApiResponse<TopUp> createTopUp(
                final String idOrExternalId,
                final String idempotencyKey,
                final CreateTopUp createTopUp,
                final RequestOptions requestOptions) {
            return Credits.this
                    .exchangeCreateTopUp(
                            idOrExternalId, idempotencyKey, createTopUp, requestOptions)
                    .sendRaw();
        }
    }
}
