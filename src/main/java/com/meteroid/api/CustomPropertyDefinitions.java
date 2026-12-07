// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateCustomPropertyDefinition;
import com.meteroid.models.CustomPropertyDefinition;
import com.meteroid.models.CustomPropertyDefinitionList;
import com.meteroid.models.CustomPropertyEntity;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateCustomPropertyDefinition;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code custom_property_definitions} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class CustomPropertyDefinitions {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CustomPropertyDefinitions(MeteroidHttpClient client) {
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
     * List custom property definitions
     *
     * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
     * archived ones left out unless asked.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomPropertyDefinitionsListPage list() {
        return list(CustomPropertyDefinitionsListOptions.none(), RequestOptions.none());
    }

    /**
     * List custom property definitions
     *
     * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
     * archived ones left out unless asked.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomPropertyDefinitionsListPage list(
            final CustomPropertyDefinitionsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List custom property definitions
     *
     * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
     * archived ones left out unless asked.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomPropertyDefinitionsListPage list(final RequestOptions requestOptions) {
        return list(CustomPropertyDefinitionsListOptions.none(), requestOptions);
    }

    /**
     * List custom property definitions
     *
     * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
     * archived ones left out unless asked.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomPropertyDefinitionsListPage list(
            final CustomPropertyDefinitionsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<CustomPropertyDefinitionList> exchangeList(
            final CustomPropertyDefinitionsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder().addPathSegments("api/v2/custom-property-definitions");
        CustomPropertyEntity value1 = options.entityType().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("entity_type", Utils.serializeQueryParam(value1));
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
                .returning(CustomPropertyDefinitionList.class);
    }

    private CustomPropertyDefinitionsListPage pageOfList(
            CustomPropertyDefinitionList response,
            final CustomPropertyDefinitionsListOptions options,
            final RequestOptions requestOptions) {
        List<CustomPropertyDefinition> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new CustomPropertyDefinitionsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<CustomPropertyDefinition> itemsOfList(CustomPropertyDefinitionList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            CustomPropertyDefinitionList response,
            List<CustomPropertyDefinition> items,
            String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Its key is unique among the live definitions of its entity type; the key, the entity type
     * and the type never change.
     *
     * @param createCustomPropertyDefinition the request body
     * @return the response body
     */
    public CustomPropertyDefinition create(
            final CreateCustomPropertyDefinition createCustomPropertyDefinition) {
        return create(
                createCustomPropertyDefinition,
                CustomPropertyDefinitionsCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Its key is unique among the live definitions of its entity type; the key, the entity type
     * and the type never change.
     *
     * @param createCustomPropertyDefinition the request body
     * @param options the optional parameters
     * @return the response body
     */
    public CustomPropertyDefinition create(
            final CreateCustomPropertyDefinition createCustomPropertyDefinition,
            final CustomPropertyDefinitionsCreateOptions options) {
        return create(createCustomPropertyDefinition, options, RequestOptions.none());
    }

    /**
     * Create a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Its key is unique among the live definitions of its entity type; the key, the entity type
     * and the type never change.
     *
     * @param createCustomPropertyDefinition the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomPropertyDefinition create(
            final CreateCustomPropertyDefinition createCustomPropertyDefinition,
            final RequestOptions requestOptions) {
        return create(
                createCustomPropertyDefinition,
                CustomPropertyDefinitionsCreateOptions.none(),
                requestOptions);
    }

    /**
     * Create a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Its key is unique among the live definitions of its entity type; the key, the entity type
     * and the type never change.
     *
     * @param createCustomPropertyDefinition the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomPropertyDefinition create(
            final CreateCustomPropertyDefinition createCustomPropertyDefinition,
            final CustomPropertyDefinitionsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createCustomPropertyDefinition, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CustomPropertyDefinition> exchangeCreate(
            final CreateCustomPropertyDefinition createCustomPropertyDefinition,
            final CustomPropertyDefinitionsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createCustomPropertyDefinition, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/custom-property-definitions")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createCustomPropertyDefinition)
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
                .returning(CustomPropertyDefinition.class);
    }

    /**
     * Get a custom property definition
     *
     * <p>By id; an archived one too.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CustomPropertyDefinition retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a custom property definition
     *
     * <p>By id; an archived one too.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomPropertyDefinition retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CustomPropertyDefinition> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/custom-property-definitions")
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
                .returning(CustomPropertyDefinition.class);
    }

    /**
     * Update a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of its name, description, config, <code>required</code>, default value and
     * display order.
     *
     * @param id the {@code id} path parameter
     * @param updateCustomPropertyDefinition the request body
     * @return the response body
     */
    public CustomPropertyDefinition update(
            final String id, final UpdateCustomPropertyDefinition updateCustomPropertyDefinition) {
        return update(id, updateCustomPropertyDefinition, RequestOptions.none());
    }

    /**
     * Update a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of its name, description, config, <code>required</code>, default value and
     * display order.
     *
     * @param id the {@code id} path parameter
     * @param updateCustomPropertyDefinition the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomPropertyDefinition update(
            final String id,
            final UpdateCustomPropertyDefinition updateCustomPropertyDefinition,
            final RequestOptions requestOptions) {
        return exchangeUpdate(id, updateCustomPropertyDefinition, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CustomPropertyDefinition> exchangeUpdate(
            final String id,
            final UpdateCustomPropertyDefinition updateCustomPropertyDefinition,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateCustomPropertyDefinition, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/custom-property-definitions")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PATCH", url)
                .json(updateCustomPropertyDefinition)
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
                .returning(CustomPropertyDefinition.class);
    }

    /**
     * Archive a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>It is no longer checked on writes and its key is free for a new definition; the values
     * resources hold under it are kept. Archiving an archived definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CustomPropertyDefinition archive(final String id) {
        return archive(id, CustomPropertyDefinitionsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>It is no longer checked on writes and its key is free for a new definition; the values
     * resources hold under it are kept. Archiving an archived definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CustomPropertyDefinition archive(
            final String id, final CustomPropertyDefinitionsArchiveOptions options) {
        return archive(id, options, RequestOptions.none());
    }

    /**
     * Archive a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>It is no longer checked on writes and its key is free for a new definition; the values
     * resources hold under it are kept. Archiving an archived definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomPropertyDefinition archive(final String id, final RequestOptions requestOptions) {
        return archive(id, CustomPropertyDefinitionsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a custom property definition
     *
     * <p>Plan feature.
     *
     * <p>It is no longer checked on writes and its key is free for a new definition; the values
     * resources hold under it are kept. Archiving an archived definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomPropertyDefinition archive(
            final String id,
            final CustomPropertyDefinitionsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CustomPropertyDefinition> exchangeArchive(
            final String id,
            final CustomPropertyDefinitionsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/custom-property-definitions")
                        .addPathSegment(Utils.pathSegment("id", id))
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
                .returning(CustomPropertyDefinition.class);
    }

    /**
     * Restore an archived custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Checked on writes again. Refused while another live definition of its entity type holds
     * its key. Restoring a live definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CustomPropertyDefinition unarchive(final String id) {
        return unarchive(
                id, CustomPropertyDefinitionsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Restore an archived custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Checked on writes again. Refused while another live definition of its entity type holds
     * its key. Restoring a live definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CustomPropertyDefinition unarchive(
            final String id, final CustomPropertyDefinitionsUnarchiveOptions options) {
        return unarchive(id, options, RequestOptions.none());
    }

    /**
     * Restore an archived custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Checked on writes again. Refused while another live definition of its entity type holds
     * its key. Restoring a live definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomPropertyDefinition unarchive(
            final String id, final RequestOptions requestOptions) {
        return unarchive(id, CustomPropertyDefinitionsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Restore an archived custom property definition
     *
     * <p>Plan feature.
     *
     * <p>Checked on writes again. Refused while another live definition of its entity type holds
     * its key. Restoring a live definition changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomPropertyDefinition unarchive(
            final String id,
            final CustomPropertyDefinitionsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CustomPropertyDefinition> exchangeUnarchive(
            final String id,
            final CustomPropertyDefinitionsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/custom-property-definitions")
                        .addPathSegment(Utils.pathSegment("id", id))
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
                .returning(CustomPropertyDefinition.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List custom property definitions
         *
         * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones left out unless asked.
         *
         * @return the status, headers and page
         */
        public ApiResponse<CustomPropertyDefinitionsListPage> list() {
            return list(CustomPropertyDefinitionsListOptions.none(), RequestOptions.none());
        }

        /**
         * List custom property definitions
         *
         * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones left out unless asked.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<CustomPropertyDefinitionsListPage> list(
                final CustomPropertyDefinitionsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List custom property definitions
         *
         * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones left out unless asked.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CustomPropertyDefinitionsListPage> list(
                final RequestOptions requestOptions) {
            return list(CustomPropertyDefinitionsListOptions.none(), requestOptions);
        }

        /**
         * List custom property definitions
         *
         * <p>The tenant's definitions newest first unless <code>order=asc</code>, paged by cursor;
         * archived ones left out unless asked.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CustomPropertyDefinitionsListPage> list(
                final CustomPropertyDefinitionsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<CustomPropertyDefinitionList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Its key is unique among the live definitions of its entity type; the key, the entity
         * type and the type never change.
         *
         * @param createCustomPropertyDefinition the request body
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> create(
                final CreateCustomPropertyDefinition createCustomPropertyDefinition) {
            return create(
                    createCustomPropertyDefinition,
                    CustomPropertyDefinitionsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Its key is unique among the live definitions of its entity type; the key, the entity
         * type and the type never change.
         *
         * @param createCustomPropertyDefinition the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> create(
                final CreateCustomPropertyDefinition createCustomPropertyDefinition,
                final CustomPropertyDefinitionsCreateOptions options) {
            return create(createCustomPropertyDefinition, options, RequestOptions.none());
        }

        /**
         * Create a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Its key is unique among the live definitions of its entity type; the key, the entity
         * type and the type never change.
         *
         * @param createCustomPropertyDefinition the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> create(
                final CreateCustomPropertyDefinition createCustomPropertyDefinition,
                final RequestOptions requestOptions) {
            return create(
                    createCustomPropertyDefinition,
                    CustomPropertyDefinitionsCreateOptions.none(),
                    requestOptions);
        }

        /**
         * Create a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Its key is unique among the live definitions of its entity type; the key, the entity
         * type and the type never change.
         *
         * @param createCustomPropertyDefinition the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> create(
                final CreateCustomPropertyDefinition createCustomPropertyDefinition,
                final CustomPropertyDefinitionsCreateOptions options,
                final RequestOptions requestOptions) {
            return CustomPropertyDefinitions.this
                    .exchangeCreate(createCustomPropertyDefinition, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a custom property definition
         *
         * <p>By id; an archived one too.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a custom property definition
         *
         * <p>By id; an archived one too.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> retrieve(
                final String id, final RequestOptions requestOptions) {
            return CustomPropertyDefinitions.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * Update a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of its name, description, config, <code>required</code>, default value
         * and display order.
         *
         * @param id the {@code id} path parameter
         * @param updateCustomPropertyDefinition the request body
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> update(
                final String id,
                final UpdateCustomPropertyDefinition updateCustomPropertyDefinition) {
            return update(id, updateCustomPropertyDefinition, RequestOptions.none());
        }

        /**
         * Update a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of its name, description, config, <code>required</code>, default value
         * and display order.
         *
         * @param id the {@code id} path parameter
         * @param updateCustomPropertyDefinition the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> update(
                final String id,
                final UpdateCustomPropertyDefinition updateCustomPropertyDefinition,
                final RequestOptions requestOptions) {
            return CustomPropertyDefinitions.this
                    .exchangeUpdate(id, updateCustomPropertyDefinition, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>It is no longer checked on writes and its key is free for a new definition; the values
         * resources hold under it are kept. Archiving an archived definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> archive(final String id) {
            return archive(
                    id, CustomPropertyDefinitionsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>It is no longer checked on writes and its key is free for a new definition; the values
         * resources hold under it are kept. Archiving an archived definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> archive(
                final String id, final CustomPropertyDefinitionsArchiveOptions options) {
            return archive(id, options, RequestOptions.none());
        }

        /**
         * Archive a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>It is no longer checked on writes and its key is free for a new definition; the values
         * resources hold under it are kept. Archiving an archived definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> archive(
                final String id, final RequestOptions requestOptions) {
            return archive(id, CustomPropertyDefinitionsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a custom property definition
         *
         * <p>Plan feature.
         *
         * <p>It is no longer checked on writes and its key is free for a new definition; the values
         * resources hold under it are kept. Archiving an archived definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> archive(
                final String id,
                final CustomPropertyDefinitionsArchiveOptions options,
                final RequestOptions requestOptions) {
            return CustomPropertyDefinitions.this
                    .exchangeArchive(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Restore an archived custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Checked on writes again. Refused while another live definition of its entity type
         * holds its key. Restoring a live definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> unarchive(final String id) {
            return unarchive(
                    id, CustomPropertyDefinitionsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Restore an archived custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Checked on writes again. Refused while another live definition of its entity type
         * holds its key. Restoring a live definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> unarchive(
                final String id, final CustomPropertyDefinitionsUnarchiveOptions options) {
            return unarchive(id, options, RequestOptions.none());
        }

        /**
         * Restore an archived custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Checked on writes again. Refused while another live definition of its entity type
         * holds its key. Restoring a live definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> unarchive(
                final String id, final RequestOptions requestOptions) {
            return unarchive(id, CustomPropertyDefinitionsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Restore an archived custom property definition
         *
         * <p>Plan feature.
         *
         * <p>Checked on writes again. Refused while another live definition of its entity type
         * holds its key. Restoring a live definition changes nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomPropertyDefinition> unarchive(
                final String id,
                final CustomPropertyDefinitionsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return CustomPropertyDefinitions.this
                    .exchangeUnarchive(id, options, requestOptions)
                    .sendRaw();
        }
    }
}
