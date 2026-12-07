// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeQuantity;
import com.meteroid.models.ChangeResult;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code subscriptions.quantities} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class SubscriptionsQuantities {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SubscriptionsQuantities(MeteroidHttpClient client) {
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
     * Change a seat count
     *
     * <p>Sets (<code>set</code>) or changes (<code>delta</code>) the count, per the quantity's
     * policies: an immediate increase is prorated and invoiced; a decrease waits for the period's
     * end unless the quantity gives unused time back. With <code>activation: on_payment</code>, an
     * increase applies once its invoice is paid: the answer is <code>pending_payment</code>, the
     * invoice in <code>awaiting_payment</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param quantity the {@code quantity} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param changeQuantity the request body
     * @return the response body
     */
    public ChangeResult update(
            final String idOrExternalId,
            final String quantity,
            final String idempotencyKey,
            final ChangeQuantity changeQuantity) {
        return update(
                idOrExternalId, quantity, idempotencyKey, changeQuantity, RequestOptions.none());
    }

    /**
     * Change a seat count
     *
     * <p>Sets (<code>set</code>) or changes (<code>delta</code>) the count, per the quantity's
     * policies: an immediate increase is prorated and invoiced; a decrease waits for the period's
     * end unless the quantity gives unused time back. With <code>activation: on_payment</code>, an
     * increase applies once its invoice is paid: the answer is <code>pending_payment</code>, the
     * invoice in <code>awaiting_payment</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param quantity the {@code quantity} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param changeQuantity the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeResult update(
            final String idOrExternalId,
            final String quantity,
            final String idempotencyKey,
            final ChangeQuantity changeQuantity,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        idOrExternalId, quantity, idempotencyKey, changeQuantity, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<ChangeResult> exchangeUpdate(
            final String idOrExternalId,
            final String quantity,
            final String idempotencyKey,
            final ChangeQuantity changeQuantity,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(quantity, "quantity");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(changeQuantity, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("quantities")
                        .addPathSegment(Utils.pathSegment("quantity", quantity))
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(changeQuantity)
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
                .returning(ChangeResult.class);
    }

    /**
     * Preview a seat change
     *
     * <p>What a <code>set</code> or <code>delta</code> of the count would bill, nothing written:
     * the prorated invoice of an immediate increase, and the subscription after, with its new count
     * and MRR. The count is checked against the charge's bounds. With <code>activation: on_payment
     * </code>, the invoice is the one the increase waits on.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param quantity the {@code quantity} path parameter
     * @param changeQuantity the request body
     * @return the response body
     */
    public ChangePreview preview(
            final String idOrExternalId,
            final String quantity,
            final ChangeQuantity changeQuantity) {
        return preview(idOrExternalId, quantity, changeQuantity, RequestOptions.none());
    }

    /**
     * Preview a seat change
     *
     * <p>What a <code>set</code> or <code>delta</code> of the count would bill, nothing written:
     * the prorated invoice of an immediate increase, and the subscription after, with its new count
     * and MRR. The count is checked against the charge's bounds. With <code>activation: on_payment
     * </code>, the invoice is the one the increase waits on.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param quantity the {@code quantity} path parameter
     * @param changeQuantity the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangePreview preview(
            final String idOrExternalId,
            final String quantity,
            final ChangeQuantity changeQuantity,
            final RequestOptions requestOptions) {
        return exchangePreview(idOrExternalId, quantity, changeQuantity, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ChangePreview> exchangePreview(
            final String idOrExternalId,
            final String quantity,
            final ChangeQuantity changeQuantity,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(quantity, "quantity");
        Objects.requireNonNull(changeQuantity, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("quantities")
                        .addPathSegment(Utils.pathSegment("quantity", quantity))
                        .addPathSegments("preview")
                        .build();
        return client.call("POST", url)
                .json(changeQuantity)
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
                .returning(ChangePreview.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Change a seat count
         *
         * <p>Sets (<code>set</code>) or changes (<code>delta</code>) the count, per the quantity's
         * policies: an immediate increase is prorated and invoiced; a decrease waits for the
         * period's end unless the quantity gives unused time back. With <code>
         * activation: on_payment</code>, an increase applies once its invoice is paid: the answer
         * is <code>pending_payment</code>, the invoice in <code>awaiting_payment</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param quantity the {@code quantity} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param changeQuantity the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> update(
                final String idOrExternalId,
                final String quantity,
                final String idempotencyKey,
                final ChangeQuantity changeQuantity) {
            return update(
                    idOrExternalId,
                    quantity,
                    idempotencyKey,
                    changeQuantity,
                    RequestOptions.none());
        }

        /**
         * Change a seat count
         *
         * <p>Sets (<code>set</code>) or changes (<code>delta</code>) the count, per the quantity's
         * policies: an immediate increase is prorated and invoiced; a decrease waits for the
         * period's end unless the quantity gives unused time back. With <code>
         * activation: on_payment</code>, an increase applies once its invoice is paid: the answer
         * is <code>pending_payment</code>, the invoice in <code>awaiting_payment</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param quantity the {@code quantity} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param changeQuantity the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> update(
                final String idOrExternalId,
                final String quantity,
                final String idempotencyKey,
                final ChangeQuantity changeQuantity,
                final RequestOptions requestOptions) {
            return SubscriptionsQuantities.this
                    .exchangeUpdate(
                            idOrExternalId,
                            quantity,
                            idempotencyKey,
                            changeQuantity,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Preview a seat change
         *
         * <p>What a <code>set</code> or <code>delta</code> of the count would bill, nothing
         * written: the prorated invoice of an immediate increase, and the subscription after, with
         * its new count and MRR. The count is checked against the charge's bounds. With <code>
         * activation: on_payment</code>, the invoice is the one the increase waits on.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param quantity the {@code quantity} path parameter
         * @param changeQuantity the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId,
                final String quantity,
                final ChangeQuantity changeQuantity) {
            return preview(idOrExternalId, quantity, changeQuantity, RequestOptions.none());
        }

        /**
         * Preview a seat change
         *
         * <p>What a <code>set</code> or <code>delta</code> of the count would bill, nothing
         * written: the prorated invoice of an immediate increase, and the subscription after, with
         * its new count and MRR. The count is checked against the charge's bounds. With <code>
         * activation: on_payment</code>, the invoice is the one the increase waits on.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param quantity the {@code quantity} path parameter
         * @param changeQuantity the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId,
                final String quantity,
                final ChangeQuantity changeQuantity,
                final RequestOptions requestOptions) {
            return SubscriptionsQuantities.this
                    .exchangePreview(idOrExternalId, quantity, changeQuantity, requestOptions)
                    .sendRaw();
        }
    }
}
