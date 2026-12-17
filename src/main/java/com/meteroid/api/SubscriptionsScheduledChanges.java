// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.ScheduledChangeList;
import com.meteroid.models.Subscription;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code subscriptions.scheduled_changes} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class SubscriptionsScheduledChanges {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SubscriptionsScheduledChanges(MeteroidHttpClient client) {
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
     * List a subscription's scheduled changes
     *
     * <p>The changes waiting for their date, soonest first: plan changes, cancellations, amendments
     * and phases (Enterprise) scheduled for the period's end or a date. <code>DELETE
     * …/scheduled-changes/{id}</code> revokes one.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public ScheduledChangeList list(final String idOrExternalId) {
        return list(idOrExternalId, RequestOptions.none());
    }

    /**
     * List a subscription's scheduled changes
     *
     * <p>The changes waiting for their date, soonest first: plan changes, cancellations, amendments
     * and phases (Enterprise) scheduled for the period's end or a date. <code>DELETE
     * …/scheduled-changes/{id}</code> revokes one.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ScheduledChangeList list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangeList(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<ScheduledChangeList> exchangeList(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("scheduled-changes")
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
                .returning(ScheduledChangeList.class);
    }

    /**
     * Revoke a scheduled change
     *
     * <p>Withdraws a change waiting for its date, by its id in <code>GET …/scheduled-changes</code>
     * (or the <code>scheduled_change</code> its change answered): a plan change, an amendment or a
     * cancellation (for a cancellation, the same as <code>POST …/cancel/revoke</code>). The
     * subscription stays as it is.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Subscription revoke(final String idOrExternalId, final String id) {
        return revoke(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Revoke a scheduled change
     *
     * <p>Withdraws a change waiting for its date, by its id in <code>GET …/scheduled-changes</code>
     * (or the <code>scheduled_change</code> its change answered): a plan change, an amendment or a
     * cancellation (for a cancellation, the same as <code>POST …/cancel/revoke</code>). The
     * subscription stays as it is.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Subscription revoke(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return exchangeRevoke(idOrExternalId, id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Subscription> exchangeRevoke(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("scheduled-changes")
                        .addPathSegment(Utils.pathSegment("id", id))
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
                .returning(Subscription.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a subscription's scheduled changes
         *
         * <p>The changes waiting for their date, soonest first: plan changes, cancellations,
         * amendments and phases (Enterprise) scheduled for the period's end or a date. <code>DELETE
         * …/scheduled-changes/{id}</code> revokes one.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ScheduledChangeList> list(final String idOrExternalId) {
            return list(idOrExternalId, RequestOptions.none());
        }

        /**
         * List a subscription's scheduled changes
         *
         * <p>The changes waiting for their date, soonest first: plan changes, cancellations,
         * amendments and phases (Enterprise) scheduled for the period's end or a date. <code>DELETE
         * …/scheduled-changes/{id}</code> revokes one.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ScheduledChangeList> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return SubscriptionsScheduledChanges.this
                    .exchangeList(idOrExternalId, requestOptions)
                    .sendRaw();
        }

        /**
         * Revoke a scheduled change
         *
         * <p>Withdraws a change waiting for its date, by its id in <code>GET …/scheduled-changes
         * </code> (or the <code>scheduled_change</code> its change answered): a plan change, an
         * amendment or a cancellation (for a cancellation, the same as <code>POST …/cancel/revoke
         * </code>). The subscription stays as it is.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> revoke(final String idOrExternalId, final String id) {
            return revoke(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Revoke a scheduled change
         *
         * <p>Withdraws a change waiting for its date, by its id in <code>GET …/scheduled-changes
         * </code> (or the <code>scheduled_change</code> its change answered): a plan change, an
         * amendment or a cancellation (for a cancellation, the same as <code>POST …/cancel/revoke
         * </code>). The subscription stays as it is.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Subscription> revoke(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return SubscriptionsScheduledChanges.this
                    .exchangeRevoke(idOrExternalId, id, requestOptions)
                    .sendRaw();
        }
    }
}
