// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.Plan;
import com.meteroid.models.PlanDraft;
import com.meteroid.models.PlanPhasesInput;
import com.meteroid.models.QuoteTerm;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code plans.draft} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PlansDraftAsync {
    private final PlansDraft sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PlansDraftAsync(PlansDraft sync) {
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
     * Write the draft
     *
     * <p>The whole draft: options, charges, terms and rows. Creates a draft with the next version
     * number, or replaces the existing one, keeping its number. Rows left out, the billing day and
     * what happens once credit runs out are carried over from the draft, else the active version.
     * Sending the same body again is safe.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param planDraft the request body
     * @return the response body, once received
     */
    public CompletableFuture<Plan> update(final String idOrCode, final PlanDraft planDraft) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> update(
            final String idOrCode, final PlanDraft planDraft, final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, planDraft, requestOptions).sendAsync();
    }

    /**
     * Discard the draft
     *
     * <p>The plan keeps its published versions; a plan never published goes with its draft.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final String idOrCode) {
        return delete(idOrCode, RequestOptions.none());
    }

    /**
     * Discard the draft
     *
     * <p>The plan keeps its published versions; a plan never published goes with its draft.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeDelete(idOrCode, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> updatePhases(
            final String idOrCode, final PlanPhasesInput planPhasesInput) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> updatePhases(
            final String idOrCode,
            final PlanPhasesInput planPhasesInput,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdatePhases(idOrCode, planPhasesInput, requestOptions).sendAsync();
    }

    /**
     * Publish the draft
     *
     * <p>Makes the draft the active version. A draft reading the same as the active version is
     * discarded instead, and the active version returned: <code>200</code> either way.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Plan> publish(final String idOrCode) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> publish(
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> publish(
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> publish(
            final String idOrCode,
            final PlansDraftPublishOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangePublish(idOrCode, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> updateTerm(final String idOrCode, final QuoteTerm quoteTerm) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> updateTerm(
            final String idOrCode, final QuoteTerm quoteTerm, final RequestOptions requestOptions) {
        return sync.exchangeUpdateTerm(idOrCode, quoteTerm, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> deleteTerm(final String idOrCode) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Plan> deleteTerm(
            final String idOrCode, final RequestOptions requestOptions) {
        return sync.exchangeDeleteTerm(idOrCode, requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> update(
                final String idOrCode, final PlanDraft planDraft) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> update(
                final String idOrCode,
                final PlanDraft planDraft,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, planDraft, requestOptions).sendRawAsync();
        }

        /**
         * Discard the draft
         *
         * <p>The plan keeps its published versions; a plan never published goes with its draft.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final String idOrCode) {
            return delete(idOrCode, RequestOptions.none());
        }

        /**
         * Discard the draft
         *
         * <p>The plan keeps its published versions; a plan never published goes with its draft.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeDelete(idOrCode, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> updatePhases(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> updatePhases(
                final String idOrCode,
                final PlanPhasesInput planPhasesInput,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdatePhases(idOrCode, planPhasesInput, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Publish the draft
         *
         * <p>Makes the draft the active version. A draft reading the same as the active version is
         * discarded instead, and the active version returned: <code>200</code> either way.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> publish(final String idOrCode) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> publish(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> publish(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> publish(
                final String idOrCode,
                final PlansDraftPublishOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangePublish(idOrCode, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> updateTerm(
                final String idOrCode, final QuoteTerm quoteTerm) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> updateTerm(
                final String idOrCode,
                final QuoteTerm quoteTerm,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateTerm(idOrCode, quoteTerm, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> deleteTerm(final String idOrCode) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Plan>> deleteTerm(
                final String idOrCode, final RequestOptions requestOptions) {
            return sync.exchangeDeleteTerm(idOrCode, requestOptions).sendRawAsync();
        }
    }
}
