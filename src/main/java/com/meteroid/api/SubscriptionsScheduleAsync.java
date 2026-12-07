// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.Schedule;
import com.meteroid.models.Subscription;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code subscriptions.schedule} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SubscriptionsScheduleAsync {
    private final SubscriptionsSchedule sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SubscriptionsScheduleAsync(SubscriptionsSchedule sync) {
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
     * Get a subscription's schedule
     *
     * <p>The changes waiting for their date, soonest first: plan changes, cancellations and
     * amendments scheduled for the period's end or a date. <code>DELETE …/schedule/{id}</code>
     * revokes one.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Schedule> retrieve(final String idOrExternalId) {
        return retrieve(idOrExternalId, RequestOptions.none());
    }

    /**
     * Get a subscription's schedule
     *
     * <p>The changes waiting for their date, soonest first: plan changes, cancellations and
     * amendments scheduled for the period's end or a date. <code>DELETE …/schedule/{id}</code>
     * revokes one.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Schedule> retrieve(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, requestOptions).sendAsync();
    }

    /**
     * Revoke a scheduled change
     *
     * <p>Withdraws a change waiting for its date, by its id in <code>GET …/schedule</code> (or the
     * <code>scheduled_change</code> its change answered): a plan change, an amendment or a
     * cancellation (for a cancellation, the same as <code>POST …/cancel/revoke</code>). The
     * subscription stays as it is.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> revoke(final String idOrExternalId, final String id) {
        return revoke(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Revoke a scheduled change
     *
     * <p>Withdraws a change waiting for its date, by its id in <code>GET …/schedule</code> (or the
     * <code>scheduled_change</code> its change answered): a plan change, an amendment or a
     * cancellation (for a cancellation, the same as <code>POST …/cancel/revoke</code>). The
     * subscription stays as it is.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Subscription> revoke(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return sync.exchangeRevoke(idOrExternalId, id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get a subscription's schedule
         *
         * <p>The changes waiting for their date, soonest first: plan changes, cancellations and
         * amendments scheduled for the period's end or a date. <code>DELETE …/schedule/{id}</code>
         * revokes one.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Schedule>> retrieve(final String idOrExternalId) {
            return retrieve(idOrExternalId, RequestOptions.none());
        }

        /**
         * Get a subscription's schedule
         *
         * <p>The changes waiting for their date, soonest first: plan changes, cancellations and
         * amendments scheduled for the period's end or a date. <code>DELETE …/schedule/{id}</code>
         * revokes one.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Schedule>> retrieve(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, requestOptions).sendRawAsync();
        }

        /**
         * Revoke a scheduled change
         *
         * <p>Withdraws a change waiting for its date, by its id in <code>GET …/schedule</code> (or
         * the <code>scheduled_change</code> its change answered): a plan change, an amendment or a
         * cancellation (for a cancellation, the same as <code>POST …/cancel/revoke</code>). The
         * subscription stays as it is.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> revoke(
                final String idOrExternalId, final String id) {
            return revoke(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Revoke a scheduled change
         *
         * <p>Withdraws a change waiting for its date, by its id in <code>GET …/schedule</code> (or
         * the <code>scheduled_change</code> its change answered): a plan change, an amendment or a
         * cancellation (for a cancellation, the same as <code>POST …/cancel/revoke</code>). The
         * subscription stays as it is.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Subscription>> revoke(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return sync.exchangeRevoke(idOrExternalId, id, requestOptions).sendRawAsync();
        }
    }
}
