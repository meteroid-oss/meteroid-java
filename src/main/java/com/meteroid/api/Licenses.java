// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.ActivationCode;
import com.meteroid.models.CreateLicense;
import com.meteroid.models.IssuedLicenseResponse;
import com.meteroid.models.License;
import com.meteroid.models.LicenseList;
import com.meteroid.models.LicenseStatus;
import com.meteroid.models.OfflineLicense;
import com.meteroid.models.Order;
import com.meteroid.models.RevokeLicense;
import com.meteroid.models.SignOfflineLicense;
import com.meteroid.models.SigningKeys;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code licenses} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Licenses {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Licenses(MeteroidHttpClient client) {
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
     * List licenses
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, paged in SQL. Revoked licenses are left out
     * unless asked.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public LicensesListPage list() {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public LicensesListPage list(final LicensesListOptions options) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public LicensesListPage list(final RequestOptions requestOptions) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public LicensesListPage list(
            final LicensesListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<LicenseList> exchangeList(
            final LicensesListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/licenses");
        String value1 = options.customer().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("customer", value1);
        }
        String value2 = options.subscription().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("subscription", value2);
        }
        List<LicenseStatus> value3 = options.status().orElse(null);
        if (value3 != null) {
            Utils.addExplodedQueryParameter(url, "status", value3);
        }
        Integer value4 = options.limit().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value4));
        }
        String value5 = options.after().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("after", value5);
        }
        Order value6 = options.order().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value6));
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
                .returning(LicenseList.class);
    }

    private LicensesListPage pageOfList(
            LicenseList response,
            final LicensesListOptions options,
            final RequestOptions requestOptions) {
        List<License> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new LicensesListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<License> itemsOfList(LicenseList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(LicenseList response, List<License> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public IssuedLicenseResponse create(final CreateLicense createLicense) {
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
     * @return the response body
     */
    public IssuedLicenseResponse create(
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
     * @return the response body
     */
    public IssuedLicenseResponse create(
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
     * @return the response body
     */
    public IssuedLicenseResponse create(
            final CreateLicense createLicense,
            final LicensesCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createLicense, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<IssuedLicenseResponse> exchangeCreate(
            final CreateLicense createLicense,
            final LicensesCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createLicense, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/licenses").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createLicense)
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
                .returning(IssuedLicenseResponse.class);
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
     * @return the response body
     */
    public License retrieve(final String id) {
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
     * @return the response body
     */
    public License retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<License> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/licenses")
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
                .returning(License.class);
    }

    /**
     * Get a license's activation code
     *
     * <p>Plan feature.
     *
     * <p>Until the license is activated or revoked; an ephemeral license's, until it is revoked.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public ActivationCode retrieveActivationCode(final String id) {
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
     * @return the response body
     */
    public ActivationCode retrieveActivationCode(
            final String id, final RequestOptions requestOptions) {
        return exchangeRetrieveActivationCode(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ActivationCode> exchangeRetrieveActivationCode(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/licenses")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("activation-code")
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
                .returning(ActivationCode.class);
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
     * @return the response body
     */
    public License revoke(final String id, final RevokeLicense revokeLicense) {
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
     * @return the response body
     */
    public License revoke(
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
     * @return the response body
     */
    public License revoke(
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
     * @return the response body
     */
    public License revoke(
            final String id,
            final RevokeLicense revokeLicense,
            final LicensesRevokeOptions options,
            final RequestOptions requestOptions) {
        return exchangeRevoke(id, revokeLicense, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<License> exchangeRevoke(
            final String id,
            final RevokeLicense revokeLicense,
            final LicensesRevokeOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(revokeLicense, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/licenses")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("revoke")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(revokeLicense)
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
                .returning(License.class);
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
     * @return the response body
     */
    public OfflineLicense signOffline(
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
     * @return the response body
     */
    public OfflineLicense signOffline(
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
     * @return the response body
     */
    public OfflineLicense signOffline(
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
     * @return the response body
     */
    public OfflineLicense signOffline(
            final String id,
            final SignOfflineLicense signOfflineLicense,
            final LicensesSignOfflineOptions options,
            final RequestOptions requestOptions) {
        return exchangeSignOffline(id, signOfflineLicense, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<OfflineLicense> exchangeSignOffline(
            final String id,
            final SignOfflineLicense signOfflineLicense,
            final LicensesSignOfflineOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(signOfflineLicense, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/licenses")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("sign-offline")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(signOfflineLicense)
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
                .returning(OfflineLicense.class);
    }

    /**
     * Get the licensing signing keys
     *
     * <p>Plan feature.
     *
     * <p>The keys licenses are signed with, and the public endpoints installations talk to.
     *
     * @return the response body
     */
    public SigningKeys listSigningKeys() {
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
     * @return the response body
     */
    public SigningKeys listSigningKeys(final RequestOptions requestOptions) {
        return exchangeListSigningKeys(requestOptions).send();
    }

    MeteroidHttpClient.Exchange<SigningKeys> exchangeListSigningKeys(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("api/v2/licensing/signing-keys").build();
        return client.call("GET", url)
                .errors(com.meteroid.models.Problem.class, "400", "401", "403", "429", "500", "503")
                .options(requestOptions)
                .returning(SigningKeys.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<LicensesListPage> list() {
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
         * @return the status, headers and page
         */
        public ApiResponse<LicensesListPage> list(final LicensesListOptions options) {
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
         * @return the status, headers and page
         */
        public ApiResponse<LicensesListPage> list(final RequestOptions requestOptions) {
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
         * @return the status, headers and page
         */
        public ApiResponse<LicensesListPage> list(
                final LicensesListOptions options, final RequestOptions requestOptions) {
            ApiResponse<LicenseList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<IssuedLicenseResponse> create(final CreateLicense createLicense) {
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
         * @return the status, headers and body
         */
        public ApiResponse<IssuedLicenseResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<IssuedLicenseResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<IssuedLicenseResponse> create(
                final CreateLicense createLicense,
                final LicensesCreateOptions options,
                final RequestOptions requestOptions) {
            return Licenses.this.exchangeCreate(createLicense, options, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<License> retrieve(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<License> retrieve(final String id, final RequestOptions requestOptions) {
            return Licenses.this.exchangeRetrieve(id, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ActivationCode> retrieveActivationCode(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<ActivationCode> retrieveActivationCode(
                final String id, final RequestOptions requestOptions) {
            return Licenses.this.exchangeRetrieveActivationCode(id, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<License> revoke(final String id, final RevokeLicense revokeLicense) {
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
         * @return the status, headers and body
         */
        public ApiResponse<License> revoke(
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
         * @return the status, headers and body
         */
        public ApiResponse<License> revoke(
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
         * @return the status, headers and body
         */
        public ApiResponse<License> revoke(
                final String id,
                final RevokeLicense revokeLicense,
                final LicensesRevokeOptions options,
                final RequestOptions requestOptions) {
            return Licenses.this
                    .exchangeRevoke(id, revokeLicense, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<OfflineLicense> signOffline(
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
         * @return the status, headers and body
         */
        public ApiResponse<OfflineLicense> signOffline(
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
         * @return the status, headers and body
         */
        public ApiResponse<OfflineLicense> signOffline(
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
         * @return the status, headers and body
         */
        public ApiResponse<OfflineLicense> signOffline(
                final String id,
                final SignOfflineLicense signOfflineLicense,
                final LicensesSignOfflineOptions options,
                final RequestOptions requestOptions) {
            return Licenses.this
                    .exchangeSignOffline(id, signOfflineLicense, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get the licensing signing keys
         *
         * <p>Plan feature.
         *
         * <p>The keys licenses are signed with, and the public endpoints installations talk to.
         *
         * @return the status, headers and body
         */
        public ApiResponse<SigningKeys> listSigningKeys() {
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
         * @return the status, headers and body
         */
        public ApiResponse<SigningKeys> listSigningKeys(final RequestOptions requestOptions) {
            return Licenses.this.exchangeListSigningKeys(requestOptions).sendRaw();
        }
    }
}
