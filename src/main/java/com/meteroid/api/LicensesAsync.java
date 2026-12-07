// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.ActivationCode;
import com.meteroid.models.CreateLicense;
import com.meteroid.models.IssuedLicenseResponse;
import com.meteroid.models.License;
import com.meteroid.models.LicenseList;
import com.meteroid.models.OfflineLicense;
import com.meteroid.models.RevokeLicense;
import com.meteroid.models.SignOfflineLicense;
import com.meteroid.models.SigningKeys;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code licenses} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class LicensesAsync {
    private final Licenses sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public LicensesAsync(Licenses sync) {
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
     * List licenses
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, paged in SQL. Revoked licenses are left out
     * unless asked.
     *
     * @return the page, once received
     */
    public CompletableFuture<LicensesListAsyncPage> list() {
        return list(LicensesListOptions.none(), RequestOptions.none());
    }

    /**
     * List licenses
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, paged in SQL. Revoked licenses are left out
     * unless asked.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<LicensesListAsyncPage> list(final LicensesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List licenses
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, paged in SQL. Revoked licenses are left out
     * unless asked.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<LicensesListAsyncPage> list(final RequestOptions requestOptions) {
        return list(LicensesListOptions.none(), requestOptions);
    }

    /**
     * List licenses
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, paged in SQL. Revoked licenses are left out
     * unless asked.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<LicensesListAsyncPage> list(
            final LicensesListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private LicensesListAsyncPage pageOfList(
            LicenseList response,
            final LicensesListOptions options,
            final RequestOptions requestOptions) {
        List<License> items = Licenses.itemsOfList(response);
        String next = Licenses.nextOfList(response, items, options.after().orElse(null));
        return new LicensesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Issue a license
     *
     * <p>Plan feature.
     *
     * <p>To a customer, tied to one of its subscriptions or not. Online, it is pending until the
     * installation activates it with the answered code; offline, it is answered signed; ephemeral,
     * its reusable code is answered. The code or the signed license is answered this once: a retry
     * under the same <code>Idempotency-Key</code> issues no other license and answers neither.
     *
     * @param createLicense the request body
     * @return the response body, once received
     */
    public CompletableFuture<IssuedLicenseResponse> create(final CreateLicense createLicense) {
        return create(createLicense, LicensesCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Issue a license
     *
     * <p>Plan feature.
     *
     * <p>To a customer, tied to one of its subscriptions or not. Online, it is pending until the
     * installation activates it with the answered code; offline, it is answered signed; ephemeral,
     * its reusable code is answered. The code or the signed license is answered this once: a retry
     * under the same <code>Idempotency-Key</code> issues no other license and answers neither.
     *
     * @param createLicense the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<IssuedLicenseResponse> create(
            final CreateLicense createLicense, final LicensesCreateOptions options) {
        return create(createLicense, options, RequestOptions.none());
    }

    /**
     * Issue a license
     *
     * <p>Plan feature.
     *
     * <p>To a customer, tied to one of its subscriptions or not. Online, it is pending until the
     * installation activates it with the answered code; offline, it is answered signed; ephemeral,
     * its reusable code is answered. The code or the signed license is answered this once: a retry
     * under the same <code>Idempotency-Key</code> issues no other license and answers neither.
     *
     * @param createLicense the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IssuedLicenseResponse> create(
            final CreateLicense createLicense, final RequestOptions requestOptions) {
        return create(createLicense, LicensesCreateOptions.none(), requestOptions);
    }

    /**
     * Issue a license
     *
     * <p>Plan feature.
     *
     * <p>To a customer, tied to one of its subscriptions or not. Online, it is pending until the
     * installation activates it with the answered code; offline, it is answered signed; ephemeral,
     * its reusable code is answered. The code or the signed license is answered this once: a retry
     * under the same <code>Idempotency-Key</code> issues no other license and answers neither.
     *
     * @param createLicense the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IssuedLicenseResponse> create(
            final CreateLicense createLicense,
            final LicensesCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createLicense, options, requestOptions).sendAsync();
    }

    /**
     * Get a license
     *
     * <p>Plan feature.
     *
     * <p>By id, revoked ones included, without its activation code: read it with <code>GET
     * …/activation-code</code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<License> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a license
     *
     * <p>Plan feature.
     *
     * <p>By id, revoked ones included, without its activation code: read it with <code>GET
     * …/activation-code</code>.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<License> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * Get a license's activation code
     *
     * <p>Plan feature.
     *
     * <p>Until the license is activated or revoked; an ephemeral license's, until it is revoked.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ActivationCode> retrieveActivationCode(final String id) {
        return retrieveActivationCode(id, RequestOptions.none());
    }

    /**
     * Get a license's activation code
     *
     * <p>Plan feature.
     *
     * <p>Until the license is activated or revoked; an ephemeral license's, until it is revoked.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ActivationCode> retrieveActivationCode(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveActivationCode(id, requestOptions).sendAsync();
    }

    /**
     * Sign an offline license
     *
     * <p>Plan feature.
     *
     * <p>A long-lived license for an air-gapped installation, signed from an existing license (to
     * renew an offline license before it expires, say). Given an installation id, the license is
     * bound to it; a license bound already is signed for its installation only. Answered this once:
     * a retry under the same <code>Idempotency-Key</code> answers no signed license; sign another.
     *
     * @param id the {@code id} path parameter
     * @param signOfflineLicense the request body
     * @return the response body, once received
     */
    public CompletableFuture<OfflineLicense> signOffline(
            final String id, final SignOfflineLicense signOfflineLicense) {
        return signOffline(
                id, signOfflineLicense, LicensesSignOfflineOptions.none(), RequestOptions.none());
    }

    /**
     * Sign an offline license
     *
     * <p>Plan feature.
     *
     * <p>A long-lived license for an air-gapped installation, signed from an existing license (to
     * renew an offline license before it expires, say). Given an installation id, the license is
     * bound to it; a license bound already is signed for its installation only. Answered this once:
     * a retry under the same <code>Idempotency-Key</code> answers no signed license; sign another.
     *
     * @param id the {@code id} path parameter
     * @param signOfflineLicense the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<OfflineLicense> signOffline(
            final String id,
            final SignOfflineLicense signOfflineLicense,
            final LicensesSignOfflineOptions options) {
        return signOffline(id, signOfflineLicense, options, RequestOptions.none());
    }

    /**
     * Sign an offline license
     *
     * <p>Plan feature.
     *
     * <p>A long-lived license for an air-gapped installation, signed from an existing license (to
     * renew an offline license before it expires, say). Given an installation id, the license is
     * bound to it; a license bound already is signed for its installation only. Answered this once:
     * a retry under the same <code>Idempotency-Key</code> answers no signed license; sign another.
     *
     * @param id the {@code id} path parameter
     * @param signOfflineLicense the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OfflineLicense> signOffline(
            final String id,
            final SignOfflineLicense signOfflineLicense,
            final RequestOptions requestOptions) {
        return signOffline(
                id, signOfflineLicense, LicensesSignOfflineOptions.none(), requestOptions);
    }

    /**
     * Sign an offline license
     *
     * <p>Plan feature.
     *
     * <p>A long-lived license for an air-gapped installation, signed from an existing license (to
     * renew an offline license before it expires, say). Given an installation id, the license is
     * bound to it; a license bound already is signed for its installation only. Answered this once:
     * a retry under the same <code>Idempotency-Key</code> answers no signed license; sign another.
     *
     * @param id the {@code id} path parameter
     * @param signOfflineLicense the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OfflineLicense> signOffline(
            final String id,
            final SignOfflineLicense signOfflineLicense,
            final LicensesSignOfflineOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeSignOffline(id, signOfflineLicense, options, requestOptions)
                .sendAsync();
    }

    /**
     * Revoke a license
     *
     * <p>Plan feature.
     *
     * <p>It is not renewed again; with <code>immediately</code>, the installation drops it on its
     * next refresh. Revoking a revoked license changes nothing, but to stop at once one left to run
     * out. The body is optional.
     *
     * @param id the {@code id} path parameter
     * @param revokeLicense the request body
     * @return the response body, once received
     */
    public CompletableFuture<License> revoke(final String id, final RevokeLicense revokeLicense) {
        return revoke(id, revokeLicense, LicensesRevokeOptions.none(), RequestOptions.none());
    }

    /**
     * Revoke a license
     *
     * <p>Plan feature.
     *
     * <p>It is not renewed again; with <code>immediately</code>, the installation drops it on its
     * next refresh. Revoking a revoked license changes nothing, but to stop at once one left to run
     * out. The body is optional.
     *
     * @param id the {@code id} path parameter
     * @param revokeLicense the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<License> revoke(
            final String id,
            final RevokeLicense revokeLicense,
            final LicensesRevokeOptions options) {
        return revoke(id, revokeLicense, options, RequestOptions.none());
    }

    /**
     * Revoke a license
     *
     * <p>Plan feature.
     *
     * <p>It is not renewed again; with <code>immediately</code>, the installation drops it on its
     * next refresh. Revoking a revoked license changes nothing, but to stop at once one left to run
     * out. The body is optional.
     *
     * @param id the {@code id} path parameter
     * @param revokeLicense the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<License> revoke(
            final String id,
            final RevokeLicense revokeLicense,
            final RequestOptions requestOptions) {
        return revoke(id, revokeLicense, LicensesRevokeOptions.none(), requestOptions);
    }

    /**
     * Revoke a license
     *
     * <p>Plan feature.
     *
     * <p>It is not renewed again; with <code>immediately</code>, the installation drops it on its
     * next refresh. Revoking a revoked license changes nothing, but to stop at once one left to run
     * out. The body is optional.
     *
     * @param id the {@code id} path parameter
     * @param revokeLicense the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<License> revoke(
            final String id,
            final RevokeLicense revokeLicense,
            final LicensesRevokeOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRevoke(id, revokeLicense, options, requestOptions).sendAsync();
    }

    /**
     * Get the licensing signing keys
     *
     * <p>Plan feature.
     *
     * <p>The keys licenses are signed with, and the public endpoints installations talk to.
     *
     * @return the response body, once received
     */
    public CompletableFuture<SigningKeys> listSigningKeys() {
        return listSigningKeys(RequestOptions.none());
    }

    /**
     * Get the licensing signing keys
     *
     * <p>Plan feature.
     *
     * <p>The keys licenses are signed with, and the public endpoints installations talk to.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SigningKeys> listSigningKeys(final RequestOptions requestOptions) {
        return sync.exchangeListSigningKeys(requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List licenses
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, paged in SQL. Revoked licenses are left
         * out unless asked.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<LicensesListAsyncPage>> list() {
            return list(LicensesListOptions.none(), RequestOptions.none());
        }

        /**
         * List licenses
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, paged in SQL. Revoked licenses are left
         * out unless asked.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<LicensesListAsyncPage>> list(
                final LicensesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List licenses
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, paged in SQL. Revoked licenses are left
         * out unless asked.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<LicensesListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(LicensesListOptions.none(), requestOptions);
        }

        /**
         * List licenses
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, paged in SQL. Revoked licenses are left
         * out unless asked.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<LicensesListAsyncPage>> list(
                final LicensesListOptions options, final RequestOptions requestOptions) {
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
         * Issue a license
         *
         * <p>Plan feature.
         *
         * <p>To a customer, tied to one of its subscriptions or not. Online, it is pending until
         * the installation activates it with the answered code; offline, it is answered signed;
         * ephemeral, its reusable code is answered. The code or the signed license is answered this
         * once: a retry under the same <code>Idempotency-Key</code> issues no other license and
         * answers neither.
         *
         * @param createLicense the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedLicenseResponse>> create(
                final CreateLicense createLicense) {
            return create(createLicense, LicensesCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Issue a license
         *
         * <p>Plan feature.
         *
         * <p>To a customer, tied to one of its subscriptions or not. Online, it is pending until
         * the installation activates it with the answered code; offline, it is answered signed;
         * ephemeral, its reusable code is answered. The code or the signed license is answered this
         * once: a retry under the same <code>Idempotency-Key</code> issues no other license and
         * answers neither.
         *
         * @param createLicense the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedLicenseResponse>> create(
                final CreateLicense createLicense, final LicensesCreateOptions options) {
            return create(createLicense, options, RequestOptions.none());
        }

        /**
         * Issue a license
         *
         * <p>Plan feature.
         *
         * <p>To a customer, tied to one of its subscriptions or not. Online, it is pending until
         * the installation activates it with the answered code; offline, it is answered signed;
         * ephemeral, its reusable code is answered. The code or the signed license is answered this
         * once: a retry under the same <code>Idempotency-Key</code> issues no other license and
         * answers neither.
         *
         * @param createLicense the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedLicenseResponse>> create(
                final CreateLicense createLicense, final RequestOptions requestOptions) {
            return create(createLicense, LicensesCreateOptions.none(), requestOptions);
        }

        /**
         * Issue a license
         *
         * <p>Plan feature.
         *
         * <p>To a customer, tied to one of its subscriptions or not. Online, it is pending until
         * the installation activates it with the answered code; offline, it is answered signed;
         * ephemeral, its reusable code is answered. The code or the signed license is answered this
         * once: a retry under the same <code>Idempotency-Key</code> issues no other license and
         * answers neither.
         *
         * @param createLicense the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IssuedLicenseResponse>> create(
                final CreateLicense createLicense,
                final LicensesCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createLicense, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a license
         *
         * <p>Plan feature.
         *
         * <p>By id, revoked ones included, without its activation code: read it with <code>GET
         * …/activation-code</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<License>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a license
         *
         * <p>Plan feature.
         *
         * <p>By id, revoked ones included, without its activation code: read it with <code>GET
         * …/activation-code</code>.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<License>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * Get a license's activation code
         *
         * <p>Plan feature.
         *
         * <p>Until the license is activated or revoked; an ephemeral license's, until it is
         * revoked.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActivationCode>> retrieveActivationCode(
                final String id) {
            return retrieveActivationCode(id, RequestOptions.none());
        }

        /**
         * Get a license's activation code
         *
         * <p>Plan feature.
         *
         * <p>Until the license is activated or revoked; an ephemeral license's, until it is
         * revoked.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActivationCode>> retrieveActivationCode(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveActivationCode(id, requestOptions).sendRawAsync();
        }

        /**
         * Sign an offline license
         *
         * <p>Plan feature.
         *
         * <p>A long-lived license for an air-gapped installation, signed from an existing license
         * (to renew an offline license before it expires, say). Given an installation id, the
         * license is bound to it; a license bound already is signed for its installation only.
         * Answered this once: a retry under the same <code>Idempotency-Key</code> answers no signed
         * license; sign another.
         *
         * @param id the {@code id} path parameter
         * @param signOfflineLicense the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OfflineLicense>> signOffline(
                final String id, final SignOfflineLicense signOfflineLicense) {
            return signOffline(
                    id,
                    signOfflineLicense,
                    LicensesSignOfflineOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Sign an offline license
         *
         * <p>Plan feature.
         *
         * <p>A long-lived license for an air-gapped installation, signed from an existing license
         * (to renew an offline license before it expires, say). Given an installation id, the
         * license is bound to it; a license bound already is signed for its installation only.
         * Answered this once: a retry under the same <code>Idempotency-Key</code> answers no signed
         * license; sign another.
         *
         * @param id the {@code id} path parameter
         * @param signOfflineLicense the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OfflineLicense>> signOffline(
                final String id,
                final SignOfflineLicense signOfflineLicense,
                final LicensesSignOfflineOptions options) {
            return signOffline(id, signOfflineLicense, options, RequestOptions.none());
        }

        /**
         * Sign an offline license
         *
         * <p>Plan feature.
         *
         * <p>A long-lived license for an air-gapped installation, signed from an existing license
         * (to renew an offline license before it expires, say). Given an installation id, the
         * license is bound to it; a license bound already is signed for its installation only.
         * Answered this once: a retry under the same <code>Idempotency-Key</code> answers no signed
         * license; sign another.
         *
         * @param id the {@code id} path parameter
         * @param signOfflineLicense the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OfflineLicense>> signOffline(
                final String id,
                final SignOfflineLicense signOfflineLicense,
                final RequestOptions requestOptions) {
            return signOffline(
                    id, signOfflineLicense, LicensesSignOfflineOptions.none(), requestOptions);
        }

        /**
         * Sign an offline license
         *
         * <p>Plan feature.
         *
         * <p>A long-lived license for an air-gapped installation, signed from an existing license
         * (to renew an offline license before it expires, say). Given an installation id, the
         * license is bound to it; a license bound already is signed for its installation only.
         * Answered this once: a retry under the same <code>Idempotency-Key</code> answers no signed
         * license; sign another.
         *
         * @param id the {@code id} path parameter
         * @param signOfflineLicense the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OfflineLicense>> signOffline(
                final String id,
                final SignOfflineLicense signOfflineLicense,
                final LicensesSignOfflineOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeSignOffline(id, signOfflineLicense, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Revoke a license
         *
         * <p>Plan feature.
         *
         * <p>It is not renewed again; with <code>immediately</code>, the installation drops it on
         * its next refresh. Revoking a revoked license changes nothing, but to stop at once one
         * left to run out. The body is optional.
         *
         * @param id the {@code id} path parameter
         * @param revokeLicense the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<License>> revoke(
                final String id, final RevokeLicense revokeLicense) {
            return revoke(id, revokeLicense, LicensesRevokeOptions.none(), RequestOptions.none());
        }

        /**
         * Revoke a license
         *
         * <p>Plan feature.
         *
         * <p>It is not renewed again; with <code>immediately</code>, the installation drops it on
         * its next refresh. Revoking a revoked license changes nothing, but to stop at once one
         * left to run out. The body is optional.
         *
         * @param id the {@code id} path parameter
         * @param revokeLicense the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<License>> revoke(
                final String id,
                final RevokeLicense revokeLicense,
                final LicensesRevokeOptions options) {
            return revoke(id, revokeLicense, options, RequestOptions.none());
        }

        /**
         * Revoke a license
         *
         * <p>Plan feature.
         *
         * <p>It is not renewed again; with <code>immediately</code>, the installation drops it on
         * its next refresh. Revoking a revoked license changes nothing, but to stop at once one
         * left to run out. The body is optional.
         *
         * @param id the {@code id} path parameter
         * @param revokeLicense the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<License>> revoke(
                final String id,
                final RevokeLicense revokeLicense,
                final RequestOptions requestOptions) {
            return revoke(id, revokeLicense, LicensesRevokeOptions.none(), requestOptions);
        }

        /**
         * Revoke a license
         *
         * <p>Plan feature.
         *
         * <p>It is not renewed again; with <code>immediately</code>, the installation drops it on
         * its next refresh. Revoking a revoked license changes nothing, but to stop at once one
         * left to run out. The body is optional.
         *
         * @param id the {@code id} path parameter
         * @param revokeLicense the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<License>> revoke(
                final String id,
                final RevokeLicense revokeLicense,
                final LicensesRevokeOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRevoke(id, revokeLicense, options, requestOptions).sendRawAsync();
        }

        /**
         * Get the licensing signing keys
         *
         * <p>Plan feature.
         *
         * <p>The keys licenses are signed with, and the public endpoints installations talk to.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SigningKeys>> listSigningKeys() {
            return listSigningKeys(RequestOptions.none());
        }

        /**
         * Get the licensing signing keys
         *
         * <p>Plan feature.
         *
         * <p>The keys licenses are signed with, and the public endpoints installations talk to.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SigningKeys>> listSigningKeys(
                final RequestOptions requestOptions) {
            return sync.exchangeListSigningKeys(requestOptions).sendRawAsync();
        }
    }
}
