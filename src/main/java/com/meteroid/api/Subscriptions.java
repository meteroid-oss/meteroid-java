// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.ApplyOffer;
import com.meteroid.models.CancelSubscription;
import com.meteroid.models.ChangePreview;
import com.meteroid.models.ChangeResult;
import com.meteroid.models.CreateSubscription;
import com.meteroid.models.Order;
import com.meteroid.models.Subscription;
import com.meteroid.models.SubscriptionList;
import com.meteroid.models.SubscriptionStatus;
import com.meteroid.models.SubscriptionSummary;
import com.meteroid.models.TrialListParam;
import com.meteroid.models.UpcomingInvoice;
import com.meteroid.models.UpdateSubscription;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

/**
 * The {@code subscriptions} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Subscriptions {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final SubscriptionsAmendments amendments;

    private final SubscriptionsCoupons coupons;

    private final SubscriptionsEndTermEarly endTermEarly;

    private final SubscriptionsLevels levels;

    private final SubscriptionsPlanChange planChange;

    private final SubscriptionsQuantities quantities;

    private final SubscriptionsScheduledChanges scheduledChanges;

    private final SubscriptionsTimeline timeline;

    private final SubscriptionsTrial trial;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Subscriptions(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.amendments = new SubscriptionsAmendments(client);

        this.coupons = new SubscriptionsCoupons(client);

        this.endTermEarly = new SubscriptionsEndTermEarly(client);

        this.levels = new SubscriptionsLevels(client);

        this.planChange = new SubscriptionsPlanChange(client);

        this.quantities = new SubscriptionsQuantities(client);

        this.scheduledChanges = new SubscriptionsScheduledChanges(client);

        this.timeline = new SubscriptionsTimeline(client);

        this.trial = new SubscriptionsTrial(client);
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
    public SubscriptionsAmendments amendments() {
        return amendments;
    }

    /**
     * The {@code coupons} operations.
     *
     * @return the operations
     */
    public SubscriptionsCoupons coupons() {
        return coupons;
    }

    /**
     * The {@code end_term_early} operations.
     *
     * @return the operations
     */
    public SubscriptionsEndTermEarly endTermEarly() {
        return endTermEarly;
    }

    /**
     * The {@code levels} operations.
     *
     * @return the operations
     */
    public SubscriptionsLevels levels() {
        return levels;
    }

    /**
     * The {@code plan_change} operations.
     *
     * @return the operations
     */
    public SubscriptionsPlanChange planChange() {
        return planChange;
    }

    /**
     * The {@code quantities} operations.
     *
     * @return the operations
     */
    public SubscriptionsQuantities quantities() {
        return quantities;
    }

    /**
     * The {@code scheduled_changes} operations.
     *
     * @return the operations
     */
    public SubscriptionsScheduledChanges scheduledChanges() {
        return scheduledChanges;
    }

    /**
     * The {@code timeline} operations.
     *
     * @return the operations
     */
    public SubscriptionsTimeline timeline() {
        return timeline;
    }

    /**
     * The {@code trial} operations.
     *
     * @return the operations
     */
    public SubscriptionsTrial trial() {
        return trial;
    }

    /**
     * List subscriptions
     *
     * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (charges, quantities, add-ons, coupons, schedule).
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public SubscriptionsListPage list() {
        return list(SubscriptionsListOptions.none(), RequestOptions.none());
    }

    /**
     * List subscriptions
     *
     * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (charges, quantities, add-ons, coupons, schedule).
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public SubscriptionsListPage list(final SubscriptionsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List subscriptions
     *
     * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (charges, quantities, add-ons, coupons, schedule).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public SubscriptionsListPage list(final RequestOptions requestOptions) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public SubscriptionsListPage list(
            final SubscriptionsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<SubscriptionList> exchangeList(
            final SubscriptionsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/subscriptions");
        String value1 = options.customer().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("customer", value1);
        }
        String value2 = options.plan().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("plan", value2);
        }
        List<SubscriptionStatus> value3 = options.status().orElse(null);
        if (value3 != null) {
            Utils.addExplodedQueryParameter(url, "status", value3);
        }
        OffsetDateTime value4 = options.updatedAfter().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("updated_after", Utils.serializeQueryParam(value4));
        }
        OffsetDateTime value5 = options.createdAfter().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("created_after", Utils.serializeQueryParam(value5));
        }
        OffsetDateTime value6 = options.createdBefore().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("created_before", Utils.serializeQueryParam(value6));
        }
        TrialListParam value7 = options.trial().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("trial", Utils.serializeQueryParam(value7));
        }
        Integer value8 = options.trialEndsWithinDays().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("trial_ends_within_days", Utils.serializeQueryParam(value8));
        }
        Integer value9 = options.limit().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value9));
        }
        String value10 = options.after().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("after", value10);
        }
        Order value11 = options.order().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value11));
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
                .returning(SubscriptionList.class);
    }

    private SubscriptionsListPage pageOfList(
            SubscriptionList response,
            final SubscriptionsListOptions options,
            final RequestOptions requestOptions) {
        List<SubscriptionSummary> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new SubscriptionsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<SubscriptionSummary> itemsOfList(SubscriptionList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(
            SubscriptionList response, List<SubscriptionSummary> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public Subscription create(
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
     * @return the response body
     */
    public Subscription create(
            final String idempotencyKey,
            final CreateSubscription createSubscription,
            final RequestOptions requestOptions) {
        return exchangeCreate(idempotencyKey, createSubscription, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeCreate(
            final String idempotencyKey,
            final CreateSubscription createSubscription,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(createSubscription, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/subscriptions").build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(createSubscription)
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
                .returning(Subscription.class);
    }

    /**
     * Get a subscription
     *
     * <p>By id, or by the external id it was created with.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public Subscription retrieve(final String idOrExternalId) {
        return retrieve(idOrExternalId, RequestOptions.none());
    }

    /**
     * Get a subscription
     *
     * <p>By id, or by the external id it was created with.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Subscription retrieve(final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeRetrieve(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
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
                .returning(Subscription.class);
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
     * @return the response body
     */
    public Subscription update(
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
     * @return the response body
     */
    public Subscription update(
            final String idOrExternalId,
            final UpdateSubscription updateSubscription,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrExternalId, updateSubscription, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeUpdate(
            final String idOrExternalId,
            final UpdateSubscription updateSubscription,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(updateSubscription, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .build();
        return client.call("PATCH", url)
                .json(updateSubscription)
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
                .returning(Subscription.class);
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
     * @return the response body
     */
    public ChangeResult activate(final String idOrExternalId, final String idempotencyKey) {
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
     * @return the response body
     */
    public ChangeResult activate(
            final String idOrExternalId,
            final String idempotencyKey,
            final RequestOptions requestOptions) {
        return exchangeActivate(idOrExternalId, idempotencyKey, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ChangeResult> exchangeActivate(
            final String idOrExternalId,
            final String idempotencyKey,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("activate")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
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
                .returning(ChangeResult.class);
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
     * @return the response body
     */
    public ChangeResult cancel(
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
     * @return the response body
     */
    public ChangeResult cancel(
            final String idOrExternalId,
            final String idempotencyKey,
            final CancelSubscription cancelSubscription,
            final RequestOptions requestOptions) {
        return exchangeCancel(idOrExternalId, idempotencyKey, cancelSubscription, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<ChangeResult> exchangeCancel(
            final String idOrExternalId,
            final String idempotencyKey,
            final CancelSubscription cancelSubscription,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(cancelSubscription, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("cancel")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(cancelSubscription)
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
                .returning(ChangeResult.class);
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
     * @return the response body
     */
    public ChangePreview previewCancellation(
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
     * @return the response body
     */
    public ChangePreview previewCancellation(
            final String idOrExternalId,
            final CancelSubscription cancelSubscription,
            final RequestOptions requestOptions) {
        return exchangePreviewCancellation(idOrExternalId, cancelSubscription, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<ChangePreview> exchangePreviewCancellation(
            final String idOrExternalId,
            final CancelSubscription cancelSubscription,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(cancelSubscription, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("cancel/preview")
                        .build();
        return client.call("POST", url)
                .json(cancelSubscription)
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
                .returning(ChangePreview.class);
    }

    /**
     * Revoke a cancellation
     *
     * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The same
     * as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without listing
     * them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public Subscription revokeCancellation(final String idOrExternalId) {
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
     * @return the response body
     */
    public Subscription revokeCancellation(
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
     * @return the response body
     */
    public Subscription revokeCancellation(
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
     * @return the response body
     */
    public Subscription revokeCancellation(
            final String idOrExternalId,
            final SubscriptionsRevokeCancellationOptions options,
            final RequestOptions requestOptions) {
        return exchangeRevokeCancellation(idOrExternalId, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeRevokeCancellation(
            final String idOrExternalId,
            final SubscriptionsRevokeCancellationOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("cancel/revoke")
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
                .returning(Subscription.class);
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
     * @return the response body
     */
    public Subscription endGrant(final String idOrExternalId, final String id) {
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
     * @return the response body
     */
    public Subscription endGrant(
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
     * @return the response body
     */
    public Subscription endGrant(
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
     * @return the response body
     */
    public Subscription endGrant(
            final String idOrExternalId,
            final String id,
            final SubscriptionsEndGrantOptions options,
            final RequestOptions requestOptions) {
        return exchangeEndGrant(idOrExternalId, id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeEndGrant(
            final String idOrExternalId,
            final String id,
            final SubscriptionsEndGrantOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("grants")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("end")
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
                .returning(Subscription.class);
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
     * @return the response body
     */
    public Subscription applyOffer(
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
     * @return the response body
     */
    public Subscription applyOffer(
            final String idOrExternalId,
            final String idempotencyKey,
            final ApplyOffer applyOffer,
            final RequestOptions requestOptions) {
        return exchangeApplyOffer(idOrExternalId, idempotencyKey, applyOffer, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeApplyOffer(
            final String idOrExternalId,
            final String idempotencyKey,
            final ApplyOffer applyOffer,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(applyOffer, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("offers")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(applyOffer)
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
                .returning(Subscription.class);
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
     * @return the response body
     */
    public UpcomingInvoice retrieveUpcomingInvoice(final String idOrExternalId) {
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
     * @return the response body
     */
    public UpcomingInvoice retrieveUpcomingInvoice(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangeRetrieveUpcomingInvoice(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<UpcomingInvoice> exchangeRetrieveUpcomingInvoice(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("upcoming-invoice")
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
                .returning(UpcomingInvoice.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code amendments} operations.
         *
         * @return the operations
         */
        public SubscriptionsAmendments.WithRawResponse amendments() {
            return Subscriptions.this.amendments.withRawResponse();
        }

        /**
         * The {@code coupons} operations.
         *
         * @return the operations
         */
        public SubscriptionsCoupons.WithRawResponse coupons() {
            return Subscriptions.this.coupons.withRawResponse();
        }

        /**
         * The {@code end_term_early} operations.
         *
         * @return the operations
         */
        public SubscriptionsEndTermEarly.WithRawResponse endTermEarly() {
            return Subscriptions.this.endTermEarly.withRawResponse();
        }

        /**
         * The {@code levels} operations.
         *
         * @return the operations
         */
        public SubscriptionsLevels.WithRawResponse levels() {
            return Subscriptions.this.levels.withRawResponse();
        }

        /**
         * The {@code plan_change} operations.
         *
         * @return the operations
         */
        public SubscriptionsPlanChange.WithRawResponse planChange() {
            return Subscriptions.this.planChange.withRawResponse();
        }

        /**
         * The {@code quantities} operations.
         *
         * @return the operations
         */
        public SubscriptionsQuantities.WithRawResponse quantities() {
            return Subscriptions.this.quantities.withRawResponse();
        }

        /**
         * The {@code scheduled_changes} operations.
         *
         * @return the operations
         */
        public SubscriptionsScheduledChanges.WithRawResponse scheduledChanges() {
            return Subscriptions.this.scheduledChanges.withRawResponse();
        }

        /**
         * The {@code timeline} operations.
         *
         * @return the operations
         */
        public SubscriptionsTimeline.WithRawResponse timeline() {
            return Subscriptions.this.timeline.withRawResponse();
        }

        /**
         * The {@code trial} operations.
         *
         * @return the operations
         */
        public SubscriptionsTrial.WithRawResponse trial() {
            return Subscriptions.this.trial.withRawResponse();
        }

        /**
         * List subscriptions
         *
         * <p>The tenant's subscriptions, newest first unless <code>order=asc</code>, paged by
         * cursor, without what is read on a single one (charges, quantities, add-ons, coupons,
         * schedule).
         *
         * @return the status, headers and page
         */
        public ApiResponse<SubscriptionsListPage> list() {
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
         * @return the status, headers and page
         */
        public ApiResponse<SubscriptionsListPage> list(final SubscriptionsListOptions options) {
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
         * @return the status, headers and page
         */
        public ApiResponse<SubscriptionsListPage> list(final RequestOptions requestOptions) {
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
         * @return the status, headers and page
         */
        public ApiResponse<SubscriptionsListPage> list(
                final SubscriptionsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<SubscriptionList> response =
                    exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> create(
                final String idempotencyKey,
                final CreateSubscription createSubscription,
                final RequestOptions requestOptions) {
            return Subscriptions.this
                    .exchangeCreate(idempotencyKey, createSubscription, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a subscription
         *
         * <p>By id, or by the external id it was created with.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> retrieve(final String idOrExternalId) {
            return retrieve(idOrExternalId, RequestOptions.none());
        }

        /**
         * Get a subscription
         *
         * <p>By id, or by the external id it was created with.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> retrieve(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return Subscriptions.this.exchangeRetrieve(idOrExternalId, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> update(
                final String idOrExternalId,
                final UpdateSubscription updateSubscription,
                final RequestOptions requestOptions) {
            return Subscriptions.this
                    .exchangeUpdate(idOrExternalId, updateSubscription, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> activate(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> activate(
                final String idOrExternalId,
                final String idempotencyKey,
                final RequestOptions requestOptions) {
            return Subscriptions.this
                    .exchangeActivate(idOrExternalId, idempotencyKey, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> cancel(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangeResult> cancel(
                final String idOrExternalId,
                final String idempotencyKey,
                final CancelSubscription cancelSubscription,
                final RequestOptions requestOptions) {
            return Subscriptions.this
                    .exchangeCancel(
                            idOrExternalId, idempotencyKey, cancelSubscription, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> previewCancellation(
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
         * @return the status, headers and body
         */
        public ApiResponse<ChangePreview> previewCancellation(
                final String idOrExternalId,
                final CancelSubscription cancelSubscription,
                final RequestOptions requestOptions) {
            return Subscriptions.this
                    .exchangePreviewCancellation(idOrExternalId, cancelSubscription, requestOptions)
                    .sendRaw();
        }

        /**
         * Revoke a cancellation
         *
         * <p>Withdraws the cancellation waiting for its date: the subscription renews again. The
         * same as <code>DELETE …/scheduled-changes/{id}</code> with the cancellation's id, without
         * listing them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> revokeCancellation(final String idOrExternalId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> revokeCancellation(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> revokeCancellation(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> revokeCancellation(
                final String idOrExternalId,
                final SubscriptionsRevokeCancellationOptions options,
                final RequestOptions requestOptions) {
            return Subscriptions.this
                    .exchangeRevokeCancellation(idOrExternalId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> endGrant(final String idOrExternalId, final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> endGrant(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> endGrant(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> endGrant(
                final String idOrExternalId,
                final String id,
                final SubscriptionsEndGrantOptions options,
                final RequestOptions requestOptions) {
            return Subscriptions.this
                    .exchangeEndGrant(idOrExternalId, id, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> applyOffer(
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
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> applyOffer(
                final String idOrExternalId,
                final String idempotencyKey,
                final ApplyOffer applyOffer,
                final RequestOptions requestOptions) {
            return Subscriptions.this
                    .exchangeApplyOffer(idOrExternalId, idempotencyKey, applyOffer, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<UpcomingInvoice> retrieveUpcomingInvoice(final String idOrExternalId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<UpcomingInvoice> retrieveUpcomingInvoice(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return Subscriptions.this
                    .exchangeRetrieveUpcomingInvoice(idOrExternalId, requestOptions)
                    .sendRaw();
        }
    }
}
