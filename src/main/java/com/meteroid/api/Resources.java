// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.Order;
import com.meteroid.models.PutResource;
import com.meteroid.models.Resource;
import com.meteroid.models.ResourceList;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code resources} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Resources {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Resources(MeteroidHttpClient client) {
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
     * List a customer's resources
     *
     * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public ResourcesListPage list(final String idOrExternalId) {
        return list(idOrExternalId, ResourcesListOptions.none(), RequestOptions.none());
    }

    /**
     * List a customer's resources
     *
     * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public ResourcesListPage list(final String idOrExternalId, final ResourcesListOptions options) {
        return list(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List a customer's resources
     *
     * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ResourcesListPage list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return list(idOrExternalId, ResourcesListOptions.none(), requestOptions);
    }

    /**
     * List a customer's resources
     *
     * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ResourcesListPage list(
            final String idOrExternalId,
            final ResourcesListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(idOrExternalId, options, requestOptions).send(),
                idOrExternalId,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<ResourceList> exchangeList(
            final String idOrExternalId,
            final ResourcesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("resources");
        String value1 = options.type().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("type", value1);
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
                        "404",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(ResourceList.class);
    }

    private ResourcesListPage pageOfList(
            ResourceList response,
            final String idOrExternalId,
            final ResourcesListOptions options,
            final RequestOptions requestOptions) {
        List<Resource> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new ResourcesListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        idOrExternalId,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    static List<Resource> itemsOfList(ResourceList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(ResourceList response, List<Resource> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Get a customer's resource
     *
     * <p>One of the customer's stored resources, by its type's code and its key value, archived or
     * not.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @return the response body
     */
    public Resource retrieve(final String idOrExternalId, final String type, final String key) {
        return retrieve(idOrExternalId, type, key, RequestOptions.none());
    }

    /**
     * Get a customer's resource
     *
     * <p>One of the customer's stored resources, by its type's code and its key value, archived or
     * not.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Resource retrieve(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, type, key, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Resource> exchangeRetrieve(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(key, "key");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("resources")
                        .addPathSegment(Utils.pathSegment("type", type))
                        .addPathSegment(Utils.pathSegment("key", key))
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
                .returning(Resource.class);
    }

    /**
     * Store a customer's resource
     *
     * <p>Creates the resource (<code>201</code>) or replaces its name and attributes (<code>200
     * </code>); its archive is unchanged. Up to 10,000 per customer and type.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param putResource the request body
     * @return the response body
     */
    public Resource update(
            final String idOrExternalId,
            final String type,
            final String key,
            final PutResource putResource) {
        return update(idOrExternalId, type, key, putResource, RequestOptions.none());
    }

    /**
     * Store a customer's resource
     *
     * <p>Creates the resource (<code>201</code>) or replaces its name and attributes (<code>200
     * </code>); its archive is unchanged. Up to 10,000 per customer and type.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param putResource the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Resource update(
            final String idOrExternalId,
            final String type,
            final String key,
            final PutResource putResource,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrExternalId, type, key, putResource, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Resource> exchangeUpdate(
            final String idOrExternalId,
            final String type,
            final String key,
            final PutResource putResource,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(putResource, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("resources")
                        .addPathSegment(Utils.pathSegment("type", type))
                        .addPathSegment(Utils.pathSegment("key", key))
                        .build();
        return client.call("PUT", url)
                .json(putResource)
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
                .returning(Resource.class);
    }

    /**
     * Delete a customer's resource
     *
     * <p>Refused while a subscription (not aborted), a quote, a checkout session or an override,
     * current or past, names it: archive it instead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     */
    public void delete(final String idOrExternalId, final String type, final String key) {
        delete(idOrExternalId, type, key, RequestOptions.none());
    }

    /**
     * Delete a customer's resource
     *
     * <p>Refused while a subscription (not aborted), a quote, a checkout session or an override,
     * current or past, names it: archive it instead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        exchangeDelete(idOrExternalId, type, key, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Void> exchangeDelete(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(key, "key");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("resources")
                        .addPathSegment(Utils.pathSegment("type", type))
                        .addPathSegment(Utils.pathSegment("key", key))
                        .build();
        return client.call("DELETE", url)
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
                .returningNothing();
    }

    /**
     * Archive a customer's resource
     *
     * <p>It still resolves in checks, and what names it keeps working.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @return the response body
     */
    public Resource archive(final String idOrExternalId, final String type, final String key) {
        return archive(
                idOrExternalId, type, key, ResourcesArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a customer's resource
     *
     * <p>It still resolves in checks, and what names it keeps working.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Resource archive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesArchiveOptions options) {
        return archive(idOrExternalId, type, key, options, RequestOptions.none());
    }

    /**
     * Archive a customer's resource
     *
     * <p>It still resolves in checks, and what names it keeps working.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Resource archive(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        return archive(idOrExternalId, type, key, ResourcesArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a customer's resource
     *
     * <p>It still resolves in checks, and what names it keeps working.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Resource archive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrExternalId, type, key, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Resource> exchangeArchive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("resources")
                        .addPathSegment(Utils.pathSegment("type", type))
                        .addPathSegment(Utils.pathSegment("key", key))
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
                .returning(Resource.class);
    }

    /**
     * Unarchive a customer's resource
     *
     * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @return the response body
     */
    public Resource unarchive(final String idOrExternalId, final String type, final String key) {
        return unarchive(
                idOrExternalId, type, key, ResourcesUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a customer's resource
     *
     * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Resource unarchive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesUnarchiveOptions options) {
        return unarchive(idOrExternalId, type, key, options, RequestOptions.none());
    }

    /**
     * Unarchive a customer's resource
     *
     * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Resource unarchive(
            final String idOrExternalId,
            final String type,
            final String key,
            final RequestOptions requestOptions) {
        return unarchive(
                idOrExternalId, type, key, ResourcesUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a customer's resource
     *
     * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param type the {@code type} path parameter
     * @param key the {@code key} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Resource unarchive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrExternalId, type, key, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Resource> exchangeUnarchive(
            final String idOrExternalId,
            final String type,
            final String key,
            final ResourcesUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("resources")
                        .addPathSegment(Utils.pathSegment("type", type))
                        .addPathSegment(Utils.pathSegment("key", key))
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
                .returning(Resource.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's resources
         *
         * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<ResourcesListPage> list(final String idOrExternalId) {
            return list(idOrExternalId, ResourcesListOptions.none(), RequestOptions.none());
        }

        /**
         * List a customer's resources
         *
         * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<ResourcesListPage> list(
                final String idOrExternalId, final ResourcesListOptions options) {
            return list(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List a customer's resources
         *
         * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ResourcesListPage> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return list(idOrExternalId, ResourcesListOptions.none(), requestOptions);
        }

        /**
         * List a customer's resources
         *
         * <p>Its stored resources newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ResourcesListPage> list(
                final String idOrExternalId,
                final ResourcesListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<ResourceList> response =
                    exchangeList(idOrExternalId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), idOrExternalId, options, requestOptions));
        }

        /**
         * Get a customer's resource
         *
         * <p>One of the customer's stored resources, by its type's code and its key value, archived
         * or not.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Resource> retrieve(
                final String idOrExternalId, final String type, final String key) {
            return retrieve(idOrExternalId, type, key, RequestOptions.none());
        }

        /**
         * Get a customer's resource
         *
         * <p>One of the customer's stored resources, by its type's code and its key value, archived
         * or not.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Resource> retrieve(
                final String idOrExternalId,
                final String type,
                final String key,
                final RequestOptions requestOptions) {
            return Resources.this
                    .exchangeRetrieve(idOrExternalId, type, key, requestOptions)
                    .sendRaw();
        }

        /**
         * Store a customer's resource
         *
         * <p>Creates the resource (<code>201</code>) or replaces its name and attributes (<code>200
         * </code>); its archive is unchanged. Up to 10,000 per customer and type.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param putResource the request body
         * @return the status, headers and body
         */
        public ApiResponse<Resource> update(
                final String idOrExternalId,
                final String type,
                final String key,
                final PutResource putResource) {
            return update(idOrExternalId, type, key, putResource, RequestOptions.none());
        }

        /**
         * Store a customer's resource
         *
         * <p>Creates the resource (<code>201</code>) or replaces its name and attributes (<code>200
         * </code>); its archive is unchanged. Up to 10,000 per customer and type.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param putResource the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Resource> update(
                final String idOrExternalId,
                final String type,
                final String key,
                final PutResource putResource,
                final RequestOptions requestOptions) {
            return Resources.this
                    .exchangeUpdate(idOrExternalId, type, key, putResource, requestOptions)
                    .sendRaw();
        }

        /**
         * Delete a customer's resource
         *
         * <p>Refused while a subscription (not aborted), a quote, a checkout session or an
         * override, current or past, names it: archive it instead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final String idOrExternalId, final String type, final String key) {
            return delete(idOrExternalId, type, key, RequestOptions.none());
        }

        /**
         * Delete a customer's resource
         *
         * <p>Refused while a subscription (not aborted), a quote, a checkout session or an
         * override, current or past, names it: archive it instead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final String idOrExternalId,
                final String type,
                final String key,
                final RequestOptions requestOptions) {
            return Resources.this
                    .exchangeDelete(idOrExternalId, type, key, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a customer's resource
         *
         * <p>It still resolves in checks, and what names it keeps working.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Resource> archive(
                final String idOrExternalId, final String type, final String key) {
            return archive(
                    idOrExternalId,
                    type,
                    key,
                    ResourcesArchiveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Archive a customer's resource
         *
         * <p>It still resolves in checks, and what names it keeps working.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Resource> archive(
                final String idOrExternalId,
                final String type,
                final String key,
                final ResourcesArchiveOptions options) {
            return archive(idOrExternalId, type, key, options, RequestOptions.none());
        }

        /**
         * Archive a customer's resource
         *
         * <p>It still resolves in checks, and what names it keeps working.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Resource> archive(
                final String idOrExternalId,
                final String type,
                final String key,
                final RequestOptions requestOptions) {
            return archive(
                    idOrExternalId, type, key, ResourcesArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a customer's resource
         *
         * <p>It still resolves in checks, and what names it keeps working.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Resource> archive(
                final String idOrExternalId,
                final String type,
                final String key,
                final ResourcesArchiveOptions options,
                final RequestOptions requestOptions) {
            return Resources.this
                    .exchangeArchive(idOrExternalId, type, key, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Unarchive a customer's resource
         *
         * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Resource> unarchive(
                final String idOrExternalId, final String type, final String key) {
            return unarchive(
                    idOrExternalId,
                    type,
                    key,
                    ResourcesUnarchiveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Unarchive a customer's resource
         *
         * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Resource> unarchive(
                final String idOrExternalId,
                final String type,
                final String key,
                final ResourcesUnarchiveOptions options) {
            return unarchive(idOrExternalId, type, key, options, RequestOptions.none());
        }

        /**
         * Unarchive a customer's resource
         *
         * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Resource> unarchive(
                final String idOrExternalId,
                final String type,
                final String key,
                final RequestOptions requestOptions) {
            return unarchive(
                    idOrExternalId, type, key, ResourcesUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a customer's resource
         *
         * <p>It can be named by new subscriptions, quotes, checkout sessions and overrides again.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param type the {@code type} path parameter
         * @param key the {@code key} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Resource> unarchive(
                final String idOrExternalId,
                final String type,
                final String key,
                final ResourcesUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return Resources.this
                    .exchangeUnarchive(idOrExternalId, type, key, options, requestOptions)
                    .sendRaw();
        }
    }
}
