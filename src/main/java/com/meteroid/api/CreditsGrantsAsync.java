// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateCreditGrant;
import com.meteroid.models.CustomerCreditGrant;
import com.meteroid.models.CustomerCreditGrantList;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code credits.grants} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CreditsGrantsAsync {
    private final CreditsGrants sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CreditsGrantsAsync(CreditsGrants sync) {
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
     * List a customer's credit grants
     *
     * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a grant
     * recorded meanwhile is on the first page, and shifts none of the others.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<CreditsGrantsListAsyncPage> list(final String idOrExternalId) {
        return list(idOrExternalId, CreditsGrantsListOptions.none(), RequestOptions.none());
    }

    /**
     * List a customer's credit grants
     *
     * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a grant
     * recorded meanwhile is on the first page, and shifts none of the others.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<CreditsGrantsListAsyncPage> list(
            final String idOrExternalId, final CreditsGrantsListOptions options) {
        return list(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List a customer's credit grants
     *
     * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a grant
     * recorded meanwhile is on the first page, and shifts none of the others.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CreditsGrantsListAsyncPage> list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return list(idOrExternalId, CreditsGrantsListOptions.none(), requestOptions);
    }

    /**
     * List a customer's credit grants
     *
     * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a grant
     * recorded meanwhile is on the first page, and shifts none of the others.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CreditsGrantsListAsyncPage> list(
            final String idOrExternalId,
            final CreditsGrantsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(idOrExternalId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, idOrExternalId, options, requestOptions));
    }

    private CreditsGrantsListAsyncPage pageOfList(
            CustomerCreditGrantList response,
            final String idOrExternalId,
            final CreditsGrantsListOptions options,
            final RequestOptions requestOptions) {
        List<CustomerCreditGrant> items = CreditsGrants.itemsOfList(response);
        String next = CreditsGrants.nextOfList(response, items, options.after().orElse(null));
        return new CreditsGrantsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        idOrExternalId,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * Grant credit
     *
     * <p>Credit given (<code>promotional</code>), or paid for outside of Meteroid (<code>paid
     * </code>), without charging or invoicing. Credit pays usage from when it takes effect: usage
     * of a period that ended before it, back-billed later, stays due (back-billed fixed fees are
     * paid). An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createCreditGrant the request body
     * @return the response body, once received
     */
    public CompletableFuture<CustomerCreditGrant> create(
            final String idOrExternalId,
            final String idempotencyKey,
            final CreateCreditGrant createCreditGrant) {
        return create(idOrExternalId, idempotencyKey, createCreditGrant, RequestOptions.none());
    }

    /**
     * Grant credit
     *
     * <p>Credit given (<code>promotional</code>), or paid for outside of Meteroid (<code>paid
     * </code>), without charging or invoicing. Credit pays usage from when it takes effect: usage
     * of a period that ended before it, back-billed later, stays due (back-billed fixed fees are
     * paid). An <code>Idempotency-Key</code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createCreditGrant the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerCreditGrant> create(
            final String idOrExternalId,
            final String idempotencyKey,
            final CreateCreditGrant createCreditGrant,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        idOrExternalId, idempotencyKey, createCreditGrant, requestOptions)
                .sendAsync();
    }

    /**
     * Get a customer's credit grant
     *
     * <p>As the customer's credit grants list it: what is left of it, its state now, what it pays.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomerCreditGrant> retrieve(
            final String idOrExternalId, final String id) {
        return retrieve(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Get a customer's credit grant
     *
     * <p>As the customer's credit grants list it: what is left of it, its state now, what it pays.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerCreditGrant> retrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's credit grants
         *
         * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a
         * grant recorded meanwhile is on the first page, and shifts none of the others.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditsGrantsListAsyncPage>> list(
                final String idOrExternalId) {
            return list(idOrExternalId, CreditsGrantsListOptions.none(), RequestOptions.none());
        }

        /**
         * List a customer's credit grants
         *
         * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a
         * grant recorded meanwhile is on the first page, and shifts none of the others.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditsGrantsListAsyncPage>> list(
                final String idOrExternalId, final CreditsGrantsListOptions options) {
            return list(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List a customer's credit grants
         *
         * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a
         * grant recorded meanwhile is on the first page, and shifts none of the others.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditsGrantsListAsyncPage>> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return list(idOrExternalId, CreditsGrantsListOptions.none(), requestOptions);
        }

        /**
         * List a customer's credit grants
         *
         * <p>Newest first, in every currency and credit unit unless filtered. Paged by cursor: a
         * grant recorded meanwhile is on the first page, and shifts none of the others.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditsGrantsListAsyncPage>> list(
                final String idOrExternalId,
                final CreditsGrantsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(idOrExternalId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    idOrExternalId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Grant credit
         *
         * <p>Credit given (<code>promotional</code>), or paid for outside of Meteroid (<code>paid
         * </code>), without charging or invoicing. Credit pays usage from when it takes effect:
         * usage of a period that ended before it, back-billed later, stays due (back-billed fixed
         * fees are paid). An <code>Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createCreditGrant the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerCreditGrant>> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final CreateCreditGrant createCreditGrant) {
            return create(idOrExternalId, idempotencyKey, createCreditGrant, RequestOptions.none());
        }

        /**
         * Grant credit
         *
         * <p>Credit given (<code>promotional</code>), or paid for outside of Meteroid (<code>paid
         * </code>), without charging or invoicing. Credit pays usage from when it takes effect:
         * usage of a period that ended before it, back-billed later, stays due (back-billed fixed
         * fees are paid). An <code>Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createCreditGrant the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerCreditGrant>> create(
                final String idOrExternalId,
                final String idempotencyKey,
                final CreateCreditGrant createCreditGrant,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            idOrExternalId, idempotencyKey, createCreditGrant, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a customer's credit grant
         *
         * <p>As the customer's credit grants list it: what is left of it, its state now, what it
         * pays.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerCreditGrant>> retrieve(
                final String idOrExternalId, final String id) {
            return retrieve(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Get a customer's credit grant
         *
         * <p>As the customer's credit grants list it: what is left of it, its state now, what it
         * pays.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerCreditGrant>> retrieve(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, id, requestOptions).sendRawAsync();
        }
    }
}
