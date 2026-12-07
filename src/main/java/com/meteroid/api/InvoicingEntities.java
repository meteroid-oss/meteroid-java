// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.InvoicingEntity;
import com.meteroid.models.InvoicingEntityList;
import com.meteroid.models.Order;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code invoicing_entities} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class InvoicingEntities {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public InvoicingEntities(MeteroidHttpClient client) {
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
     * List invoicing entities
     *
     * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
     * cursor. Read only: they are created and configured in the dashboard.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public InvoicingEntitiesListPage list() {
        return list(InvoicingEntitiesListOptions.none(), RequestOptions.none());
    }

    /**
     * List invoicing entities
     *
     * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
     * cursor. Read only: they are created and configured in the dashboard.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public InvoicingEntitiesListPage list(final InvoicingEntitiesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List invoicing entities
     *
     * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
     * cursor. Read only: they are created and configured in the dashboard.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public InvoicingEntitiesListPage list(final RequestOptions requestOptions) {
        return list(InvoicingEntitiesListOptions.none(), requestOptions);
    }

    /**
     * List invoicing entities
     *
     * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
     * cursor. Read only: they are created and configured in the dashboard.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public InvoicingEntitiesListPage list(
            final InvoicingEntitiesListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<InvoicingEntityList> exchangeList(
            final InvoicingEntitiesListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/invoicing-entities");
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
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(InvoicingEntityList.class);
    }

    private InvoicingEntitiesListPage pageOfList(
            InvoicingEntityList response,
            final InvoicingEntitiesListOptions options,
            final RequestOptions requestOptions) {
        List<InvoicingEntity> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new InvoicingEntitiesListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<InvoicingEntity> itemsOfList(InvoicingEntityList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            InvoicingEntityList response, List<InvoicingEntity> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Get an invoicing entity
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public InvoicingEntity retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get an invoicing entity
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public InvoicingEntity retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<InvoicingEntity> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoicing-entities")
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
                .returning(InvoicingEntity.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List invoicing entities
         *
         * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
         * cursor. Read only: they are created and configured in the dashboard.
         *
         * @return the status, headers and page
         */
        public ApiResponse<InvoicingEntitiesListPage> list() {
            return list(InvoicingEntitiesListOptions.none(), RequestOptions.none());
        }

        /**
         * List invoicing entities
         *
         * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
         * cursor. Read only: they are created and configured in the dashboard.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<InvoicingEntitiesListPage> list(
                final InvoicingEntitiesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List invoicing entities
         *
         * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
         * cursor. Read only: they are created and configured in the dashboard.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<InvoicingEntitiesListPage> list(final RequestOptions requestOptions) {
            return list(InvoicingEntitiesListOptions.none(), requestOptions);
        }

        /**
         * List invoicing entities
         *
         * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
         * cursor. Read only: they are created and configured in the dashboard.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<InvoicingEntitiesListPage> list(
                final InvoicingEntitiesListOptions options, final RequestOptions requestOptions) {
            ApiResponse<InvoicingEntityList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Get an invoicing entity
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<InvoicingEntity> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get an invoicing entity
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<InvoicingEntity> retrieve(
                final String id, final RequestOptions requestOptions) {
            return InvoicingEntities.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }
    }
}
