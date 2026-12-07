// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateProduct;
import com.meteroid.models.Product;
import com.meteroid.models.ProductList;
import com.meteroid.models.UpdateProduct;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code products} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ProductsAsync {
    private final Products sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ProductsAsync(Products sync) {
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
     * List products
     *
     * <p>The tenant's products, newest first unless <code>order=asc</code>, paged by cursor,
     * narrowed to one <code>family</code>. Archived ones are left out unless <code>include_archived
     * </code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<ProductsListAsyncPage> list() {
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
     * @return the page, once received
     */
    public CompletableFuture<ProductsListAsyncPage> list(final ProductsListOptions options) {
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
     * @return the page, once received
     */
    public CompletableFuture<ProductsListAsyncPage> list(final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<ProductsListAsyncPage> list(
            final ProductsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private ProductsListAsyncPage pageOfList(
            ProductList response,
            final ProductsListOptions options,
            final RequestOptions requestOptions) {
        List<Product> items = Products.itemsOfList(response);
        String next = Products.nextOfList(response, items, options.after().orElse(null));
        return new ProductsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a product
     *
     * <p>In the family named (live), else the tenant's default family. It grants nothing yet: its
     * features are made with <code>POST /features</code>, then its entitlements set with <code>
     * PATCH /products/{id_or_code}</code>.
     *
     * @param createProduct the request body
     * @return the response body, once received
     */
    public CompletableFuture<Product> create(final CreateProduct createProduct) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Product> create(
            final CreateProduct createProduct, final ProductsCreateOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Product> create(
            final CreateProduct createProduct, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Product> create(
            final CreateProduct createProduct,
            final ProductsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createProduct, options, requestOptions).sendAsync();
    }

    /**
     * Get a product
     *
     * <p>By id or code, archived or not, with what it grants.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Product> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a product
     *
     * <p>By id or code, archived or not, with what it grants.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Product> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
    }

    /**
     * Update a product
     *
     * <p>A JSON merge patch; the code never changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateProduct the request body
     * @return the response body, once received
     */
    public CompletableFuture<Product> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<Product> update(
            final String idOrCode,
            final UpdateProduct updateProduct,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateProduct, requestOptions).sendAsync();
    }

    /**
     * Archive a product
     *
     * <p>Off the catalog for new charges; the charges billing it keep billing it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Product> archive(final String idOrCode) {
        return archive(idOrCode, ProductsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a product
     *
     * <p>Off the catalog for new charges; the charges billing it keep billing it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Product> archive(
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
     * @return the response body, once received
     */
    public CompletableFuture<Product> archive(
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
     * @return the response body, once received
     */
    public CompletableFuture<Product> archive(
            final String idOrCode,
            final ProductsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a product
     *
     * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Product> unarchive(final String idOrCode) {
        return unarchive(idOrCode, ProductsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a product
     *
     * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Product> unarchive(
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
     * @return the response body, once received
     */
    public CompletableFuture<Product> unarchive(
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
     * @return the response body, once received
     */
    public CompletableFuture<Product> unarchive(
            final String idOrCode,
            final ProductsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ProductsListAsyncPage>> list() {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ProductsListAsyncPage>> list(
                final ProductsListOptions options) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ProductsListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ProductsListAsyncPage>> list(
                final ProductsListOptions options, final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(response.body(), options, requestOptions)));
        }

        /**
         * Create a product
         *
         * <p>In the family named (live), else the tenant's default family. It grants nothing yet:
         * its features are made with <code>POST /features</code>, then its entitlements set with
         * <code>PATCH /products/{id_or_code}</code>.
         *
         * @param createProduct the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> create(final CreateProduct createProduct) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> create(
                final CreateProduct createProduct,
                final ProductsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createProduct, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a product
         *
         * <p>By id or code, archived or not, with what it grants.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a product
         *
         * <p>By id or code, archived or not, with what it grants.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
        }

        /**
         * Update a product
         *
         * <p>A JSON merge patch; the code never changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateProduct the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> update(
                final String idOrCode,
                final UpdateProduct updateProduct,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateProduct, requestOptions).sendRawAsync();
        }

        /**
         * Archive a product
         *
         * <p>Off the catalog for new charges; the charges billing it keep billing it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> archive(final String idOrCode) {
            return archive(idOrCode, ProductsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a product
         *
         * <p>Off the catalog for new charges; the charges billing it keep billing it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> archive(
                final String idOrCode,
                final ProductsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive a product
         *
         * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> unarchive(final String idOrCode) {
            return unarchive(idOrCode, ProductsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a product
         *
         * <p>Back on the catalog for new charges. Unarchiving a live product changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Product>> unarchive(
                final String idOrCode,
                final ProductsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
