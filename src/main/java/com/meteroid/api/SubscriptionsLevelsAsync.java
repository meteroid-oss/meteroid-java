// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.ChangeLevel;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeResult;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code subscriptions.levels} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SubscriptionsLevelsAsync {
    private final SubscriptionsLevels sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SubscriptionsLevelsAsync(SubscriptionsLevels sync) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> update(
            final String idOrExternalId,
            final String product,
            final String idempotencyKey,
            final ChangeLevel changeLevel,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        idOrExternalId, product, idempotencyKey, changeLevel, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangePreview> preview(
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangePreview> preview(
            final String idOrExternalId,
            final String product,
            final ChangeLevel changeLevel,
            final RequestOptions requestOptions) {
        return sync.exchangePreview(idOrExternalId, product, changeLevel, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> update(
                final String idOrExternalId,
                final String product,
                final String idempotencyKey,
                final ChangeLevel changeLevel,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            idOrExternalId, product, idempotencyKey, changeLevel, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangePreview>> preview(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangePreview>> preview(
                final String idOrExternalId,
                final String product,
                final ChangeLevel changeLevel,
                final RequestOptions requestOptions) {
            return sync.exchangePreview(idOrExternalId, product, changeLevel, requestOptions)
                    .sendRawAsync();
        }
    }
}
