// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.ApplyOffer;
import com.meteroid.models.CancelSubscription;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeResult;
import com.meteroid.models.CreateSubscription;
import com.meteroid.models.Subscription;
import com.meteroid.models.SubscriptionList;
import com.meteroid.models.SubscriptionSummary;
import com.meteroid.models.UpcomingInvoice;
import com.meteroid.models.UpdateSubscription;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code subscriptions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SubscriptionsAsync {
    private final Subscriptions sync;
    private final WithRawResponse withRawResponse;

    private final SubscriptionsAmendmentsAsync amendments;

    private final SubscriptionsCouponsAsync coupons;

    private final SubscriptionsEndTermEarlyAsync endTermEarly;

    private final SubscriptionsLevelsAsync levels;

    private final SubscriptionsPlanChangeAsync planChange;

    private final SubscriptionsQuantitiesAsync quantities;

    private final SubscriptionsScheduledChangesAsync scheduledChanges;

    private final SubscriptionsTimelineAsync timeline;

    private final SubscriptionsTrialAsync trial;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SubscriptionsAsync(Subscriptions sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.amendments = new SubscriptionsAmendmentsAsync(sync.amendments());

        this.coupons = new SubscriptionsCouponsAsync(sync.coupons());

        this.endTermEarly = new SubscriptionsEndTermEarlyAsync(sync.endTermEarly());

        this.levels = new SubscriptionsLevelsAsync(sync.levels());

        this.planChange = new SubscriptionsPlanChangeAsync(sync.planChange());

        this.quantities = new SubscriptionsQuantitiesAsync(sync.quantities());

        this.scheduledChanges = new SubscriptionsScheduledChangesAsync(sync.scheduledChanges());

        this.timeline = new SubscriptionsTimelineAsync(sync.timeline());

        this.trial = new SubscriptionsTrialAsync(sync.trial());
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
     * The {@code amendments} operations.
     *
     * @return the operations
     */
    public SubscriptionsAmendmentsAsync amendments() {
        return amendments;
    }

    /**
     * The {@code coupons} operations.
     *
     * @return the operations
     */
    public SubscriptionsCouponsAsync coupons() {
        return coupons;
    }

    /**
     * The {@code end_term_early} operations.
     *
     * @return the operations
     */
    public SubscriptionsEndTermEarlyAsync endTermEarly() {
        return endTermEarly;
    }

    /**
     * The {@code levels} operations.
     *
     * @return the operations
     */
    public SubscriptionsLevelsAsync levels() {
        return levels;
    }

    /**
     * The {@code plan_change} operations.
     *
     * @return the operations
     */
    public SubscriptionsPlanChangeAsync planChange() {
        return planChange;
    }

    /**
     * The {@code quantities} operations.
     *
     * @return the operations
     */
    public SubscriptionsQuantitiesAsync quantities() {
        return quantities;
    }

    /**
     * The {@code scheduled_changes} operations.
     *
     * @return the operations
     */
    public SubscriptionsScheduledChangesAsync scheduledChanges() {
        return scheduledChanges;
    }

    /**
     * The {@code timeline} operations.
     *
     * @return the operations
     */
    public SubscriptionsTimelineAsync timeline() {
        return timeline;
    }

    /**
     * The {@code trial} operations.
     *
     * @return the operations
     */
    public SubscriptionsTrialAsync trial() {
        return trial;
    }

    /**
     * List subscriptions
     *
     * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (charges, quantities, add-ons, coupons, schedule).
     *
     * @return the page, once received
     */
    public CompletableFuture<SubscriptionsListAsyncPage> list() {
        return list(SubscriptionsListOptions.none(), RequestOptions.none());
    }

    /**
     * List subscriptions
     *
     * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (charges, quantities, add-ons, coupons, schedule).
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<SubscriptionsListAsyncPage> list(
            final SubscriptionsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List subscriptions
     *
     * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (charges, quantities, add-ons, coupons, schedule).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<SubscriptionsListAsyncPage> list(final RequestOptions requestOptions) {
        return list(SubscriptionsListOptions.none(), requestOptions);
    }

    /**
     * List subscriptions
     *
     * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (charges, quantities, add-ons, coupons, schedule).
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<SubscriptionsListAsyncPage> list(
            final SubscriptionsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private SubscriptionsListAsyncPage pageOfList(
            SubscriptionList response,
            final SubscriptionsListOptions options,
            final RequestOptions requestOptions) {
        List<SubscriptionSummary> items = Subscriptions.itemsOfList(response);
        String next = Subscriptions.nextOfList(response, items, options.after().orElse(null));
        return new SubscriptionsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a subscription
     *
     * <p>Puts a customer on a plan. It is sold in the customer's currency when the plan sells it,
     * else in the plan's; a <code>currency</code> sent must match. A refused offer or coupon
     * answers its code (<code>already_redeemed</code>, <code>not_redeemable</code>, <code>
     * not_eligible</code>, <code>not_applicable</code>…) at <code>/offer</code> or <code>/coupons/*
     * </code>. A retry with the same <code>Idempotency-Key</code> never creates a second
     * subscription.
     *
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createSubscription the request body
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> create(
            final String idempotencyKey, final CreateSubscription createSubscription) {
        return create(idempotencyKey, createSubscription, RequestOptions.none());
    }

    /**
     * Create a subscription
     *
     * <p>Puts a customer on a plan. It is sold in the customer's currency when the plan sells it,
     * else in the plan's; a <code>currency</code> sent must match. A refused offer or coupon
     * answers its code (<code>already_redeemed</code>, <code>not_redeemable</code>, <code>
     * not_eligible</code>, <code>not_applicable</code>…) at <code>/offer</code> or <code>/coupons/*
     * </code>. A retry with the same <code>Idempotency-Key</code> never creates a second
     * subscription.
     *
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createSubscription the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> create(
            final String idempotencyKey,
            final CreateSubscription createSubscription,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(idempotencyKey, createSubscription, requestOptions).sendAsync();
    }

    /**
     * Get a subscription
     *
     * <p>By id, or by the external id it was created with.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> retrieve(final String idOrExternalId) {
        return retrieve(idOrExternalId, RequestOptions.none());
    }

    /**
     * Get a subscription
     *
     * <p>By id, or by the external id it was created with.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> retrieve(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, requestOptions).sendAsync();
    }

    /**
     * Update a subscription
     *
     * <p>A JSON merge patch: a field left out is unchanged, <code>null</code> clears it. <code>
     * custom_properties</code> merge; <code>entitlement_overrides</code> is replaced whole; the
     * resource changes only before activation. An end date inside a billed period is a cancellation
     * on that date. A refused patch changes nothing. Change the plan, charges and seats through the
     * change endpoints.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param updateSubscription the request body
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> update(
            final String idOrExternalId, final UpdateSubscription updateSubscription) {
        return update(idOrExternalId, updateSubscription, RequestOptions.none());
    }

    /**
     * Update a subscription
     *
     * <p>A JSON merge patch: a field left out is unchanged, <code>null</code> clears it. <code>
     * custom_properties</code> merge; <code>entitlement_overrides</code> is replaced whole; the
     * resource changes only before activation. An end date inside a billed period is a cancellation
     * on that date. A refused patch changes nothing. Change the plan, charges and seats through the
     * change endpoints.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param updateSubscription the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> update(
            final String idOrExternalId,
            final UpdateSubscription updateSubscription,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrExternalId, updateSubscription, requestOptions).sendAsync();
    }

    /**
     * Activate a subscription
     *
     * <p>Starts a subscription created with <code>activation: manual</code>, as its start date
     * would have: it opens its first period and bills it, unless a free trial defers billing to the
     * trial's end. The change result names the invoice issued, if any. An <code>Idempotency-Key
     * </code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> activate(
            final String idOrExternalId, final String idempotencyKey) {
        return activate(idOrExternalId, idempotencyKey, RequestOptions.none());
    }

    /**
     * Activate a subscription
     *
     * <p>Starts a subscription created with <code>activation: manual</code>, as its start date
     * would have: it opens its first period and bills it, unless a free trial defers billing to the
     * trial's end. The change result names the invoice issued, if any. An <code>Idempotency-Key
     * </code> is required.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> activate(
            final String idOrExternalId,
            final String idempotencyKey,
            final RequestOptions requestOptions) {
        return sync.exchangeActivate(idOrExternalId, idempotencyKey, requestOptions).sendAsync();
    }

    /**
     * Cancel a subscription <code>immediate</code> (the period settles through now), at <code>
     * period_end</code>, or on a <code>date</code> (today or later, not after the subscription's
     * end). An immediate cancellation answers the final invoice and its credit note. A new
     * cancellation replaces a scheduled one; <code>POST …/cancel/revoke</code> revokes it. An ended
     * subscription is refused (<code>409</code>). Dated before the day its contract term lets it
     * end, a lock-in refuses it (<code>409</code>); a term with an early-termination fee bills it
     * on the final invoice and keeps the period billed in advance.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param cancelSubscription the request body
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> cancel(
            final String idOrExternalId,
            final String idempotencyKey,
            final CancelSubscription cancelSubscription) {
        return cancel(idOrExternalId, idempotencyKey, cancelSubscription, RequestOptions.none());
    }

    /**
     * Cancel a subscription <code>immediate</code> (the period settles through now), at <code>
     * period_end</code>, or on a <code>date</code> (today or later, not after the subscription's
     * end). An immediate cancellation answers the final invoice and its credit note. A new
     * cancellation replaces a scheduled one; <code>POST …/cancel/revoke</code> revokes it. An ended
     * subscription is refused (<code>409</code>). Dated before the day its contract term lets it
     * end, a lock-in refuses it (<code>409</code>); a term with an early-termination fee bills it
     * on the final invoice and keeps the period billed in advance.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param cancelSubscription the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangeResult> cancel(
            final String idOrExternalId,
            final String idempotencyKey,
            final CancelSubscription cancelSubscription,
            final RequestOptions requestOptions) {
        return sync.exchangeCancel(
                        idOrExternalId, idempotencyKey, cancelSubscription, requestOptions)
                .sendAsync();
    }

    /**
     * Preview a cancellation
     *
     * <p>When the cancellation would take effect, and what it would issue: the invoice settling the
     * period it ends (what was consumed until then) and the credit note giving back the time billed
     * in advance after it, each as the facts with the ending laid over them price it. One that
     * cannot be priced is left out and named in <code>missing</code> (<code>incomplete: true</code>
     * ). A cancellation ending its contract term early reads what that bills (<code>
     * early_termination</code>), its fee and the milestones it bills on the final invoice.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param cancelSubscription the request body
     * @return the response body, once received
     */
    public CompletableFuture<ChangePreview> previewCancellation(
            final String idOrExternalId, final CancelSubscription cancelSubscription) {
        return previewCancellation(idOrExternalId, cancelSubscription, RequestOptions.none());
    }

    /**
     * Preview a cancellation
     *
     * <p>When the cancellation would take effect, and what it would issue: the invoice settling the
     * period it ends (what was consumed until then) and the credit note giving back the time billed
     * in advance after it, each as the facts with the ending laid over them price it. One that
     * cannot be priced is left out and named in <code>missing</code> (<code>incomplete: true</code>
     * ). A cancellation ending its contract term early reads what that bills (<code>
     * early_termination</code>), its fee and the milestones it bills on the final invoice.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param cancelSubscription the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ChangePreview> previewCancellation(
            final String idOrExternalId,
            final CancelSubscription cancelSubscription,
            final RequestOptions requestOptions) {
        return sync.exchangePreviewCancellation(idOrExternalId, cancelSubscription, requestOptions)
                .sendAsync();
    }

    /**
     * Revoke a cancellation
     *
     * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The same
     * as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without listing
     * them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> revokeCancellation(final String idOrExternalId) {
        return revokeCancellation(
                idOrExternalId,
                SubscriptionsRevokeCancellationOptions.none(),
                RequestOptions.none());
    }

    /**
     * Revoke a cancellation
     *
     * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The same
     * as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without listing
     * them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> revokeCancellation(
            final String idOrExternalId, final SubscriptionsRevokeCancellationOptions options) {
        return revokeCancellation(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Revoke a cancellation
     *
     * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The same
     * as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without listing
     * them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> revokeCancellation(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return revokeCancellation(
                idOrExternalId, SubscriptionsRevokeCancellationOptions.none(), requestOptions);
    }

    /**
     * Revoke a cancellation
     *
     * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The same
     * as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without listing
     * them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> revokeCancellation(
            final String idOrExternalId,
            final SubscriptionsRevokeCancellationOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRevokeCancellation(idOrExternalId, options, requestOptions).sendAsync();
    }

    /**
     * End a subscription's grant
     *
     * <p>Ends one grant of the subscription's offer now: - a discount stops applying to invoices
     * finalized from now; issued ones keep it; - credit ends, the rest lapsing as at expiry; - an
     * entitlement or a dated add-on's free window ends today.
     *
     * <p>Sends <code>offer.grant_ended</code> once, reason <code>revoked</code>. On a subscription
     * not started, a grant that applied nothing yet is refused (<code>not_applicable</code>):
     * cancel the subscription instead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> endGrant(final String idOrExternalId, final String id) {
        return endGrant(
                idOrExternalId, id, SubscriptionsEndGrantOptions.none(), RequestOptions.none());
    }

    /**
     * End a subscription's grant
     *
     * <p>Ends one grant of the subscription's offer now: - a discount stops applying to invoices
     * finalized from now; issued ones keep it; - credit ends, the rest lapsing as at expiry; - an
     * entitlement or a dated add-on's free window ends today.
     *
     * <p>Sends <code>offer.grant_ended</code> once, reason <code>revoked</code>. On a subscription
     * not started, a grant that applied nothing yet is refused (<code>not_applicable</code>):
     * cancel the subscription instead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> endGrant(
            final String idOrExternalId,
            final String id,
            final SubscriptionsEndGrantOptions options) {
        return endGrant(idOrExternalId, id, options, RequestOptions.none());
    }

    /**
     * End a subscription's grant
     *
     * <p>Ends one grant of the subscription's offer now: - a discount stops applying to invoices
     * finalized from now; issued ones keep it; - credit ends, the rest lapsing as at expiry; - an
     * entitlement or a dated add-on's free window ends today.
     *
     * <p>Sends <code>offer.grant_ended</code> once, reason <code>revoked</code>. On a subscription
     * not started, a grant that applied nothing yet is refused (<code>not_applicable</code>):
     * cancel the subscription instead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> endGrant(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return endGrant(idOrExternalId, id, SubscriptionsEndGrantOptions.none(), requestOptions);
    }

    /**
     * End a subscription's grant
     *
     * <p>Ends one grant of the subscription's offer now: - a discount stops applying to invoices
     * finalized from now; issued ones keep it; - credit ends, the rest lapsing as at expiry; - an
     * entitlement or a dated add-on's free window ends today.
     *
     * <p>Sends <code>offer.grant_ended</code> once, reason <code>revoked</code>. On a subscription
     * not started, a grant that applied nothing yet is refused (<code>not_applicable</code>):
     * cancel the subscription instead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> endGrant(
            final String idOrExternalId,
            final String id,
            final SubscriptionsEndGrantOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeEndGrant(idOrExternalId, id, options, requestOptions).sendAsync();
    }

    /**
     * Apply an offer to a subscription
     *
     * <p>Plan feature.
     *
     * <p>Gives a running subscription (active or in its trial, no cancellation or plan change
     * pending) a catalog offer's grants now: from today, its discounts from the next period, the
     * period in course billed as it is. Refused for an offer with a trial, one the subscription
     * has, one the customer was already given, or discounts that would start after the
     * subscription's end.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param applyOffer the request body
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> applyOffer(
            final String idOrExternalId, final String idempotencyKey, final ApplyOffer applyOffer) {
        return applyOffer(idOrExternalId, idempotencyKey, applyOffer, RequestOptions.none());
    }

    /**
     * Apply an offer to a subscription
     *
     * <p>Plan feature.
     *
     * <p>Gives a running subscription (active or in its trial, no cancellation or plan change
     * pending) a catalog offer's grants now: from today, its discounts from the next period, the
     * period in course billed as it is. Refused for an offer with a trial, one the subscription
     * has, one the customer was already given, or discounts that would start after the
     * subscription's end.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param applyOffer the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> applyOffer(
            final String idOrExternalId,
            final String idempotencyKey,
            final ApplyOffer applyOffer,
            final RequestOptions requestOptions) {
        return sync.exchangeApplyOffer(idOrExternalId, idempotencyKey, applyOffer, requestOptions)
                .sendAsync();
    }

    /**
     * Get a subscription's upcoming invoice
     *
     * <p>The next invoice as it would be issued today; nothing is written. It holds the next
     * period's fixed charges, this period's usage so far, discounts, tax and any scheduled change.
     * Applied credit is an estimate. For where usage is heading, read the subscription's usage (
     * <code>projected_costs</code>). Counts towards the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<UpcomingInvoice> retrieveUpcomingInvoice(final String idOrExternalId) {
        return retrieveUpcomingInvoice(idOrExternalId, RequestOptions.none());
    }

    /**
     * Get a subscription's upcoming invoice
     *
     * <p>The next invoice as it would be issued today; nothing is written. It holds the next
     * period's fixed charges, this period's usage so far, discounts, tax and any scheduled change.
     * Applied credit is an estimate. For where usage is heading, read the subscription's usage (
     * <code>projected_costs</code>). Counts towards the usage reads' rate limit.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UpcomingInvoice> retrieveUpcomingInvoice(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveUpcomingInvoice(idOrExternalId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code amendments} operations.
         *
         * @return the operations
         */
        public SubscriptionsAmendmentsAsync.WithRawResponse amendments() {
            return SubscriptionsAsync.this.amendments.withRawResponse();
        }

        /**
         * The {@code coupons} operations.
         *
         * @return the operations
         */
        public SubscriptionsCouponsAsync.WithRawResponse coupons() {
            return SubscriptionsAsync.this.coupons.withRawResponse();
        }

        /**
         * The {@code end_term_early} operations.
         *
         * @return the operations
         */
        public SubscriptionsEndTermEarlyAsync.WithRawResponse endTermEarly() {
            return SubscriptionsAsync.this.endTermEarly.withRawResponse();
        }

        /**
         * The {@code levels} operations.
         *
         * @return the operations
         */
        public SubscriptionsLevelsAsync.WithRawResponse levels() {
            return SubscriptionsAsync.this.levels.withRawResponse();
        }

        /**
         * The {@code plan_change} operations.
         *
         * @return the operations
         */
        public SubscriptionsPlanChangeAsync.WithRawResponse planChange() {
            return SubscriptionsAsync.this.planChange.withRawResponse();
        }

        /**
         * The {@code quantities} operations.
         *
         * @return the operations
         */
        public SubscriptionsQuantitiesAsync.WithRawResponse quantities() {
            return SubscriptionsAsync.this.quantities.withRawResponse();
        }

        /**
         * The {@code scheduled_changes} operations.
         *
         * @return the operations
         */
        public SubscriptionsScheduledChangesAsync.WithRawResponse scheduledChanges() {
            return SubscriptionsAsync.this.scheduledChanges.withRawResponse();
        }

        /**
         * The {@code timeline} operations.
         *
         * @return the operations
         */
        public SubscriptionsTimelineAsync.WithRawResponse timeline() {
            return SubscriptionsAsync.this.timeline.withRawResponse();
        }

        /**
         * The {@code trial} operations.
         *
         * @return the operations
         */
        public SubscriptionsTrialAsync.WithRawResponse trial() {
            return SubscriptionsAsync.this.trial.withRawResponse();
        }

        /**
         * List subscriptions
         *
         * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by
         * cursor, without what is read on a single one (charges, quantities, add-ons, coupons,
         * schedule).
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SubscriptionsListAsyncPage>> list() {
            return list(SubscriptionsListOptions.none(), RequestOptions.none());
        }

        /**
         * List subscriptions
         *
         * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by
         * cursor, without what is read on a single one (charges, quantities, add-ons, coupons,
         * schedule).
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SubscriptionsListAsyncPage>> list(
                final SubscriptionsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List subscriptions
         *
         * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by
         * cursor, without what is read on a single one (charges, quantities, add-ons, coupons,
         * schedule).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SubscriptionsListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(SubscriptionsListOptions.none(), requestOptions);
        }

        /**
         * List subscriptions
         *
         * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by
         * cursor, without what is read on a single one (charges, quantities, add-ons, coupons,
         * schedule).
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SubscriptionsListAsyncPage>> list(
                final SubscriptionsListOptions options, final RequestOptions requestOptions) {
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
         * Create a subscription
         *
         * <p>Puts a customer on a plan. It is sold in the customer's currency when the plan sells
         * it, else in the plan's; a <code>currency</code> sent must match. A refused offer or
         * coupon answers its code (<code>already_redeemed</code>, <code>not_redeemable</code>,
         * <code>not_eligible</code>, <code>not_applicable</code>…) at <code>/offer</code> or <code>
         * /coupons/*</code>. A retry with the same <code>Idempotency-Key</code> never creates a
         * second subscription.
         *
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createSubscription the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> create(
                final String idempotencyKey, final CreateSubscription createSubscription) {
            return create(idempotencyKey, createSubscription, RequestOptions.none());
        }

        /**
         * Create a subscription
         *
         * <p>Puts a customer on a plan. It is sold in the customer's currency when the plan sells
         * it, else in the plan's; a <code>currency</code> sent must match. A refused offer or
         * coupon answers its code (<code>already_redeemed</code>, <code>not_redeemable</code>,
         * <code>not_eligible</code>, <code>not_applicable</code>…) at <code>/offer</code> or <code>
         * /coupons/*</code>. A retry with the same <code>Idempotency-Key</code> never creates a
         * second subscription.
         *
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createSubscription the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> create(
                final String idempotencyKey,
                final CreateSubscription createSubscription,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(idempotencyKey, createSubscription, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a subscription
         *
         * <p>By id, or by the external id it was created with.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> retrieve(final String idOrExternalId) {
            return retrieve(idOrExternalId, RequestOptions.none());
        }

        /**
         * Get a subscription
         *
         * <p>By id, or by the external id it was created with.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> retrieve(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, requestOptions).sendRawAsync();
        }

        /**
         * Update a subscription
         *
         * <p>A JSON merge patch: a field left out is unchanged, <code>null</code> clears it. <code>
         * custom_properties</code> merge; <code>entitlement_overrides</code> is replaced whole; the
         * resource changes only before activation. An end date inside a billed period is a
         * cancellation on that date. A refused patch changes nothing. Change the plan, charges and
         * seats through the change endpoints.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param updateSubscription the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> update(
                final String idOrExternalId, final UpdateSubscription updateSubscription) {
            return update(idOrExternalId, updateSubscription, RequestOptions.none());
        }

        /**
         * Update a subscription
         *
         * <p>A JSON merge patch: a field left out is unchanged, <code>null</code> clears it. <code>
         * custom_properties</code> merge; <code>entitlement_overrides</code> is replaced whole; the
         * resource changes only before activation. An end date inside a billed period is a
         * cancellation on that date. A refused patch changes nothing. Change the plan, charges and
         * seats through the change endpoints.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param updateSubscription the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> update(
                final String idOrExternalId,
                final UpdateSubscription updateSubscription,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrExternalId, updateSubscription, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Activate a subscription
         *
         * <p>Starts a subscription created with <code>activation: manual</code>, as its start date
         * would have: it opens its first period and bills it, unless a free trial defers billing to
         * the trial's end. The change result names the invoice issued, if any. An <code>
         * Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> activate(
                final String idOrExternalId, final String idempotencyKey) {
            return activate(idOrExternalId, idempotencyKey, RequestOptions.none());
        }

        /**
         * Activate a subscription
         *
         * <p>Starts a subscription created with <code>activation: manual</code>, as its start date
         * would have: it opens its first period and bills it, unless a free trial defers billing to
         * the trial's end. The change result names the invoice issued, if any. An <code>
         * Idempotency-Key</code> is required.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> activate(
                final String idOrExternalId,
                final String idempotencyKey,
                final RequestOptions requestOptions) {
            return sync.exchangeActivate(idOrExternalId, idempotencyKey, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Cancel a subscription <code>immediate</code> (the period settles through now), at <code>
         * period_end</code>, or on a <code>date</code> (today or later, not after the
         * subscription's end). An immediate cancellation answers the final invoice and its credit
         * note. A new cancellation replaces a scheduled one; <code>POST …/cancel/revoke</code>
         * revokes it. An ended subscription is refused (<code>409</code>). Dated before the day its
         * contract term lets it end, a lock-in refuses it (<code>409</code>); a term with an
         * early-termination fee bills it on the final invoice and keeps the period billed in
         * advance.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param cancelSubscription the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> cancel(
                final String idOrExternalId,
                final String idempotencyKey,
                final CancelSubscription cancelSubscription) {
            return cancel(
                    idOrExternalId, idempotencyKey, cancelSubscription, RequestOptions.none());
        }

        /**
         * Cancel a subscription <code>immediate</code> (the period settles through now), at <code>
         * period_end</code>, or on a <code>date</code> (today or later, not after the
         * subscription's end). An immediate cancellation answers the final invoice and its credit
         * note. A new cancellation replaces a scheduled one; <code>POST …/cancel/revoke</code>
         * revokes it. An ended subscription is refused (<code>409</code>). Dated before the day its
         * contract term lets it end, a lock-in refuses it (<code>409</code>); a term with an
         * early-termination fee bills it on the final invoice and keeps the period billed in
         * advance.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param cancelSubscription the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeResult>> cancel(
                final String idOrExternalId,
                final String idempotencyKey,
                final CancelSubscription cancelSubscription,
                final RequestOptions requestOptions) {
            return sync.exchangeCancel(
                            idOrExternalId, idempotencyKey, cancelSubscription, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Preview a cancellation
         *
         * <p>When the cancellation would take effect, and what it would issue: the invoice settling
         * the period it ends (what was consumed until then) and the credit note giving back the
         * time billed in advance after it, each as the facts with the ending laid over them price
         * it. One that cannot be priced is left out and named in <code>missing</code> (<code>
         * incomplete: true</code>). A cancellation ending its contract term early reads what that
         * bills (<code>early_termination</code>), its fee and the milestones it bills on the final
         * invoice.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param cancelSubscription the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangePreview>> previewCancellation(
                final String idOrExternalId, final CancelSubscription cancelSubscription) {
            return previewCancellation(idOrExternalId, cancelSubscription, RequestOptions.none());
        }

        /**
         * Preview a cancellation
         *
         * <p>When the cancellation would take effect, and what it would issue: the invoice settling
         * the period it ends (what was consumed until then) and the credit note giving back the
         * time billed in advance after it, each as the facts with the ending laid over them price
         * it. One that cannot be priced is left out and named in <code>missing</code> (<code>
         * incomplete: true</code>). A cancellation ending its contract term early reads what that
         * bills (<code>early_termination</code>), its fee and the milestones it bills on the final
         * invoice.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param cancelSubscription the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangePreview>> previewCancellation(
                final String idOrExternalId,
                final CancelSubscription cancelSubscription,
                final RequestOptions requestOptions) {
            return sync.exchangePreviewCancellation(
                            idOrExternalId, cancelSubscription, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Revoke a cancellation
         *
         * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The
         * same as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without
         * listing them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> revokeCancellation(
                final String idOrExternalId) {
            return revokeCancellation(
                    idOrExternalId,
                    SubscriptionsRevokeCancellationOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Revoke a cancellation
         *
         * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The
         * same as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without
         * listing them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> revokeCancellation(
                final String idOrExternalId, final SubscriptionsRevokeCancellationOptions options) {
            return revokeCancellation(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Revoke a cancellation
         *
         * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The
         * same as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without
         * listing them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> revokeCancellation(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return revokeCancellation(
                    idOrExternalId, SubscriptionsRevokeCancellationOptions.none(), requestOptions);
        }

        /**
         * Revoke a cancellation
         *
         * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The
         * same as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without
         * listing them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> revokeCancellation(
                final String idOrExternalId,
                final SubscriptionsRevokeCancellationOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRevokeCancellation(idOrExternalId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * End a subscription's grant
         *
         * <p>Ends one grant of the subscription's offer now: - a discount stops applying to
         * invoices finalized from now; issued ones keep it; - credit ends, the rest lapsing as at
         * expiry; - an entitlement or a dated add-on's free window ends today.
         *
         * <p>Sends <code>offer.grant_ended</code> once, reason <code>revoked</code>. On a
         * subscription not started, a grant that applied nothing yet is refused (<code>
         * not_applicable</code>): cancel the subscription instead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> endGrant(
                final String idOrExternalId, final String id) {
            return endGrant(
                    idOrExternalId, id, SubscriptionsEndGrantOptions.none(), RequestOptions.none());
        }

        /**
         * End a subscription's grant
         *
         * <p>Ends one grant of the subscription's offer now: - a discount stops applying to
         * invoices finalized from now; issued ones keep it; - credit ends, the rest lapsing as at
         * expiry; - an entitlement or a dated add-on's free window ends today.
         *
         * <p>Sends <code>offer.grant_ended</code> once, reason <code>revoked</code>. On a
         * subscription not started, a grant that applied nothing yet is refused (<code>
         * not_applicable</code>): cancel the subscription instead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> endGrant(
                final String idOrExternalId,
                final String id,
                final SubscriptionsEndGrantOptions options) {
            return endGrant(idOrExternalId, id, options, RequestOptions.none());
        }

        /**
         * End a subscription's grant
         *
         * <p>Ends one grant of the subscription's offer now: - a discount stops applying to
         * invoices finalized from now; issued ones keep it; - credit ends, the rest lapsing as at
         * expiry; - an entitlement or a dated add-on's free window ends today.
         *
         * <p>Sends <code>offer.grant_ended</code> once, reason <code>revoked</code>. On a
         * subscription not started, a grant that applied nothing yet is refused (<code>
         * not_applicable</code>): cancel the subscription instead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> endGrant(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return endGrant(
                    idOrExternalId, id, SubscriptionsEndGrantOptions.none(), requestOptions);
        }

        /**
         * End a subscription's grant
         *
         * <p>Ends one grant of the subscription's offer now: - a discount stops applying to
         * invoices finalized from now; issued ones keep it; - credit ends, the rest lapsing as at
         * expiry; - an entitlement or a dated add-on's free window ends today.
         *
         * <p>Sends <code>offer.grant_ended</code> once, reason <code>revoked</code>. On a
         * subscription not started, a grant that applied nothing yet is refused (<code>
         * not_applicable</code>): cancel the subscription instead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> endGrant(
                final String idOrExternalId,
                final String id,
                final SubscriptionsEndGrantOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeEndGrant(idOrExternalId, id, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Apply an offer to a subscription
         *
         * <p>Plan feature.
         *
         * <p>Gives a running subscription (active or in its trial, no cancellation or plan change
         * pending) a catalog offer's grants now: from today, its discounts from the next period,
         * the period in course billed as it is. Refused for an offer with a trial, one the
         * subscription has, one the customer was already given, or discounts that would start after
         * the subscription's end.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param applyOffer the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> applyOffer(
                final String idOrExternalId,
                final String idempotencyKey,
                final ApplyOffer applyOffer) {
            return applyOffer(idOrExternalId, idempotencyKey, applyOffer, RequestOptions.none());
        }

        /**
         * Apply an offer to a subscription
         *
         * <p>Plan feature.
         *
         * <p>Gives a running subscription (active or in its trial, no cancellation or plan change
         * pending) a catalog offer's grants now: from today, its discounts from the next period,
         * the period in course billed as it is. Refused for an offer with a trial, one the
         * subscription has, one the customer was already given, or discounts that would start after
         * the subscription's end.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param applyOffer the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> applyOffer(
                final String idOrExternalId,
                final String idempotencyKey,
                final ApplyOffer applyOffer,
                final RequestOptions requestOptions) {
            return sync.exchangeApplyOffer(
                            idOrExternalId, idempotencyKey, applyOffer, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a subscription's upcoming invoice
         *
         * <p>The next invoice as it would be issued today; nothing is written. It holds the next
         * period's fixed charges, this period's usage so far, discounts, tax and any scheduled
         * change. Applied credit is an estimate. For where usage is heading, read the
         * subscription's usage (<code>projected_costs</code>). Counts towards the usage reads' rate
         * limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UpcomingInvoice>> retrieveUpcomingInvoice(
                final String idOrExternalId) {
            return retrieveUpcomingInvoice(idOrExternalId, RequestOptions.none());
        }

        /**
         * Get a subscription's upcoming invoice
         *
         * <p>The next invoice as it would be issued today; nothing is written. It holds the next
         * period's fixed charges, this period's usage so far, discounts, tax and any scheduled
         * change. Applied credit is an estimate. For where usage is heading, read the
         * subscription's usage (<code>projected_costs</code>). Counts towards the usage reads' rate
         * limit.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UpcomingInvoice>> retrieveUpcomingInvoice(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveUpcomingInvoice(idOrExternalId, requestOptions)
                    .sendRawAsync();
        }
    }
}
