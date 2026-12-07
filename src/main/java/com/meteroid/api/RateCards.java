// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateRateCard;
import com.meteroid.models.Order;
import com.meteroid.models.RateCard;
import com.meteroid.models.RateCardChange;
import com.meteroid.models.RateCardChangeList;
import com.meteroid.models.RateCardList;
import com.meteroid.models.RateCardSummary;
import com.meteroid.models.RatesSet;
import com.meteroid.models.SetRates;
import com.meteroid.models.UpdateRateCard;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * The {@code rate_cards} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class RateCards {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RateCards(MeteroidHttpClient client) {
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
     * List rate cards
     *
     * <p>Beta: this operation may change in a minor release.
     *
     * <p>The tenant's cards newest first unless <code>order=asc</code>, paged by cursor, without
     * their rates (read a card for them); archived ones only with <code>include_archived</code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public RateCardsListPage list() {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public RateCardsListPage list(final RateCardsListOptions options) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public RateCardsListPage list(final RequestOptions requestOptions) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public RateCardsListPage list(
            final RateCardsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<RateCardList> exchangeList(
            final RateCardsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/rate-cards");
        String value1 = options.metric().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("metric", value1);
        }
        Boolean value2 = options.includeArchived().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value2));
        }
        Integer value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        String value4 = options.after().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("after", value4);
        }
        Order value5 = options.order().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value5));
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
                .returning(RateCardList.class);
    }

    private RateCardsListPage pageOfList(
            RateCardList response,
            final RateCardsListOptions options,
            final RequestOptions requestOptions) {
        List<RateCardSummary> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new RateCardsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<RateCardSummary> itemsOfList(RateCardList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(RateCardList response, List<RateCardSummary> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public RateCard create(final CreateRateCard createRateCard) {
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
     * @return the response body
     */
    public RateCard create(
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
     * @return the response body
     */
    public RateCard create(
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
     * @return the response body
     */
    public RateCard create(
            final CreateRateCard createRateCard,
            final RateCardsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createRateCard, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RateCard> exchangeCreate(
            final CreateRateCard createRateCard,
            final RateCardsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createRateCard, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/rate-cards").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createRateCard)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(RateCard.class);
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
     * @return the response body
     */
    public RateCard retrieve(final String idOrCode) {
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
     * @return the response body
     */
    public RateCard retrieve(final String idOrCode, final RateCardsRetrieveOptions options) {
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
     * @return the response body
     */
    public RateCard retrieve(final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public RateCard retrieve(
            final String idOrCode,
            final RateCardsRetrieveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RateCard> exchangeRetrieve(
            final String idOrCode,
            final RateCardsRetrieveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rate-cards")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode));
        LocalDate value1 = options.at().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("at", Utils.serializeQueryParam(value1));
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
                .returning(RateCard.class);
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
     * @return the response body
     */
    public RateCard update(final String idOrCode, final UpdateRateCard updateRateCard) {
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
     * @return the response body
     */
    public RateCard update(
            final String idOrCode,
            final UpdateRateCard updateRateCard,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateRateCard, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RateCard> exchangeUpdate(
            final String idOrCode,
            final UpdateRateCard updateRateCard,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateRateCard, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rate-cards")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateRateCard)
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
                .returning(RateCard.class);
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
     * @return the response body
     */
    public RateCard archive(final String idOrCode) {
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
     * @return the response body
     */
    public RateCard archive(final String idOrCode, final RateCardsArchiveOptions options) {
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
     * @return the response body
     */
    public RateCard archive(final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public RateCard archive(
            final String idOrCode,
            final RateCardsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RateCard> exchangeArchive(
            final String idOrCode,
            final RateCardsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rate-cards")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("archive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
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
                .returning(RateCard.class);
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public RateCardsListChangesPage listChanges(final String idOrCode) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public RateCardsListChangesPage listChanges(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public RateCardsListChangesPage listChanges(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public RateCardsListChangesPage listChanges(
            final String idOrCode,
            final RateCardsListChangesOptions options,
            final RequestOptions requestOptions) {
        return pageOfListChanges(
                exchangeListChanges(idOrCode, options, requestOptions).send(),
                idOrCode,
                options,
                requestOptions);
    }

    MeteroidHttpClient.Exchange<RateCardChangeList> exchangeListChanges(
            final String idOrCode,
            final RateCardsListChangesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rate-cards")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("changes");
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
                .returning(RateCardChangeList.class);
    }

    private RateCardsListChangesPage pageOfListChanges(
            RateCardChangeList response,
            final String idOrCode,
            final RateCardsListChangesOptions options,
            final RequestOptions requestOptions) {
        List<RateCardChange> items = itemsOfListChanges(response);
        String next = nextOfListChanges(response, items, options.after().orElse(null));
        return new RateCardsListChangesPage(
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

    static List<RateCardChange> itemsOfListChanges(RateCardChangeList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListChanges(
            RateCardChangeList response, List<RateCardChange> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public RatesSet updateRates(final String idOrCode, final SetRates setRates) {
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
     * @return the response body
     */
    public RatesSet updateRates(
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
     * @return the response body
     */
    public RatesSet updateRates(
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
     * @return the response body
     */
    public RatesSet updateRates(
            final String idOrCode,
            final SetRates setRates,
            final RateCardsUpdateRatesOptions options,
            final RequestOptions requestOptions) {
        return exchangeUpdateRates(idOrCode, setRates, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RatesSet> exchangeUpdateRates(
            final String idOrCode,
            final SetRates setRates,
            final RateCardsUpdateRatesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(setRates, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rate-cards")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("rates")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("PATCH", url)
                .headers(headers.build())
                .json(setRates)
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
                .returning(RatesSet.class);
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
     * @return the response body
     */
    public RateCard unarchive(final String idOrCode) {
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
     * @return the response body
     */
    public RateCard unarchive(final String idOrCode, final RateCardsUnarchiveOptions options) {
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
     * @return the response body
     */
    public RateCard unarchive(final String idOrCode, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public RateCard unarchive(
            final String idOrCode,
            final RateCardsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<RateCard> exchangeUnarchive(
            final String idOrCode,
            final RateCardsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/rate-cards")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("unarchive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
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
                .returning(RateCard.class);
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
         * @return the status, headers and page
         */
        public ApiResponse<RateCardsListPage> list() {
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
         * @return the status, headers and page
         */
        public ApiResponse<RateCardsListPage> list(final RateCardsListOptions options) {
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
         * @return the status, headers and page
         */
        public ApiResponse<RateCardsListPage> list(final RequestOptions requestOptions) {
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
         * @return the status, headers and page
         */
        public ApiResponse<RateCardsListPage> list(
                final RateCardsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<RateCardList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> create(final CreateRateCard createRateCard) {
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> create(
                final CreateRateCard createRateCard,
                final RateCardsCreateOptions options,
                final RequestOptions requestOptions) {
            return RateCards.this.exchangeCreate(createRateCard, options, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> retrieve(final String idOrCode) {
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> retrieve(
                final String idOrCode,
                final RateCardsRetrieveOptions options,
                final RequestOptions requestOptions) {
            return RateCards.this.exchangeRetrieve(idOrCode, options, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> update(
                final String idOrCode,
                final UpdateRateCard updateRateCard,
                final RequestOptions requestOptions) {
            return RateCards.this
                    .exchangeUpdate(idOrCode, updateRateCard, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> archive(final String idOrCode) {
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> archive(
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> archive(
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> archive(
                final String idOrCode,
                final RateCardsArchiveOptions options,
                final RequestOptions requestOptions) {
            return RateCards.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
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
         * @return the status, headers and page
         */
        public ApiResponse<RateCardsListChangesPage> listChanges(final String idOrCode) {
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
         * @return the status, headers and page
         */
        public ApiResponse<RateCardsListChangesPage> listChanges(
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
         * @return the status, headers and page
         */
        public ApiResponse<RateCardsListChangesPage> listChanges(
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
         * @return the status, headers and page
         */
        public ApiResponse<RateCardsListChangesPage> listChanges(
                final String idOrCode,
                final RateCardsListChangesOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<RateCardChangeList> response =
                    exchangeListChanges(idOrCode, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListChanges(response.body(), idOrCode, options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<RatesSet> updateRates(final String idOrCode, final SetRates setRates) {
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
         * @return the status, headers and body
         */
        public ApiResponse<RatesSet> updateRates(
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
         * @return the status, headers and body
         */
        public ApiResponse<RatesSet> updateRates(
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
         * @return the status, headers and body
         */
        public ApiResponse<RatesSet> updateRates(
                final String idOrCode,
                final SetRates setRates,
                final RateCardsUpdateRatesOptions options,
                final RequestOptions requestOptions) {
            return RateCards.this
                    .exchangeUpdateRates(idOrCode, setRates, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> unarchive(final String idOrCode) {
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> unarchive(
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> unarchive(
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
         * @return the status, headers and body
         */
        public ApiResponse<RateCard> unarchive(
                final String idOrCode,
                final RateCardsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return RateCards.this.exchangeUnarchive(idOrCode, options, requestOptions).sendRaw();
        }
    }
}
