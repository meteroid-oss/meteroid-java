// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreatePlan;
import com.meteroid.models.GetPlanVersion;
import com.meteroid.models.Order;
import com.meteroid.models.Plan;
import com.meteroid.models.PlanList;
import com.meteroid.models.PlanStatus;
import com.meteroid.models.PlanVersionList;
import com.meteroid.models.PlanVersionSummary;
import com.meteroid.models.UpdatePlan;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code plans} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Plans {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final PlansDraft draft;

    private final PlansEntitlements entitlements;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Plans(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.draft = new PlansDraft(client);

        this.entitlements = new PlansEntitlements(client);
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
     * The {@code draft} operations.
     *
     * @return the operations
     */
    public PlansDraft draft() {
        return draft;
    }

    /**
     * The {@code entitlements} operations.
     *
     * @return the operations
     */
    public PlansEntitlements entitlements() {
        return entitlements;
    }

    /**
     * List plans
     *
     * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
     * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans are
     * left out unless <code>status=archived</code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansListPage list() {
        return list(PlansListOptions.none(), RequestOptions.none());
    }

    /**
     * List plans
     *
     * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
     * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans are
     * left out unless <code>status=archived</code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansListPage list(final PlansListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List plans
     *
     * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
     * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans are
     * left out unless <code>status=archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansListPage list(final RequestOptions requestOptions) {
        return list(PlansListOptions.none(), requestOptions);
    }

    /**
     * List plans
     *
     * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
     * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans are
     * left out unless <code>status=archived</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansListPage list(final PlansListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<PlanList> exchangeList(
            final PlansListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/plans");
        String value1 = options.family().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("family", value1);
        }
        List<PlanStatus> value2 = options.status().orElse(null);
        if (value2 != null) {
            Utils.addExplodedQueryParameter(url, "status", value2);
        }
        Boolean value3 = options.includeArchived().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value3));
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
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(PlanList.class);
    }

    private PlansListPage pageOfList(
            PlanList response,
            final PlansListOptions options,
            final RequestOptions requestOptions) {
        List<Plan> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new PlansListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Plan> itemsOfList(PlanList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(PlanList response, List<Plan> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a plan
     *
     * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
     * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
     *
     * @param createPlan the request body
     * @return the response body
     */
    public Plan create(final CreatePlan createPlan) {
        return create(createPlan, PlansCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a plan
     *
     * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
     * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
     *
     * @param createPlan the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Plan create(final CreatePlan createPlan, final PlansCreateOptions options) {
        return create(createPlan, options, RequestOptions.none());
    }

    /**
     * Create a plan
     *
     * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
     * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
     *
     * @param createPlan the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan create(final CreatePlan createPlan, final RequestOptions requestOptions) {
        return create(createPlan, PlansCreateOptions.none(), requestOptions);
    }

    /**
     * Create a plan
     *
     * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
     * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
     *
     * @param createPlan the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan create(
            final CreatePlan createPlan,
            final PlansCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createPlan, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangeCreate(
            final CreatePlan createPlan,
            final PlansCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createPlan, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/plans").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createPlan)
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
                .returning(Plan.class);
    }

    /**
     * Get a plan
     *
     * <p>The plan's live fields with one of its versions: the active one by default (the draft of a
     * plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;</code>.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Plan retrieve(final String idOrCode) {
        return retrieve(idOrCode, PlansRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * Get a plan
     *
     * <p>The plan's live fields with one of its versions: the active one by default (the draft of a
     * plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;</code>.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Plan retrieve(final String idOrCode, final PlansRetrieveOptions options) {
        return retrieve(idOrCode, options, RequestOptions.none());
    }

    /**
     * Get a plan
     *
     * <p>The plan's live fields with one of its versions: the active one by default (the draft of a
     * plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;</code>.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return retrieve(idOrCode, PlansRetrieveOptions.none(), requestOptions);
    }

    /**
     * Get a plan
     *
     * <p>The plan's live fields with one of its versions: the active one by default (the draft of a
     * plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;</code>.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan retrieve(
            final String idOrCode,
            final PlansRetrieveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangeRetrieve(
            final String idOrCode,
            final PlansRetrieveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode));
        GetPlanVersion value1 = options.version().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("version", Utils.serializeQueryParam(value1));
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
                .returning(Plan.class);
    }

    /**
     * Update a plan
     *
     * <p>A JSON merge patch of its live fields: name, description, what it is sold for, listing and
     * start offer, written together or not at all. Versions are written through the draft, the
     * status by <code>…/archive</code> and <code>…/unarchive</code>.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updatePlan the request body
     * @return the response body
     */
    public Plan update(final String idOrCode, final UpdatePlan updatePlan) {
        return update(idOrCode, updatePlan, RequestOptions.none());
    }

    /**
     * Update a plan
     *
     * <p>A JSON merge patch of its live fields: name, description, what it is sold for, listing and
     * start offer, written together or not at all. Versions are written through the draft, the
     * status by <code>…/archive</code> and <code>…/unarchive</code>.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updatePlan the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan update(
            final String idOrCode,
            final UpdatePlan updatePlan,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updatePlan, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangeUpdate(
            final String idOrCode,
            final UpdatePlan updatePlan,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updatePlan, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updatePlan)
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
                .returning(Plan.class);
    }

    /**
     * Archive a plan
     *
     * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Plan archive(final String idOrCode) {
        return archive(idOrCode, PlansArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a plan
     *
     * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Plan archive(final String idOrCode, final PlansArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a plan
     *
     * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, PlansArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a plan
     *
     * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan archive(
            final String idOrCode,
            final PlansArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangeArchive(
            final String idOrCode,
            final PlansArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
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
                .returning(Plan.class);
    }

    /**
     * Unarchive a plan
     *
     * <p>Sold again; it does not return to the self-serve ladder by itself.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Plan unarchive(final String idOrCode) {
        return unarchive(idOrCode, PlansUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a plan
     *
     * <p>Sold again; it does not return to the self-serve ladder by itself.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Plan unarchive(final String idOrCode, final PlansUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a plan
     *
     * <p>Sold again; it does not return to the self-serve ladder by itself.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, PlansUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a plan
     *
     * <p>Sold again; it does not return to the self-serve ladder by itself.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan unarchive(
            final String idOrCode,
            final PlansUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangeUnarchive(
            final String idOrCode,
            final PlansUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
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
                .returning(Plan.class);
    }

    /**
     * List a plan's versions
     *
     * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by cursor:
     * the published ones and the draft, each without its charges.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansListVersionsPage listVersions(final String idOrCode) {
        return listVersions(idOrCode, PlansListVersionsOptions.none(), RequestOptions.none());
    }

    /**
     * List a plan's versions
     *
     * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by cursor:
     * the published ones and the draft, each without its charges.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansListVersionsPage listVersions(
            final String idOrCode, final PlansListVersionsOptions options) {
        return listVersions(idOrCode, options, RequestOptions.none());
    }

    /**
     * List a plan's versions
     *
     * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by cursor:
     * the published ones and the draft, each without its charges.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansListVersionsPage listVersions(
            final String idOrCode, final RequestOptions requestOptions) {
        return listVersions(idOrCode, PlansListVersionsOptions.none(), requestOptions);
    }

    /**
     * List a plan's versions
     *
     * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by cursor:
     * the published ones and the draft, each without its charges.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public PlansListVersionsPage listVersions(
            final String idOrCode,
            final PlansListVersionsOptions options,
            final RequestOptions requestOptions) {
        return pageOfListVersions(
                exchangeListVersions(idOrCode, options, requestOptions).send(),
                idOrCode,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<PlanVersionList> exchangeListVersions(
            final String idOrCode,
            final PlansListVersionsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("versions");
        Integer value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        String value2 = options.after().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("after", value2);
        }
        Order value3 = options.order().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value3));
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
                .returning(PlanVersionList.class);
    }

    private PlansListVersionsPage pageOfListVersions(
            PlanVersionList response,
            final String idOrCode,
            final PlansListVersionsOptions options,
            final RequestOptions requestOptions) {
        List<PlanVersionSummary> items = itemsOfListVersions(response);
        String next = nextOfListVersions(response, items, options.after().orElse(null));
        return new PlansListVersionsPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listVersions(
                                        idOrCode,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    static List<PlanVersionSummary> itemsOfListVersions(PlanVersionList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListVersions(
            PlanVersionList response, List<PlanVersionSummary> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code draft} operations.
         *
         * @return the operations
         */
        public PlansDraft.WithRawResponse draft() {
            return Plans.this.draft.withRawResponse();
        }

        /**
         * The {@code entitlements} operations.
         *
         * @return the operations
         */
        public PlansEntitlements.WithRawResponse entitlements() {
            return Plans.this.entitlements.withRawResponse();
        }

        /**
         * List plans
         *
         * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
         * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans
         * are left out unless <code>status=archived</code>.
         *
         * @return the status, headers and page
         */
        public ApiResponse<PlansListPage> list() {
            return list(PlansListOptions.none(), RequestOptions.none());
        }

        /**
         * List plans
         *
         * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
         * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans
         * are left out unless <code>status=archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<PlansListPage> list(final PlansListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List plans
         *
         * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
         * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans
         * are left out unless <code>status=archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PlansListPage> list(final RequestOptions requestOptions) {
            return list(PlansListOptions.none(), requestOptions);
        }

        /**
         * List plans
         *
         * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
         * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans
         * are left out unless <code>status=archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PlansListPage> list(
                final PlansListOptions options, final RequestOptions requestOptions) {
            ApiResponse<PlanList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a plan
         *
         * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
         * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
         *
         * @param createPlan the request body
         * @return the status, headers and body
         */
        public ApiResponse<Plan> create(final CreatePlan createPlan) {
            return create(createPlan, PlansCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a plan
         *
         * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
         * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
         *
         * @param createPlan the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Plan> create(
                final CreatePlan createPlan, final PlansCreateOptions options) {
            return create(createPlan, options, RequestOptions.none());
        }

        /**
         * Create a plan
         *
         * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
         * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
         *
         * @param createPlan the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> create(
                final CreatePlan createPlan, final RequestOptions requestOptions) {
            return create(createPlan, PlansCreateOptions.none(), requestOptions);
        }

        /**
         * Create a plan
         *
         * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
         * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
         *
         * @param createPlan the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> create(
                final CreatePlan createPlan,
                final PlansCreateOptions options,
                final RequestOptions requestOptions) {
            return Plans.this.exchangeCreate(createPlan, options, requestOptions).sendRaw();
        }

        /**
         * Get a plan
         *
         * <p>The plan's live fields with one of its versions: the active one by default (the draft
         * of a plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;
         * </code>.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Plan> retrieve(final String idOrCode) {
            return retrieve(idOrCode, PlansRetrieveOptions.none(), RequestOptions.none());
        }

        /**
         * Get a plan
         *
         * <p>The plan's live fields with one of its versions: the active one by default (the draft
         * of a plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;
         * </code>.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Plan> retrieve(
                final String idOrCode, final PlansRetrieveOptions options) {
            return retrieve(idOrCode, options, RequestOptions.none());
        }

        /**
         * Get a plan
         *
         * <p>The plan's live fields with one of its versions: the active one by default (the draft
         * of a plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;
         * </code>.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return retrieve(idOrCode, PlansRetrieveOptions.none(), requestOptions);
        }

        /**
         * Get a plan
         *
         * <p>The plan's live fields with one of its versions: the active one by default (the draft
         * of a plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;
         * </code>.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> retrieve(
                final String idOrCode,
                final PlansRetrieveOptions options,
                final RequestOptions requestOptions) {
            return Plans.this.exchangeRetrieve(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Update a plan
         *
         * <p>A JSON merge patch of its live fields: name, description, what it is sold for, listing
         * and start offer, written together or not at all. Versions are written through the draft,
         * the status by <code>…/archive</code> and <code>…/unarchive</code>.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updatePlan the request body
         * @return the status, headers and body
         */
        public ApiResponse<Plan> update(final String idOrCode, final UpdatePlan updatePlan) {
            return update(idOrCode, updatePlan, RequestOptions.none());
        }

        /**
         * Update a plan
         *
         * <p>A JSON merge patch of its live fields: name, description, what it is sold for, listing
         * and start offer, written together or not at all. Versions are written through the draft,
         * the status by <code>…/archive</code> and <code>…/unarchive</code>.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updatePlan the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> update(
                final String idOrCode,
                final UpdatePlan updatePlan,
                final RequestOptions requestOptions) {
            return Plans.this.exchangeUpdate(idOrCode, updatePlan, requestOptions).sendRaw();
        }

        /**
         * Archive a plan
         *
         * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Plan> archive(final String idOrCode) {
            return archive(idOrCode, PlansArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a plan
         *
         * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Plan> archive(final String idOrCode, final PlansArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a plan
         *
         * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, PlansArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a plan
         *
         * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> archive(
                final String idOrCode,
                final PlansArchiveOptions options,
                final RequestOptions requestOptions) {
            return Plans.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Unarchive a plan
         *
         * <p>Sold again; it does not return to the self-serve ladder by itself.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Plan> unarchive(final String idOrCode) {
            return unarchive(idOrCode, PlansUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a plan
         *
         * <p>Sold again; it does not return to the self-serve ladder by itself.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Plan> unarchive(
                final String idOrCode, final PlansUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a plan
         *
         * <p>Sold again; it does not return to the self-serve ladder by itself.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, PlansUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a plan
         *
         * <p>Sold again; it does not return to the self-serve ladder by itself.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> unarchive(
                final String idOrCode,
                final PlansUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return Plans.this.exchangeUnarchive(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * List a plan's versions
         *
         * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by
         * cursor: the published ones and the draft, each without its charges.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<PlansListVersionsPage> listVersions(final String idOrCode) {
            return listVersions(idOrCode, PlansListVersionsOptions.none(), RequestOptions.none());
        }

        /**
         * List a plan's versions
         *
         * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by
         * cursor: the published ones and the draft, each without its charges.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<PlansListVersionsPage> listVersions(
                final String idOrCode, final PlansListVersionsOptions options) {
            return listVersions(idOrCode, options, RequestOptions.none());
        }

        /**
         * List a plan's versions
         *
         * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by
         * cursor: the published ones and the draft, each without its charges.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PlansListVersionsPage> listVersions(
                final String idOrCode, final RequestOptions requestOptions) {
            return listVersions(idOrCode, PlansListVersionsOptions.none(), requestOptions);
        }

        /**
         * List a plan's versions
         *
         * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by
         * cursor: the published ones and the draft, each without its charges.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<PlansListVersionsPage> listVersions(
                final String idOrCode,
                final PlansListVersionsOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<PlanVersionList> response =
                    exchangeListVersions(idOrCode, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListVersions(response.body(), idOrCode, options, requestOptions));
        }
    }
}
