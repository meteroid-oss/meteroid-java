// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.Order;
import com.meteroid.models.PaymentMethod;
import com.meteroid.models.PaymentMethodList;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code customers.payment_methods} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class CustomersPaymentMethods {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CustomersPaymentMethods(MeteroidHttpClient client) {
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
     * List a customer's payment methods
     *
     * <p>The instruments the customer saved and has not removed, newest first unless <code>
     * order=asc</code>, paged by cursor. A customer adds one through checkout or the portal.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomersPaymentMethodsListPage list(final String idOrExternalId) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomersPaymentMethodsListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomersPaymentMethodsListPage list(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomersPaymentMethodsListPage list(
            final String idOrExternalId,
            final CustomersPaymentMethodsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(idOrExternalId, options, requestOptions).send(),
                idOrExternalId,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<PaymentMethodList> exchangeList(
            final String idOrExternalId,
            final CustomersPaymentMethodsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("payment-methods");
        Integer value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        String value2 = options.after().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("after", value2);
        }
        Order value3 = options.order().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value3));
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
                .returning(PaymentMethodList.class);
    }

    private CustomersPaymentMethodsListPage pageOfList(
            PaymentMethodList response,
            final String idOrExternalId,
            final CustomersPaymentMethodsListOptions options,
            final RequestOptions requestOptions) {
        List<PaymentMethod> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new CustomersPaymentMethodsListPage(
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

    static List<PaymentMethod> itemsOfList(PaymentMethodList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            PaymentMethodList response, List<PaymentMethod> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Get a customer's payment method
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public PaymentMethod retrieve(final String idOrExternalId, final String id) {
        return retrieve(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Get a customer's payment method
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PaymentMethod retrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<PaymentMethod> exchangeRetrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("payment-methods")
                        .addPathSegment(Utils.pathSegment("id", id))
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
                .returning(PaymentMethod.class);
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
     */
    public void delete(final String idOrExternalId, final String id) {
        delete(idOrExternalId, id, RequestOptions.none());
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
     */
    public void delete(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        exchangeDelete(idOrExternalId, id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Void> exchangeDelete(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("payment-methods")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("DELETE", url)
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
                .returningNothing();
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
         * @return the status, headers and page
         */
        public ApiResponse<CustomersPaymentMethodsListPage> list(final String idOrExternalId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<CustomersPaymentMethodsListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<CustomersPaymentMethodsListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<CustomersPaymentMethodsListPage> list(
                final String idOrExternalId,
                final CustomersPaymentMethodsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<PaymentMethodList> response =
                    exchangeList(idOrExternalId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), idOrExternalId, options, requestOptions));
        }

        /**
         * Get a customer's payment method
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PaymentMethod> retrieve(final String idOrExternalId, final String id) {
            return retrieve(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Get a customer's payment method
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PaymentMethod> retrieve(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return CustomersPaymentMethods.this
                    .exchangeRetrieve(idOrExternalId, id, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final String idOrExternalId, final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return CustomersPaymentMethods.this
                    .exchangeDelete(idOrExternalId, id, requestOptions)
                    .sendRaw();
        }
    }
}
