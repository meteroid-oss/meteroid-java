// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.Caller;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code me} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class MeAsync {
    private final Me sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MeAsync(Me sync) {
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
     * Get the calling credentials
     *
     * <p>What the key of the request is: its tenant (environment and currency), its organization
     * and the key itself (never its secret), and the instance serving it (edition and license). A
     * first call to check a key works; a restricted key reads it too.
     *
     * @return the response body, once received
     */
    public CompletableFuture<Caller> retrieve() {
        return retrieve(RequestOptions.none());
    }

    /**
     * Get the calling credentials
     *
     * <p>What the key of the request is: its tenant (environment and currency), its organization
     * and the key itself (never its secret), and the instance serving it (edition and license). A
     * first call to check a key works; a restricted key reads it too.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Caller> retrieve(final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get the calling credentials
         *
         * <p>What the key of the request is: its tenant (environment and currency), its
         * organization and the key itself (never its secret), and the instance serving it (edition
         * and license). A first call to check a key works; a restricted key reads it too.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Caller>> retrieve() {
            return retrieve(RequestOptions.none());
        }

        /**
         * Get the calling credentials
         *
         * <p>What the key of the request is: its tenant (environment and currency), its
         * organization and the key itself (never its secret), and the instance serving it (edition
         * and license). A first call to check a key works; a restricted key reads it too.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Caller>> retrieve(
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(requestOptions).sendRawAsync();
        }
    }
}
