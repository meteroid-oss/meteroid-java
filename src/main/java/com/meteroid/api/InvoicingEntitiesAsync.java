// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.InvoicingEntity;
import com.meteroid.models.InvoicingEntityList;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code invoicing_entities} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class InvoicingEntitiesAsync {
    private final InvoicingEntities sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public InvoicingEntitiesAsync(InvoicingEntities sync) {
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
     * List invoicing entities
     *
     * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
     * cursor. Read only: they are created and configured in the dashboard.
     *
     * @return the page, once received
     */
    public CompletableFuture<InvoicingEntitiesListAsyncPage> list() {
        return list(InvoicingEntitiesListOptions.none(), RequestOptions.none());
    }

    /**
     * List invoicing entities
     *
     * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
     * cursor. Read only: they are created and configured in the dashboard.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<InvoicingEntitiesListAsyncPage> list(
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
     * @return the page, once received
     */
    public CompletableFuture<InvoicingEntitiesListAsyncPage> list(
            final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<InvoicingEntitiesListAsyncPage> list(
            final InvoicingEntitiesListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private InvoicingEntitiesListAsyncPage pageOfList(
            InvoicingEntityList response,
            final InvoicingEntitiesListOptions options,
            final RequestOptions requestOptions) {
        List<InvoicingEntity> items = InvoicingEntities.itemsOfList(response);
        String next = InvoicingEntities.nextOfList(response, items, options.after().orElse(null));
        return new InvoicingEntitiesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Get an invoicing entity
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<InvoicingEntity> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get an invoicing entity
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InvoicingEntity> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<InvoicingEntitiesListAsyncPage>> list() {
            return list(InvoicingEntitiesListOptions.none(), RequestOptions.none());
        }

        /**
         * List invoicing entities
         *
         * <p>The tenant's invoicing entities, newest first unless <code>order=asc</code>, paged by
         * cursor. Read only: they are created and configured in the dashboard.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<InvoicingEntitiesListAsyncPage>> list(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<InvoicingEntitiesListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<InvoicingEntitiesListAsyncPage>> list(
                final InvoicingEntitiesListOptions options, final RequestOptions requestOptions) {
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
         * Get an invoicing entity
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvoicingEntity>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get an invoicing entity
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvoicingEntity>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }
    }
}
