// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateSpendLimit;
import com.meteroid.models.SpendLimit;
import com.meteroid.models.SpendLimitList;
import com.meteroid.models.UpdateSpendLimit;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code spend_limits} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class SpendLimitsAsync {
    private final SpendLimits sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public SpendLimitsAsync(SpendLimits sync) {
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
     * List a customer's spend limits
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
     * current billing periods. Archived ones are left out unless asked.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<SpendLimitsListAsyncPage> list(final String idOrExternalId) {
        return list(idOrExternalId, SpendLimitsListOptions.none(), RequestOptions.none());
    }

    /**
     * List a customer's spend limits
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
     * current billing periods. Archived ones are left out unless asked.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<SpendLimitsListAsyncPage> list(
            final String idOrExternalId, final SpendLimitsListOptions options) {
        return list(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * List a customer's spend limits
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
     * current billing periods. Archived ones are left out unless asked.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<SpendLimitsListAsyncPage> list(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return list(idOrExternalId, SpendLimitsListOptions.none(), requestOptions);
    }

    /**
     * List a customer's spend limits
     *
     * <p>Plan feature.
     *
     * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
     * current billing periods. Archived ones are left out unless asked.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<SpendLimitsListAsyncPage> list(
            final String idOrExternalId,
            final SpendLimitsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(idOrExternalId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, idOrExternalId, options, requestOptions));
    }

    private SpendLimitsListAsyncPage pageOfList(
            SpendLimitList response,
            final String idOrExternalId,
            final SpendLimitsListOptions options,
            final RequestOptions requestOptions) {
        List<SpendLimit> items = SpendLimits.itemsOfList(response);
        String next = SpendLimits.nextOfList(response, items, options.after().orElse(null));
        return new SpendLimitsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        idOrExternalId,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * Create a spend limit
     *
     * <p>Plan feature.
     *
     * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount, by
     * webhook and, when <code>notify_customer</code>, by email to the customer.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createSpendLimit the request body
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> create(
            final String idOrExternalId, final CreateSpendLimit createSpendLimit) {
        return create(
                idOrExternalId,
                createSpendLimit,
                SpendLimitsCreateOptions.none(),
                RequestOptions.none());
    }

    /**
     * Create a spend limit
     *
     * <p>Plan feature.
     *
     * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount, by
     * webhook and, when <code>notify_customer</code>, by email to the customer.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createSpendLimit the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> create(
            final String idOrExternalId,
            final CreateSpendLimit createSpendLimit,
            final SpendLimitsCreateOptions options) {
        return create(idOrExternalId, createSpendLimit, options, RequestOptions.none());
    }

    /**
     * Create a spend limit
     *
     * <p>Plan feature.
     *
     * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount, by
     * webhook and, when <code>notify_customer</code>, by email to the customer.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createSpendLimit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> create(
            final String idOrExternalId,
            final CreateSpendLimit createSpendLimit,
            final RequestOptions requestOptions) {
        return create(
                idOrExternalId, createSpendLimit, SpendLimitsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a spend limit
     *
     * <p>Plan feature.
     *
     * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount, by
     * webhook and, when <code>notify_customer</code>, by email to the customer.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createSpendLimit the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> create(
            final String idOrExternalId,
            final CreateSpendLimit createSpendLimit,
            final SpendLimitsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(idOrExternalId, createSpendLimit, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get a spend limit
     *
     * <p>Plan feature.
     *
     * <p>As the customer's limits list it; an archived one too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> retrieve(final String idOrExternalId, final String id) {
        return retrieve(idOrExternalId, id, RequestOptions.none());
    }

    /**
     * Get a spend limit
     *
     * <p>Plan feature.
     *
     * <p>As the customer's limits list it; an archived one too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> retrieve(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrExternalId, id, requestOptions).sendAsync();
    }

    /**
     * Update a spend limit
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of its amount, thresholds, action or <code>notify_customer</code>. Send the
     * <code>version</code> you read as <code>expected_version</code>: a limit changed since, for
     * instance by the customer, is refused with 409.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateSpendLimit the request body
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> update(
            final String idOrExternalId, final String id, final UpdateSpendLimit updateSpendLimit) {
        return update(idOrExternalId, id, updateSpendLimit, RequestOptions.none());
    }

    /**
     * Update a spend limit
     *
     * <p>Plan feature.
     *
     * <p>A merge patch of its amount, thresholds, action or <code>notify_customer</code>. Send the
     * <code>version</code> you read as <code>expected_version</code>: a limit changed since, for
     * instance by the customer, is refused with 409.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateSpendLimit the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> update(
            final String idOrExternalId,
            final String id,
            final UpdateSpendLimit updateSpendLimit,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrExternalId, id, updateSpendLimit, requestOptions)
                .sendAsync();
    }

    /**
     * Archive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
     * archived limit answers it unchanged.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> archive(final String idOrExternalId, final String id) {
        return archive(idOrExternalId, id, SpendLimitsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
     * archived limit answers it unchanged.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> archive(
            final String idOrExternalId, final String id, final SpendLimitsArchiveOptions options) {
        return archive(idOrExternalId, id, options, RequestOptions.none());
    }

    /**
     * Archive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
     * archived limit answers it unchanged.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> archive(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return archive(idOrExternalId, id, SpendLimitsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
     * archived limit answers it unchanged.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> archive(
            final String idOrExternalId,
            final String id,
            final SpendLimitsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrExternalId, id, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It alerts again, from its current spend. Unarchiving a live limit answers it unchanged; a
     * live limit in the same currency set by the same party refuses it (<code>409</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> unarchive(final String idOrExternalId, final String id) {
        return unarchive(
                idOrExternalId, id, SpendLimitsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It alerts again, from its current spend. Unarchiving a live limit answers it unchanged; a
     * live limit in the same currency set by the same party refuses it (<code>409</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> unarchive(
            final String idOrExternalId,
            final String id,
            final SpendLimitsUnarchiveOptions options) {
        return unarchive(idOrExternalId, id, options, RequestOptions.none());
    }

    /**
     * Unarchive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It alerts again, from its current spend. Unarchiving a live limit answers it unchanged; a
     * live limit in the same currency set by the same party refuses it (<code>409</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> unarchive(
            final String idOrExternalId, final String id, final RequestOptions requestOptions) {
        return unarchive(idOrExternalId, id, SpendLimitsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a spend limit
     *
     * <p>Plan feature.
     *
     * <p>It alerts again, from its current spend. Unarchiving a live limit answers it unchanged; a
     * live limit in the same currency set by the same party refuses it (<code>409</code>).
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendLimit> unarchive(
            final String idOrExternalId,
            final String id,
            final SpendLimitsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrExternalId, id, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List a customer's spend limits
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
         * current billing periods. Archived ones are left out unless asked.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SpendLimitsListAsyncPage>> list(
                final String idOrExternalId) {
            return list(idOrExternalId, SpendLimitsListOptions.none(), RequestOptions.none());
        }

        /**
         * List a customer's spend limits
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
         * current billing periods. Archived ones are left out unless asked.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SpendLimitsListAsyncPage>> list(
                final String idOrExternalId, final SpendLimitsListOptions options) {
            return list(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * List a customer's spend limits
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
         * current billing periods. Archived ones are left out unless asked.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SpendLimitsListAsyncPage>> list(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return list(idOrExternalId, SpendLimitsListOptions.none(), requestOptions);
        }

        /**
         * List a customer's spend limits
         *
         * <p>Plan feature.
         *
         * <p>Newest first unless <code>order=asc</code>, with the usage charges of the customer's
         * current billing periods. Archived ones are left out unless asked.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<SpendLimitsListAsyncPage>> list(
                final String idOrExternalId,
                final SpendLimitsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(idOrExternalId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    idOrExternalId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Create a spend limit
         *
         * <p>Plan feature.
         *
         * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount,
         * by webhook and, when <code>notify_customer</code>, by email to the customer.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createSpendLimit the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> create(
                final String idOrExternalId, final CreateSpendLimit createSpendLimit) {
            return create(
                    idOrExternalId,
                    createSpendLimit,
                    SpendLimitsCreateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Create a spend limit
         *
         * <p>Plan feature.
         *
         * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount,
         * by webhook and, when <code>notify_customer</code>, by email to the customer.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createSpendLimit the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> create(
                final String idOrExternalId,
                final CreateSpendLimit createSpendLimit,
                final SpendLimitsCreateOptions options) {
            return create(idOrExternalId, createSpendLimit, options, RequestOptions.none());
        }

        /**
         * Create a spend limit
         *
         * <p>Plan feature.
         *
         * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount,
         * by webhook and, when <code>notify_customer</code>, by email to the customer.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createSpendLimit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> create(
                final String idOrExternalId,
                final CreateSpendLimit createSpendLimit,
                final RequestOptions requestOptions) {
            return create(
                    idOrExternalId,
                    createSpendLimit,
                    SpendLimitsCreateOptions.none(),
                    requestOptions);
        }

        /**
         * Create a spend limit
         *
         * <p>Plan feature.
         *
         * <p>Alerts on the customer's usage charges in one currency, at percentages of an amount,
         * by webhook and, when <code>notify_customer</code>, by email to the customer.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createSpendLimit the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> create(
                final String idOrExternalId,
                final CreateSpendLimit createSpendLimit,
                final SpendLimitsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(idOrExternalId, createSpendLimit, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a spend limit
         *
         * <p>Plan feature.
         *
         * <p>As the customer's limits list it; an archived one too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> retrieve(
                final String idOrExternalId, final String id) {
            return retrieve(idOrExternalId, id, RequestOptions.none());
        }

        /**
         * Get a spend limit
         *
         * <p>Plan feature.
         *
         * <p>As the customer's limits list it; an archived one too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> retrieve(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrExternalId, id, requestOptions).sendRawAsync();
        }

        /**
         * Update a spend limit
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of its amount, thresholds, action or <code>notify_customer</code>. Send
         * the <code>version</code> you read as <code>expected_version</code>: a limit changed
         * since, for instance by the customer, is refused with 409.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param updateSpendLimit the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> update(
                final String idOrExternalId,
                final String id,
                final UpdateSpendLimit updateSpendLimit) {
            return update(idOrExternalId, id, updateSpendLimit, RequestOptions.none());
        }

        /**
         * Update a spend limit
         *
         * <p>Plan feature.
         *
         * <p>A merge patch of its amount, thresholds, action or <code>notify_customer</code>. Send
         * the <code>version</code> you read as <code>expected_version</code>: a limit changed
         * since, for instance by the customer, is refused with 409.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param updateSpendLimit the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> update(
                final String idOrExternalId,
                final String id,
                final UpdateSpendLimit updateSpendLimit,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrExternalId, id, updateSpendLimit, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Archive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
         * archived limit answers it unchanged.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> archive(
                final String idOrExternalId, final String id) {
            return archive(
                    idOrExternalId, id, SpendLimitsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
         * archived limit answers it unchanged.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> archive(
                final String idOrExternalId,
                final String id,
                final SpendLimitsArchiveOptions options) {
            return archive(idOrExternalId, id, options, RequestOptions.none());
        }

        /**
         * Archive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
         * archived limit answers it unchanged.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> archive(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return archive(idOrExternalId, id, SpendLimitsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It stops alerting; a reached one sends <code>spend_limit.cleared</code>. Archiving an
         * archived limit answers it unchanged.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> archive(
                final String idOrExternalId,
                final String id,
                final SpendLimitsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrExternalId, id, options, requestOptions).sendRawAsync();
        }

        /**
         * Unarchive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It alerts again, from its current spend. Unarchiving a live limit answers it
         * unchanged; a live limit in the same currency set by the same party refuses it (<code>409
         * </code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> unarchive(
                final String idOrExternalId, final String id) {
            return unarchive(
                    idOrExternalId, id, SpendLimitsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It alerts again, from its current spend. Unarchiving a live limit answers it
         * unchanged; a live limit in the same currency set by the same party refuses it (<code>409
         * </code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> unarchive(
                final String idOrExternalId,
                final String id,
                final SpendLimitsUnarchiveOptions options) {
            return unarchive(idOrExternalId, id, options, RequestOptions.none());
        }

        /**
         * Unarchive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It alerts again, from its current spend. Unarchiving a live limit answers it
         * unchanged; a live limit in the same currency set by the same party refuses it (<code>409
         * </code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> unarchive(
                final String idOrExternalId, final String id, final RequestOptions requestOptions) {
            return unarchive(
                    idOrExternalId, id, SpendLimitsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a spend limit
         *
         * <p>Plan feature.
         *
         * <p>It alerts again, from its current spend. Unarchiving a live limit answers it
         * unchanged; a live limit in the same currency set by the same party refuses it (<code>409
         * </code>).
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendLimit>> unarchive(
                final String idOrExternalId,
                final String id,
                final SpendLimitsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrExternalId, id, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
