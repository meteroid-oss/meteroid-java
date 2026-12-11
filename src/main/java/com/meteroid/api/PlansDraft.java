// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.Plan;
import com.meteroid.models.PlanDraft;
import com.meteroid.models.PlanPhasesInput;
import com.meteroid.models.QuoteTerm;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code plans.draft} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class PlansDraft {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PlansDraft(MeteroidHttpClient client) {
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
     * Write the draft
     *
     * <p>The whole draft: options, charges, terms and rows. Creates a draft with the next version
     * number, or replaces the existing one, keeping its number. Rows left out, the billing day and
     * what happens once credit runs out are carried over from the draft, else the active version.
     * Sending the same body again is safe.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param planDraft the request body
     * @return the response body
     */
    public Plan update(final String idOrCode, final PlanDraft planDraft) {
        return update(idOrCode, planDraft, RequestOptions.none());
    }

    /**
     * Write the draft
     *
     * <p>The whole draft: options, charges, terms and rows. Creates a draft with the next version
     * number, or replaces the existing one, keeping its number. Rows left out, the billing day and
     * what happens once credit runs out are carried over from the draft, else the active version.
     * Sending the same body again is safe.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param planDraft the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan update(
            final String idOrCode, final PlanDraft planDraft, final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, planDraft, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangeUpdate(
            final String idOrCode, final PlanDraft planDraft, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(planDraft, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("draft")
                        .build();
        return client.call("PUT", url)
                .json(planDraft)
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
     * Discard the draft
     *
     * <p>The plan keeps its published versions; a plan never published goes with its draft.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     */
    public void delete(final String idOrCode) {
        delete(idOrCode, RequestOptions.none());
    }

    /**
     * Discard the draft
     *
     * <p>The plan keeps its published versions; a plan never published goes with its draft.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final String idOrCode, final RequestOptions requestOptions) {
        exchangeDelete(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Void> exchangeDelete(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("draft")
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
     * Set the draft's phase template
     *
     * <p>Plan feature.
     *
     * <p>The phases a subscription to the version follows from its billing start, unless its
     * creation states its own (<code>phases</code> on <code>POST /subscriptions</code>): replaced
     * whole, <code>[]</code> removes them. Each phase starts <code>offset_months</code> after the
     * billing start, a whole number of every period its charges bill on; it names the version's
     * charges by product code or id (<code>plan_charge</code>), or those of the plan it or an
     * earlier phase switches to. A seat floor the phase at offset 0 sets is restated by each later
     * phase. Subscriptions already created keep their phases; the draft written again with <code>
     * PUT …/draft</code> keeps the template. A plan sold in several currencies takes no amount (a
     * price, a minimum, an add-on's price): set those on each subscription. Phases, and a phase
     * minimum, are features of the organization's plan (<code>403</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param planPhasesInput the request body
     * @return the response body
     */
    public Plan updatePhases(final String idOrCode, final PlanPhasesInput planPhasesInput) {
        return updatePhases(idOrCode, planPhasesInput, RequestOptions.none());
    }

    /**
     * Set the draft's phase template
     *
     * <p>Plan feature.
     *
     * <p>The phases a subscription to the version follows from its billing start, unless its
     * creation states its own (<code>phases</code> on <code>POST /subscriptions</code>): replaced
     * whole, <code>[]</code> removes them. Each phase starts <code>offset_months</code> after the
     * billing start, a whole number of every period its charges bill on; it names the version's
     * charges by product code or id (<code>plan_charge</code>), or those of the plan it or an
     * earlier phase switches to. A seat floor the phase at offset 0 sets is restated by each later
     * phase. Subscriptions already created keep their phases; the draft written again with <code>
     * PUT …/draft</code> keeps the template. A plan sold in several currencies takes no amount (a
     * price, a minimum, an add-on's price): set those on each subscription. Phases, and a phase
     * minimum, are features of the organization's plan (<code>403</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param planPhasesInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan updatePhases(
            final String idOrCode,
            final PlanPhasesInput planPhasesInput,
            final RequestOptions requestOptions) {
        return exchangeUpdatePhases(idOrCode, planPhasesInput, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangeUpdatePhases(
            final String idOrCode,
            final PlanPhasesInput planPhasesInput,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(planPhasesInput, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("draft/phases")
                        .build();
        return client.call("PUT", url)
                .json(planPhasesInput)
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
     * Publish the draft
     *
     * <p>Makes the draft the active version. A draft reading the same as the active version is
     * discarded instead, and the active version returned: <code>200</code> either way.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Plan publish(final String idOrCode) {
        return publish(idOrCode, PlansDraftPublishOptions.none(), RequestOptions.none());
    }

    /**
     * Publish the draft
     *
     * <p>Makes the draft the active version. A draft reading the same as the active version is
     * discarded instead, and the active version returned: <code>200</code> either way.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Plan publish(final String idOrCode, final PlansDraftPublishOptions options) {
        return publish(idOrCode, options, RequestOptions.none());
    }

    /**
     * Publish the draft
     *
     * <p>Makes the draft the active version. A draft reading the same as the active version is
     * discarded instead, and the active version returned: <code>200</code> either way.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan publish(final String idOrCode, final RequestOptions requestOptions) {
        return publish(idOrCode, PlansDraftPublishOptions.none(), requestOptions);
    }

    /**
     * Publish the draft
     *
     * <p>Makes the draft the active version. A draft reading the same as the active version is
     * discarded instead, and the active version returned: <code>200</code> either way.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan publish(
            final String idOrCode,
            final PlansDraftPublishOptions options,
            final RequestOptions requestOptions) {
        return exchangePublish(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangePublish(
            final String idOrCode,
            final PlansDraftPublishOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("draft/publish")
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
     * Set the draft's default term
     *
     * <p>Plan feature.
     *
     * <p>The contract term a subscription to the version signs, unless its creation states its own
     * (<code>term</code> on <code>POST /subscriptions</code>): its length and renewal a whole
     * number of every period the version's charges bill on, its notice shorter than the term. The
     * draft written again with <code>PUT …/draft</code> keeps it. Needs contract terms; a lock-in
     * or an early-termination fee, full contract terms (<code>403</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param quoteTerm the request body
     * @return the response body
     */
    public Plan updateTerm(final String idOrCode, final QuoteTerm quoteTerm) {
        return updateTerm(idOrCode, quoteTerm, RequestOptions.none());
    }

    /**
     * Set the draft's default term
     *
     * <p>Plan feature.
     *
     * <p>The contract term a subscription to the version signs, unless its creation states its own
     * (<code>term</code> on <code>POST /subscriptions</code>): its length and renewal a whole
     * number of every period the version's charges bill on, its notice shorter than the term. The
     * draft written again with <code>PUT …/draft</code> keeps it. Needs contract terms; a lock-in
     * or an early-termination fee, full contract terms (<code>403</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param quoteTerm the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan updateTerm(
            final String idOrCode, final QuoteTerm quoteTerm, final RequestOptions requestOptions) {
        return exchangeUpdateTerm(idOrCode, quoteTerm, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangeUpdateTerm(
            final String idOrCode, final QuoteTerm quoteTerm, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(quoteTerm, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("draft/term")
                        .build();
        return client.call("PUT", url)
                .json(quoteTerm)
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
     * Remove the draft's default term
     *
     * <p>Plan feature.
     *
     * <p>Subscriptions to the version then run until cancelled, unless their creation states a
     * term.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Plan deleteTerm(final String idOrCode) {
        return deleteTerm(idOrCode, RequestOptions.none());
    }

    /**
     * Remove the draft's default term
     *
     * <p>Plan feature.
     *
     * <p>Subscriptions to the version then run until cancelled, unless their creation states a
     * term.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Plan deleteTerm(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeDeleteTerm(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Plan> exchangeDeleteTerm(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/plans")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("draft/term")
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
                .returning(Plan.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Write the draft
         *
         * <p>The whole draft: options, charges, terms and rows. Creates a draft with the next
         * version number, or replaces the existing one, keeping its number. Rows left out, the
         * billing day and what happens once credit runs out are carried over from the draft, else
         * the active version. Sending the same body again is safe.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param planDraft the request body
         * @return the status, headers and body
         */
        public ApiResponse<Plan> update(final String idOrCode, final PlanDraft planDraft) {
            return update(idOrCode, planDraft, RequestOptions.none());
        }

        /**
         * Write the draft
         *
         * <p>The whole draft: options, charges, terms and rows. Creates a draft with the next
         * version number, or replaces the existing one, keeping its number. Rows left out, the
         * billing day and what happens once credit runs out are carried over from the draft, else
         * the active version. Sending the same body again is safe.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param planDraft the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> update(
                final String idOrCode,
                final PlanDraft planDraft,
                final RequestOptions requestOptions) {
            return PlansDraft.this.exchangeUpdate(idOrCode, planDraft, requestOptions).sendRaw();
        }

        /**
         * Discard the draft
         *
         * <p>The plan keeps its published versions; a plan never published goes with its draft.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final String idOrCode) {
            return delete(idOrCode, RequestOptions.none());
        }

        /**
         * Discard the draft
         *
         * <p>The plan keeps its published versions; a plan never published goes with its draft.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final String idOrCode, final RequestOptions requestOptions) {
            return PlansDraft.this.exchangeDelete(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Set the draft's phase template
         *
         * <p>Plan feature.
         *
         * <p>The phases a subscription to the version follows from its billing start, unless its
         * creation states its own (<code>phases</code> on <code>POST /subscriptions</code>):
         * replaced whole, <code>[]</code> removes them. Each phase starts <code>offset_months
         * </code> after the billing start, a whole number of every period its charges bill on; it
         * names the version's charges by product code or id (<code>plan_charge</code>), or those of
         * the plan it or an earlier phase switches to. A seat floor the phase at offset 0 sets is
         * restated by each later phase. Subscriptions already created keep their phases; the draft
         * written again with <code>PUT …/draft</code> keeps the template. A plan sold in several
         * currencies takes no amount (a price, a minimum, an add-on's price): set those on each
         * subscription. Phases, and a phase minimum, are features of the organization's plan (
         * <code>403</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param planPhasesInput the request body
         * @return the status, headers and body
         */
        public ApiResponse<Plan> updatePhases(
                final String idOrCode, final PlanPhasesInput planPhasesInput) {
            return updatePhases(idOrCode, planPhasesInput, RequestOptions.none());
        }

        /**
         * Set the draft's phase template
         *
         * <p>Plan feature.
         *
         * <p>The phases a subscription to the version follows from its billing start, unless its
         * creation states its own (<code>phases</code> on <code>POST /subscriptions</code>):
         * replaced whole, <code>[]</code> removes them. Each phase starts <code>offset_months
         * </code> after the billing start, a whole number of every period its charges bill on; it
         * names the version's charges by product code or id (<code>plan_charge</code>), or those of
         * the plan it or an earlier phase switches to. A seat floor the phase at offset 0 sets is
         * restated by each later phase. Subscriptions already created keep their phases; the draft
         * written again with <code>PUT …/draft</code> keeps the template. A plan sold in several
         * currencies takes no amount (a price, a minimum, an add-on's price): set those on each
         * subscription. Phases, and a phase minimum, are features of the organization's plan (
         * <code>403</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param planPhasesInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> updatePhases(
                final String idOrCode,
                final PlanPhasesInput planPhasesInput,
                final RequestOptions requestOptions) {
            return PlansDraft.this
                    .exchangeUpdatePhases(idOrCode, planPhasesInput, requestOptions)
                    .sendRaw();
        }

        /**
         * Publish the draft
         *
         * <p>Makes the draft the active version. A draft reading the same as the active version is
         * discarded instead, and the active version returned: <code>200</code> either way.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Plan> publish(final String idOrCode) {
            return publish(idOrCode, PlansDraftPublishOptions.none(), RequestOptions.none());
        }

        /**
         * Publish the draft
         *
         * <p>Makes the draft the active version. A draft reading the same as the active version is
         * discarded instead, and the active version returned: <code>200</code> either way.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Plan> publish(
                final String idOrCode, final PlansDraftPublishOptions options) {
            return publish(idOrCode, options, RequestOptions.none());
        }

        /**
         * Publish the draft
         *
         * <p>Makes the draft the active version. A draft reading the same as the active version is
         * discarded instead, and the active version returned: <code>200</code> either way.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> publish(
                final String idOrCode, final RequestOptions requestOptions) {
            return publish(idOrCode, PlansDraftPublishOptions.none(), requestOptions);
        }

        /**
         * Publish the draft
         *
         * <p>Makes the draft the active version. A draft reading the same as the active version is
         * discarded instead, and the active version returned: <code>200</code> either way.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> publish(
                final String idOrCode,
                final PlansDraftPublishOptions options,
                final RequestOptions requestOptions) {
            return PlansDraft.this.exchangePublish(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Set the draft's default term
         *
         * <p>Plan feature.
         *
         * <p>The contract term a subscription to the version signs, unless its creation states its
         * own (<code>term</code> on <code>POST /subscriptions</code>): its length and renewal a
         * whole number of every period the version's charges bill on, its notice shorter than the
         * term. The draft written again with <code>PUT …/draft</code> keeps it. Needs contract
         * terms; a lock-in or an early-termination fee, full contract terms (<code>403</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param quoteTerm the request body
         * @return the status, headers and body
         */
        public ApiResponse<Plan> updateTerm(final String idOrCode, final QuoteTerm quoteTerm) {
            return updateTerm(idOrCode, quoteTerm, RequestOptions.none());
        }

        /**
         * Set the draft's default term
         *
         * <p>Plan feature.
         *
         * <p>The contract term a subscription to the version signs, unless its creation states its
         * own (<code>term</code> on <code>POST /subscriptions</code>): its length and renewal a
         * whole number of every period the version's charges bill on, its notice shorter than the
         * term. The draft written again with <code>PUT …/draft</code> keeps it. Needs contract
         * terms; a lock-in or an early-termination fee, full contract terms (<code>403</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param quoteTerm the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> updateTerm(
                final String idOrCode,
                final QuoteTerm quoteTerm,
                final RequestOptions requestOptions) {
            return PlansDraft.this
                    .exchangeUpdateTerm(idOrCode, quoteTerm, requestOptions)
                    .sendRaw();
        }

        /**
         * Remove the draft's default term
         *
         * <p>Plan feature.
         *
         * <p>Subscriptions to the version then run until cancelled, unless their creation states a
         * term.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Plan> deleteTerm(final String idOrCode) {
            return deleteTerm(idOrCode, RequestOptions.none());
        }

        /**
         * Remove the draft's default term
         *
         * <p>Plan feature.
         *
         * <p>Subscriptions to the version then run until cancelled, unless their creation states a
         * term.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Plan> deleteTerm(
                final String idOrCode, final RequestOptions requestOptions) {
            return PlansDraft.this.exchangeDeleteTerm(idOrCode, requestOptions).sendRaw();
        }
    }
}
