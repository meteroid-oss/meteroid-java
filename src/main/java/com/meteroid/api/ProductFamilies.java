// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateProductFamily;
import com.meteroid.models.Order;
import com.meteroid.models.ProductFamily;
import com.meteroid.models.ProductFamilyList;
import com.meteroid.models.UpdateProductFamily;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code product_families} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ProductFamilies {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ProductFamilies(MeteroidHttpClient client) {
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
     * List product families
     *
     * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by cursor.
     * Archived ones are left out unless <code>include_archived</code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public ProductFamiliesListPage list() {
        return list(ProductFamiliesListOptions.none(), RequestOptions.none());
    }

    /**
     * List product families
     *
     * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by cursor.
     * Archived ones are left out unless <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public ProductFamiliesListPage list(final ProductFamiliesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List product families
     *
     * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by cursor.
     * Archived ones are left out unless <code>include_archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ProductFamiliesListPage list(final RequestOptions requestOptions) {
        return list(ProductFamiliesListOptions.none(), requestOptions);
    }

    /**
     * List product families
     *
     * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by cursor.
     * Archived ones are left out unless <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ProductFamiliesListPage list(
            final ProductFamiliesListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<ProductFamilyList> exchangeList(
            final ProductFamiliesListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/product-families");
        Boolean value1 = options.includeArchived().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value1));
        }
        Integer value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.after().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("after", value3);
        }
        Order value4 = options.order().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value4));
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
                .returning(ProductFamilyList.class);
    }

    private ProductFamiliesListPage pageOfList(
            ProductFamilyList response,
            final ProductFamiliesListOptions options,
            final RequestOptions requestOptions) {
        List<ProductFamily> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new ProductFamiliesListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<ProductFamily> itemsOfList(ProductFamilyList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            ProductFamilyList response, List<ProductFamily> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a product family
     *
     * <p>A new product line, live, taking products, plans and metrics.
     *
     * @param createProductFamily the request body
     * @return the response body
     */
    public ProductFamily create(final CreateProductFamily createProductFamily) {
        return create(
                createProductFamily, ProductFamiliesCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a product family
     *
     * <p>A new product line, live, taking products, plans and metrics.
     *
     * @param createProductFamily the request body
     * @param options the optional parameters
     * @return the response body
     */
    public ProductFamily create(
            final CreateProductFamily createProductFamily,
            final ProductFamiliesCreateOptions options) {
        return create(createProductFamily, options, RequestOptions.none());
    }

    /**
     * Create a product family
     *
     * <p>A new product line, live, taking products, plans and metrics.
     *
     * @param createProductFamily the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductFamily create(
            final CreateProductFamily createProductFamily, final RequestOptions requestOptions) {
        return create(createProductFamily, ProductFamiliesCreateOptions.none(), requestOptions);
    }

    /**
     * Create a product family
     *
     * <p>A new product line, live, taking products, plans and metrics.
     *
     * @param createProductFamily the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductFamily create(
            final CreateProductFamily createProductFamily,
            final ProductFamiliesCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createProductFamily, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ProductFamily> exchangeCreate(
            final CreateProductFamily createProductFamily,
            final ProductFamiliesCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createProductFamily, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/product-families").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createProductFamily)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ProductFamily.class);
    }

    /**
     * Get a product family
     *
     * <p>By id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public ProductFamily retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a product family
     *
     * <p>By id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductFamily retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ProductFamily> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/product-families")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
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
                .returning(ProductFamily.class);
    }

    /**
     * Update a product family
     *
     * <p>A JSON merge patch of its name; the code never changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateProductFamily the request body
     * @return the response body
     */
    public ProductFamily update(
            final String idOrCode, final UpdateProductFamily updateProductFamily) {
        return update(idOrCode, updateProductFamily, RequestOptions.none());
    }

    /**
     * Update a product family
     *
     * <p>A JSON merge patch of its name; the code never changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateProductFamily the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductFamily update(
            final String idOrCode,
            final UpdateProductFamily updateProductFamily,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateProductFamily, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ProductFamily> exchangeUpdate(
            final String idOrCode,
            final UpdateProductFamily updateProductFamily,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateProductFamily, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/product-families")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateProductFamily)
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
                .returning(ProductFamily.class);
    }

    /**
     * Archive a product family
     *
     * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
     * billing, and its pricing page is still read.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public ProductFamily archive(final String idOrCode) {
        return archive(idOrCode, ProductFamiliesArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a product family
     *
     * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
     * billing, and its pricing page is still read.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ProductFamily archive(
            final String idOrCode, final ProductFamiliesArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a product family
     *
     * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
     * billing, and its pricing page is still read.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductFamily archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, ProductFamiliesArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a product family
     *
     * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
     * billing, and its pricing page is still read.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductFamily archive(
            final String idOrCode,
            final ProductFamiliesArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ProductFamily> exchangeArchive(
            final String idOrCode,
            final ProductFamiliesArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/product-families")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("archive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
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
                .returning(ProductFamily.class);
    }

    /**
     * Unarchive a product family
     *
     * <p>It takes new products, plans and metrics again. Unarchiving a live family changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public ProductFamily unarchive(final String idOrCode) {
        return unarchive(idOrCode, ProductFamiliesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a product family
     *
     * <p>It takes new products, plans and metrics again. Unarchiving a live family changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ProductFamily unarchive(
            final String idOrCode, final ProductFamiliesUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a product family
     *
     * <p>It takes new products, plans and metrics again. Unarchiving a live family changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductFamily unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, ProductFamiliesUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a product family
     *
     * <p>It takes new products, plans and metrics again. Unarchiving a live family changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ProductFamily unarchive(
            final String idOrCode,
            final ProductFamiliesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ProductFamily> exchangeUnarchive(
            final String idOrCode,
            final ProductFamiliesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/product-families")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("unarchive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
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
                .returning(ProductFamily.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List product families
         *
         * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @return the status, headers and page
         */
        public ApiResponse<ProductFamiliesListPage> list() {
            return list(ProductFamiliesListOptions.none(), RequestOptions.none());
        }

        /**
         * List product families
         *
         * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<ProductFamiliesListPage> list(final ProductFamiliesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List product families
         *
         * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ProductFamiliesListPage> list(final RequestOptions requestOptions) {
            return list(ProductFamiliesListOptions.none(), requestOptions);
        }

        /**
         * List product families
         *
         * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ProductFamiliesListPage> list(
                final ProductFamiliesListOptions options, final RequestOptions requestOptions) {
            ApiResponse<ProductFamilyList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a product family
         *
         * <p>A new product line, live, taking products, plans and metrics.
         *
         * @param createProductFamily the request body
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> create(final CreateProductFamily createProductFamily) {
            return create(
                    createProductFamily,
                    ProductFamiliesCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a product family
         *
         * <p>A new product line, live, taking products, plans and metrics.
         *
         * @param createProductFamily the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> create(
                final CreateProductFamily createProductFamily,
                final ProductFamiliesCreateOptions options) {
            return create(createProductFamily, options, RequestOptions.none());
        }

        /**
         * Create a product family
         *
         * <p>A new product line, live, taking products, plans and metrics.
         *
         * @param createProductFamily the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> create(
                final CreateProductFamily createProductFamily,
                final RequestOptions requestOptions) {
            return create(createProductFamily, ProductFamiliesCreateOptions.none(), requestOptions);
        }

        /**
         * Create a product family
         *
         * <p>A new product line, live, taking products, plans and metrics.
         *
         * @param createProductFamily the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> create(
                final CreateProductFamily createProductFamily,
                final ProductFamiliesCreateOptions options,
                final RequestOptions requestOptions) {
            return ProductFamilies.this
                    .exchangeCreate(createProductFamily, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a product family
         *
         * <p>By id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a product family
         *
         * <p>By id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return ProductFamilies.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update a product family
         *
         * <p>A JSON merge patch of its name; the code never changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateProductFamily the request body
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> update(
                final String idOrCode, final UpdateProductFamily updateProductFamily) {
            return update(idOrCode, updateProductFamily, RequestOptions.none());
        }

        /**
         * Update a product family
         *
         * <p>A JSON merge patch of its name; the code never changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateProductFamily the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> update(
                final String idOrCode,
                final UpdateProductFamily updateProductFamily,
                final RequestOptions requestOptions) {
            return ProductFamilies.this
                    .exchangeUpdate(idOrCode, updateProductFamily, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a product family
         *
         * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
         * billing, and its pricing page is still read.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> archive(final String idOrCode) {
            return archive(idOrCode, ProductFamiliesArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a product family
         *
         * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
         * billing, and its pricing page is still read.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> archive(
                final String idOrCode, final ProductFamiliesArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a product family
         *
         * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
         * billing, and its pricing page is still read.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, ProductFamiliesArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a product family
         *
         * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
         * billing, and its pricing page is still read.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> archive(
                final String idOrCode,
                final ProductFamiliesArchiveOptions options,
                final RequestOptions requestOptions) {
            return ProductFamilies.this
                    .exchangeArchive(idOrCode, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Unarchive a product family
         *
         * <p>It takes new products, plans and metrics again. Unarchiving a live family changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> unarchive(final String idOrCode) {
            return unarchive(
                    idOrCode, ProductFamiliesUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a product family
         *
         * <p>It takes new products, plans and metrics again. Unarchiving a live family changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> unarchive(
                final String idOrCode, final ProductFamiliesUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a product family
         *
         * <p>It takes new products, plans and metrics again. Unarchiving a live family changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, ProductFamiliesUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a product family
         *
         * <p>It takes new products, plans and metrics again. Unarchiving a live family changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ProductFamily> unarchive(
                final String idOrCode,
                final ProductFamiliesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return ProductFamilies.this
                    .exchangeUnarchive(idOrCode, options, requestOptions)
                    .sendRaw();
        }
    }
}
