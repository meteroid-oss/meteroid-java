// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.ChangeLevel;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeResult;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code subscriptions.levels} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class SubscriptionsLevels {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SubscriptionsLevels(MeteroidHttpClient client) {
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
     * Change a level
     *
     * <p>Moves a usage-levels charge, named by its product, to another of its levels (<code>
     * included</code>): a higher level applies at once, prorated; a lower one at the period's end.
     * An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param product the {@code product} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param changeLevel the request body
     * @return the response body
     */
    public ChangeResult update(
            final String idOrExternalId,
            final String product,
            final String idempotencyKey,
            final ChangeLevel changeLevel) {
        return update(idOrExternalId, product, idempotencyKey, changeLevel, RequestOptions.none());
    }

    /**
     * Change a level
     *
     * <p>Moves a usage-levels charge, named by its product, to another of its levels (<code>
     * included</code>): a higher level applies at once, prorated; a lower one at the period's end.
     * An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param product the {@code product} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param changeLevel the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeResult update(
            final String idOrExternalId,
            final String product,
            final String idempotencyKey,
            final ChangeLevel changeLevel,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrExternalId, product, idempotencyKey, changeLevel, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<ChangeResult> exchangeUpdate(
            final String idOrExternalId,
            final String product,
            final String idempotencyKey,
            final ChangeLevel changeLevel,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(product, "product");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(changeLevel, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("levels")
                        .addPathSegment(Utils.pathSegment("product", product))
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(changeLevel)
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
     * Preview a level change
     *
     * <p>What moving a usage-levels charge, named by its product, to another of its levels (<code>
     * included</code>) would bill and leave, nothing written. Without <code>when</code> a higher
     * level applies at once and a lower one at the period's end; a higher level at <code>period_end
     * </code> or a lower one <code>immediate</code> is refused (<code>422 when_refused</code>). No
     * <code>Idempotency-Key</code> is taken.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param product the {@code product} path parameter
     * @param changeLevel the request body
     * @return the response body
     */
    public ChangePreview preview(
            final String idOrExternalId, final String product, final ChangeLevel changeLevel) {
        return preview(idOrExternalId, product, changeLevel, RequestOptions.none());
    }

    /**
     * Preview a level change
     *
     * <p>What moving a usage-levels charge, named by its product, to another of its levels (<code>
     * included</code>) would bill and leave, nothing written. Without <code>when</code> a higher
     * level applies at once and a lower one at the period's end; a higher level at <code>period_end
     * </code> or a lower one <code>immediate</code> is refused (<code>422 when_refused</code>). No
     * <code>Idempotency-Key</code> is taken.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param product the {@code product} path parameter
     * @param changeLevel the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangePreview preview(
            final String idOrExternalId,
            final String product,
            final ChangeLevel changeLevel,
            final RequestOptions requestOptions) {
        return exchangePreview(idOrExternalId, product, changeLevel, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ChangePreview> exchangePreview(
            final String idOrExternalId,
            final String product,
            final ChangeLevel changeLevel,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(product, "product");
        Objects.requireNonNull(changeLevel, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("levels")
                        .addPathSegment(Utils.pathSegment("product", product))
                        .addPathSegments("preview")
                        .build();
        return client.call("POST", url)
                .json(changeLevel)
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
                .returning(ChangePreview.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Change a level
         *
         * <p>Moves a usage-levels charge, named by its product, to another of its levels (<code>
         * included</code>): a higher level applies at once, prorated; a lower one at the period's
         * end. An <code>Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param product the {@code product} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param changeLevel the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> update(
                final String idOrExternalId,
                final String product,
                final String idempotencyKey,
                final ChangeLevel changeLevel) {
            return update(
                    idOrExternalId, product, idempotencyKey, changeLevel, RequestOptions.none());
        }

        /**
         * Change a level
         *
         * <p>Moves a usage-levels charge, named by its product, to another of its levels (<code>
         * included</code>): a higher level applies at once, prorated; a lower one at the period's
         * end. An <code>Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param product the {@code product} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param changeLevel the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> update(
                final String idOrExternalId,
                final String product,
                final String idempotencyKey,
                final ChangeLevel changeLevel,
                final RequestOptions requestOptions) {
            return SubscriptionsLevels.this
                    .exchangeUpdate(
                            idOrExternalId, product, idempotencyKey, changeLevel, requestOptions)
                    .sendRaw();
        }

        /**
         * Preview a level change
         *
         * <p>What moving a usage-levels charge, named by its product, to another of its levels (
         * <code>included</code>) would bill and leave, nothing written. Without <code>when</code> a
         * higher level applies at once and a lower one at the period's end; a higher level at
         * <code>period_end</code> or a lower one <code>immediate</code> is refused (<code>
         * 422 when_refused</code>). No <code>Idempotency-Key</code> is taken.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param product the {@code product} path parameter
         * @param changeLevel the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId, final String product, final ChangeLevel changeLevel) {
            return preview(idOrExternalId, product, changeLevel, RequestOptions.none());
        }

        /**
         * Preview a level change
         *
         * <p>What moving a usage-levels charge, named by its product, to another of its levels (
         * <code>included</code>) would bill and leave, nothing written. Without <code>when</code> a
         * higher level applies at once and a lower one at the period's end; a higher level at
         * <code>period_end</code> or a lower one <code>immediate</code> is refused (<code>
         * 422 when_refused</code>). No <code>Idempotency-Key</code> is taken.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param product the {@code product} path parameter
         * @param changeLevel the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> preview(
                final String idOrExternalId,
                final String product,
                final ChangeLevel changeLevel,
                final RequestOptions requestOptions) {
            return SubscriptionsLevels.this
                    .exchangePreview(idOrExternalId, product, changeLevel, requestOptions)
                    .sendRaw();
        }
    }
}
