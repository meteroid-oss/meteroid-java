// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.EntitlementCheck;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code checks} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class ChecksAsync {
    private final Checks sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ChecksAsync(Checks sync) {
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
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> checkEntitlement(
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
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> checkEntitlement(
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
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> checkEntitlement(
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
     * @return the response body, once received
     */
    public CompletableFuture<EntitlementCheck> checkEntitlement(
            final String idOrAlias,
            final String featureIdOrCode,
            final ChecksCheckEntitlementOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCheckEntitlement(idOrAlias, featureIdOrCode, options, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> checkEntitlement(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> checkEntitlement(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> checkEntitlement(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EntitlementCheck>> checkEntitlement(
                final String idOrAlias,
                final String featureIdOrCode,
                final ChecksCheckEntitlementOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCheckEntitlement(
                            idOrAlias, featureIdOrCode, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
