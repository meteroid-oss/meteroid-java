// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.AdoptionAccount;
import com.meteroid.models.AdoptionAccountList;
import com.meteroid.models.CustomerAdoption;
import com.meteroid.models.ReportMilestone;
import com.meteroid.models.ReportedMilestone;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code adoption} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Adoption {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Adoption(MeteroidHttpClient client) {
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
     * List adoption accounts
     *
     * <p>Plan feature.
     *
     * <p>Customers on their way to their first payment, the money at stake first: the chase list.
     * Recomputed hourly. Needs Analytics.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public AdoptionListAccountsPage listAccounts() {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AdoptionListAccountsPage listAccounts(final AdoptionListAccountsOptions options) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AdoptionListAccountsPage listAccounts(final RequestOptions requestOptions) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AdoptionListAccountsPage listAccounts(
            final AdoptionListAccountsOptions options, final RequestOptions requestOptions) {
        return pageOfListAccounts(
                exchangeListAccounts(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<AdoptionAccountList> exchangeListAccounts(
            final AdoptionListAccountsOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/adoption/accounts");
        String value1 = options.status().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("status", value1);
        }
        String value2 = options.reason().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("reason", value2);
        }
        Integer value3 = options.createdWithinDays().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("created_within_days", Utils.serializeQueryParam(value3));
        }
        String value4 = options.motion().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("motion", value4);
        }
        String value5 = options.source().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("source", value5);
        }
        String value6 = options.campaign().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("campaign", value6);
        }
        String value7 = options.plan().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("plan", value7);
        }
        String value8 = options.owner().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("owner", value8);
        }
        String value9 = options.search().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("search", value9);
        }
        String value10 = options.sort().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("sort", value10);
        }
        Integer value11 = options.limit().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value11));
        }
        String value12 = options.after().orElse(null);
        if (value12 != null) {
            url.addQueryParameter("after", value12);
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
                .returning(AdoptionAccountList.class);
    }

    private AdoptionListAccountsPage pageOfListAccounts(
            AdoptionAccountList response,
            final AdoptionListAccountsOptions options,
            final RequestOptions requestOptions) {
        List<AdoptionAccount> items = itemsOfListAccounts(response);
        String next = nextOfListAccounts(response, items, options.after().orElse(null));
        return new AdoptionListAccountsPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listAccounts(
                                        options.toBuilder().after(next).build(), requestOptions));
    }

    static List<AdoptionAccount> itemsOfListAccounts(AdoptionAccountList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListAccounts(
            AdoptionAccountList response, List<AdoptionAccount> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public CustomerAdoption retrieve(final String idOrExternalId) {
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
     * @return the response body
     */
    public CustomerAdoption retrieve(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CustomerAdoption> exchangeRetrieve(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("adoption")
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
                .returning(CustomerAdoption.class);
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
     * @return the response body
     */
    public ReportedMilestone reportMilestone(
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
     * @return the response body
     */
    public ReportedMilestone reportMilestone(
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
     * @return the response body
     */
    public ReportedMilestone reportMilestone(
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
     * @return the response body
     */
    public ReportedMilestone reportMilestone(
            final String idOrExternalId,
            final ReportMilestone reportMilestone,
            final AdoptionReportMilestoneOptions options,
            final RequestOptions requestOptions) {
        return exchangeReportMilestone(idOrExternalId, reportMilestone, options, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<ReportedMilestone> exchangeReportMilestone(
            final String idOrExternalId,
            final ReportMilestone reportMilestone,
            final AdoptionReportMilestoneOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(reportMilestone, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("milestones")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(reportMilestone)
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
                .returning(ReportedMilestone.class);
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
     */
    public void deleteMilestone(final String idOrExternalId, final String code) {
        deleteMilestone(idOrExternalId, code, RequestOptions.none());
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
     */
    public void deleteMilestone(
            final String idOrExternalId, final String code, final RequestOptions requestOptions) {
        exchangeDeleteMilestone(idOrExternalId, code, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Void> exchangeDeleteMilestone(
            final String idOrExternalId, final String code, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(code, "code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("milestones")
                        .addPathSegment(Utils.pathSegment("code", code))
                        .build();
        return client.call("DELETE", url)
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
                .returningNothing();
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
         * @return the status, headers and page
         */
        public ApiResponse<AdoptionListAccountsPage> listAccounts() {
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
         * @return the status, headers and page
         */
        public ApiResponse<AdoptionListAccountsPage> listAccounts(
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
         * @return the status, headers and page
         */
        public ApiResponse<AdoptionListAccountsPage> listAccounts(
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
         * @return the status, headers and page
         */
        public ApiResponse<AdoptionListAccountsPage> listAccounts(
                final AdoptionListAccountsOptions options, final RequestOptions requestOptions) {
            ApiResponse<AdoptionAccountList> response =
                    exchangeListAccounts(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListAccounts(response.body(), options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<CustomerAdoption> retrieve(final String idOrExternalId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<CustomerAdoption> retrieve(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return Adoption.this.exchangeRetrieve(idOrExternalId, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ReportedMilestone> reportMilestone(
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
         * @return the status, headers and body
         */
        public ApiResponse<ReportedMilestone> reportMilestone(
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
         * @return the status, headers and body
         */
        public ApiResponse<ReportedMilestone> reportMilestone(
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
         * @return the status, headers and body
         */
        public ApiResponse<ReportedMilestone> reportMilestone(
                final String idOrExternalId,
                final ReportMilestone reportMilestone,
                final AdoptionReportMilestoneOptions options,
                final RequestOptions requestOptions) {
            return Adoption.this
                    .exchangeReportMilestone(
                            idOrExternalId, reportMilestone, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteMilestone(final String idOrExternalId, final String code) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteMilestone(
                final String idOrExternalId,
                final String code,
                final RequestOptions requestOptions) {
            return Adoption.this
                    .exchangeDeleteMilestone(idOrExternalId, code, requestOptions)
                    .sendRaw();
        }
    }
}
