// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateRateCard;
import com.meteroid.models.RateCard;
import com.meteroid.models.RateCardChange;
import com.meteroid.models.RateCardChangeList;
import com.meteroid.models.RateCardList;
import com.meteroid.models.RateCardSummary;
import com.meteroid.models.RatesSet;
import com.meteroid.models.SetRates;
import com.meteroid.models.UpdateRateCard;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code rate_cards} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RateCardsAsync {
    private final RateCards sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RateCardsAsync(RateCards sync) {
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
     * List rate cards
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>The tenant's cards newest first unless <code>order=asc</code>, paged by cursor, without
     * their rates (read a card for them); archived ones only with <code>include_archived</code>.
     *
     * @return the page, once received
     */
    public CompletableFuture<RateCardsListAsyncPage> list() {
        return list(RateCardsListOptions.none(), RequestOptions.none());
    }

    /**
     * List rate cards
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>The tenant's cards newest first unless <code>order=asc</code>, paged by cursor, without
     * their rates (read a card for them); archived ones only with <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<RateCardsListAsyncPage> list(final RateCardsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List rate cards
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>The tenant's cards newest first unless <code>order=asc</code>, paged by cursor, without
     * their rates (read a card for them); archived ones only with <code>include_archived</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<RateCardsListAsyncPage> list(final RequestOptions requestOptions) {
        return list(RateCardsListOptions.none(), requestOptions);
    }

    /**
     * List rate cards
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>The tenant's cards newest first unless <code>order=asc</code>, paged by cursor, without
     * their rates (read a card for them); archived ones only with <code>include_archived</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<RateCardsListAsyncPage> list(
            final RateCardsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private RateCardsListAsyncPage pageOfList(
            RateCardList response,
            final RateCardsListOptions options,
            final RequestOptions requestOptions) {
        List<RateCardSummary> items = RateCards.itemsOfList(response);
        String next = RateCards.nextOfList(response, items, options.after().orElse(null));
        return new RateCardsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Answers the card created, without rates: set them with <code>PATCH …/rates</code>. What it
     * rates (its metric, dimensions, denomination, credit unit and unit size) never changes. A
     * taken <code>code</code> is refused (<code>409 code_taken</code>), as is a metric that does
     * not add up.
     *
     * @param createRateCard the request body
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> create(final CreateRateCard createRateCard) {
        return create(createRateCard, RateCardsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Answers the card created, without rates: set them with <code>PATCH …/rates</code>. What it
     * rates (its metric, dimensions, denomination, credit unit and unit size) never changes. A
     * taken <code>code</code> is refused (<code>409 code_taken</code>), as is a metric that does
     * not add up.
     *
     * @param createRateCard the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> create(
            final CreateRateCard createRateCard, final RateCardsCreateOptions options) {
        return create(createRateCard, options, RequestOptions.none());
    }

    /**
     * Create a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Answers the card created, without rates: set them with <code>PATCH …/rates</code>. What it
     * rates (its metric, dimensions, denomination, credit unit and unit size) never changes. A
     * taken <code>code</code> is refused (<code>409 code_taken</code>), as is a metric that does
     * not add up.
     *
     * @param createRateCard the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> create(
            final CreateRateCard createRateCard, final RequestOptions requestOptions) {
        return create(createRateCard, RateCardsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Answers the card created, without rates: set them with <code>PATCH …/rates</code>. What it
     * rates (its metric, dimensions, denomination, credit unit and unit size) never changes. A
     * taken <code>code</code> is refused (<code>409 code_taken</code>), as is a metric that does
     * not add up.
     *
     * @param createRateCard the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> create(
            final CreateRateCard createRateCard,
            final RateCardsCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createRateCard, options, requestOptions).sendAsync();
    }

    /**
     * Get a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>The card with the rate of each key and currency in force on <code>at</code> (today by
     * default), and the changes scheduled after it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> retrieve(final String idOrCode) {
        return retrieve(idOrCode, RateCardsRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * Get a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>The card with the rate of each key and currency in force on <code>at</code> (today by
     * default), and the changes scheduled after it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> retrieve(
            final String idOrCode, final RateCardsRetrieveOptions options) {
        return retrieve(idOrCode, options, RequestOptions.none());
    }

    /**
     * Get a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>The card with the rate of each key and currency in force on <code>at</code> (today by
     * default), and the changes scheduled after it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> retrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        return retrieve(idOrCode, RateCardsRetrieveOptions.none(), requestOptions);
    }

    /**
     * Get a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>The card with the rate of each key and currency in force on <code>at</code> (today by
     * default), and the changes scheduled after it.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> retrieve(
            final String idOrCode,
            final RateCardsRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * Update a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>A JSON merge patch of its name and what unmatched usage does. What it rates never changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateRateCard the request body
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> update(
            final String idOrCode, final UpdateRateCard updateRateCard) {
        return update(idOrCode, updateRateCard, RequestOptions.none());
    }

    /**
     * Update a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>A JSON merge patch of its name and what unmatched usage does. What it rates never changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateRateCard the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> update(
            final String idOrCode,
            final UpdateRateCard updateRateCard,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(idOrCode, updateRateCard, requestOptions).sendAsync();
    }

    /**
     * Archive a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Off the catalog for new prices (a plan draft, an add-on or a subscription's own charge
     * pricing by it is refused); the prices it rates keep rating, and its rates can still be set.
     * Recorded in its changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> archive(final String idOrCode) {
        return archive(idOrCode, RateCardsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Off the catalog for new prices (a plan draft, an add-on or a subscription's own charge
     * pricing by it is refused); the prices it rates keep rating, and its rates can still be set.
     * Recorded in its changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> archive(
            final String idOrCode, final RateCardsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Off the catalog for new prices (a plan draft, an add-on or a subscription's own charge
     * pricing by it is refused); the prices it rates keep rating, and its rates can still be set.
     * Recorded in its changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> archive(
            final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, RateCardsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Off the catalog for new prices (a plan draft, an add-on or a subscription's own charge
     * pricing by it is refused); the prices it rates keep rating, and its rates can still be set.
     * Recorded in its changes.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> archive(
            final String idOrCode,
            final RateCardsArchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeArchive(idOrCode, options, requestOptions).sendAsync();
    }

    /**
     * List a rate card's changes
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Newest first: its creation, each batch of rates with the rate each key had before, and
     * each rename, with who made it. Paged by cursor like every list.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the page, once received
     */
    public CompletableFuture<RateCardsListChangesAsyncPage> listChanges(final String idOrCode) {
        return listChanges(idOrCode, RateCardsListChangesOptions.none(), RequestOptions.none());
    }

    /**
     * List a rate card's changes
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Newest first: its creation, each batch of rates with the rate each key had before, and
     * each rename, with who made it. Paged by cursor like every list.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<RateCardsListChangesAsyncPage> listChanges(
            final String idOrCode, final RateCardsListChangesOptions options) {
        return listChanges(idOrCode, options, RequestOptions.none());
    }

    /**
     * List a rate card's changes
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Newest first: its creation, each batch of rates with the rate each key had before, and
     * each rename, with who made it. Paged by cursor like every list.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<RateCardsListChangesAsyncPage> listChanges(
            final String idOrCode, final RequestOptions requestOptions) {
        return listChanges(idOrCode, RateCardsListChangesOptions.none(), requestOptions);
    }

    /**
     * List a rate card's changes
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Newest first: its creation, each batch of rates with the rate each key had before, and
     * each rename, with who made it. Paged by cursor like every list.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<RateCardsListChangesAsyncPage> listChanges(
            final String idOrCode,
            final RateCardsListChangesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListChanges(idOrCode, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfListChanges(response, idOrCode, options, requestOptions));
    }

    private RateCardsListChangesAsyncPage pageOfListChanges(
            RateCardChangeList response,
            final String idOrCode,
            final RateCardsListChangesOptions options,
            final RequestOptions requestOptions) {
        List<RateCardChange> items = RateCards.itemsOfListChanges(response);
        String next = RateCards.nextOfListChanges(response, items, options.after().orElse(null));
        return new RateCardsListChangesAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listChanges(
                                        idOrCode,
                                        options.toBuilder().after(next).build(),
                                        requestOptions));
    }

    /**
     * Set a rate card's rates
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Sets or removes the rates of the keys and currencies listed, from <code>effective_from
     * </code> (today by default); others are untouched. The body lists changes, not a merge patch,
     * though <code>application/merge-patch+json</code> is accepted too. Earlier days keep their
     * rates. A key's first rate in a currency may start in the past unless another key rated its
     * usage since; a change or removal starts today or later.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param setRates the request body
     * @return the response body, once received
     */
    public CompletableFuture<RatesSet> updateRates(final String idOrCode, final SetRates setRates) {
        return updateRates(
                idOrCode, setRates, RateCardsUpdateRatesOptions.none(), RequestOptions.none());
    }

    /**
     * Set a rate card's rates
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Sets or removes the rates of the keys and currencies listed, from <code>effective_from
     * </code> (today by default); others are untouched. The body lists changes, not a merge patch,
     * though <code>application/merge-patch+json</code> is accepted too. Earlier days keep their
     * rates. A key's first rate in a currency may start in the past unless another key rated its
     * usage since; a change or removal starts today or later.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param setRates the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RatesSet> updateRates(
            final String idOrCode,
            final SetRates setRates,
            final RateCardsUpdateRatesOptions options) {
        return updateRates(idOrCode, setRates, options, RequestOptions.none());
    }

    /**
     * Set a rate card's rates
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Sets or removes the rates of the keys and currencies listed, from <code>effective_from
     * </code> (today by default); others are untouched. The body lists changes, not a merge patch,
     * though <code>application/merge-patch+json</code> is accepted too. Earlier days keep their
     * rates. A key's first rate in a currency may start in the past unless another key rated its
     * usage since; a change or removal starts today or later.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param setRates the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RatesSet> updateRates(
            final String idOrCode, final SetRates setRates, final RequestOptions requestOptions) {
        return updateRates(idOrCode, setRates, RateCardsUpdateRatesOptions.none(), requestOptions);
    }

    /**
     * Set a rate card's rates
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Sets or removes the rates of the keys and currencies listed, from <code>effective_from
     * </code> (today by default); others are untouched. The body lists changes, not a merge patch,
     * though <code>application/merge-patch+json</code> is accepted too. Earlier days keep their
     * rates. A key's first rate in a currency may start in the past unless another key rated its
     * usage since; a change or removal starts today or later.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param setRates the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RatesSet> updateRates(
            final String idOrCode,
            final SetRates setRates,
            final RateCardsUpdateRatesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateRates(idOrCode, setRates, options, requestOptions).sendAsync();
    }

    /**
     * Unarchive a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Back on the catalog for new prices. Recorded in its changes; unarchiving a live card
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> unarchive(final String idOrCode) {
        return unarchive(idOrCode, RateCardsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Back on the catalog for new prices. Recorded in its changes; unarchiving a live card
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> unarchive(
            final String idOrCode, final RateCardsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Back on the catalog for new prices. Recorded in its changes; unarchiving a live card
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> unarchive(
            final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, RateCardsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a rate card
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>Back on the catalog for new prices. Recorded in its changes; unarchiving a live card
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RateCard> unarchive(
            final String idOrCode,
            final RateCardsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List rate cards
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>The tenant's cards newest first unless <code>order=asc</code>, paged by cursor,
         * without their rates (read a card for them); archived ones only with <code>
         * include_archived</code>.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RateCardsListAsyncPage>> list() {
            return list(RateCardsListOptions.none(), RequestOptions.none());
        }

        /**
         * List rate cards
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>The tenant's cards newest first unless <code>order=asc</code>, paged by cursor,
         * without their rates (read a card for them); archived ones only with <code>
         * include_archived</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RateCardsListAsyncPage>> list(
                final RateCardsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List rate cards
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>The tenant's cards newest first unless <code>order=asc</code>, paged by cursor,
         * without their rates (read a card for them); archived ones only with <code>
         * include_archived</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RateCardsListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(RateCardsListOptions.none(), requestOptions);
        }

        /**
         * List rate cards
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>The tenant's cards newest first unless <code>order=asc</code>, paged by cursor,
         * without their rates (read a card for them); archived ones only with <code>
         * include_archived</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RateCardsListAsyncPage>> list(
                final RateCardsListOptions options, final RequestOptions requestOptions) {
            return sync.exchangeList(options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(response.body(), options, requestOptions)));
        }

        /**
         * Create a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Answers the card created, without rates: set them with <code>PATCH …/rates</code>.
         * What it rates (its metric, dimensions, denomination, credit unit and unit size) never
         * changes. A taken <code>code</code> is refused (<code>409 code_taken</code>), as is a
         * metric that does not add up.
         *
         * @param createRateCard the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> create(
                final CreateRateCard createRateCard) {
            return create(createRateCard, RateCardsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Answers the card created, without rates: set them with <code>PATCH …/rates</code>.
         * What it rates (its metric, dimensions, denomination, credit unit and unit size) never
         * changes. A taken <code>code</code> is refused (<code>409 code_taken</code>), as is a
         * metric that does not add up.
         *
         * @param createRateCard the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> create(
                final CreateRateCard createRateCard, final RateCardsCreateOptions options) {
            return create(createRateCard, options, RequestOptions.none());
        }

        /**
         * Create a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Answers the card created, without rates: set them with <code>PATCH …/rates</code>.
         * What it rates (its metric, dimensions, denomination, credit unit and unit size) never
         * changes. A taken <code>code</code> is refused (<code>409 code_taken</code>), as is a
         * metric that does not add up.
         *
         * @param createRateCard the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> create(
                final CreateRateCard createRateCard, final RequestOptions requestOptions) {
            return create(createRateCard, RateCardsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Answers the card created, without rates: set them with <code>PATCH …/rates</code>.
         * What it rates (its metric, dimensions, denomination, credit unit and unit size) never
         * changes. A taken <code>code</code> is refused (<code>409 code_taken</code>), as is a
         * metric that does not add up.
         *
         * @param createRateCard the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> create(
                final CreateRateCard createRateCard,
                final RateCardsCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createRateCard, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>The card with the rate of each key and currency in force on <code>at</code> (today by
         * default), and the changes scheduled after it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RateCardsRetrieveOptions.none(), RequestOptions.none());
        }

        /**
         * Get a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>The card with the rate of each key and currency in force on <code>at</code> (today by
         * default), and the changes scheduled after it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> retrieve(
                final String idOrCode, final RateCardsRetrieveOptions options) {
            return retrieve(idOrCode, options, RequestOptions.none());
        }

        /**
         * Get a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>The card with the rate of each key and currency in force on <code>at</code> (today by
         * default), and the changes scheduled after it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return retrieve(idOrCode, RateCardsRetrieveOptions.none(), requestOptions);
        }

        /**
         * Get a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>The card with the rate of each key and currency in force on <code>at</code> (today by
         * default), and the changes scheduled after it.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> retrieve(
                final String idOrCode,
                final RateCardsRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * Update a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>A JSON merge patch of its name and what unmatched usage does. What it rates never
         * changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateRateCard the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> update(
                final String idOrCode, final UpdateRateCard updateRateCard) {
            return update(idOrCode, updateRateCard, RequestOptions.none());
        }

        /**
         * Update a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>A JSON merge patch of its name and what unmatched usage does. What it rates never
         * changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateRateCard the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> update(
                final String idOrCode,
                final UpdateRateCard updateRateCard,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(idOrCode, updateRateCard, requestOptions).sendRawAsync();
        }

        /**
         * Archive a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Off the catalog for new prices (a plan draft, an add-on or a subscription's own charge
         * pricing by it is refused); the prices it rates keep rating, and its rates can still be
         * set. Recorded in its changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> archive(final String idOrCode) {
            return archive(idOrCode, RateCardsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Off the catalog for new prices (a plan draft, an add-on or a subscription's own charge
         * pricing by it is refused); the prices it rates keep rating, and its rates can still be
         * set. Recorded in its changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> archive(
                final String idOrCode, final RateCardsArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Off the catalog for new prices (a plan draft, an add-on or a subscription's own charge
         * pricing by it is refused); the prices it rates keep rating, and its rates can still be
         * set. Recorded in its changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, RateCardsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Off the catalog for new prices (a plan draft, an add-on or a subscription's own charge
         * pricing by it is refused); the prices it rates keep rating, and its rates can still be
         * set. Recorded in its changes.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> archive(
                final String idOrCode,
                final RateCardsArchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeArchive(idOrCode, options, requestOptions).sendRawAsync();
        }

        /**
         * List a rate card's changes
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Newest first: its creation, each batch of rates with the rate each key had before, and
         * each rename, with who made it. Paged by cursor like every list.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RateCardsListChangesAsyncPage>> listChanges(
                final String idOrCode) {
            return listChanges(idOrCode, RateCardsListChangesOptions.none(), RequestOptions.none());
        }

        /**
         * List a rate card's changes
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Newest first: its creation, each batch of rates with the rate each key had before, and
         * each rename, with who made it. Paged by cursor like every list.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RateCardsListChangesAsyncPage>> listChanges(
                final String idOrCode, final RateCardsListChangesOptions options) {
            return listChanges(idOrCode, options, RequestOptions.none());
        }

        /**
         * List a rate card's changes
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Newest first: its creation, each batch of rates with the rate each key had before, and
         * each rename, with who made it. Paged by cursor like every list.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RateCardsListChangesAsyncPage>> listChanges(
                final String idOrCode, final RequestOptions requestOptions) {
            return listChanges(idOrCode, RateCardsListChangesOptions.none(), requestOptions);
        }

        /**
         * List a rate card's changes
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Newest first: its creation, each batch of rates with the rate each key had before, and
         * each rename, with who made it. Paged by cursor like every list.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<RateCardsListChangesAsyncPage>> listChanges(
                final String idOrCode,
                final RateCardsListChangesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListChanges(idOrCode, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListChanges(
                                                    response.body(),
                                                    idOrCode,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Set a rate card's rates
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Sets or removes the rates of the keys and currencies listed, from <code>effective_from
         * </code> (today by default); others are untouched. The body lists changes, not a merge
         * patch, though <code>application/merge-patch+json</code> is accepted too. Earlier days
         * keep their rates. A key's first rate in a currency may start in the past unless another
         * key rated its usage since; a change or removal starts today or later.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param setRates the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RatesSet>> updateRates(
                final String idOrCode, final SetRates setRates) {
            return updateRates(
                    idOrCode, setRates, RateCardsUpdateRatesOptions.none(), RequestOptions.none());
        }

        /**
         * Set a rate card's rates
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Sets or removes the rates of the keys and currencies listed, from <code>effective_from
         * </code> (today by default); others are untouched. The body lists changes, not a merge
         * patch, though <code>application/merge-patch+json</code> is accepted too. Earlier days
         * keep their rates. A key's first rate in a currency may start in the past unless another
         * key rated its usage since; a change or removal starts today or later.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param setRates the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RatesSet>> updateRates(
                final String idOrCode,
                final SetRates setRates,
                final RateCardsUpdateRatesOptions options) {
            return updateRates(idOrCode, setRates, options, RequestOptions.none());
        }

        /**
         * Set a rate card's rates
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Sets or removes the rates of the keys and currencies listed, from <code>effective_from
         * </code> (today by default); others are untouched. The body lists changes, not a merge
         * patch, though <code>application/merge-patch+json</code> is accepted too. Earlier days
         * keep their rates. A key's first rate in a currency may start in the past unless another
         * key rated its usage since; a change or removal starts today or later.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param setRates the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RatesSet>> updateRates(
                final String idOrCode,
                final SetRates setRates,
                final RequestOptions requestOptions) {
            return updateRates(
                    idOrCode, setRates, RateCardsUpdateRatesOptions.none(), requestOptions);
        }

        /**
         * Set a rate card's rates
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Sets or removes the rates of the keys and currencies listed, from <code>effective_from
         * </code> (today by default); others are untouched. The body lists changes, not a merge
         * patch, though <code>application/merge-patch+json</code> is accepted too. Earlier days
         * keep their rates. A key's first rate in a currency may start in the past unless another
         * key rated its usage since; a change or removal starts today or later.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param setRates the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RatesSet>> updateRates(
                final String idOrCode,
                final SetRates setRates,
                final RateCardsUpdateRatesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateRates(idOrCode, setRates, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Unarchive a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Back on the catalog for new prices. Recorded in its changes; unarchiving a live card
         * changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> unarchive(final String idOrCode) {
            return unarchive(idOrCode, RateCardsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Back on the catalog for new prices. Recorded in its changes; unarchiving a live card
         * changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> unarchive(
                final String idOrCode, final RateCardsUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Back on the catalog for new prices. Recorded in its changes; unarchiving a live card
         * changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, RateCardsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a rate card
         *
         * <p>Beta: this operation may change in a minor release.
         *
         * <p>Back on the catalog for new prices. Recorded in its changes; unarchiving a live card
         * changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RateCard>> unarchive(
                final String idOrCode,
                final RateCardsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUnarchive(idOrCode, options, requestOptions).sendRawAsync();
        }
    }
}
