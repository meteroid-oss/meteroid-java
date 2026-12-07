// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateFeature;
import com.meteroid.models.Feature;
import com.meteroid.models.FeatureList;
import com.meteroid.models.FeatureStatus;
import com.meteroid.models.LimitCountedBy;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateFeature;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code features} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Features {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Features(MeteroidHttpClient client) {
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
     * List features
     *
     * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor: the
     * active and disabled ones, or those of <code>status</code> (<code>archived</code> to list the
     * archived ones).
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public FeaturesListPage list() {
        return list(FeaturesListOptions.none(), RequestOptions.none());
    }

    /**
     * List features
     *
     * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor: the
     * active and disabled ones, or those of <code>status</code> (<code>archived</code> to list the
     * archived ones).
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public FeaturesListPage list(final FeaturesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List features
     *
     * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor: the
     * active and disabled ones, or those of <code>status</code> (<code>archived</code> to list the
     * archived ones).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FeaturesListPage list(final RequestOptions requestOptions) {
        return list(FeaturesListOptions.none(), requestOptions);
    }

    /**
     * List features
     *
     * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor: the
     * active and disabled ones, or those of <code>status</code> (<code>archived</code> to list the
     * archived ones).
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FeaturesListPage list(
            final FeaturesListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<FeatureList> exchangeList(
            final FeaturesListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/features");
        String value1 = options.product().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("product", value1);
        }
        List<FeatureStatus> value2 = options.status().orElse(null);
        if (value2 != null) {
            Utils.addExplodedQueryParameter(url, "status", value2);
        }
        Boolean value3 = options.includeArchived().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value3));
        }
        String value4 = options.appliesPer().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("applies_per", value4);
        }
        LimitCountedBy value5 = options.countedBy().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("counted_by", Utils.serializeQueryParam(value5));
        }
        Integer value6 = options.limit().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value6));
        }
        String value7 = options.after().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("after", value7);
        }
        Order value8 = options.order().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value8));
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
                .returning(FeatureList.class);
    }

    private FeaturesListPage pageOfList(
            FeatureList response,
            final FeaturesListOptions options,
            final RequestOptions requestOptions) {
        List<Feature> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new FeaturesListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Feature> itemsOfList(FeatureList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(FeatureList response, List<Feature> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a feature
     *
     * <p>The feature, the managed quantity its limit counts per unit of and its default rows, in
     * one transaction.
     *
     * @param createFeature the request body
     * @return the response body
     */
    public Feature create(final CreateFeature createFeature) {
        return create(createFeature, FeaturesCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a feature
     *
     * <p>The feature, the managed quantity its limit counts per unit of and its default rows, in
     * one transaction.
     *
     * @param createFeature the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Feature create(final CreateFeature createFeature, final FeaturesCreateOptions options) {
        return create(createFeature, options, RequestOptions.none());
    }

    /**
     * Create a feature
     *
     * <p>The feature, the managed quantity its limit counts per unit of and its default rows, in
     * one transaction.
     *
     * @param createFeature the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature create(final CreateFeature createFeature, final RequestOptions requestOptions) {
        return create(createFeature, FeaturesCreateOptions.none(), requestOptions);
    }

    /**
     * Create a feature
     *
     * <p>The feature, the managed quantity its limit counts per unit of and its default rows, in
     * one transaction.
     *
     * @param createFeature the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature create(
            final CreateFeature createFeature,
            final FeaturesCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createFeature, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Feature> exchangeCreate(
            final CreateFeature createFeature,
            final FeaturesCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createFeature, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/features").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createFeature)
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
                .returning(Feature.class);
    }

    /**
     * Get a feature
     *
     * <p>By id, or by code: the live feature holding it, else the archived one that had it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Feature retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a feature
     *
     * <p>By id, or by code: the live feature holding it, else the archived one that had it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Feature> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/features")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("GET", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Feature.class);
    }

    /**
     * Update a feature
     *
     * <p>A JSON merge patch of the feature as written, its fields, its quantity and its defaults in
     * one transaction. Its type, value type, counting and metric are fixed (<code>422 invalid
     * </code> when sent otherwise); an option a row still holds cannot be removed; <code>
     * applies_per</code> changes only while the feature has no rows.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateFeature the request body
     * @return the response body
     */
    public Feature update(final String idOrCode, final UpdateFeature updateFeature) {
        return update(idOrCode, updateFeature, RequestOptions.none());
    }

    /**
     * Update a feature
     *
     * <p>A JSON merge patch of the feature as written, its fields, its quantity and its defaults in
     * one transaction. Its type, value type, counting and metric are fixed (<code>422 invalid
     * </code> when sent otherwise); an option a row still holds cannot be removed; <code>
     * applies_per</code> changes only while the feature has no rows.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateFeature the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature update(
            final String idOrCode,
            final UpdateFeature updateFeature,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateFeature, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Feature> exchangeUpdate(
            final String idOrCode,
            final UpdateFeature updateFeature,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateFeature, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/features")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateFeature)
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
                .returning(Feature.class);
    }

    /**
     * Archive a feature
     *
     * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
     * until it is unarchived. Archiving an archived feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Feature archive(final String idOrCode) {
        return archive(idOrCode, FeaturesArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a feature
     *
     * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
     * until it is unarchived. Archiving an archived feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Feature archive(final String idOrCode, final FeaturesArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a feature
     *
     * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
     * until it is unarchived. Archiving an archived feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, FeaturesArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a feature
     *
     * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
     * until it is unarchived. Archiving an archived feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature archive(
            final String idOrCode,
            final FeaturesArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Feature> exchangeArchive(
            final String idOrCode,
            final FeaturesArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/features")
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
                .returning(Feature.class);
    }

    /**
     * Disable a feature
     *
     * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Feature disable(final String idOrCode) {
        return disable(idOrCode, FeaturesDisableOptions.none(), RequestOptions.none());
    }

    /**
     * Disable a feature
     *
     * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Feature disable(final String idOrCode, final FeaturesDisableOptions options) {
        return disable(idOrCode, options, RequestOptions.none());
    }

    /**
     * Disable a feature
     *
     * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature disable(final String idOrCode, final RequestOptions requestOptions) {
        return disable(idOrCode, FeaturesDisableOptions.none(), requestOptions);
    }

    /**
     * Disable a feature
     *
     * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature disable(
            final String idOrCode,
            final FeaturesDisableOptions options,
            final RequestOptions requestOptions) {
        return exchangeDisable(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Feature> exchangeDisable(
            final String idOrCode,
            final FeaturesDisableOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/features")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("disable")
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
                .returning(Feature.class);
    }

    /**
     * Enable a feature
     *
     * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Feature enable(final String idOrCode) {
        return enable(idOrCode, FeaturesEnableOptions.none(), RequestOptions.none());
    }

    /**
     * Enable a feature
     *
     * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Feature enable(final String idOrCode, final FeaturesEnableOptions options) {
        return enable(idOrCode, options, RequestOptions.none());
    }

    /**
     * Enable a feature
     *
     * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature enable(final String idOrCode, final RequestOptions requestOptions) {
        return enable(idOrCode, FeaturesEnableOptions.none(), requestOptions);
    }

    /**
     * Enable a feature
     *
     * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature enable(
            final String idOrCode,
            final FeaturesEnableOptions options,
            final RequestOptions requestOptions) {
        return exchangeEnable(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Feature> exchangeEnable(
            final String idOrCode,
            final FeaturesEnableOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/features")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("enable")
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
                .returning(Feature.class);
    }

    /**
     * Unarchive a feature
     *
     * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
     * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Feature unarchive(final String idOrCode) {
        return unarchive(idOrCode, FeaturesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a feature
     *
     * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
     * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Feature unarchive(final String idOrCode, final FeaturesUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a feature
     *
     * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
     * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, FeaturesUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a feature
     *
     * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
     * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Feature unarchive(
            final String idOrCode,
            final FeaturesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Feature> exchangeUnarchive(
            final String idOrCode,
            final FeaturesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/features")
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
                .returning(Feature.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List features
         *
         * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor:
         * the active and disabled ones, or those of <code>status</code> (<code>archived</code> to
         * list the archived ones).
         *
         * @return the status, headers and page
         */
        public ApiResponse<FeaturesListPage> list() {
            return list(FeaturesListOptions.none(), RequestOptions.none());
        }

        /**
         * List features
         *
         * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor:
         * the active and disabled ones, or those of <code>status</code> (<code>archived</code> to
         * list the archived ones).
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<FeaturesListPage> list(final FeaturesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List features
         *
         * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor:
         * the active and disabled ones, or those of <code>status</code> (<code>archived</code> to
         * list the archived ones).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FeaturesListPage> list(final RequestOptions requestOptions) {
            return list(FeaturesListOptions.none(), requestOptions);
        }

        /**
         * List features
         *
         * <p>The tenant's features, newest first unless <code>order=asc</code>, paged by cursor:
         * the active and disabled ones, or those of <code>status</code> (<code>archived</code> to
         * list the archived ones).
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FeaturesListPage> list(
                final FeaturesListOptions options, final RequestOptions requestOptions) {
            ApiResponse<FeatureList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a feature
         *
         * <p>The feature, the managed quantity its limit counts per unit of and its default rows,
         * in one transaction.
         *
         * @param createFeature the request body
         * @return the status, headers and body
         */
        public ApiResponse<Feature> create(final CreateFeature createFeature) {
            return create(createFeature, FeaturesCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a feature
         *
         * <p>The feature, the managed quantity its limit counts per unit of and its default rows,
         * in one transaction.
         *
         * @param createFeature the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Feature> create(
                final CreateFeature createFeature, final FeaturesCreateOptions options) {
            return create(createFeature, options, RequestOptions.none());
        }

        /**
         * Create a feature
         *
         * <p>The feature, the managed quantity its limit counts per unit of and its default rows,
         * in one transaction.
         *
         * @param createFeature the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> create(
                final CreateFeature createFeature, final RequestOptions requestOptions) {
            return create(createFeature, FeaturesCreateOptions.none(), requestOptions);
        }

        /**
         * Create a feature
         *
         * <p>The feature, the managed quantity its limit counts per unit of and its default rows,
         * in one transaction.
         *
         * @param createFeature the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> create(
                final CreateFeature createFeature,
                final FeaturesCreateOptions options,
                final RequestOptions requestOptions) {
            return Features.this.exchangeCreate(createFeature, options, requestOptions).sendRaw();
        }

        /**
         * Get a feature
         *
         * <p>By id, or by code: the live feature holding it, else the archived one that had it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Feature> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a feature
         *
         * <p>By id, or by code: the live feature holding it, else the archived one that had it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return Features.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update a feature
         *
         * <p>A JSON merge patch of the feature as written, its fields, its quantity and its
         * defaults in one transaction. Its type, value type, counting and metric are fixed (<code>
         * 422 invalid</code> when sent otherwise); an option a row still holds cannot be removed;
         * <code>applies_per</code> changes only while the feature has no rows.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateFeature the request body
         * @return the status, headers and body
         */
        public ApiResponse<Feature> update(
                final String idOrCode, final UpdateFeature updateFeature) {
            return update(idOrCode, updateFeature, RequestOptions.none());
        }

        /**
         * Update a feature
         *
         * <p>A JSON merge patch of the feature as written, its fields, its quantity and its
         * defaults in one transaction. Its type, value type, counting and metric are fixed (<code>
         * 422 invalid</code> when sent otherwise); an option a row still holds cannot be removed;
         * <code>applies_per</code> changes only while the feature has no rows.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateFeature the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> update(
                final String idOrCode,
                final UpdateFeature updateFeature,
                final RequestOptions requestOptions) {
            return Features.this.exchangeUpdate(idOrCode, updateFeature, requestOptions).sendRaw();
        }

        /**
         * Archive a feature
         *
         * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
         * until it is unarchived. Archiving an archived feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Feature> archive(final String idOrCode) {
            return archive(idOrCode, FeaturesArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a feature
         *
         * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
         * until it is unarchived. Archiving an archived feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Feature> archive(
                final String idOrCode, final FeaturesArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a feature
         *
         * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
         * until it is unarchived. Archiving an archived feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, FeaturesArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a feature
         *
         * <p>It entitles no one, its code is free for a new feature, and it and its rows are hidden
         * until it is unarchived. Archiving an archived feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> archive(
                final String idOrCode,
                final FeaturesArchiveOptions options,
                final RequestOptions requestOptions) {
            return Features.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Disable a feature
         *
         * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Feature> disable(final String idOrCode) {
            return disable(idOrCode, FeaturesDisableOptions.none(), RequestOptions.none());
        }

        /**
         * Disable a feature
         *
         * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Feature> disable(
                final String idOrCode, final FeaturesDisableOptions options) {
            return disable(idOrCode, options, RequestOptions.none());
        }

        /**
         * Disable a feature
         *
         * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> disable(
                final String idOrCode, final RequestOptions requestOptions) {
            return disable(idOrCode, FeaturesDisableOptions.none(), requestOptions);
        }

        /**
         * Disable a feature
         *
         * <p>It entitles no one; its rows and code stay. Disabling a disabled feature changes
         * nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> disable(
                final String idOrCode,
                final FeaturesDisableOptions options,
                final RequestOptions requestOptions) {
            return Features.this.exchangeDisable(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Enable a feature
         *
         * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Feature> enable(final String idOrCode) {
            return enable(idOrCode, FeaturesEnableOptions.none(), RequestOptions.none());
        }

        /**
         * Enable a feature
         *
         * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Feature> enable(
                final String idOrCode, final FeaturesEnableOptions options) {
            return enable(idOrCode, options, RequestOptions.none());
        }

        /**
         * Enable a feature
         *
         * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> enable(
                final String idOrCode, final RequestOptions requestOptions) {
            return enable(idOrCode, FeaturesEnableOptions.none(), requestOptions);
        }

        /**
         * Enable a feature
         *
         * <p>A disabled feature entitles again. Enabling an active feature changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> enable(
                final String idOrCode,
                final FeaturesEnableOptions options,
                final RequestOptions requestOptions) {
            return Features.this.exchangeEnable(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Unarchive a feature
         *
         * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
         * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Feature> unarchive(final String idOrCode) {
            return unarchive(idOrCode, FeaturesUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a feature
         *
         * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
         * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Feature> unarchive(
                final String idOrCode, final FeaturesUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a feature
         *
         * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
         * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, FeaturesUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a feature
         *
         * <p>Active again with its rows. By id, or by the code it had; <code>409 code_taken</code>
         * while a live feature holds that code. Unarchiving a feature not archived changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Feature> unarchive(
                final String idOrCode,
                final FeaturesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return Features.this.exchangeUnarchive(idOrCode, options, requestOptions).sendRaw();
        }
    }
}
