// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.PaymentMethod;
import com.meteroid.models.PaymentMethodList;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code customers.payment_methods} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CustomersPaymentMethodsAsync {
    private final CustomersPaymentMethods sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CustomersPaymentMethodsAsync(CustomersPaymentMethods sync) {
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
     * List a customer's payment methods
     *
     * <p>The instruments the customer saved and has not removed, newest first unless <code>
     * order=asc</code>, paged by cursor. A customer adds one through checkout or the portal.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<CustomersPaymentMethodsListAsyncPage> list(
            final String idOrExternalId) {
        return list(
                idOrExternalId, CustomersPaymentMethodsListOptions.none(), RequestOptions.none());
    }

    /**
     * List a customer's payment methods
     *
     * <p>The instruments the customer saved and has not removed, newest first unless <code>
     * order=asc</code>, paged by cursor. A customer adds one through checkout or the portal.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<CustomersPaymentMethodsListAsyncPage> list(
            final String idOrExternalId, final CustomersPaymentMethodsListOptions options) {
        return list(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List a customer's payment methods
     *
     * <p>The instruments the customer saved and has not removed, newest first unless <code>
     * order=asc</code>, paged by cursor. A customer adds one through checkout or the portal.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CustomersPaymentMethodsListAsyncPage> list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return list(idOrExternalId, CustomersPaymentMethodsListOptions.none(), requestOptions);
    }

    /**
     * List a customer's payment methods
     *
     * <p>The instruments the customer saved and has not removed, newest first unless <code>
     * order=asc</code>, paged by cursor. A customer adds one through checkout or the portal.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CustomersPaymentMethodsListAsyncPage> list(
            final String idOrExternalId,
            final CustomersPaymentMethodsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(idOrExternalId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, idOrExternalId, options, requestOptions));
    }

    private CustomersPaymentMethodsListAsyncPage pageOfList(
            PaymentMethodList response,
            final String idOrExternalId,
            final CustomersPaymentMethodsListOptions options,
            final RequestOptions requestOptions) {
        List<PaymentMethod> items = CustomersPaymentMethods.itemsOfList(response);
        String next =
                CustomersPaymentMethods.nextOfList(response, items, options.after().orElse(null));
        return new CustomersPaymentMethodsListAsyncPage(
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
     * Get a customer's payment method
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PaymentMethod> retrieve(final String idOrExternalId, final String id) {
        return retrieve(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Get a customer's payment method
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PaymentMethod> retrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, id, requestOptions).sendAsync();
    }

    /**
     * Remove a customer's payment method
     *
     * <p>Detaches it at the payment provider, which can no longer charge it. When it was the
     * default, the customer's newest usable method becomes the default. A subscription it paid
     * falls back to the customer's other methods, or to dunning when none is left. Removing it
     * again is a no-op.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final String idOrExternalId, final String id) {
        return delete(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Remove a customer's payment method
     *
     * <p>Detaches it at the payment provider, which can no longer charge it. When it was the
     * default, the customer's newest usable method becomes the default. A subscription it paid
     * falls back to the customer's other methods, or to dunning when none is left. Removing it
     * again is a no-op.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return sync.exchangeDelete(idOrExternalId, id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's payment methods
         *
         * <p>The instruments the customer saved and has not removed, newest first unless <code>
         * order=asc</code>, paged by cursor. A customer adds one through checkout or the portal.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomersPaymentMethodsListAsyncPage>> list(
                final String idOrExternalId) {
            return list(
                    idOrExternalId,
                    CustomersPaymentMethodsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List a customer's payment methods
         *
         * <p>The instruments the customer saved and has not removed, newest first unless <code>
         * order=asc</code>, paged by cursor. A customer adds one through checkout or the portal.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomersPaymentMethodsListAsyncPage>> list(
                final String idOrExternalId, final CustomersPaymentMethodsListOptions options) {
            return list(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List a customer's payment methods
         *
         * <p>The instruments the customer saved and has not removed, newest first unless <code>
         * order=asc</code>, paged by cursor. A customer adds one through checkout or the portal.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomersPaymentMethodsListAsyncPage>> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return list(idOrExternalId, CustomersPaymentMethodsListOptions.none(), requestOptions);
        }

        /**
         * List a customer's payment methods
         *
         * <p>The instruments the customer saved and has not removed, newest first unless <code>
         * order=asc</code>, paged by cursor. A customer adds one through checkout or the portal.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CustomersPaymentMethodsListAsyncPage>> list(
                final String idOrExternalId,
                final CustomersPaymentMethodsListOptions options,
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
         * Get a customer's payment method
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaymentMethod>> retrieve(
                final String idOrExternalId, final String id) {
            return retrieve(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Get a customer's payment method
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaymentMethod>> retrieve(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, id, requestOptions).sendRawAsync();
        }

        /**
         * Remove a customer's payment method
         *
         * <p>Detaches it at the payment provider, which can no longer charge it. When it was the
         * default, the customer's newest usable method becomes the default. A subscription it paid
         * falls back to the customer's other methods, or to dunning when none is left. Removing it
         * again is a no-op.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String idOrExternalId, final String id) {
            return delete(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Remove a customer's payment method
         *
         * <p>Detaches it at the payment provider, which can no longer charge it. When it was the
         * default, the customer's newest usable method becomes the default. A subscription it paid
         * falls back to the customer's other methods, or to dunning when none is left. Removing it
         * again is a no-op.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return sync.exchangeDelete(idOrExternalId, id, requestOptions).sendRawAsync();
        }
    }
}
