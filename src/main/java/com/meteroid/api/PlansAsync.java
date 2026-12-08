// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreatePlan;
import com.meteroid.models.Plan;
import com.meteroid.models.PlanList;
import com.meteroid.models.PlanVersionList;
import com.meteroid.models.PlanVersionSummary;
import com.meteroid.models.UpdatePlan;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code plans} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class PlansAsync {
    private final Plans sync;
    private final WithRawResponse withRawResponse;

    private final PlansDraftAsync draft;

    private final PlansEntitlementsAsync entitlements;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PlansAsync(Plans sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.draft = new PlansDraftAsync(sync.draft());

        this.entitlements = new PlansEntitlementsAsync(sync.entitlements());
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
    public PlansDraftAsync draft() {
        return draft;
    }

    /**
     * The {@code entitlements} operations.
     *
     * @return the operations
     */
    public PlansEntitlementsAsync entitlements() {
        return entitlements;
    }

    /**
     * List plans
     *
     * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
     * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans are
     * left out unless <code>status=archived</code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<PlansListAsyncPage> list() {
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
     * @return the page, once received
     */
    public CompletableFuture<PlansListAsyncPage> list(final PlansListOptions options) {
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
     * @return the page, once received
     */
    public CompletableFuture<PlansListAsyncPage> list(final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<PlansListAsyncPage> list(
            final PlansListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private PlansListAsyncPage pageOfList(
            PlanList response,
            final PlansListOptions options,
            final RequestOptions requestOptions) {
        List<Plan> items = Plans.itemsOfList(response);
        String next = Plans.nextOfList(response, items, options.after().orElse(null));
        return new PlansListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a plan
     *
     * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
     * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
     *
     * @param createPlan the request body
     * @return the response body, once received
     */
    public CompletableFuture<Plan> create(final CreatePlan createPlan) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> create(
            final CreatePlan createPlan,
            final PlansCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createPlan, options, requestOptions).sendAsync();
    }

    /**
     * Get a plan
     *
     * <p>The plan's live fields with one of its versions: the active one by default (the draft of a
     * plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;</code>.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Plan> retrieve(final String idOrCode) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> retrieve(
            final String idOrCode, final PlansRetrieveOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> retrieve(
            final String idOrCode,
            final PlansRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> update(final String idOrCode, final UpdatePlan updatePlan) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> update(
            final String idOrCode,
            final UpdatePlan updatePlan,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updatePlan, requestOptions).sendAsync();
    }

    /**
     * Archive a plan
     *
     * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Plan> archive(final String idOrCode) {
        return archive(idOrCode, PlansArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a plan
     *
     * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Plan> archive(
            final String idOrCode, final PlansArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a plan
     *
     * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Plan> archive(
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> archive(
            final String idOrCode,
            final PlansArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a plan
     *
     * <p>Sold again; it does not return to the self-serve ladder by itself.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Plan> unarchive(final String idOrCode) {
        return unarchive(idOrCode, PlansUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a plan
     *
     * <p>Sold again; it does not return to the self-serve ladder by itself.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Plan> unarchive(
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> unarchive(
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> unarchive(
            final String idOrCode,
            final PlansUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * List a plan's versions
     *
     * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by cursor:
     * the published ones and the draft, each without its charges.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the page, once received
     */
    public CompletableFuture<PlansListVersionsAsyncPage> listVersions(final String idOrCode) {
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
     * @return the page, once received
     */
    public CompletableFuture<PlansListVersionsAsyncPage> listVersions(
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
     * @return the page, once received
     */
    public CompletableFuture<PlansListVersionsAsyncPage> listVersions(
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
     * @return the page, once received
     */
    public CompletableFuture<PlansListVersionsAsyncPage> listVersions(
            final String idOrCode,
            final PlansListVersionsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListVersions(idOrCode, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListVersions(response, idOrCode, options, requestOptions));
    }

    private PlansListVersionsAsyncPage pageOfListVersions(
            PlanVersionList response,
            final String idOrCode,
            final PlansListVersionsOptions options,
            final RequestOptions requestOptions) {
        List<PlanVersionSummary> items = Plans.itemsOfListVersions(response);
        String next = Plans.nextOfListVersions(response, items, options.after().orElse(null));
        return new PlansListVersionsAsyncPage(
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code draft} operations.
         *
         * @return the operations
         */
        public PlansDraftAsync.WithRawResponse draft() {
            return PlansAsync.this.draft.withRawResponse();
        }

        /**
         * The {@code entitlements} operations.
         *
         * @return the operations
         */
        public PlansEntitlementsAsync.WithRawResponse entitlements() {
            return PlansAsync.this.entitlements.withRawResponse();
        }

        /**
         * List plans
         *
         * <p>The tenant's plans newest first unless <code>order=asc</code>, paged by cursor, each
         * without its versions (read one with <code>GET /plans/{id_or_code}</code>). Archived plans
         * are left out unless <code>status=archived</code>.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansListAsyncPage>> list() {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansListAsyncPage>> list(
                final PlansListOptions options) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansListAsyncPage>> list(
                final PlansListOptions options, final RequestOptions requestOptions) {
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
         * Create a plan
         *
         * <p>The plan with its first version, a draft, in one transaction. Publish it with <code>
         * POST /api/v2/plans/{id_or_code}/draft/publish</code>.
         *
         * @param createPlan the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> create(final CreatePlan createPlan) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> create(
                final CreatePlan createPlan,
                final PlansCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createPlan, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a plan
         *
         * <p>The plan's live fields with one of its versions: the active one by default (the draft
         * of a plan never published), <code>?version=draft</code>, or <code>?version=&lt;number&gt;
         * </code>.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> retrieve(final String idOrCode) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> retrieve(
                final String idOrCode,
                final PlansRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> update(
                final String idOrCode, final UpdatePlan updatePlan) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> update(
                final String idOrCode,
                final UpdatePlan updatePlan,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updatePlan, requestOptions).sendRawAsync();
        }

        /**
         * Archive a plan
         *
         * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> archive(final String idOrCode) {
            return archive(idOrCode, PlansArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a plan
         *
         * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> archive(
                final String idOrCode, final PlansArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a plan
         *
         * <p>No longer sold, and off the self-serve ladder; its subscriptions keep it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> archive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> archive(
                final String idOrCode,
                final PlansArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive a plan
         *
         * <p>Sold again; it does not return to the self-serve ladder by itself.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> unarchive(final String idOrCode) {
            return unarchive(idOrCode, PlansUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a plan
         *
         * <p>Sold again; it does not return to the self-serve ladder by itself.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> unarchive(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> unarchive(
                final String idOrCode,
                final PlansUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * List a plan's versions
         *
         * <p>Every version of the plan, newest first unless <code>order=asc</code>, paged by
         * cursor: the published ones and the draft, each without its charges.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansListVersionsAsyncPage>> listVersions(
                final String idOrCode) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansListVersionsAsyncPage>> listVersions(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansListVersionsAsyncPage>> listVersions(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PlansListVersionsAsyncPage>> listVersions(
                final String idOrCode,
                final PlansListVersionsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListVersions(idOrCode, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListVersions(
                                                    response.body(),
                                                    idOrCode,
                                                    options,
                                                    requestOptions)));
        }
    }
}
