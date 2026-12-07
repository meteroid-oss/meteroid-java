// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.AppCount;
import com.meteroid.models.CheckEntitlement;
import com.meteroid.models.CustomerEntitlementRead;
import com.meteroid.models.Entitlement;
import com.meteroid.models.EntitlementCheck;
import com.meteroid.models.EntitlementHistory;
import com.meteroid.models.EntitlementSnapshot;
import com.meteroid.models.ReportUsage;
import com.meteroid.models.SubscriptionEntitlementList;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The {@code entitlements} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Entitlements {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final EntitlementsOverrides overrides;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Entitlements(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.overrides = new EntitlementsOverrides(client);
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
    public EntitlementsOverrides overrides() {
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
     * @return the response body
     */
    public EntitlementSnapshot listForCustomer(final String idOrExternalId) {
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
     * @return the response body
     */
    public EntitlementSnapshot listForCustomer(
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
     * @return the response body
     */
    public EntitlementSnapshot listForCustomer(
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
     * @return the response body
     */
    public EntitlementSnapshot listForCustomer(
            final String idOrExternalId,
            final EntitlementsListForCustomerOptions options,
            final RequestOptions requestOptions) {
        return exchangeListForCustomer(idOrExternalId, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<EntitlementSnapshot> exchangeListForCustomer(
            final String idOrExternalId,
            final EntitlementsListForCustomerOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlements");
        String value1 = options.resource().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("resource", value1);
        }
        String value2 = options.resourceType().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("resource[type]", value2);
        }
        String value3 = options.resourceKey().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("resource[key]", value3);
        }
        Map<String, String> value4 = options.attributes().orElse(null);
        if (value4 != null) {
            Utils.addStructuredQueryParameter(url, "attributes", value4, true, true);
        }
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.ifNoneMatch().orElse(null);
        if (header1 != null) {
            headers.set("If-None-Match", Utils.serializeQueryParam(header1));
        }
        return client.call("GET", url.build())
                .headers(headers.build())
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
                .returning(EntitlementSnapshot.class);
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
     * @return the response body
     */
    public EntitlementCheck check(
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
     * @return the response body
     */
    public EntitlementCheck check(
            final String idOrExternalId,
            final CheckEntitlement checkEntitlement,
            final RequestOptions requestOptions) {
        return exchangeCheck(idOrExternalId, checkEntitlement, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<EntitlementCheck> exchangeCheck(
            final String idOrExternalId,
            final CheckEntitlement checkEntitlement,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(checkEntitlement, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlements/check")
                        .build();
        return client.call("POST", url)
                .json(checkEntitlement)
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
                .returning(EntitlementCheck.class);
    }

    /**
     * Get what a customer may use of a feature
     *
     * <p>One feature of the snapshot (code or id), with the same query and the same warnings; it
     * carries no <code>ETag</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @return the response body
     */
    public CustomerEntitlementRead retrieveForCustomer(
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
     * @return the response body
     */
    public CustomerEntitlementRead retrieveForCustomer(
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
     * @return the response body
     */
    public CustomerEntitlementRead retrieveForCustomer(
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
     * @return the response body
     */
    public CustomerEntitlementRead retrieveForCustomer(
            final String idOrExternalId,
            final String feature,
            final EntitlementsRetrieveForCustomerOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveForCustomer(idOrExternalId, feature, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CustomerEntitlementRead> exchangeRetrieveForCustomer(
            final String idOrExternalId,
            final String feature,
            final EntitlementsRetrieveForCustomerOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(feature, "feature");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlements")
                        .addPathSegment(Utils.pathSegment("feature", feature));
        String value1 = options.resource().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("resource", value1);
        }
        String value2 = options.resourceType().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("resource[type]", value2);
        }
        String value3 = options.resourceKey().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("resource[key]", value3);
        }
        Map<String, String> value4 = options.attributes().orElse(null);
        if (value4 != null) {
            Utils.addStructuredQueryParameter(url, "attributes", value4, true, true);
        }
        return client.call("GET", url.build())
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
                .returning(CustomerEntitlementRead.class);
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
     * @return the response body
     */
    public EntitlementCheck checkByQuery(final String idOrExternalId, final String feature) {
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
     * @return the response body
     */
    public EntitlementCheck checkByQuery(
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
     * @return the response body
     */
    public EntitlementCheck checkByQuery(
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
     * @return the response body
     */
    public EntitlementCheck checkByQuery(
            final String idOrExternalId,
            final String feature,
            final EntitlementsCheckByQueryOptions options,
            final RequestOptions requestOptions) {
        return exchangeCheckByQuery(idOrExternalId, feature, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<EntitlementCheck> exchangeCheckByQuery(
            final String idOrExternalId,
            final String feature,
            final EntitlementsCheckByQueryOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(feature, "feature");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlements")
                        .addPathSegment(Utils.pathSegment("feature", feature))
                        .addPathSegments("check");
        String value1 = options.requested().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("requested", value1);
        }
        String value2 = options.currentCount().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("current_count", value2);
        }
        Boolean value3 = options.explain().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("explain", Utils.serializeQueryParam(value3));
        }
        String value4 = options.resource().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("resource", value4);
        }
        String value5 = options.resourceType().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("resource[type]", value5);
        }
        String value6 = options.resourceKey().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("resource[key]", value6);
        }
        Map<String, String> value7 = options.attributes().orElse(null);
        if (value7 != null) {
            Utils.addStructuredQueryParameter(url, "attributes", value7, true, true);
        }
        return client.call("GET", url.build())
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
                .returning(EntitlementCheck.class);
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
     * @return the response body
     */
    public AppCount reportUsage(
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
     * @return the response body
     */
    public AppCount reportUsage(
            final String idOrExternalId,
            final String feature,
            final String idempotencyKey,
            final ReportUsage reportUsage,
            final RequestOptions requestOptions) {
        return exchangeReportUsage(
                        idOrExternalId, feature, idempotencyKey, reportUsage, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<AppCount> exchangeReportUsage(
            final String idOrExternalId,
            final String feature,
            final String idempotencyKey,
            final ReportUsage reportUsage,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(feature, "feature");
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(reportUsage, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlements")
                        .addPathSegment(Utils.pathSegment("feature", feature))
                        .addPathSegments("usage")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(reportUsage)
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
                .returning(AppCount.class);
    }

    /**
     * Get an entitlement
     *
     * <p>The open version of a row, whatever owns it: a feature's defaults, a plan version, an
     * add-on, a subscription or a customer. A revoked row is not found; its history still reads.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Entitlement retrieve(final String id) {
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
     * @return the response body
     */
    public Entitlement retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Entitlement> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/entitlements")
                        .addPathSegment(Utils.pathSegment("id", id))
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
                .returning(Entitlement.class);
    }

    /**
     * List an entitlement's history
     *
     * <p>Every version of the row, newest first: each edit revoked the version before it, and a
     * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
     *
     * @param id the {@code id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public EntitlementsListHistoryPage listHistory(final String id) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public EntitlementsListHistoryPage listHistory(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public EntitlementsListHistoryPage listHistory(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public EntitlementsListHistoryPage listHistory(
            final String id,
            final EntitlementsListHistoryOptions options,
            final RequestOptions requestOptions) {
        return pageOfListHistory(
                exchangeListHistory(id, options, requestOptions).send(),
                id,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<EntitlementHistory> exchangeListHistory(
            final String id,
            final EntitlementsListHistoryOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/entitlements")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("history");
        Integer value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        String value2 = options.after().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("after", value2);
        }
        return client.call("GET", url.build())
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
                .returning(EntitlementHistory.class);
    }

    private EntitlementsListHistoryPage pageOfListHistory(
            EntitlementHistory response,
            final String id,
            final EntitlementsListHistoryOptions options,
            final RequestOptions requestOptions) {
        List<Entitlement> items = itemsOfListHistory(response);
        String next = nextOfListHistory(response, items, options.after().orElse(null));
        return new EntitlementsListHistoryPage(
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

    static List<Entitlement> itemsOfListHistory(EntitlementHistory response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListHistory(
            EntitlementHistory response, List<Entitlement> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public SubscriptionEntitlementList listForSubscription(final String idOrExternalId) {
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
     * @return the response body
     */
    public SubscriptionEntitlementList listForSubscription(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangeListForSubscription(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<SubscriptionEntitlementList> exchangeListForSubscription(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlements")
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
                .returning(SubscriptionEntitlementList.class);
    }

    /**
     * Get what a subscription grants of a feature
     *
     * <p>The feature (code or id) as the subscription's list reads it: one entry per level it is
     * included at, sorted by resource. A feature the list does not hold is not found.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param feature the {@code feature} path parameter
     * @return the response body
     */
    public SubscriptionEntitlementList retrieveForSubscription(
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
     * @return the response body
     */
    public SubscriptionEntitlementList retrieveForSubscription(
            final String idOrExternalId,
            final String feature,
            final RequestOptions requestOptions) {
        return exchangeRetrieveForSubscription(idOrExternalId, feature, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<SubscriptionEntitlementList> exchangeRetrieveForSubscription(
            final String idOrExternalId,
            final String feature,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(feature, "feature");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/subscriptions")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("entitlements")
                        .addPathSegment(Utils.pathSegment("feature", feature))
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
                .returning(SubscriptionEntitlementList.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code overrides} operations.
         *
         * @return the operations
         */
        public EntitlementsOverrides.WithRawResponse overrides() {
            return Entitlements.this.overrides.withRawResponse();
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementSnapshot> listForCustomer(final String idOrExternalId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementSnapshot> listForCustomer(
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementSnapshot> listForCustomer(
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementSnapshot> listForCustomer(
                final String idOrExternalId,
                final EntitlementsListForCustomerOptions options,
                final RequestOptions requestOptions) {
            return Entitlements.this
                    .exchangeListForCustomer(idOrExternalId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> check(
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> check(
                final String idOrExternalId,
                final CheckEntitlement checkEntitlement,
                final RequestOptions requestOptions) {
            return Entitlements.this
                    .exchangeCheck(idOrExternalId, checkEntitlement, requestOptions)
                    .sendRaw();
        }

        /**
         * Get what a customer may use of a feature
         *
         * <p>One feature of the snapshot (code or id), with the same query and the same warnings;
         * it carries no <code>ETag</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomerEntitlementRead> retrieveForCustomer(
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
         * @return the status, headers and body
         */
        public ApiResponse<CustomerEntitlementRead> retrieveForCustomer(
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
         * @return the status, headers and body
         */
        public ApiResponse<CustomerEntitlementRead> retrieveForCustomer(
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
         * @return the status, headers and body
         */
        public ApiResponse<CustomerEntitlementRead> retrieveForCustomer(
                final String idOrExternalId,
                final String feature,
                final EntitlementsRetrieveForCustomerOptions options,
                final RequestOptions requestOptions) {
            return Entitlements.this
                    .exchangeRetrieveForCustomer(idOrExternalId, feature, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> checkByQuery(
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> checkByQuery(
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> checkByQuery(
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
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> checkByQuery(
                final String idOrExternalId,
                final String feature,
                final EntitlementsCheckByQueryOptions options,
                final RequestOptions requestOptions) {
            return Entitlements.this
                    .exchangeCheckByQuery(idOrExternalId, feature, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<AppCount> reportUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<AppCount> reportUsage(
                final String idOrExternalId,
                final String feature,
                final String idempotencyKey,
                final ReportUsage reportUsage,
                final RequestOptions requestOptions) {
            return Entitlements.this
                    .exchangeReportUsage(
                            idOrExternalId, feature, idempotencyKey, reportUsage, requestOptions)
                    .sendRaw();
        }

        /**
         * Get an entitlement
         *
         * <p>The open version of a row, whatever owns it: a feature's defaults, a plan version, an
         * add-on, a subscription or a customer. A revoked row is not found; its history still
         * reads.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> retrieve(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Entitlement> retrieve(
                final String id, final RequestOptions requestOptions) {
            return Entitlements.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * List an entitlement's history
         *
         * <p>Every version of the row, newest first: each edit revoked the version before it, and a
         * revoked row's last version carries <code>revoked_at</code> and <code>revoked_by</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<EntitlementsListHistoryPage> listHistory(final String id) {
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
         * @return the status, headers and page
         */
        public ApiResponse<EntitlementsListHistoryPage> listHistory(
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
         * @return the status, headers and page
         */
        public ApiResponse<EntitlementsListHistoryPage> listHistory(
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
         * @return the status, headers and page
         */
        public ApiResponse<EntitlementsListHistoryPage> listHistory(
                final String id,
                final EntitlementsListHistoryOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<EntitlementHistory> response =
                    exchangeListHistory(id, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListHistory(response.body(), id, options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<SubscriptionEntitlementList> listForSubscription(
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
         * @return the status, headers and body
         */
        public ApiResponse<SubscriptionEntitlementList> listForSubscription(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return Entitlements.this
                    .exchangeListForSubscription(idOrExternalId, requestOptions)
                    .sendRaw();
        }

        /**
         * Get what a subscription grants of a feature
         *
         * <p>The feature (code or id) as the subscription's list reads it: one entry per level it
         * is included at, sorted by resource. A feature the list does not hold is not found.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param feature the {@code feature} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SubscriptionEntitlementList> retrieveForSubscription(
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
         * @return the status, headers and body
         */
        public ApiResponse<SubscriptionEntitlementList> retrieveForSubscription(
                final String idOrExternalId,
                final String feature,
                final RequestOptions requestOptions) {
            return Entitlements.this
                    .exchangeRetrieveForSubscription(idOrExternalId, feature, requestOptions)
                    .sendRaw();
        }
    }
}
