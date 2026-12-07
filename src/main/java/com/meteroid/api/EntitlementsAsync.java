// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.AppCount;
import com.meteroid.models.CheckEntitlement;
import com.meteroid.models.CustomerEntitlementRead;
import com.meteroid.models.Entitlement;
import com.meteroid.models.EntitlementCheck;
import com.meteroid.models.EntitlementHistory;
import com.meteroid.models.EntitlementSnapshot;
import com.meteroid.models.ReportUsage;
import com.meteroid.models.SubscriptionEntitlementList;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code entitlements} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class EntitlementsAsync {
    private final Entitlements sync;
    private final WithRawResponse withRawResponse;

    private final EntitlementsOverridesAsync overrides;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public EntitlementsAsync(Entitlements sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.overrides = new EntitlementsOverridesAsync(sync.overrides());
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
     * The {@code overrides} operations.
     *
     * @return the operations
     */
    public EntitlementsOverridesAsync overrides() {
        return overrides;
    }

    /**
     * List what a customer may use
     *
     * <p>Every feature, for the customer and for the resource named by <code>resource</code> (a
     * stored resource's id) or <code>resource[type]</code> and <code>resource[key]</code>. The
     * <code>ETag</code> changes with values, not usage: send it as <code>If-None-Match</code> for a
     * <code>304</code>. Usage that cannot be read leaves out <code>used</code>, with the warning
     * <code>usage_unavailable</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementSnapshot> listForCustomer(final String idOrExternalId) {
        return listForCustomer(
                idOrExternalId, EntitlementsListForCustomerOptions.none(), RequestOptions.none());
    }

    /**
     * List what a customer may use
     *
     * <p>Every feature, for the customer and for the resource named by <code>resource</code> (a
     * stored resource's id) or <code>resource[type]</code> and <code>resource[key]</code>. The
     * <code>ETag</code> changes with values, not usage: send it as <code>If-None-Match</code> for a
     * <code>304</code>. Usage that cannot be read leaves out <code>used</code>, with the warning
     * <code>usage_unavailable</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementSnapshot> listForCustomer(
            final String idOrExternalId, final EntitlementsListForCustomerOptions options) {
        return listForCustomer(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List what a customer may use
     *
     * <p>Every feature, for the customer and for the resource named by <code>resource</code> (a
     * stored resource's id) or <code>resource[type]</code> and <code>resource[key]</code>. The
     * <code>ETag</code> changes with values, not usage: send it as <code>If-None-Match</code> for a
     * <code>304</code>. Usage that cannot be read leaves out <code>used</code>, with the warning
     * <code>usage_unavailable</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementSnapshot> listForCustomer(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return listForCustomer(
                idOrExternalId, EntitlementsListForCustomerOptions.none(), requestOptions);
    }

    /**
     * List what a customer may use
     *
     * <p>Every feature, for the customer and for the resource named by <code>resource</code> (a
     * stored resource's id) or <code>resource[type]</code> and <code>resource[key]</code>. The
     * <code>ETag</code> changes with values, not usage: send it as <code>If-None-Match</code> for a
     * <code>304</code>. Usage that cannot be read leaves out <code>used</code>, with the warning
     * <code>usage_unavailable</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementSnapshot> listForCustomer(
            final String idOrExternalId,
            final EntitlementsListForCustomerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListForCustomer(idOrExternalId, options, requestOptions).sendAsync();
    }

    /**
     * Check an entitlement
     *
     * <p>Whether the customer may use <code>requested</code> more of a feature now. The customer
     * and the <code>resource</code>, if named, must both allow. A limit that bills overage never
     * refuses: <code>in_overage</code> says the request goes past it. If a refusing limit's usage
     * cannot be read, the check refuses with <code>usage_unavailable</code> (<code>
     * reason_type: unavailable</code>) and a <code>retry_at</code> 30 seconds ahead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param checkEntitlement the request body
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> check(
            final String idOrExternalId, final CheckEntitlement checkEntitlement) {
        return check(idOrExternalId, checkEntitlement, RequestOptions.none());
    }

    /**
     * Check an entitlement
     *
     * <p>Whether the customer may use <code>requested</code> more of a feature now. The customer
     * and the <code>resource</code>, if named, must both allow. A limit that bills overage never
     * refuses: <code>in_overage</code> says the request goes past it. If a refusing limit's usage
     * cannot be read, the check refuses with <code>usage_unavailable</code> (<code>
     * reason_type: unavailable</code>) and a <code>retry_at</code> 30 seconds ahead.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param checkEntitlement the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> check(
            final String idOrExternalId,
            final CheckEntitlement checkEntitlement,
            final RequestOptions requestOptions) {
        return sync.exchangeCheck(idOrExternalId, checkEntitlement, requestOptions).sendAsync();
    }

    /**
     * Get what a customer may use of a feature
     *
     * <p>One feature of the snapshot (code or id), with the same query and the same warnings; it
     * carries no <code>ETag</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CustomerEntitlementRead> retrieveForCustomer(
            final String idOrExternalId, final String feature) {
        return retrieveForCustomer(
                idOrExternalId,
                feature,
                EntitlementsRetrieveForCustomerOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get what a customer may use of a feature
     *
     * <p>One feature of the snapshot (code or id), with the same query and the same warnings; it
     * carries no <code>ETag</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CustomerEntitlementRead> retrieveForCustomer(
            final String idOrExternalId,
            final String feature,
            final EntitlementsRetrieveForCustomerOptions options) {
        return retrieveForCustomer(idOrExternalId, feature, options, RequestOptions.none());
    }

    /**
     * Get what a customer may use of a feature
     *
     * <p>One feature of the snapshot (code or id), with the same query and the same warnings; it
     * carries no <code>ETag</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerEntitlementRead> retrieveForCustomer(
            final String idOrExternalId,
            final String feature,
            final RequestOptions requestOptions) {
        return retrieveForCustomer(
                idOrExternalId,
                feature,
                EntitlementsRetrieveForCustomerOptions.none(),
                requestOptions);
    }

    /**
     * Get what a customer may use of a feature
     *
     * <p>One feature of the snapshot (code or id), with the same query and the same warnings; it
     * carries no <code>ETag</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CustomerEntitlementRead> retrieveForCustomer(
            final String idOrExternalId,
            final String feature,
            final EntitlementsRetrieveForCustomerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveForCustomer(idOrExternalId, feature, options, requestOptions)
                .sendAsync();
    }

    /**
     * Check an entitlement (GET)
     *
     * <p>The <code>GET</code> form of <code>POST …/entitlements/check</code>, its inputs as query
     * parameters: <code>resource</code> (an id) or <code>resource[type]</code> and <code>
     * resource[key]</code>, and <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;
     * </code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> checkByQuery(
            final String idOrExternalId, final String feature) {
        return checkByQuery(
                idOrExternalId,
                feature,
                EntitlementsCheckByQueryOptions.none(),
                RequestOptions.none());
    }

    /**
     * Check an entitlement (GET)
     *
     * <p>The <code>GET</code> form of <code>POST …/entitlements/check</code>, its inputs as query
     * parameters: <code>resource</code> (an id) or <code>resource[type]</code> and <code>
     * resource[key]</code>, and <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;
     * </code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> checkByQuery(
            final String idOrExternalId,
            final String feature,
            final EntitlementsCheckByQueryOptions options) {
        return checkByQuery(idOrExternalId, feature, options, RequestOptions.none());
    }

    /**
     * Check an entitlement (GET)
     *
     * <p>The <code>GET</code> form of <code>POST …/entitlements/check</code>, its inputs as query
     * parameters: <code>resource</code> (an id) or <code>resource[type]</code> and <code>
     * resource[key]</code>, and <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;
     * </code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> checkByQuery(
            final String idOrExternalId,
            final String feature,
            final RequestOptions requestOptions) {
        return checkByQuery(
                idOrExternalId, feature, EntitlementsCheckByQueryOptions.none(), requestOptions);
    }

    /**
     * Check an entitlement (GET)
     *
     * <p>The <code>GET</code> form of <code>POST …/entitlements/check</code>, its inputs as query
     * parameters: <code>resource</code> (an id) or <code>resource[type]</code> and <code>
     * resource[key]</code>, and <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;
     * </code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> checkByQuery(
            final String idOrExternalId,
            final String feature,
            final EntitlementsCheckByQueryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCheckByQuery(idOrExternalId, feature, options, requestOptions)
                .sendAsync();
    }

    /**
     * Report usage counted by your app
     *
     * <p>For a limit your app counts: <code>set</code> the count, or <code>add</code> to it, for
     * the customer or one resource. An <code>Idempotency-Key</code> is required and kept with the
     * count for the tenant's retention (7 days by default): a retry answers its first count,
     * applying nothing. A report older than the last <code>set</code> is recorded and changes
     * nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param reportUsage the request body
     * @return the response body, once received
     */
    public CompletableFuture<AppCount> reportUsage(
            final String idOrExternalId,
            final String feature,
            final String idempotencyKey,
            final ReportUsage reportUsage) {
        return reportUsage(
                idOrExternalId, feature, idempotencyKey, reportUsage, RequestOptions.none());
    }

    /**
     * Report usage counted by your app
     *
     * <p>For a limit your app counts: <code>set</code> the count, or <code>add</code> to it, for
     * the customer or one resource. An <code>Idempotency-Key</code> is required and kept with the
     * count for the tenant's retention (7 days by default): a retry answers its first count,
     * applying nothing. A report older than the last <code>set</code> is recorded and changes
     * nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param reportUsage the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AppCount> reportUsage(
            final String idOrExternalId,
            final String feature,
            final String idempotencyKey,
            final ReportUsage reportUsage,
            final RequestOptions requestOptions) {
        return sync.exchangeReportUsage(
                        idOrExternalId, feature, idempotencyKey, reportUsage, requestOptions)
                .sendAsync();
    }

    /**
     * Get an entitlement
     *
     * <p>The open version of a row, whatever owns it: a feature's defaults, a plan version, an
     * add-on, a subscription or a customer. A revoked row is not found; its history still reads.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get an entitlement
     *
     * <p>The open version of a row, whatever owns it: a feature's defaults, a plan version, an
     * add-on, a subscription or a customer. A revoked row is not found; its history still reads.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Entitlement> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * List an entitlement's history
     *
     * <p>Every version of the row, newest first: each edit revoked the version before it, and a
     * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
     *
     * @param id the {@code id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<EntitlementsListHistoryAsyncPage> listHistory(final String id) {
        return listHistory(id, EntitlementsListHistoryOptions.none(), RequestOptions.none());
    }

    /**
     * List an entitlement's history
     *
     * <p>Every version of the row, newest first: each edit revoked the version before it, and a
     * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<EntitlementsListHistoryAsyncPage> listHistory(
            final String id, final EntitlementsListHistoryOptions options) {
        return listHistory(id, options, RequestOptions.none());
    }

    /**
     * List an entitlement's history
     *
     * <p>Every version of the row, newest first: each edit revoked the version before it, and a
     * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<EntitlementsListHistoryAsyncPage> listHistory(
            final String id, final RequestOptions requestOptions) {
        return listHistory(id, EntitlementsListHistoryOptions.none(), requestOptions);
    }

    /**
     * List an entitlement's history
     *
     * <p>Every version of the row, newest first: each edit revoked the version before it, and a
     * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<EntitlementsListHistoryAsyncPage> listHistory(
            final String id,
            final EntitlementsListHistoryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHistory(id, options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfListHistory(response, id, options, requestOptions));
    }

    private EntitlementsListHistoryAsyncPage pageOfListHistory(
            EntitlementHistory response,
            final String id,
            final EntitlementsListHistoryOptions options,
            final RequestOptions requestOptions) {
        List<Entitlement> items = Entitlements.itemsOfListHistory(response);
        String next = Entitlements.nextOfListHistory(response, items, options.after().orElse(null));
        return new EntitlementsListHistoryAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listHistory(
                                        id,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * List what a subscription grants
     *
     * <p>Each feature the subscription includes, with the value deciding at its level (another
     * subscription's when it decides, this one's own then in <code>own_grant</code>), its policy
     * and its usage, then the features no subscription includes (defaults and overrides). Not
     * paged: a tenant's features are its catalog.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SubscriptionEntitlementList> listForSubscription(
            final String idOrExternalId) {
        return listForSubscription(idOrExternalId, RequestOptions.none());
    }

    /**
     * List what a subscription grants
     *
     * <p>Each feature the subscription includes, with the value deciding at its level (another
     * subscription's when it decides, this one's own then in <code>own_grant</code>), its policy
     * and its usage, then the features no subscription includes (defaults and overrides). Not
     * paged: a tenant's features are its catalog.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SubscriptionEntitlementList> listForSubscription(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return sync.exchangeListForSubscription(idOrExternalId, requestOptions).sendAsync();
    }

    /**
     * Get what a subscription grants of a feature
     *
     * <p>The feature (code or id) as the subscription's list reads it: one entry per level it is
     * included at, sorted by resource. A feature the list does not hold is not found.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SubscriptionEntitlementList> retrieveForSubscription(
            final String idOrExternalId, final String feature) {
        return retrieveForSubscription(idOrExternalId, feature, RequestOptions.none());
    }

    /**
     * Get what a subscription grants of a feature
     *
     * <p>The feature (code or id) as the subscription's list reads it: one entry per level it is
     * included at, sorted by resource. A feature the list does not hold is not found.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SubscriptionEntitlementList> retrieveForSubscription(
            final String idOrExternalId,
            final String feature,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveForSubscription(idOrExternalId, feature, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code overrides} operations.
         *
         * @return the operations
         */
        public EntitlementsOverridesAsync.WithRawResponse overrides() {
            return EntitlementsAsync.this.overrides.withRawResponse();
        }

        /**
         * List what a customer may use
         *
         * <p>Every feature, for the customer and for the resource named by <code>resource</code> (a
         * stored resource's id) or <code>resource[type]</code> and <code>resource[key]</code>. The
         * <code>ETag</code> changes with values, not usage: send it as <code>If-None-Match</code>
         * for a <code>304</code>. Usage that cannot be read leaves out <code>used</code>, with the
         * warning <code>usage_unavailable</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementSnapshot>> listForCustomer(
                final String idOrExternalId) {
            return listForCustomer(
                    idOrExternalId,
                    EntitlementsListForCustomerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List what a customer may use
         *
         * <p>Every feature, for the customer and for the resource named by <code>resource</code> (a
         * stored resource's id) or <code>resource[type]</code> and <code>resource[key]</code>. The
         * <code>ETag</code> changes with values, not usage: send it as <code>If-None-Match</code>
         * for a <code>304</code>. Usage that cannot be read leaves out <code>used</code>, with the
         * warning <code>usage_unavailable</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementSnapshot>> listForCustomer(
                final String idOrExternalId, final EntitlementsListForCustomerOptions options) {
            return listForCustomer(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List what a customer may use
         *
         * <p>Every feature, for the customer and for the resource named by <code>resource</code> (a
         * stored resource's id) or <code>resource[type]</code> and <code>resource[key]</code>. The
         * <code>ETag</code> changes with values, not usage: send it as <code>If-None-Match</code>
         * for a <code>304</code>. Usage that cannot be read leaves out <code>used</code>, with the
         * warning <code>usage_unavailable</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementSnapshot>> listForCustomer(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return listForCustomer(
                    idOrExternalId, EntitlementsListForCustomerOptions.none(), requestOptions);
        }

        /**
         * List what a customer may use
         *
         * <p>Every feature, for the customer and for the resource named by <code>resource</code> (a
         * stored resource's id) or <code>resource[type]</code> and <code>resource[key]</code>. The
         * <code>ETag</code> changes with values, not usage: send it as <code>If-None-Match</code>
         * for a <code>304</code>. Usage that cannot be read leaves out <code>used</code>, with the
         * warning <code>usage_unavailable</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementSnapshot>> listForCustomer(
                final String idOrExternalId,
                final EntitlementsListForCustomerOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListForCustomer(idOrExternalId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Check an entitlement
         *
         * <p>Whether the customer may use <code>requested</code> more of a feature now. The
         * customer and the <code>resource</code>, if named, must both allow. A limit that bills
         * overage never refuses: <code>in_overage</code> says the request goes past it. If a
         * refusing limit's usage cannot be read, the check refuses with <code>usage_unavailable
         * </code> (<code>reason_type: unavailable</code>) and a <code>retry_at</code> 30 seconds
         * ahead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param checkEntitlement the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> check(
                final String idOrExternalId, final CheckEntitlement checkEntitlement) {
            return check(idOrExternalId, checkEntitlement, RequestOptions.none());
        }

        /**
         * Check an entitlement
         *
         * <p>Whether the customer may use <code>requested</code> more of a feature now. The
         * customer and the <code>resource</code>, if named, must both allow. A limit that bills
         * overage never refuses: <code>in_overage</code> says the request goes past it. If a
         * refusing limit's usage cannot be read, the check refuses with <code>usage_unavailable
         * </code> (<code>reason_type: unavailable</code>) and a <code>retry_at</code> 30 seconds
         * ahead.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param checkEntitlement the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> check(
                final String idOrExternalId,
                final CheckEntitlement checkEntitlement,
                final RequestOptions requestOptions) {
            return sync.exchangeCheck(idOrExternalId, checkEntitlement, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get what a customer may use of a feature
         *
         * <p>One feature of the snapshot (code or id), with the same query and the same warnings;
         * it carries no <code>ETag</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerEntitlementRead>> retrieveForCustomer(
                final String idOrExternalId, final String feature) {
            return retrieveForCustomer(
                    idOrExternalId,
                    feature,
                    EntitlementsRetrieveForCustomerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get what a customer may use of a feature
         *
         * <p>One feature of the snapshot (code or id), with the same query and the same warnings;
         * it carries no <code>ETag</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerEntitlementRead>> retrieveForCustomer(
                final String idOrExternalId,
                final String feature,
                final EntitlementsRetrieveForCustomerOptions options) {
            return retrieveForCustomer(idOrExternalId, feature, options, RequestOptions.none());
        }

        /**
         * Get what a customer may use of a feature
         *
         * <p>One feature of the snapshot (code or id), with the same query and the same warnings;
         * it carries no <code>ETag</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerEntitlementRead>> retrieveForCustomer(
                final String idOrExternalId,
                final String feature,
                final RequestOptions requestOptions) {
            return retrieveForCustomer(
                    idOrExternalId,
                    feature,
                    EntitlementsRetrieveForCustomerOptions.none(),
                    requestOptions);
        }

        /**
         * Get what a customer may use of a feature
         *
         * <p>One feature of the snapshot (code or id), with the same query and the same warnings;
         * it carries no <code>ETag</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomerEntitlementRead>> retrieveForCustomer(
                final String idOrExternalId,
                final String feature,
                final EntitlementsRetrieveForCustomerOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveForCustomer(
                            idOrExternalId, feature, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Check an entitlement (GET)
         *
         * <p>The <code>GET</code> form of <code>POST …/entitlements/check</code>, its inputs as
         * query parameters: <code>resource</code> (an id) or <code>resource[type]</code> and <code>
         * resource[key]</code>, and <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;
         * </code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> checkByQuery(
                final String idOrExternalId, final String feature) {
            return checkByQuery(
                    idOrExternalId,
                    feature,
                    EntitlementsCheckByQueryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Check an entitlement (GET)
         *
         * <p>The <code>GET</code> form of <code>POST …/entitlements/check</code>, its inputs as
         * query parameters: <code>resource</code> (an id) or <code>resource[type]</code> and <code>
         * resource[key]</code>, and <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;
         * </code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> checkByQuery(
                final String idOrExternalId,
                final String feature,
                final EntitlementsCheckByQueryOptions options) {
            return checkByQuery(idOrExternalId, feature, options, RequestOptions.none());
        }

        /**
         * Check an entitlement (GET)
         *
         * <p>The <code>GET</code> form of <code>POST …/entitlements/check</code>, its inputs as
         * query parameters: <code>resource</code> (an id) or <code>resource[type]</code> and <code>
         * resource[key]</code>, and <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;
         * </code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> checkByQuery(
                final String idOrExternalId,
                final String feature,
                final RequestOptions requestOptions) {
            return checkByQuery(
                    idOrExternalId,
                    feature,
                    EntitlementsCheckByQueryOptions.none(),
                    requestOptions);
        }

        /**
         * Check an entitlement (GET)
         *
         * <p>The <code>GET</code> form of <code>POST …/entitlements/check</code>, its inputs as
         * query parameters: <code>resource</code> (an id) or <code>resource[type]</code> and <code>
         * resource[key]</code>, and <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;
         * </code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> checkByQuery(
                final String idOrExternalId,
                final String feature,
                final EntitlementsCheckByQueryOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCheckByQuery(idOrExternalId, feature, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Report usage counted by your app
         *
         * <p>For a limit your app counts: <code>set</code> the count, or <code>add</code> to it,
         * for the customer or one resource. An <code>Idempotency-Key</code> is required and kept
         * with the count for the tenant's retention (7 days by default): a retry answers its first
         * count, applying nothing. A report older than the last <code>set</code> is recorded and
         * changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param reportUsage the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppCount>> reportUsage(
                final String idOrExternalId,
                final String feature,
                final String idempotencyKey,
                final ReportUsage reportUsage) {
            return reportUsage(
                    idOrExternalId, feature, idempotencyKey, reportUsage, RequestOptions.none());
        }

        /**
         * Report usage counted by your app
         *
         * <p>For a limit your app counts: <code>set</code> the count, or <code>add</code> to it,
         * for the customer or one resource. An <code>Idempotency-Key</code> is required and kept
         * with the count for the tenant's retention (7 days by default): a retry answers its first
         * count, applying nothing. A report older than the last <code>set</code> is recorded and
         * changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param reportUsage the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppCount>> reportUsage(
                final String idOrExternalId,
                final String feature,
                final String idempotencyKey,
                final ReportUsage reportUsage,
                final RequestOptions requestOptions) {
            return sync.exchangeReportUsage(
                            idOrExternalId, feature, idempotencyKey, reportUsage, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get an entitlement
         *
         * <p>The open version of a row, whatever owns it: a feature's defaults, a plan version, an
         * add-on, a subscription or a customer. A revoked row is not found; its history still
         * reads.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get an entitlement
         *
         * <p>The open version of a row, whatever owns it: a feature's defaults, a plan version, an
         * add-on, a subscription or a customer. A revoked row is not found; its history still
         * reads.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Entitlement>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * List an entitlement's history
         *
         * <p>Every version of the row, newest first: each edit revoked the version before it, and a
         * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<EntitlementsListHistoryAsyncPage>> listHistory(
                final String id) {
            return listHistory(id, EntitlementsListHistoryOptions.none(), RequestOptions.none());
        }

        /**
         * List an entitlement's history
         *
         * <p>Every version of the row, newest first: each edit revoked the version before it, and a
         * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<EntitlementsListHistoryAsyncPage>> listHistory(
                final String id, final EntitlementsListHistoryOptions options) {
            return listHistory(id, options, RequestOptions.none());
        }

        /**
         * List an entitlement's history
         *
         * <p>Every version of the row, newest first: each edit revoked the version before it, and a
         * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<EntitlementsListHistoryAsyncPage>> listHistory(
                final String id, final RequestOptions requestOptions) {
            return listHistory(id, EntitlementsListHistoryOptions.none(), requestOptions);
        }

        /**
         * List an entitlement's history
         *
         * <p>Every version of the row, newest first: each edit revoked the version before it, and a
         * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<EntitlementsListHistoryAsyncPage>> listHistory(
                final String id,
                final EntitlementsListHistoryOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListHistory(id, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListHistory(
                                                    response.body(), id, options, requestOptions)));
        }

        /**
         * List what a subscription grants
         *
         * <p>Each feature the subscription includes, with the value deciding at its level (another
         * subscription's when it decides, this one's own then in <code>own_grant</code>), its
         * policy and its usage, then the features no subscription includes (defaults and
         * overrides). Not paged: a tenant's features are its catalog.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SubscriptionEntitlementList>> listForSubscription(
                final String idOrExternalId) {
            return listForSubscription(idOrExternalId, RequestOptions.none());
        }

        /**
         * List what a subscription grants
         *
         * <p>Each feature the subscription includes, with the value deciding at its level (another
         * subscription's when it decides, this one's own then in <code>own_grant</code>), its
         * policy and its usage, then the features no subscription includes (defaults and
         * overrides). Not paged: a tenant's features are its catalog.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SubscriptionEntitlementList>> listForSubscription(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return sync.exchangeListForSubscription(idOrExternalId, requestOptions).sendRawAsync();
        }

        /**
         * Get what a subscription grants of a feature
         *
         * <p>The feature (code or id) as the subscription's list reads it: one entry per level it
         * is included at, sorted by resource. A feature the list does not hold is not found.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SubscriptionEntitlementList>> retrieveForSubscription(
                final String idOrExternalId, final String feature) {
            return retrieveForSubscription(idOrExternalId, feature, RequestOptions.none());
        }

        /**
         * Get what a subscription grants of a feature
         *
         * <p>The feature (code or id) as the subscription's list reads it: one entry per level it
         * is included at, sorted by resource. A feature the list does not hold is not found.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SubscriptionEntitlementList>> retrieveForSubscription(
                final String idOrExternalId,
                final String feature,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveForSubscription(idOrExternalId, feature, requestOptions)
                    .sendRawAsync();
        }
    }
}
