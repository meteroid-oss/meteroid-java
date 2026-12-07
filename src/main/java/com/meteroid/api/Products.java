// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateProduct;
import com.meteroid.models.Order;
import com.meteroid.models.Product;
import com.meteroid.models.ProductList;
import com.meteroid.models.UpdateProduct;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code products} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Products {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Products(MeteroidHttpClient client) {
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
     * List products
     *
     * <p>The tenant's products, newest first unless <code>order=asc</code>, paged by cursor,
     * narrowed to one <code>family</code>. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public ProductsListPage list() {
        return list(ProductsListOptions.none(), RequestOptions.none());
    }

    /**
     * List products
     *
     * <p>The tenant's products, newest first unless <code>order=asc</code>, paged by cursor,
     * narrowed to one <code>family</code>. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public ProductsListPage list(final ProductsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List products
     *
     * <p>The tenant's products, newest first unless <code>order=asc</code>, paged by cursor,
     * narrowed to one <code>family</code>. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ProductsListPage list(final RequestOptions requestOptions) {
        return list(ProductsListOptions.none(), requestOptions);
    }

    /**
     * List products
     *
     * <p>The tenant's products, newest first unless <code>order=asc</code>, paged by cursor,
     * narrowed to one <code>family</code>. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ProductsListPage list(
            final ProductsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<ProductList> exchangeList(
            final ProductsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/products");
        String value1 = options.family().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("family", value1);
        }
        Boolean value2 = options.includeArchived().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value2));
        }
        Integer value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        String value4 = options.after().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("after", value4);
        }
        Order value5 = options.order().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value5));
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
                .returning(ProductList.class);
    }

    private ProductsListPage pageOfList(
            ProductList response,
            final ProductsListOptions options,
            final RequestOptions requestOptions) {
        List<Product> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new ProductsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Product> itemsOfList(ProductList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(ProductList response, List<Product> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a product
     *
     * <p>In the family named (live), else the tenant's default family. It grants nothing yet: its
     * features are made with <code>POST /features</code>, then its entitlements set with <code>
     * PATCH /products/{id_or_code}</code>.
     *
     * @param createProduct the request body
     * @return the response body
     */
    public Product create(final CreateProduct createProduct) {
        return create(createProduct, ProductsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a product
     *
     * <p>In the family named (live), else the tenant's default family. It grants nothing yet: its
     * features are made with <code>POST /features</code>, then its entitlements set with <code>
     * PATCH /products/{id_or_code}</code>.
     *
     * @param createProduct the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Product create(final CreateProduct createProduct, final ProductsCreateOptions options) {
        return create(createProduct, options, RequestOptions.none());
    }

    /**
     * Create a product
     *
     * <p>In the family named (live), else the tenant's default family. It grants nothing yet: its
     * features are made with <code>POST /features</code>, then its entitlements set with <code>
     * PATCH /products/{id_or_code}</code>.
     *
     * @param createProduct the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Product create(final CreateProduct createProduct, final RequestOptions requestOptions) {
        return create(createProduct, ProductsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a product
     *
     * <p>In the family named (live), else the tenant's default family. It grants nothing yet: its
     * features are made with <code>POST /features</code>, then its entitlements set with <code>
     * PATCH /products/{id_or_code}</code>.
     *
     * @param createProduct the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Product create(
            final CreateProduct createProduct,
            final ProductsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createProduct, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Product> exchangeCreate(
            final CreateProduct createProduct,
            final ProductsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createProduct, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/products").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createProduct)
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
                .returning(Product.class);
    }

    /**
     * Get a product
     *
     * <p>By id or code, archived or not, with what it grants.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Product retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a product
     *
     * <p>By id or code, archived or not, with what it grants.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Product retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Product> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/products")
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
                .returning(Product.class);
    }

    /**
     * Update a product
     *
     * <p>A JSON merge patch; the code never changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateProduct the request body
     * @return the response body
     */
    public Product update(final String idOrCode, final UpdateProduct updateProduct) {
        return update(idOrCode, updateProduct, RequestOptions.none());
    }

    /**
     * Update a product
     *
     * <p>A JSON merge patch; the code never changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateProduct the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Product update(
            final String idOrCode,
            final UpdateProduct updateProduct,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateProduct, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Product> exchangeUpdate(
            final String idOrCode,
            final UpdateProduct updateProduct,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateProduct, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/products")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateProduct)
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
                .returning(Product.class);
    }

    /**
     * Archive a product
     *
     * <p>Off the catalog for new charges; the charges billing it keep billing it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Product archive(final String idOrCode) {
        return archive(idOrCode, ProductsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a product
     *
     * <p>Off the catalog for new charges; the charges billing it keep billing it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Product archive(final String idOrCode, final ProductsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a product
     *
     * <p>Off the catalog for new charges; the charges billing it keep billing it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Product archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, ProductsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a product
     *
     * <p>Off the catalog for new charges; the charges billing it keep billing it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Product archive(
            final String idOrCode,
            final ProductsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Product> exchangeArchive(
            final String idOrCode,
            final ProductsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/products")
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
                .returning(Product.class);
    }

    /**
     * Unarchive a product
     *
     * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Product unarchive(final String idOrCode) {
        return unarchive(idOrCode, ProductsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a product
     *
     * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Product unarchive(final String idOrCode, final ProductsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a product
     *
     * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Product unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, ProductsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a product
     *
     * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Product unarchive(
            final String idOrCode,
            final ProductsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Product> exchangeUnarchive(
            final String idOrCode,
            final ProductsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/products")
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
                .returning(Product.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List products
         *
         * <p>The tenant's products, newest first unless <code>order=asc</code>, paged by cursor,
         * narrowed to one <code>family</code>. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @return the status, headers and page
         */
        public ApiResponse<ProductsListPage> list() {
            return list(ProductsListOptions.none(), RequestOptions.none());
        }

        /**
         * List products
         *
         * <p>The tenant's products, newest first unless <code>order=asc</code>, paged by cursor,
         * narrowed to one <code>family</code>. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<ProductsListPage> list(final ProductsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List products
         *
         * <p>The tenant's products, newest first unless <code>order=asc</code>, paged by cursor,
         * narrowed to one <code>family</code>. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ProductsListPage> list(final RequestOptions requestOptions) {
            return list(ProductsListOptions.none(), requestOptions);
        }

        /**
         * List products
         *
         * <p>The tenant's products, newest first unless <code>order=asc</code>, paged by cursor,
         * narrowed to one <code>family</code>. Archived ones are left out unless <code>
         * include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ProductsListPage> list(
                final ProductsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<ProductList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a product
         *
         * <p>In the family named (live), else the tenant's default family. It grants nothing yet:
         * its features are made with <code>POST /features</code>, then its entitlements set with
         * <code>PATCH /products/{id_or_code}</code>.
         *
         * @param createProduct the request body
         * @return the status, headers and body
         */
        public ApiResponse<Product> create(final CreateProduct createProduct) {
            return create(createProduct, ProductsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a product
         *
         * <p>In the family named (live), else the tenant's default family. It grants nothing yet:
         * its features are made with <code>POST /features</code>, then its entitlements set with
         * <code>PATCH /products/{id_or_code}</code>.
         *
         * @param createProduct the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Product> create(
                final CreateProduct createProduct, final ProductsCreateOptions options) {
            return create(createProduct, options, RequestOptions.none());
        }

        /**
         * Create a product
         *
         * <p>In the family named (live), else the tenant's default family. It grants nothing yet:
         * its features are made with <code>POST /features</code>, then its entitlements set with
         * <code>PATCH /products/{id_or_code}</code>.
         *
         * @param createProduct the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Product> create(
                final CreateProduct createProduct, final RequestOptions requestOptions) {
            return create(createProduct, ProductsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a product
         *
         * <p>In the family named (live), else the tenant's default family. It grants nothing yet:
         * its features are made with <code>POST /features</code>, then its entitlements set with
         * <code>PATCH /products/{id_or_code}</code>.
         *
         * @param createProduct the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Product> create(
                final CreateProduct createProduct,
                final ProductsCreateOptions options,
                final RequestOptions requestOptions) {
            return Products.this.exchangeCreate(createProduct, options, requestOptions).sendRaw();
        }

        /**
         * Get a product
         *
         * <p>By id or code, archived or not, with what it grants.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Product> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a product
         *
         * <p>By id or code, archived or not, with what it grants.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Product> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return Products.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update a product
         *
         * <p>A JSON merge patch; the code never changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateProduct the request body
         * @return the status, headers and body
         */
        public ApiResponse<Product> update(
                final String idOrCode, final UpdateProduct updateProduct) {
            return update(idOrCode, updateProduct, RequestOptions.none());
        }

        /**
         * Update a product
         *
         * <p>A JSON merge patch; the code never changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateProduct the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Product> update(
                final String idOrCode,
                final UpdateProduct updateProduct,
                final RequestOptions requestOptions) {
            return Products.this.exchangeUpdate(idOrCode, updateProduct, requestOptions).sendRaw();
        }

        /**
         * Archive a product
         *
         * <p>Off the catalog for new charges; the charges billing it keep billing it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Product> archive(final String idOrCode) {
            return archive(idOrCode, ProductsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a product
         *
         * <p>Off the catalog for new charges; the charges billing it keep billing it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Product> archive(
                final String idOrCode, final ProductsArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a product
         *
         * <p>Off the catalog for new charges; the charges billing it keep billing it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Product> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, ProductsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a product
         *
         * <p>Off the catalog for new charges; the charges billing it keep billing it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Product> archive(
                final String idOrCode,
                final ProductsArchiveOptions options,
                final RequestOptions requestOptions) {
            return Products.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Unarchive a product
         *
         * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Product> unarchive(final String idOrCode) {
            return unarchive(idOrCode, ProductsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a product
         *
         * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Product> unarchive(
                final String idOrCode, final ProductsUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a product
         *
         * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Product> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, ProductsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a product
         *
         * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Product> unarchive(
                final String idOrCode,
                final ProductsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return Products.this.exchangeUnarchive(idOrCode, options, requestOptions).sendRaw();
        }
    }
}
