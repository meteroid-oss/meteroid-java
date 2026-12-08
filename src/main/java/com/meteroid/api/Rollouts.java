// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CancelRollout;
import com.meteroid.models.CreateRollout;
import com.meteroid.models.Order;
import com.meteroid.models.PriceChangeList;
import com.meteroid.models.Rollout;
import com.meteroid.models.RolloutList;
import com.meteroid.models.RolloutSegment;
import com.meteroid.models.RolloutStatus;
import com.meteroid.models.RolloutSubscription;
import com.meteroid.models.RolloutSubscriptionList;
import com.meteroid.models.RolloutSubscriptionStatus;
import com.meteroid.models.ScheduleRollout;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code rollouts} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Rollouts {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Rollouts(MeteroidHttpClient client) {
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
     * List rollouts
     *
     * <p>Plan feature.
     *
     * <p>The tenant's rollouts, newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public RolloutsListPage list() {
        return list(RolloutsListOptions.none(), RequestOptions.none());
    }

    /**
     * List rollouts
     *
     * <p>Plan feature.
     *
     * <p>The tenant's rollouts, newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public RolloutsListPage list(final RolloutsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List rollouts
     *
     * <p>Plan feature.
     *
     * <p>The tenant's rollouts, newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public RolloutsListPage list(final RequestOptions requestOptions) {
        return list(RolloutsListOptions.none(), requestOptions);
    }

    /**
     * List rollouts
     *
     * <p>Plan feature.
     *
     * <p>The tenant's rollouts, newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public RolloutsListPage list(
            final RolloutsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<RolloutList> exchangeList(
            final RolloutsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/rollouts");
        List<RolloutStatus> value1 = options.status().orElse(null);
        if (value1 != null) {
            Utils.addExplodedQueryParameter(url, "status", value1);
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
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(RolloutList.class);
    }

    private RolloutsListPage pageOfList(
            RolloutList response,
            final RolloutsListOptions options,
            final RequestOptions requestOptions) {
        List<Rollout> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new RolloutsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Rollout> itemsOfList(RolloutList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(RolloutList response, List<Rollout> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft, its dry run: each live subscription of the cohort is prepared in the background,
     * its proposal read in <code>GET /rollouts/{id}/subscriptions</code>. Nothing is written on a
     * subscription until the rollout is scheduled.
     *
     * @param createRollout the request body
     * @return the response body
     */
    public Rollout create(final CreateRollout createRollout) {
        return create(createRollout, RolloutsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft, its dry run: each live subscription of the cohort is prepared in the background,
     * its proposal read in <code>GET /rollouts/{id}/subscriptions</code>. Nothing is written on a
     * subscription until the rollout is scheduled.
     *
     * @param createRollout the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Rollout create(final CreateRollout createRollout, final RolloutsCreateOptions options) {
        return create(createRollout, options, RequestOptions.none());
    }

    /**
     * Create a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft, its dry run: each live subscription of the cohort is prepared in the background,
     * its proposal read in <code>GET /rollouts/{id}/subscriptions</code>. Nothing is written on a
     * subscription until the rollout is scheduled.
     *
     * @param createRollout the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Rollout create(final CreateRollout createRollout, final RequestOptions requestOptions) {
        return create(createRollout, RolloutsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft, its dry run: each live subscription of the cohort is prepared in the background,
     * its proposal read in <code>GET /rollouts/{id}/subscriptions</code>. Nothing is written on a
     * subscription until the rollout is scheduled.
     *
     * @param createRollout the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Rollout create(
            final CreateRollout createRollout,
            final RolloutsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createRollout, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Rollout> exchangeCreate(
            final CreateRollout createRollout,
            final RolloutsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createRollout, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/rollouts").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createRollout)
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
                .returning(Rollout.class);
    }

    /**
     * Get a rollout
     *
     * <p>Plan feature.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Rollout retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a rollout
     *
     * <p>Plan feature.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Rollout retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Rollout> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rollouts")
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
                .returning(Rollout.class);
    }

    /**
     * Cancel a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft is dropped. A scheduled rollout withdraws every change not live yet, its
     * subscriptions staying on their current prices; a customer already told is told it will not
     * happen. Changes already live stay. A source plan the rollout archived is unarchived.
     *
     * @param id the {@code id} path parameter
     * @param cancelRollout the request body
     * @return the response body
     */
    public Rollout cancel(final String id, final CancelRollout cancelRollout) {
        return cancel(id, cancelRollout, RolloutsCancelOptions.none(), RequestOptions.none());
    }

    /**
     * Cancel a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft is dropped. A scheduled rollout withdraws every change not live yet, its
     * subscriptions staying on their current prices; a customer already told is told it will not
     * happen. Changes already live stay. A source plan the rollout archived is unarchived.
     *
     * @param id the {@code id} path parameter
     * @param cancelRollout the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Rollout cancel(
            final String id,
            final CancelRollout cancelRollout,
            final RolloutsCancelOptions options) {
        return cancel(id, cancelRollout, options, RequestOptions.none());
    }

    /**
     * Cancel a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft is dropped. A scheduled rollout withdraws every change not live yet, its
     * subscriptions staying on their current prices; a customer already told is told it will not
     * happen. Changes already live stay. A source plan the rollout archived is unarchived.
     *
     * @param id the {@code id} path parameter
     * @param cancelRollout the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Rollout cancel(
            final String id,
            final CancelRollout cancelRollout,
            final RequestOptions requestOptions) {
        return cancel(id, cancelRollout, RolloutsCancelOptions.none(), requestOptions);
    }

    /**
     * Cancel a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft is dropped. A scheduled rollout withdraws every change not live yet, its
     * subscriptions staying on their current prices; a customer already told is told it will not
     * happen. Changes already live stay. A source plan the rollout archived is unarchived.
     *
     * @param id the {@code id} path parameter
     * @param cancelRollout the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Rollout cancel(
            final String id,
            final CancelRollout cancelRollout,
            final RolloutsCancelOptions options,
            final RequestOptions requestOptions) {
        return exchangeCancel(id, cancelRollout, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Rollout> exchangeCancel(
            final String id,
            final CancelRollout cancelRollout,
            final RolloutsCancelOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(cancelRollout, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rollouts")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("cancel")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(cancelRollout)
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
                .returning(Rollout.class);
    }

    /**
     * Schedule a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft whose subscriptions are all prepared is scheduled: each change is written on its
     * subscription and each customer told on their notice date. A plan move retiring its source
     * archives that plan. Sales-led subscriptions under owner review wait for their owner.
     *
     * @param id the {@code id} path parameter
     * @param scheduleRollout the request body
     * @return the response body
     */
    public Rollout schedule(final String id, final ScheduleRollout scheduleRollout) {
        return schedule(id, scheduleRollout, RolloutsScheduleOptions.none(), RequestOptions.none());
    }

    /**
     * Schedule a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft whose subscriptions are all prepared is scheduled: each change is written on its
     * subscription and each customer told on their notice date. A plan move retiring its source
     * archives that plan. Sales-led subscriptions under owner review wait for their owner.
     *
     * @param id the {@code id} path parameter
     * @param scheduleRollout the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Rollout schedule(
            final String id,
            final ScheduleRollout scheduleRollout,
            final RolloutsScheduleOptions options) {
        return schedule(id, scheduleRollout, options, RequestOptions.none());
    }

    /**
     * Schedule a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft whose subscriptions are all prepared is scheduled: each change is written on its
     * subscription and each customer told on their notice date. A plan move retiring its source
     * archives that plan. Sales-led subscriptions under owner review wait for their owner.
     *
     * @param id the {@code id} path parameter
     * @param scheduleRollout the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Rollout schedule(
            final String id,
            final ScheduleRollout scheduleRollout,
            final RequestOptions requestOptions) {
        return schedule(id, scheduleRollout, RolloutsScheduleOptions.none(), requestOptions);
    }

    /**
     * Schedule a rollout
     *
     * <p>Plan feature.
     *
     * <p>A draft whose subscriptions are all prepared is scheduled: each change is written on its
     * subscription and each customer told on their notice date. A plan move retiring its source
     * archives that plan. Sales-led subscriptions under owner review wait for their owner.
     *
     * @param id the {@code id} path parameter
     * @param scheduleRollout the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Rollout schedule(
            final String id,
            final ScheduleRollout scheduleRollout,
            final RolloutsScheduleOptions options,
            final RequestOptions requestOptions) {
        return exchangeSchedule(id, scheduleRollout, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Rollout> exchangeSchedule(
            final String id,
            final ScheduleRollout scheduleRollout,
            final RolloutsScheduleOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(scheduleRollout, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rollouts")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("schedule")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(scheduleRollout)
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
                .returning(Rollout.class);
    }

    /**
     * List a rollout's subscriptions
     *
     * <p>Plan feature.
     *
     * <p>Every live subscription of its cohort, kept or left out with why, by subscription id,
     * paged by cursor: what each is proposed, or was written.
     *
     * @param id the {@code id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public RolloutsListSubscriptionsPage listSubscriptions(final String id) {
        return listSubscriptions(
                id, RolloutsListSubscriptionsOptions.none(), RequestOptions.none());
    }

    /**
     * List a rollout's subscriptions
     *
     * <p>Plan feature.
     *
     * <p>Every live subscription of its cohort, kept or left out with why, by subscription id,
     * paged by cursor: what each is proposed, or was written.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public RolloutsListSubscriptionsPage listSubscriptions(
            final String id, final RolloutsListSubscriptionsOptions options) {
        return listSubscriptions(id, options, RequestOptions.none());
    }

    /**
     * List a rollout's subscriptions
     *
     * <p>Plan feature.
     *
     * <p>Every live subscription of its cohort, kept or left out with why, by subscription id,
     * paged by cursor: what each is proposed, or was written.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public RolloutsListSubscriptionsPage listSubscriptions(
            final String id, final RequestOptions requestOptions) {
        return listSubscriptions(id, RolloutsListSubscriptionsOptions.none(), requestOptions);
    }

    /**
     * List a rollout's subscriptions
     *
     * <p>Plan feature.
     *
     * <p>Every live subscription of its cohort, kept or left out with why, by subscription id,
     * paged by cursor: what each is proposed, or was written.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public RolloutsListSubscriptionsPage listSubscriptions(
            final String id,
            final RolloutsListSubscriptionsOptions options,
            final RequestOptions requestOptions) {
        return pageOfListSubscriptions(
                exchangeListSubscriptions(id, options, requestOptions).send(),
                id,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<RolloutSubscriptionList> exchangeListSubscriptions(
            final String id,
            final RolloutsListSubscriptionsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rollouts")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("subscriptions");
        List<RolloutSubscriptionStatus> value1 = options.status().orElse(null);
        if (value1 != null) {
            Utils.addExplodedQueryParameter(url, "status", value1);
        }
        RolloutSegment value2 = options.segment().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("segment", Utils.serializeQueryParam(value2));
        }
        Integer value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        String value4 = options.after().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("after", value4);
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
                .returning(RolloutSubscriptionList.class);
    }

    private RolloutsListSubscriptionsPage pageOfListSubscriptions(
            RolloutSubscriptionList response,
            final String id,
            final RolloutsListSubscriptionsOptions options,
            final RequestOptions requestOptions) {
        List<RolloutSubscription> items = itemsOfListSubscriptions(response);
        String next = nextOfListSubscriptions(response, items, options.after().orElse(null));
        return new RolloutsListSubscriptionsPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listSubscriptions(
                                        id,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    static List<RolloutSubscription> itemsOfListSubscriptions(RolloutSubscriptionList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListSubscriptions(
            RolloutSubscriptionList response, List<RolloutSubscription> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * List a subscription's price changes
     *
     * <p>Plan feature.
     *
     * <p>The changes rollouts wrote on the subscription and still ahead of it, by date, as its
     * customer is told them.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public PriceChangeList listSubscriptionPriceChanges(final String idOrExternalId) {
        return listSubscriptionPriceChanges(idOrExternalId, RequestOptions.none());
    }

    /**
     * List a subscription's price changes
     *
     * <p>Plan feature.
     *
     * <p>The changes rollouts wrote on the subscription and still ahead of it, by date, as its
     * customer is told them.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PriceChangeList listSubscriptionPriceChanges(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangeListSubscriptionPriceChanges(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<PriceChangeList> exchangeListSubscriptionPriceChanges(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("price-changes")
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
                .returning(PriceChangeList.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List rollouts
         *
         * <p>Plan feature.
         *
         * <p>The tenant's rollouts, newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @return the status, headers and page
         */
        public ApiResponse<RolloutsListPage> list() {
            return list(RolloutsListOptions.none(), RequestOptions.none());
        }

        /**
         * List rollouts
         *
         * <p>Plan feature.
         *
         * <p>The tenant's rollouts, newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<RolloutsListPage> list(final RolloutsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List rollouts
         *
         * <p>Plan feature.
         *
         * <p>The tenant's rollouts, newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<RolloutsListPage> list(final RequestOptions requestOptions) {
            return list(RolloutsListOptions.none(), requestOptions);
        }

        /**
         * List rollouts
         *
         * <p>Plan feature.
         *
         * <p>The tenant's rollouts, newest first unless <code>order=asc</code>, paged by cursor.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<RolloutsListPage> list(
                final RolloutsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<RolloutList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft, its dry run: each live subscription of the cohort is prepared in the
         * background, its proposal read in <code>GET /rollouts/{id}/subscriptions</code>. Nothing
         * is written on a subscription until the rollout is scheduled.
         *
         * @param createRollout the request body
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> create(final CreateRollout createRollout) {
            return create(createRollout, RolloutsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft, its dry run: each live subscription of the cohort is prepared in the
         * background, its proposal read in <code>GET /rollouts/{id}/subscriptions</code>. Nothing
         * is written on a subscription until the rollout is scheduled.
         *
         * @param createRollout the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> create(
                final CreateRollout createRollout, final RolloutsCreateOptions options) {
            return create(createRollout, options, RequestOptions.none());
        }

        /**
         * Create a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft, its dry run: each live subscription of the cohort is prepared in the
         * background, its proposal read in <code>GET /rollouts/{id}/subscriptions</code>. Nothing
         * is written on a subscription until the rollout is scheduled.
         *
         * @param createRollout the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> create(
                final CreateRollout createRollout, final RequestOptions requestOptions) {
            return create(createRollout, RolloutsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft, its dry run: each live subscription of the cohort is prepared in the
         * background, its proposal read in <code>GET /rollouts/{id}/subscriptions</code>. Nothing
         * is written on a subscription until the rollout is scheduled.
         *
         * @param createRollout the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> create(
                final CreateRollout createRollout,
                final RolloutsCreateOptions options,
                final RequestOptions requestOptions) {
            return Rollouts.this.exchangeCreate(createRollout, options, requestOptions).sendRaw();
        }

        /**
         * Get a rollout
         *
         * <p>Plan feature.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a rollout
         *
         * <p>Plan feature.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> retrieve(final String id, final RequestOptions requestOptions) {
            return Rollouts.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * Cancel a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft is dropped. A scheduled rollout withdraws every change not live yet, its
         * subscriptions staying on their current prices; a customer already told is told it will
         * not happen. Changes already live stay. A source plan the rollout archived is unarchived.
         *
         * @param id the {@code id} path parameter
         * @param cancelRollout the request body
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> cancel(final String id, final CancelRollout cancelRollout) {
            return cancel(id, cancelRollout, RolloutsCancelOptions.none(), RequestOptions.none());
        }

        /**
         * Cancel a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft is dropped. A scheduled rollout withdraws every change not live yet, its
         * subscriptions staying on their current prices; a customer already told is told it will
         * not happen. Changes already live stay. A source plan the rollout archived is unarchived.
         *
         * @param id the {@code id} path parameter
         * @param cancelRollout the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> cancel(
                final String id,
                final CancelRollout cancelRollout,
                final RolloutsCancelOptions options) {
            return cancel(id, cancelRollout, options, RequestOptions.none());
        }

        /**
         * Cancel a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft is dropped. A scheduled rollout withdraws every change not live yet, its
         * subscriptions staying on their current prices; a customer already told is told it will
         * not happen. Changes already live stay. A source plan the rollout archived is unarchived.
         *
         * @param id the {@code id} path parameter
         * @param cancelRollout the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> cancel(
                final String id,
                final CancelRollout cancelRollout,
                final RequestOptions requestOptions) {
            return cancel(id, cancelRollout, RolloutsCancelOptions.none(), requestOptions);
        }

        /**
         * Cancel a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft is dropped. A scheduled rollout withdraws every change not live yet, its
         * subscriptions staying on their current prices; a customer already told is told it will
         * not happen. Changes already live stay. A source plan the rollout archived is unarchived.
         *
         * @param id the {@code id} path parameter
         * @param cancelRollout the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> cancel(
                final String id,
                final CancelRollout cancelRollout,
                final RolloutsCancelOptions options,
                final RequestOptions requestOptions) {
            return Rollouts.this
                    .exchangeCancel(id, cancelRollout, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Schedule a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft whose subscriptions are all prepared is scheduled: each change is written on
         * its subscription and each customer told on their notice date. A plan move retiring its
         * source archives that plan. Sales-led subscriptions under owner review wait for their
         * owner.
         *
         * @param id the {@code id} path parameter
         * @param scheduleRollout the request body
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> schedule(
                final String id, final ScheduleRollout scheduleRollout) {
            return schedule(
                    id, scheduleRollout, RolloutsScheduleOptions.none(), RequestOptions.none());
        }

        /**
         * Schedule a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft whose subscriptions are all prepared is scheduled: each change is written on
         * its subscription and each customer told on their notice date. A plan move retiring its
         * source archives that plan. Sales-led subscriptions under owner review wait for their
         * owner.
         *
         * @param id the {@code id} path parameter
         * @param scheduleRollout the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> schedule(
                final String id,
                final ScheduleRollout scheduleRollout,
                final RolloutsScheduleOptions options) {
            return schedule(id, scheduleRollout, options, RequestOptions.none());
        }

        /**
         * Schedule a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft whose subscriptions are all prepared is scheduled: each change is written on
         * its subscription and each customer told on their notice date. A plan move retiring its
         * source archives that plan. Sales-led subscriptions under owner review wait for their
         * owner.
         *
         * @param id the {@code id} path parameter
         * @param scheduleRollout the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> schedule(
                final String id,
                final ScheduleRollout scheduleRollout,
                final RequestOptions requestOptions) {
            return schedule(id, scheduleRollout, RolloutsScheduleOptions.none(), requestOptions);
        }

        /**
         * Schedule a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft whose subscriptions are all prepared is scheduled: each change is written on
         * its subscription and each customer told on their notice date. A plan move retiring its
         * source archives that plan. Sales-led subscriptions under owner review wait for their
         * owner.
         *
         * @param id the {@code id} path parameter
         * @param scheduleRollout the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Rollout> schedule(
                final String id,
                final ScheduleRollout scheduleRollout,
                final RolloutsScheduleOptions options,
                final RequestOptions requestOptions) {
            return Rollouts.this
                    .exchangeSchedule(id, scheduleRollout, options, requestOptions)
                    .sendRaw();
        }

        /**
         * List a rollout's subscriptions
         *
         * <p>Plan feature.
         *
         * <p>Every live subscription of its cohort, kept or left out with why, by subscription id,
         * paged by cursor: what each is proposed, or was written.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<RolloutsListSubscriptionsPage> listSubscriptions(final String id) {
            return listSubscriptions(
                    id, RolloutsListSubscriptionsOptions.none(), RequestOptions.none());
        }

        /**
         * List a rollout's subscriptions
         *
         * <p>Plan feature.
         *
         * <p>Every live subscription of its cohort, kept or left out with why, by subscription id,
         * paged by cursor: what each is proposed, or was written.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<RolloutsListSubscriptionsPage> listSubscriptions(
                final String id, final RolloutsListSubscriptionsOptions options) {
            return listSubscriptions(id, options, RequestOptions.none());
        }

        /**
         * List a rollout's subscriptions
         *
         * <p>Plan feature.
         *
         * <p>Every live subscription of its cohort, kept or left out with why, by subscription id,
         * paged by cursor: what each is proposed, or was written.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<RolloutsListSubscriptionsPage> listSubscriptions(
                final String id, final RequestOptions requestOptions) {
            return listSubscriptions(id, RolloutsListSubscriptionsOptions.none(), requestOptions);
        }

        /**
         * List a rollout's subscriptions
         *
         * <p>Plan feature.
         *
         * <p>Every live subscription of its cohort, kept or left out with why, by subscription id,
         * paged by cursor: what each is proposed, or was written.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<RolloutsListSubscriptionsPage> listSubscriptions(
                final String id,
                final RolloutsListSubscriptionsOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<RolloutSubscriptionList> response =
                    exchangeListSubscriptions(id, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListSubscriptions(response.body(), id, options, requestOptions));
        }

        /**
         * List a subscription's price changes
         *
         * <p>Plan feature.
         *
         * <p>The changes rollouts wrote on the subscription and still ahead of it, by date, as its
         * customer is told them.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PriceChangeList> listSubscriptionPriceChanges(
                final String idOrExternalId) {
            return listSubscriptionPriceChanges(idOrExternalId, RequestOptions.none());
        }

        /**
         * List a subscription's price changes
         *
         * <p>Plan feature.
         *
         * <p>The changes rollouts wrote on the subscription and still ahead of it, by date, as its
         * customer is told them.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PriceChangeList> listSubscriptionPriceChanges(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return Rollouts.this
                    .exchangeListSubscriptionPriceChanges(idOrExternalId, requestOptions)
                    .sendRaw();
        }
    }
}
