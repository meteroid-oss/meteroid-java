// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.models.Caller;

import okhttp3.HttpUrl;

/**
 * The {@code me} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Me {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Me(MeteroidHttpClient client) {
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
     * Get the calling credentials
     *
     * <p>What the key of the request is: its tenant (environment and currency), its organization
     * and the key itself (never its secret), and the instance serving it (edition and license). A
     * first call to check a key works; a restricted key reads it too.
     *
     * @return the response body
     */
    public Caller retrieve() {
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
     * @return the response body
     */
    public Caller retrieve(final RequestOptions requestOptions) {
        return exchangeRetrieve(requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Caller> exchangeRetrieve(final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/me").build();
        return client.call("GET", url)
                .errors(com.meteroid.models.Problem.class, "400", "401", "403", "429", "500", "503")
                .options(requestOptions)
                .returning(Caller.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<Caller> retrieve() {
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
         * @return the status, headers and body
         */
        public ApiResponse<Caller> retrieve(final RequestOptions requestOptions) {
            return Me.this.exchangeRetrieve(requestOptions).sendRaw();
        }
    }
}
