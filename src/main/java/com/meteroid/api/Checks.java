// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.EntitlementCheck;

import okhttp3.HttpUrl;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;

/**
 * The {@code checks} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Checks {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Checks(MeteroidHttpClient client) {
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
     * Check customer entitlement
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Plan feature.
     *
     * <p>Whether the customer may consume <code>requested</code> more of a feature right now, at
     * every level of the path: the customer, and the resource named by <code>
     * resources[&lt;key&gt;]=&lt;value&gt;</code>, with asserted attributes as <code>
     * attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>. Each level answers from its
     * own value and usage, and all must allow. A limit that allows overage never refuses: <code>
     * in_overage</code> tells when the request goes beyond it. Usage that cannot be read refuses a
     * limit that denies with <code>USAGE_UNAVAILABLE</code> (<code>reason_type: unavailable</code>
     * ), and warns <code>usage_unavailable</code>. <code>explain</code> and <code>current_count
     * </code> take a server key.
     *
     * <p>Beta: the request and response shapes of this endpoint may change before general
     * availability.
     *
     * @param idOrAlias the {@code id_or_alias} path parameter
     * @param featureIdOrCode the {@code feature_id_or_code} path parameter
     * @return the response body
     */
    public EntitlementCheck checkEntitlement(final String idOrAlias, final String featureIdOrCode) {
        return checkEntitlement(
                idOrAlias,
                featureIdOrCode,
                ChecksCheckEntitlementOptions.none(),
                RequestOptions.none());
    }

    /**
     * Check customer entitlement
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Plan feature.
     *
     * <p>Whether the customer may consume <code>requested</code> more of a feature right now, at
     * every level of the path: the customer, and the resource named by <code>
     * resources[&lt;key&gt;]=&lt;value&gt;</code>, with asserted attributes as <code>
     * attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>. Each level answers from its
     * own value and usage, and all must allow. A limit that allows overage never refuses: <code>
     * in_overage</code> tells when the request goes beyond it. Usage that cannot be read refuses a
     * limit that denies with <code>USAGE_UNAVAILABLE</code> (<code>reason_type: unavailable</code>
     * ), and warns <code>usage_unavailable</code>. <code>explain</code> and <code>current_count
     * </code> take a server key.
     *
     * <p>Beta: the request and response shapes of this endpoint may change before general
     * availability.
     *
     * @param idOrAlias the {@code id_or_alias} path parameter
     * @param featureIdOrCode the {@code feature_id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public EntitlementCheck checkEntitlement(
            final String idOrAlias,
            final String featureIdOrCode,
            final ChecksCheckEntitlementOptions options) {
        return checkEntitlement(idOrAlias, featureIdOrCode, options, RequestOptions.none());
    }

    /**
     * Check customer entitlement
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Plan feature.
     *
     * <p>Whether the customer may consume <code>requested</code> more of a feature right now, at
     * every level of the path: the customer, and the resource named by <code>
     * resources[&lt;key&gt;]=&lt;value&gt;</code>, with asserted attributes as <code>
     * attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>. Each level answers from its
     * own value and usage, and all must allow. A limit that allows overage never refuses: <code>
     * in_overage</code> tells when the request goes beyond it. Usage that cannot be read refuses a
     * limit that denies with <code>USAGE_UNAVAILABLE</code> (<code>reason_type: unavailable</code>
     * ), and warns <code>usage_unavailable</code>. <code>explain</code> and <code>current_count
     * </code> take a server key.
     *
     * <p>Beta: the request and response shapes of this endpoint may change before general
     * availability.
     *
     * @param idOrAlias the {@code id_or_alias} path parameter
     * @param featureIdOrCode the {@code feature_id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EntitlementCheck checkEntitlement(
            final String idOrAlias,
            final String featureIdOrCode,
            final RequestOptions requestOptions) {
        return checkEntitlement(
                idOrAlias, featureIdOrCode, ChecksCheckEntitlementOptions.none(), requestOptions);
    }

    /**
     * Check customer entitlement
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Plan feature.
     *
     * <p>Whether the customer may consume <code>requested</code> more of a feature right now, at
     * every level of the path: the customer, and the resource named by <code>
     * resources[&lt;key&gt;]=&lt;value&gt;</code>, with asserted attributes as <code>
     * attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>. Each level answers from its
     * own value and usage, and all must allow. A limit that allows overage never refuses: <code>
     * in_overage</code> tells when the request goes beyond it. Usage that cannot be read refuses a
     * limit that denies with <code>USAGE_UNAVAILABLE</code> (<code>reason_type: unavailable</code>
     * ), and warns <code>usage_unavailable</code>. <code>explain</code> and <code>current_count
     * </code> take a server key.
     *
     * <p>Beta: the request and response shapes of this endpoint may change before general
     * availability.
     *
     * @param idOrAlias the {@code id_or_alias} path parameter
     * @param featureIdOrCode the {@code feature_id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EntitlementCheck checkEntitlement(
            final String idOrAlias,
            final String featureIdOrCode,
            final ChecksCheckEntitlementOptions options,
            final RequestOptions requestOptions) {
        return exchangeCheckEntitlement(idOrAlias, featureIdOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<EntitlementCheck> exchangeCheckEntitlement(
            final String idOrAlias,
            final String featureIdOrCode,
            final ChecksCheckEntitlementOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrAlias, "id_or_alias");
        Objects.requireNonNull(featureIdOrCode, "feature_id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/customers")
                        .addPathSegment(Utils.pathSegment("id_or_alias", idOrAlias))
                        .addPathSegments("entitlements")
                        .addPathSegment(Utils.pathSegment("feature_id_or_code", featureIdOrCode))
                        .addPathSegments("check");
        BigDecimal value1 = options.requested().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("requested", Utils.serializeQueryParam(value1));
        }
        BigDecimal value2 = options.currentCount().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("current_count", Utils.serializeQueryParam(value2));
        }
        Boolean value3 = options.explain().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("explain", Utils.serializeQueryParam(value3));
        }
        String value4 = options.subscriptionId().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("subscription_id", value4);
        }
        Map<String, String> value5 = options.resources().orElse(null);
        if (value5 != null) {
            Utils.addStructuredQueryParameter(url, "resources", value5, true, true);
        }
        Map<String, String> value6 = options.attributes().orElse(null);
        if (value6 != null) {
            Utils.addStructuredQueryParameter(url, "attributes", value6, true, true);
        }
        Map<String, String> value7 = options.group().orElse(null);
        if (value7 != null) {
            Utils.addStructuredQueryParameter(url, "group", value7, true, true);
        }
        return client.call("GET", url.build())
                .errors(
                        com.meteroid.models.RestErrorResponse.class,
                        "400",
                        "401",
                        "404",
                        "429",
                        "500",
                        "503",
                        "default")
                .options(requestOptions)
                .returning(EntitlementCheck.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Check customer entitlement
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Plan feature.
         *
         * <p>Whether the customer may consume <code>requested</code> more of a feature right now,
         * at every level of the path: the customer, and the resource named by <code>
         * resources[&lt;key&gt;]=&lt;value&gt;</code>, with asserted attributes as <code>
         * attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>. Each level answers from
         * its own value and usage, and all must allow. A limit that allows overage never refuses:
         * <code>in_overage</code> tells when the request goes beyond it. Usage that cannot be read
         * refuses a limit that denies with <code>USAGE_UNAVAILABLE</code> (<code>
         * reason_type: unavailable</code>), and warns <code>usage_unavailable</code>. <code>explain
         * </code> and <code>current_count</code> take a server key.
         *
         * <p>Beta: the request and response shapes of this endpoint may change before general
         * availability.
         *
         * @param idOrAlias the {@code id_or_alias} path parameter
         * @param featureIdOrCode the {@code feature_id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> checkEntitlement(
                final String idOrAlias, final String featureIdOrCode) {
            return checkEntitlement(
                    idOrAlias,
                    featureIdOrCode,
                    ChecksCheckEntitlementOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Check customer entitlement
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Plan feature.
         *
         * <p>Whether the customer may consume <code>requested</code> more of a feature right now,
         * at every level of the path: the customer, and the resource named by <code>
         * resources[&lt;key&gt;]=&lt;value&gt;</code>, with asserted attributes as <code>
         * attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>. Each level answers from
         * its own value and usage, and all must allow. A limit that allows overage never refuses:
         * <code>in_overage</code> tells when the request goes beyond it. Usage that cannot be read
         * refuses a limit that denies with <code>USAGE_UNAVAILABLE</code> (<code>
         * reason_type: unavailable</code>), and warns <code>usage_unavailable</code>. <code>explain
         * </code> and <code>current_count</code> take a server key.
         *
         * <p>Beta: the request and response shapes of this endpoint may change before general
         * availability.
         *
         * @param idOrAlias the {@code id_or_alias} path parameter
         * @param featureIdOrCode the {@code feature_id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> checkEntitlement(
                final String idOrAlias,
                final String featureIdOrCode,
                final ChecksCheckEntitlementOptions options) {
            return checkEntitlement(idOrAlias, featureIdOrCode, options, RequestOptions.none());
        }

        /**
         * Check customer entitlement
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Plan feature.
         *
         * <p>Whether the customer may consume <code>requested</code> more of a feature right now,
         * at every level of the path: the customer, and the resource named by <code>
         * resources[&lt;key&gt;]=&lt;value&gt;</code>, with asserted attributes as <code>
         * attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>. Each level answers from
         * its own value and usage, and all must allow. A limit that allows overage never refuses:
         * <code>in_overage</code> tells when the request goes beyond it. Usage that cannot be read
         * refuses a limit that denies with <code>USAGE_UNAVAILABLE</code> (<code>
         * reason_type: unavailable</code>), and warns <code>usage_unavailable</code>. <code>explain
         * </code> and <code>current_count</code> take a server key.
         *
         * <p>Beta: the request and response shapes of this endpoint may change before general
         * availability.
         *
         * @param idOrAlias the {@code id_or_alias} path parameter
         * @param featureIdOrCode the {@code feature_id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> checkEntitlement(
                final String idOrAlias,
                final String featureIdOrCode,
                final RequestOptions requestOptions) {
            return checkEntitlement(
                    idOrAlias,
                    featureIdOrCode,
                    ChecksCheckEntitlementOptions.none(),
                    requestOptions);
        }

        /**
         * Check customer entitlement
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Plan feature.
         *
         * <p>Whether the customer may consume <code>requested</code> more of a feature right now,
         * at every level of the path: the customer, and the resource named by <code>
         * resources[&lt;key&gt;]=&lt;value&gt;</code>, with asserted attributes as <code>
         * attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>. Each level answers from
         * its own value and usage, and all must allow. A limit that allows overage never refuses:
         * <code>in_overage</code> tells when the request goes beyond it. Usage that cannot be read
         * refuses a limit that denies with <code>USAGE_UNAVAILABLE</code> (<code>
         * reason_type: unavailable</code>), and warns <code>usage_unavailable</code>. <code>explain
         * </code> and <code>current_count</code> take a server key.
         *
         * <p>Beta: the request and response shapes of this endpoint may change before general
         * availability.
         *
         * @param idOrAlias the {@code id_or_alias} path parameter
         * @param featureIdOrCode the {@code feature_id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EntitlementCheck> checkEntitlement(
                final String idOrAlias,
                final String featureIdOrCode,
                final ChecksCheckEntitlementOptions options,
                final RequestOptions requestOptions) {
            return Checks.this
                    .exchangeCheckEntitlement(idOrAlias, featureIdOrCode, options, requestOptions)
                    .sendRaw();
        }
    }
}
