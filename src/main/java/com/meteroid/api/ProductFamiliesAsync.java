// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateProductFamily;
import com.meteroid.models.ProductFamily;
import com.meteroid.models.ProductFamilyList;
import com.meteroid.models.UpdateProductFamily;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code product_families} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ProductFamiliesAsync {
    private final ProductFamilies sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ProductFamiliesAsync(ProductFamilies sync) {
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
     * List product families
     *
     * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by cursor.
     * Archived ones are left out unless <code>include_archived</code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<ProductFamiliesListAsyncPage> list() {
        return list(ProductFamiliesListOptions.none(), RequestOptions.none());
    }

    /**
     * List product families
     *
     * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by cursor.
     * Archived ones are left out unless <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<ProductFamiliesListAsyncPage> list(
            final ProductFamiliesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List product families
     *
     * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by cursor.
     * Archived ones are left out unless <code>include_archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<ProductFamiliesListAsyncPage> list(
            final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<ProductFamiliesListAsyncPage> list(
            final ProductFamiliesListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private ProductFamiliesListAsyncPage pageOfList(
            ProductFamilyList response,
            final ProductFamiliesListOptions options,
            final RequestOptions requestOptions) {
        List<ProductFamily> items = ProductFamilies.itemsOfList(response);
        String next = ProductFamilies.nextOfList(response, items, options.after().orElse(null));
        return new ProductFamiliesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a product family
     *
     * <p>A new product line, live, taking products, plans and metrics.
     *
     * @param createProductFamily the request body
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> create(final CreateProductFamily createProductFamily) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> create(
            final CreateProductFamily createProductFamily,
            final ProductFamiliesCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createProductFamily, options, requestOptions).sendAsync();
    }

    /**
     * Get a product family
     *
     * <p>By id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a product family
     *
     * <p>By id or code, archived or not.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, requestOptions).sendAsync();
    }

    /**
     * Update a product family
     *
     * <p>A JSON merge patch of its name; the code never changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateProductFamily the request body
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> update(
            final String idOrCode,
            final UpdateProductFamily updateProductFamily,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateProductFamily, requestOptions).sendAsync();
    }

    /**
     * Archive a product family
     *
     * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
     * billing, and its pricing page is still read.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> archive(final String idOrCode) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> archive(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> archive(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> archive(
            final String idOrCode,
            final ProductFamiliesArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a product family
     *
     * <p>It takes new products, plans and metrics again. Unarchiving a live family changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> unarchive(final String idOrCode) {
        return unarchive(idOrCode, ProductFamiliesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a product family
     *
     * <p>It takes new products, plans and metrics again. Unarchiving a live family changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> unarchive(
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> unarchive(
            final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ProductFamily> unarchive(
            final String idOrCode,
            final ProductFamiliesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ProductFamiliesListAsyncPage>> list() {
            return list(ProductFamiliesListOptions.none(), RequestOptions.none());
        }

        /**
         * List product families
         *
         * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ProductFamiliesListAsyncPage>> list(
                final ProductFamiliesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List product families
         *
         * <p>The tenant's product families newest first unless <code>order=asc</code>, paged by
         * cursor. Archived ones are left out unless <code>include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ProductFamiliesListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ProductFamiliesListAsyncPage>> list(
                final ProductFamiliesListOptions options, final RequestOptions requestOptions) {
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
         * Create a product family
         *
         * <p>A new product line, live, taking products, plans and metrics.
         *
         * @param createProductFamily the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> create(
                final CreateProductFamily createProductFamily) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> create(
                final CreateProductFamily createProductFamily,
                final ProductFamiliesCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createProductFamily, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a product family
         *
         * <p>By id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a product family
         *
         * <p>By id or code, archived or not.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, requestOptions).sendRawAsync();
        }

        /**
         * Update a product family
         *
         * <p>A JSON merge patch of its name; the code never changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateProductFamily the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> update(
                final String idOrCode,
                final UpdateProductFamily updateProductFamily,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateProductFamily, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Archive a product family
         *
         * <p>Off the catalog for new products, plans and metrics; what is in it keeps selling and
         * billing, and its pricing page is still read.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> archive(final String idOrCode) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> archive(
                final String idOrCode,
                final ProductFamiliesArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive a product family
         *
         * <p>It takes new products, plans and metrics again. Unarchiving a live family changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> unarchive(final String idOrCode) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ProductFamily>> unarchive(
                final String idOrCode,
                final ProductFamiliesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
