// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.AdoptionAccount;
import com.meteroid.models.AdoptionAccountList;
import com.meteroid.models.CustomerAdoption;
import com.meteroid.models.ReportMilestone;
import com.meteroid.models.ReportedMilestone;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code adoption} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AdoptionAsync {
    private final Adoption sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AdoptionAsync(Adoption sync) {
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
     * List adoption accounts
     *
     * <p>Plan feature.
     *
     * <p>Customers on their way to their first payment, the money at stake first: the chase list.
     * Recomputed hourly. Needs Analytics.
     *
     * @return the page, once received
     */
    public CompletableFuture<AdoptionListAccountsAsyncPage> listAccounts() {
        return listAccounts(AdoptionListAccountsOptions.none(), RequestOptions.none());
    }

    /**
     * List adoption accounts
     *
     * <p>Plan feature.
     *
     * <p>Customers on their way to their first payment, the money at stake first: the chase list.
     * Recomputed hourly. Needs Analytics.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<AdoptionListAccountsAsyncPage> listAccounts(
            final AdoptionListAccountsOptions options) {
        return listAccounts(options, RequestOptions.none());
    }

    /**
     * List adoption accounts
     *
     * <p>Plan feature.
     *
     * <p>Customers on their way to their first payment, the money at stake first: the chase list.
     * Recomputed hourly. Needs Analytics.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AdoptionListAccountsAsyncPage> listAccounts(
            final RequestOptions requestOptions) {
        return listAccounts(AdoptionListAccountsOptions.none(), requestOptions);
    }

    /**
     * List adoption accounts
     *
     * <p>Plan feature.
     *
     * <p>Customers on their way to their first payment, the money at stake first: the chase list.
     * Recomputed hourly. Needs Analytics.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AdoptionListAccountsAsyncPage> listAccounts(
            final AdoptionListAccountsOptions options, final RequestOptions requestOptions) {
        return sync.exchangeListAccounts(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfListAccounts(response, options, requestOptions));
    }

    private AdoptionListAccountsAsyncPage pageOfListAccounts(
            AdoptionAccountList response,
            final AdoptionListAccountsOptions options,
            final RequestOptions requestOptions) {
        List<AdoptionAccount> items = Adoption.itemsOfListAccounts(response);
        String next = Adoption.nextOfListAccounts(response, items, options.after().orElse(null));
        return new AdoptionListAccountsAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listAccounts(
                                        options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Get a customer's adoption
     *
     * <p>Plan feature.
     *
     * <p>Its status on the way to its first payment, why it is stalled, and every milestone of your
     * adoption definition with when it was reached. Recomputed hourly. Needs Analytics.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomerAdoption> retrieve(final String idOrExternalId) {
        return retrieve(idOrExternalId, RequestOptions.none());
    }

    /**
     * Get a customer's adoption
     *
     * <p>Plan feature.
     *
     * <p>Its status on the way to its first payment, why it is stalled, and every milestone of your
     * adoption definition with when it was reached. Recomputed hourly. Needs Analytics.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerAdoption> retrieve(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, requestOptions).sendAsync();
    }

    /**
     * Report a milestone
     *
     * <p>Plan feature.
     *
     * <p>Records the first time the customer reached one of your <code>reported</code> milestones.
     * A repeat keeps the first stamp and answers <code>200</code> with it; a new stamp answers
     * <code>201</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param reportMilestone the request body
     * @return the response body, once received
     */
    public CompletableFuture<ReportedMilestone> reportMilestone(
            final String idOrExternalId, final ReportMilestone reportMilestone) {
        return reportMilestone(
                idOrExternalId,
                reportMilestone,
                AdoptionReportMilestoneOptions.none(),
                RequestOptions.none());
    }

    /**
     * Report a milestone
     *
     * <p>Plan feature.
     *
     * <p>Records the first time the customer reached one of your <code>reported</code> milestones.
     * A repeat keeps the first stamp and answers <code>200</code> with it; a new stamp answers
     * <code>201</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param reportMilestone the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ReportedMilestone> reportMilestone(
            final String idOrExternalId,
            final ReportMilestone reportMilestone,
            final AdoptionReportMilestoneOptions options) {
        return reportMilestone(idOrExternalId, reportMilestone, options, RequestOptions.none());
    }

    /**
     * Report a milestone
     *
     * <p>Plan feature.
     *
     * <p>Records the first time the customer reached one of your <code>reported</code> milestones.
     * A repeat keeps the first stamp and answers <code>200</code> with it; a new stamp answers
     * <code>201</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param reportMilestone the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ReportedMilestone> reportMilestone(
            final String idOrExternalId,
            final ReportMilestone reportMilestone,
            final RequestOptions requestOptions) {
        return reportMilestone(
                idOrExternalId,
                reportMilestone,
                AdoptionReportMilestoneOptions.none(),
                requestOptions);
    }

    /**
     * Report a milestone
     *
     * <p>Plan feature.
     *
     * <p>Records the first time the customer reached one of your <code>reported</code> milestones.
     * A repeat keeps the first stamp and answers <code>200</code> with it; a new stamp answers
     * <code>201</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param reportMilestone the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ReportedMilestone> reportMilestone(
            final String idOrExternalId,
            final ReportMilestone reportMilestone,
            final AdoptionReportMilestoneOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeReportMilestone(
                        idOrExternalId, reportMilestone, options, requestOptions)
                .sendAsync();
    }

    /**
     * Remove a reported milestone
     *
     * <p>Plan feature.
     *
     * <p>Deletes a stamp sent by mistake; the customer's state follows on the next hourly pass.
     * Usage milestones are derived from events and cannot be removed this way.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param code the {@code code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteMilestone(final String idOrExternalId, final String code) {
        return deleteMilestone(idOrExternalId, code, RequestOptions.none());
    }

    /**
     * Remove a reported milestone
     *
     * <p>Plan feature.
     *
     * <p>Deletes a stamp sent by mistake; the customer's state follows on the next hourly pass.
     * Usage milestones are derived from events and cannot be removed this way.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param code the {@code code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteMilestone(
            final String idOrExternalId, final String code, final RequestOptions requestOptions) {
        return sync.exchangeDeleteMilestone(idOrExternalId, code, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List adoption accounts
         *
         * <p>Plan feature.
         *
         * <p>Customers on their way to their first payment, the money at stake first: the chase
         * list. Recomputed hourly. Needs Analytics.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AdoptionListAccountsAsyncPage>> listAccounts() {
            return listAccounts(AdoptionListAccountsOptions.none(), RequestOptions.none());
        }

        /**
         * List adoption accounts
         *
         * <p>Plan feature.
         *
         * <p>Customers on their way to their first payment, the money at stake first: the chase
         * list. Recomputed hourly. Needs Analytics.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AdoptionListAccountsAsyncPage>> listAccounts(
                final AdoptionListAccountsOptions options) {
            return listAccounts(options, RequestOptions.none());
        }

        /**
         * List adoption accounts
         *
         * <p>Plan feature.
         *
         * <p>Customers on their way to their first payment, the money at stake first: the chase
         * list. Recomputed hourly. Needs Analytics.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AdoptionListAccountsAsyncPage>> listAccounts(
                final RequestOptions requestOptions) {
            return listAccounts(AdoptionListAccountsOptions.none(), requestOptions);
        }

        /**
         * List adoption accounts
         *
         * <p>Plan feature.
         *
         * <p>Customers on their way to their first payment, the money at stake first: the chase
         * list. Recomputed hourly. Needs Analytics.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AdoptionListAccountsAsyncPage>> listAccounts(
                final AdoptionListAccountsOptions options, final RequestOptions requestOptions) {
            return sync.exchangeListAccounts(options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListAccounts(
                                                    response.body(), options, requestOptions)));
        }

        /**
         * Get a customer's adoption
         *
         * <p>Plan feature.
         *
         * <p>Its status on the way to its first payment, why it is stalled, and every milestone of
         * your adoption definition with when it was reached. Recomputed hourly. Needs Analytics.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerAdoption>> retrieve(
                final String idOrExternalId) {
            return retrieve(idOrExternalId, RequestOptions.none());
        }

        /**
         * Get a customer's adoption
         *
         * <p>Plan feature.
         *
         * <p>Its status on the way to its first payment, why it is stalled, and every milestone of
         * your adoption definition with when it was reached. Recomputed hourly. Needs Analytics.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerAdoption>> retrieve(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, requestOptions).sendRawAsync();
        }

        /**
         * Report a milestone
         *
         * <p>Plan feature.
         *
         * <p>Records the first time the customer reached one of your <code>reported</code>
         * milestones. A repeat keeps the first stamp and answers <code>200</code> with it; a new
         * stamp answers <code>201</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param reportMilestone the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReportedMilestone>> reportMilestone(
                final String idOrExternalId, final ReportMilestone reportMilestone) {
            return reportMilestone(
                    idOrExternalId,
                    reportMilestone,
                    AdoptionReportMilestoneOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Report a milestone
         *
         * <p>Plan feature.
         *
         * <p>Records the first time the customer reached one of your <code>reported</code>
         * milestones. A repeat keeps the first stamp and answers <code>200</code> with it; a new
         * stamp answers <code>201</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param reportMilestone the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReportedMilestone>> reportMilestone(
                final String idOrExternalId,
                final ReportMilestone reportMilestone,
                final AdoptionReportMilestoneOptions options) {
            return reportMilestone(idOrExternalId, reportMilestone, options, RequestOptions.none());
        }

        /**
         * Report a milestone
         *
         * <p>Plan feature.
         *
         * <p>Records the first time the customer reached one of your <code>reported</code>
         * milestones. A repeat keeps the first stamp and answers <code>200</code> with it; a new
         * stamp answers <code>201</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param reportMilestone the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReportedMilestone>> reportMilestone(
                final String idOrExternalId,
                final ReportMilestone reportMilestone,
                final RequestOptions requestOptions) {
            return reportMilestone(
                    idOrExternalId,
                    reportMilestone,
                    AdoptionReportMilestoneOptions.none(),
                    requestOptions);
        }

        /**
         * Report a milestone
         *
         * <p>Plan feature.
         *
         * <p>Records the first time the customer reached one of your <code>reported</code>
         * milestones. A repeat keeps the first stamp and answers <code>200</code> with it; a new
         * stamp answers <code>201</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param reportMilestone the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ReportedMilestone>> reportMilestone(
                final String idOrExternalId,
                final ReportMilestone reportMilestone,
                final AdoptionReportMilestoneOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeReportMilestone(
                            idOrExternalId, reportMilestone, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Remove a reported milestone
         *
         * <p>Plan feature.
         *
         * <p>Deletes a stamp sent by mistake; the customer's state follows on the next hourly pass.
         * Usage milestones are derived from events and cannot be removed this way.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param code the {@code code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteMilestone(
                final String idOrExternalId, final String code) {
            return deleteMilestone(idOrExternalId, code, RequestOptions.none());
        }

        /**
         * Remove a reported milestone
         *
         * <p>Plan feature.
         *
         * <p>Deletes a stamp sent by mistake; the customer's state follows on the next hourly pass.
         * Usage milestones are derived from events and cannot be removed this way.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param code the {@code code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteMilestone(
                final String idOrExternalId,
                final String code,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteMilestone(idOrExternalId, code, requestOptions)
                    .sendRawAsync();
        }
    }
}
