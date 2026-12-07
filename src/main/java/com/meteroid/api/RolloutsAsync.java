// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CancelRollout;
import com.meteroid.models.CreateRollout;
import com.meteroid.models.PriceChangeList;
import com.meteroid.models.Rollout;
import com.meteroid.models.RolloutList;
import com.meteroid.models.RolloutSubscription;
import com.meteroid.models.RolloutSubscriptionList;
import com.meteroid.models.ScheduleRollout;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code rollouts} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RolloutsAsync {
    private final Rollouts sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RolloutsAsync(Rollouts sync) {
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
     * List rollouts
     *
     * <p>Plan feature.
     *
     * <p>The tenant's rollouts, newest first unless <code>order=asc</code>, paged by cursor.
     *
     * @return the page, once received
     */
    public CompletableFuture<RolloutsListAsyncPage> list() {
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
     * @return the page, once received
     */
    public CompletableFuture<RolloutsListAsyncPage> list(final RolloutsListOptions options) {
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
     * @return the page, once received
     */
    public CompletableFuture<RolloutsListAsyncPage> list(final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<RolloutsListAsyncPage> list(
            final RolloutsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private RolloutsListAsyncPage pageOfList(
            RolloutList response,
            final RolloutsListOptions options,
            final RequestOptions requestOptions) {
        List<Rollout> items = Rollouts.itemsOfList(response);
        String next = Rollouts.nextOfList(response, items, options.after().orElse(null));
        return new RolloutsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> create(final CreateRollout createRollout) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> create(
            final CreateRollout createRollout, final RolloutsCreateOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> create(
            final CreateRollout createRollout, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> create(
            final CreateRollout createRollout,
            final RolloutsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createRollout, options, requestOptions).sendAsync();
    }

    /**
     * Get a rollout
     *
     * <p>Plan feature.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a rollout
     *
     * <p>Plan feature.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> cancel(final String id, final CancelRollout cancelRollout) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> cancel(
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> cancel(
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> cancel(
            final String id,
            final CancelRollout cancelRollout,
            final RolloutsCancelOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCancel(id, cancelRollout, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> schedule(
            final String id, final ScheduleRollout scheduleRollout) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> schedule(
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> schedule(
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
     * @return the response body, once received
     */
    public CompletableFuture<Rollout> schedule(
            final String id,
            final ScheduleRollout scheduleRollout,
            final RolloutsScheduleOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeSchedule(id, scheduleRollout, options, requestOptions).sendAsync();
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
     * @return the page, once received
     */
    public CompletableFuture<RolloutsListSubscriptionsAsyncPage> listSubscriptions(
            final String id) {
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
     * @return the page, once received
     */
    public CompletableFuture<RolloutsListSubscriptionsAsyncPage> listSubscriptions(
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
     * @return the page, once received
     */
    public CompletableFuture<RolloutsListSubscriptionsAsyncPage> listSubscriptions(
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
     * @return the page, once received
     */
    public CompletableFuture<RolloutsListSubscriptionsAsyncPage> listSubscriptions(
            final String id,
            final RolloutsListSubscriptionsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListSubscriptions(id, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfListSubscriptions(response, id, options, requestOptions));
    }

    private RolloutsListSubscriptionsAsyncPage pageOfListSubscriptions(
            RolloutSubscriptionList response,
            final String id,
            final RolloutsListSubscriptionsOptions options,
            final RequestOptions requestOptions) {
        List<RolloutSubscription> items = Rollouts.itemsOfListSubscriptions(response);
        String next =
                Rollouts.nextOfListSubscriptions(response, items, options.after().orElse(null));
        return new RolloutsListSubscriptionsAsyncPage(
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

    /**
     * List a subscription's price changes
     *
     * <p>Plan feature.
     *
     * <p>The changes rollouts wrote on the subscription and still ahead of it, by date, as its
     * customer is told them.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PriceChangeList> listSubscriptionPriceChanges(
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
     * @return the response body, once received
     */
    public CompletableFuture<PriceChangeList> listSubscriptionPriceChanges(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangeListSubscriptionPriceChanges(idOrExternalId, requestOptions)
                .sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RolloutsListAsyncPage>> list() {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RolloutsListAsyncPage>> list(
                final RolloutsListOptions options) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RolloutsListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RolloutsListAsyncPage>> list(
                final RolloutsListOptions options, final RequestOptions requestOptions) {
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
         * Create a rollout
         *
         * <p>Plan feature.
         *
         * <p>A draft, its dry run: each live subscription of the cohort is prepared in the
         * background, its proposal read in <code>GET /rollouts/{id}/subscriptions</code>. Nothing
         * is written on a subscription until the rollout is scheduled.
         *
         * @param createRollout the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> create(final CreateRollout createRollout) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> create(
                final CreateRollout createRollout,
                final RolloutsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createRollout, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a rollout
         *
         * <p>Plan feature.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a rollout
         *
         * <p>Plan feature.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> cancel(
                final String id, final CancelRollout cancelRollout) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> cancel(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> cancel(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> cancel(
                final String id,
                final CancelRollout cancelRollout,
                final RolloutsCancelOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCancel(id, cancelRollout, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> schedule(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> schedule(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> schedule(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Rollout>> schedule(
                final String id,
                final ScheduleRollout scheduleRollout,
                final RolloutsScheduleOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeSchedule(id, scheduleRollout, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RolloutsListSubscriptionsAsyncPage>> listSubscriptions(
                final String id) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RolloutsListSubscriptionsAsyncPage>> listSubscriptions(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RolloutsListSubscriptionsAsyncPage>> listSubscriptions(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RolloutsListSubscriptionsAsyncPage>> listSubscriptions(
                final String id,
                final RolloutsListSubscriptionsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListSubscriptions(id, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListSubscriptions(
                                                    response.body(), id, options, requestOptions)));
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PriceChangeList>> listSubscriptionPriceChanges(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PriceChangeList>> listSubscriptionPriceChanges(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangeListSubscriptionPriceChanges(idOrExternalId, requestOptions)
                    .sendRawAsync();
        }
    }
}
