// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateSpendLimit;
import com.meteroid.models.Order;
import com.meteroid.models.SpendLimit;
import com.meteroid.models.SpendLimitList;
import com.meteroid.models.UpdateSpendLimit;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code spend_limits} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class SpendLimits {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SpendLimits(MeteroidHttpClient client) {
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
     * List a customer's spend limits
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
     * current billing periods. Archived ones are left out unless asked.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public SpendLimitsListPage list(final String idOrExternalId) {
        return list(idOrExternalId, SpendLimitsListOptions.none(), RequestOptions.none());
    }

    /**
     * List a customer's spend limits
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
     * current billing periods. Archived ones are left out unless asked.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public SpendLimitsListPage list(
            final String idOrExternalId, final SpendLimitsListOptions options) {
        return list(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List a customer's spend limits
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
     * current billing periods. Archived ones are left out unless asked.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public SpendLimitsListPage list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return list(idOrExternalId, SpendLimitsListOptions.none(), requestOptions);
    }

    /**
     * List a customer's spend limits
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
     * current billing periods. Archived ones are left out unless asked.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public SpendLimitsListPage list(
            final String idOrExternalId,
            final SpendLimitsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(idOrExternalId, options, requestOptions).send(),
                idOrExternalId,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<SpendLimitList> exchangeList(
            final String idOrExternalId,
            final SpendLimitsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("spend-limits");
        Boolean value1 = options.includeArchived().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value1));
        }
        Integer value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.after().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("after", value3);
        }
        Order value4 = options.order().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value4));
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
                .returning(SpendLimitList.class);
    }

    private SpendLimitsListPage pageOfList(
            SpendLimitList response,
            final String idOrExternalId,
            final SpendLimitsListOptions options,
            final RequestOptions requestOptions) {
        List<SpendLimit> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new SpendLimitsListPage(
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

    static List<SpendLimit> itemsOfList(SpendLimitList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(SpendLimitList response, List<SpendLimit> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a spend limit
     *
     * <p>Plan feature.
     *
     * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount, by
     * webhook and, when <code>notify_customer</code>, by email to the customer.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createSpendLimit the request body
     * @return the response body
     */
    public SpendLimit create(final String idOrExternalId, final CreateSpendLimit createSpendLimit) {
        return create(
                idOrExternalId,
                createSpendLimit,
                SpendLimitsCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a spend limit
     *
     * <p>Plan feature.
     *
     * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount, by
     * webhook and, when <code>notify_customer</code>, by email to the customer.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createSpendLimit the request body
     * @param options the optional parameters
     * @return the response body
     */
    public SpendLimit create(
            final String idOrExternalId,
            final CreateSpendLimit createSpendLimit,
            final SpendLimitsCreateOptions options) {
        return create(idOrExternalId, createSpendLimit, options, RequestOptions.none());
    }

    /**
     * Create a spend limit
     *
     * <p>Plan feature.
     *
     * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount, by
     * webhook and, when <code>notify_customer</code>, by email to the customer.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createSpendLimit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpendLimit create(
            final String idOrExternalId,
            final CreateSpendLimit createSpendLimit,
            final RequestOptions requestOptions) {
        return create(
                idOrExternalId, createSpendLimit, SpendLimitsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a spend limit
     *
     * <p>Plan feature.
     *
     * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount, by
     * webhook and, when <code>notify_customer</code>, by email to the customer.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createSpendLimit the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpendLimit create(
            final String idOrExternalId,
            final CreateSpendLimit createSpendLimit,
            final SpendLimitsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(idOrExternalId, createSpendLimit, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<SpendLimit> exchangeCreate(
            final String idOrExternalId,
            final CreateSpendLimit createSpendLimit,
            final SpendLimitsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createSpendLimit, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("spend-limits")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createSpendLimit)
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
                .returning(SpendLimit.class);
    }

    /**
     * Get a spend limit
     *
     * <p>Plan feature.
     *
     * <p>As the customer's limits list it; an archived one too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public SpendLimit retrieve(final String idOrExternalId, final String id) {
        return retrieve(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Get a spend limit
     *
     * <p>Plan feature.
     *
     * <p>As the customer's limits list it; an archived one too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpendLimit retrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<SpendLimit> exchangeRetrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("spend-limits")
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
                .returning(SpendLimit.class);
    }

    /**
     * Update a spend limit
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of its amount, thresholds, action or <code>notify_customer</code>. Send the
     * <code>version</code> you read as <code>expected_version</code>: a limit changed since, for
     * instance by the customer, is refused with 409.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateSpendLimit the request body
     * @return the response body
     */
    public SpendLimit update(
            final String idOrExternalId, final String id, final UpdateSpendLimit updateSpendLimit) {
        return update(idOrExternalId, id, updateSpendLimit, RequestOptions.none());
    }

    /**
     * Update a spend limit
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of its amount, thresholds, action or <code>notify_customer</code>. Send the
     * <code>version</code> you read as <code>expected_version</code>: a limit changed since, for
     * instance by the customer, is refused with 409.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateSpendLimit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpendLimit update(
            final String idOrExternalId,
            final String id,
            final UpdateSpendLimit updateSpendLimit,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrExternalId, id, updateSpendLimit, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<SpendLimit> exchangeUpdate(
            final String idOrExternalId,
            final String id,
            final UpdateSpendLimit updateSpendLimit,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateSpendLimit, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("spend-limits")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PATCH", url)
                .json(updateSpendLimit)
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
                .returning(SpendLimit.class);
    }

    /**
     * Archive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
     * archived limit answers it unchanged.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public SpendLimit archive(final String idOrExternalId, final String id) {
        return archive(idOrExternalId, id, SpendLimitsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
     * archived limit answers it unchanged.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public SpendLimit archive(
            final String idOrExternalId, final String id, final SpendLimitsArchiveOptions options) {
        return archive(idOrExternalId, id, options, RequestOptions.none());
    }

    /**
     * Archive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
     * archived limit answers it unchanged.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpendLimit archive(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return archive(idOrExternalId, id, SpendLimitsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
     * archived limit answers it unchanged.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpendLimit archive(
            final String idOrExternalId,
            final String id,
            final SpendLimitsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrExternalId, id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<SpendLimit> exchangeArchive(
            final String idOrExternalId,
            final String id,
            final SpendLimitsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("spend-limits")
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
                .returning(SpendLimit.class);
    }

    /**
     * Unarchive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It alerts again, from its current spend. Unarchiving a live limit answers it unchanged; a
     * live limit in the same currency set by the same party refuses it (<code>409</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public SpendLimit unarchive(final String idOrExternalId, final String id) {
        return unarchive(
                idOrExternalId, id, SpendLimitsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It alerts again, from its current spend. Unarchiving a live limit answers it unchanged; a
     * live limit in the same currency set by the same party refuses it (<code>409</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public SpendLimit unarchive(
            final String idOrExternalId,
            final String id,
            final SpendLimitsUnarchiveOptions options) {
        return unarchive(idOrExternalId, id, options, RequestOptions.none());
    }

    /**
     * Unarchive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It alerts again, from its current spend. Unarchiving a live limit answers it unchanged; a
     * live limit in the same currency set by the same party refuses it (<code>409</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpendLimit unarchive(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return unarchive(idOrExternalId, id, SpendLimitsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It alerts again, from its current spend. Unarchiving a live limit answers it unchanged; a
     * live limit in the same currency set by the same party refuses it (<code>409</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SpendLimit unarchive(
            final String idOrExternalId,
            final String id,
            final SpendLimitsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrExternalId, id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<SpendLimit> exchangeUnarchive(
            final String idOrExternalId,
            final String id,
            final SpendLimitsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("spend-limits")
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
                .returning(SpendLimit.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's spend limits
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
         * current billing periods. Archived ones are left out unless asked.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<SpendLimitsListPage> list(final String idOrExternalId) {
            return list(idOrExternalId, SpendLimitsListOptions.none(), RequestOptions.none());
        }

        /**
         * List a customer's spend limits
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
         * current billing periods. Archived ones are left out unless asked.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<SpendLimitsListPage> list(
                final String idOrExternalId, final SpendLimitsListOptions options) {
            return list(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List a customer's spend limits
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
         * current billing periods. Archived ones are left out unless asked.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<SpendLimitsListPage> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return list(idOrExternalId, SpendLimitsListOptions.none(), requestOptions);
        }

        /**
         * List a customer's spend limits
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
         * current billing periods. Archived ones are left out unless asked.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<SpendLimitsListPage> list(
                final String idOrExternalId,
                final SpendLimitsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<SpendLimitList> response =
                    exchangeList(idOrExternalId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), idOrExternalId, options, requestOptions));
        }

        /**
         * Create a spend limit
         *
         * <p>Plan feature.
         *
         * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount,
         * by webhook and, when <code>notify_customer</code>, by email to the customer.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createSpendLimit the request body
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> create(
                final String idOrExternalId, final CreateSpendLimit createSpendLimit) {
            return create(
                    idOrExternalId,
                    createSpendLimit,
                    SpendLimitsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a spend limit
         *
         * <p>Plan feature.
         *
         * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount,
         * by webhook and, when <code>notify_customer</code>, by email to the customer.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createSpendLimit the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> create(
                final String idOrExternalId,
                final CreateSpendLimit createSpendLimit,
                final SpendLimitsCreateOptions options) {
            return create(idOrExternalId, createSpendLimit, options, RequestOptions.none());
        }

        /**
         * Create a spend limit
         *
         * <p>Plan feature.
         *
         * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount,
         * by webhook and, when <code>notify_customer</code>, by email to the customer.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createSpendLimit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> create(
                final String idOrExternalId,
                final CreateSpendLimit createSpendLimit,
                final RequestOptions requestOptions) {
            return create(
                    idOrExternalId,
                    createSpendLimit,
                    SpendLimitsCreateOptions.none(),
                    requestOptions);
        }

        /**
         * Create a spend limit
         *
         * <p>Plan feature.
         *
         * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount,
         * by webhook and, when <code>notify_customer</code>, by email to the customer.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createSpendLimit the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> create(
                final String idOrExternalId,
                final CreateSpendLimit createSpendLimit,
                final SpendLimitsCreateOptions options,
                final RequestOptions requestOptions) {
            return SpendLimits.this
                    .exchangeCreate(idOrExternalId, createSpendLimit, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a spend limit
         *
         * <p>Plan feature.
         *
         * <p>As the customer's limits list it; an archived one too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> retrieve(final String idOrExternalId, final String id) {
            return retrieve(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Get a spend limit
         *
         * <p>Plan feature.
         *
         * <p>As the customer's limits list it; an archived one too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> retrieve(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return SpendLimits.this.exchangeRetrieve(idOrExternalId, id, requestOptions).sendRaw();
        }

        /**
         * Update a spend limit
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of its amount, thresholds, action or <code>notify_customer</code>. Send
         * the <code>version</code> you read as <code>expected_version</code>: a limit changed
         * since, for instance by the customer, is refused with 409.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param updateSpendLimit the request body
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> update(
                final String idOrExternalId,
                final String id,
                final UpdateSpendLimit updateSpendLimit) {
            return update(idOrExternalId, id, updateSpendLimit, RequestOptions.none());
        }

        /**
         * Update a spend limit
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of its amount, thresholds, action or <code>notify_customer</code>. Send
         * the <code>version</code> you read as <code>expected_version</code>: a limit changed
         * since, for instance by the customer, is refused with 409.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param updateSpendLimit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> update(
                final String idOrExternalId,
                final String id,
                final UpdateSpendLimit updateSpendLimit,
                final RequestOptions requestOptions) {
            return SpendLimits.this
                    .exchangeUpdate(idOrExternalId, id, updateSpendLimit, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
         * archived limit answers it unchanged.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> archive(final String idOrExternalId, final String id) {
            return archive(
                    idOrExternalId, id, SpendLimitsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
         * archived limit answers it unchanged.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> archive(
                final String idOrExternalId,
                final String id,
                final SpendLimitsArchiveOptions options) {
            return archive(idOrExternalId, id, options, RequestOptions.none());
        }

        /**
         * Archive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
         * archived limit answers it unchanged.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> archive(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return archive(idOrExternalId, id, SpendLimitsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
         * archived limit answers it unchanged.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> archive(
                final String idOrExternalId,
                final String id,
                final SpendLimitsArchiveOptions options,
                final RequestOptions requestOptions) {
            return SpendLimits.this
                    .exchangeArchive(idOrExternalId, id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Unarchive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It alerts again, from its current spend. Unarchiving a live limit answers it
         * unchanged; a live limit in the same currency set by the same party refuses it (<code>409
         * </code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> unarchive(final String idOrExternalId, final String id) {
            return unarchive(
                    idOrExternalId, id, SpendLimitsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It alerts again, from its current spend. Unarchiving a live limit answers it
         * unchanged; a live limit in the same currency set by the same party refuses it (<code>409
         * </code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> unarchive(
                final String idOrExternalId,
                final String id,
                final SpendLimitsUnarchiveOptions options) {
            return unarchive(idOrExternalId, id, options, RequestOptions.none());
        }

        /**
         * Unarchive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It alerts again, from its current spend. Unarchiving a live limit answers it
         * unchanged; a live limit in the same currency set by the same party refuses it (<code>409
         * </code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> unarchive(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return unarchive(
                    idOrExternalId, id, SpendLimitsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It alerts again, from its current spend. Unarchiving a live limit answers it
         * unchanged; a live limit in the same currency set by the same party refuses it (<code>409
         * </code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SpendLimit> unarchive(
                final String idOrExternalId,
                final String id,
                final SpendLimitsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return SpendLimits.this
                    .exchangeUnarchive(idOrExternalId, id, options, requestOptions)
                    .sendRaw();
        }
    }
}
