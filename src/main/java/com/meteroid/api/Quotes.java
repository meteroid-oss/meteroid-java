// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.AcceptQuote;
import com.meteroid.models.CancelQuote;
import com.meteroid.models.CreateQuote;
import com.meteroid.models.DuplicateQuote;
import com.meteroid.models.Order;
import com.meteroid.models.Quote;
import com.meteroid.models.QuoteList;
import com.meteroid.models.QuoteStatus;
import com.meteroid.models.SendQuote;
import com.meteroid.models.SentQuote;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code quotes} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Quotes {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Quotes(MeteroidHttpClient client) {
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
     * List quotes
     *
     * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read on a
     * single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public QuotesListPage list() {
        return list(QuotesListOptions.none(), RequestOptions.none());
    }

    /**
     * List quotes
     *
     * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read on a
     * single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public QuotesListPage list(final QuotesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List quotes
     *
     * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read on a
     * single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public QuotesListPage list(final RequestOptions requestOptions) {
        return list(QuotesListOptions.none(), requestOptions);
    }

    /**
     * List quotes
     *
     * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read on a
     * single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public QuotesListPage list(
            final QuotesListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<QuoteList> exchangeList(
            final QuotesListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/quotes");
        String value1 = options.customer().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("customer", value1);
        }
        List<QuoteStatus> value2 = options.status().orElse(null);
        if (value2 != null) {
            Utils.addExplodedQueryParameter(url, "status", value2);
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
                .returning(QuoteList.class);
    }

    private QuotesListPage pageOfList(
            QuoteList response,
            final QuotesListOptions options,
            final RequestOptions requestOptions) {
        List<Quote> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new QuotesListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Quote> itemsOfList(QuoteList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(QuoteList response, List<Quote> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a quote
     *
     * <p>A draft quote for the customer (its id or its external id) on a published version of a
     * plan (by code or id), named as <code>POST /subscriptions</code> names a purchase: its option,
     * seat counts, levels, price overrides, own charges, add-ons and coupons, and its price
     * schedule (<code>phases</code>) and contract <code>term</code> (Enterprise). A quote is in its
     * plan's currency; of a plan that bills nothing, in its customer's currency, else the tenant's.
     *
     * @param createQuote the request body
     * @return the response body
     */
    public Quote create(final CreateQuote createQuote) {
        return create(createQuote, QuotesCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a quote
     *
     * <p>A draft quote for the customer (its id or its external id) on a published version of a
     * plan (by code or id), named as <code>POST /subscriptions</code> names a purchase: its option,
     * seat counts, levels, price overrides, own charges, add-ons and coupons, and its price
     * schedule (<code>phases</code>) and contract <code>term</code> (Enterprise). A quote is in its
     * plan's currency; of a plan that bills nothing, in its customer's currency, else the tenant's.
     *
     * @param createQuote the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Quote create(final CreateQuote createQuote, final QuotesCreateOptions options) {
        return create(createQuote, options, RequestOptions.none());
    }

    /**
     * Create a quote
     *
     * <p>A draft quote for the customer (its id or its external id) on a published version of a
     * plan (by code or id), named as <code>POST /subscriptions</code> names a purchase: its option,
     * seat counts, levels, price overrides, own charges, add-ons and coupons, and its price
     * schedule (<code>phases</code>) and contract <code>term</code> (Enterprise). A quote is in its
     * plan's currency; of a plan that bills nothing, in its customer's currency, else the tenant's.
     *
     * @param createQuote the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote create(final CreateQuote createQuote, final RequestOptions requestOptions) {
        return create(createQuote, QuotesCreateOptions.none(), requestOptions);
    }

    /**
     * Create a quote
     *
     * <p>A draft quote for the customer (its id or its external id) on a published version of a
     * plan (by code or id), named as <code>POST /subscriptions</code> names a purchase: its option,
     * seat counts, levels, price overrides, own charges, add-ons and coupons, and its price
     * schedule (<code>phases</code>) and contract <code>term</code> (Enterprise). A quote is in its
     * plan's currency; of a plan that bills nothing, in its customer's currency, else the tenant's.
     *
     * @param createQuote the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote create(
            final CreateQuote createQuote,
            final QuotesCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createQuote, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Quote> exchangeCreate(
            final CreateQuote createQuote,
            final QuotesCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createQuote, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/quotes").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createQuote)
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
                .returning(Quote.class);
    }

    /**
     * Get a quote
     *
     * <p>Whole: its charges as plans render theirs, add-ons, coupons, minimum, price schedule and
     * term, signers and signatures, totals, and the subscription it converted to or why its
     * conversion failed.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Quote retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a quote
     *
     * <p>Whole: its charges as plans render theirs, add-ons, coupons, minimum, price schedule and
     * term, signers and signatures, totals, and the subscription it converted to or why its
     * conversion failed.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Quote> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/quotes")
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
                .returning(Quote.class);
    }

    /**
     * Replace a quote
     *
     * <p>A draft, or a pending quote nobody signed, written whole again as on create: what the body
     * leaves out is cleared, but <code>payment_methods</code> (kept unless sent, <code>null</code>
     * clears them). Its number is kept unless one is sent. What the API does not write is kept: the
     * document's presentation set in the dashboard (template, cover, attachments, display options,
     * consent text), the descriptions, order, discounts and usage examples of the charges still
     * quoted, the charges whose product its conversion makes, the invoice threshold and the
     * resource. A pending quote is checked as when it was sent (its payment schedule and volume
     * agreement as sent), and with advanced quoting records a revision.
     *
     * @param id the {@code id} path parameter
     * @param createQuote the request body
     * @return the response body
     */
    public Quote update(final String id, final CreateQuote createQuote) {
        return update(id, createQuote, RequestOptions.none());
    }

    /**
     * Replace a quote
     *
     * <p>A draft, or a pending quote nobody signed, written whole again as on create: what the body
     * leaves out is cleared, but <code>payment_methods</code> (kept unless sent, <code>null</code>
     * clears them). Its number is kept unless one is sent. What the API does not write is kept: the
     * document's presentation set in the dashboard (template, cover, attachments, display options,
     * consent text), the descriptions, order, discounts and usage examples of the charges still
     * quoted, the charges whose product its conversion makes, the invoice threshold and the
     * resource. A pending quote is checked as when it was sent (its payment schedule and volume
     * agreement as sent), and with advanced quoting records a revision.
     *
     * @param id the {@code id} path parameter
     * @param createQuote the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote update(
            final String id, final CreateQuote createQuote, final RequestOptions requestOptions) {
        return exchangeUpdate(id, createQuote, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Quote> exchangeUpdate(
            final String id, final CreateQuote createQuote, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(createQuote, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/quotes")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PUT", url)
                .json(createQuote)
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
                .returning(Quote.class);
    }

    /**
     * Accept a quote
     *
     * <p>Records that a pending quote was accepted for the customer outside the portal (signed on
     * paper, in another signing tool): a signature in the name of <code>name</code>, the signatures
     * still missing (other recipients, countersigners) no longer awaited. Who recorded it is kept
     * with the quote's evidence. A quote created with <code>create_subscription_on_acceptance
     * </code> then converts on its own; another converts with <code>
     * POST /api/v2/quotes/{id}/convert</code>.
     *
     * @param id the {@code id} path parameter
     * @param acceptQuote the request body
     * @return the response body
     */
    public Quote accept(final String id, final AcceptQuote acceptQuote) {
        return accept(id, acceptQuote, QuotesAcceptOptions.none(), RequestOptions.none());
    }

    /**
     * Accept a quote
     *
     * <p>Records that a pending quote was accepted for the customer outside the portal (signed on
     * paper, in another signing tool): a signature in the name of <code>name</code>, the signatures
     * still missing (other recipients, countersigners) no longer awaited. Who recorded it is kept
     * with the quote's evidence. A quote created with <code>create_subscription_on_acceptance
     * </code> then converts on its own; another converts with <code>
     * POST /api/v2/quotes/{id}/convert</code>.
     *
     * @param id the {@code id} path parameter
     * @param acceptQuote the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Quote accept(
            final String id, final AcceptQuote acceptQuote, final QuotesAcceptOptions options) {
        return accept(id, acceptQuote, options, RequestOptions.none());
    }

    /**
     * Accept a quote
     *
     * <p>Records that a pending quote was accepted for the customer outside the portal (signed on
     * paper, in another signing tool): a signature in the name of <code>name</code>, the signatures
     * still missing (other recipients, countersigners) no longer awaited. Who recorded it is kept
     * with the quote's evidence. A quote created with <code>create_subscription_on_acceptance
     * </code> then converts on its own; another converts with <code>
     * POST /api/v2/quotes/{id}/convert</code>.
     *
     * @param id the {@code id} path parameter
     * @param acceptQuote the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote accept(
            final String id, final AcceptQuote acceptQuote, final RequestOptions requestOptions) {
        return accept(id, acceptQuote, QuotesAcceptOptions.none(), requestOptions);
    }

    /**
     * Accept a quote
     *
     * <p>Records that a pending quote was accepted for the customer outside the portal (signed on
     * paper, in another signing tool): a signature in the name of <code>name</code>, the signatures
     * still missing (other recipients, countersigners) no longer awaited. Who recorded it is kept
     * with the quote's evidence. A quote created with <code>create_subscription_on_acceptance
     * </code> then converts on its own; another converts with <code>
     * POST /api/v2/quotes/{id}/convert</code>.
     *
     * @param id the {@code id} path parameter
     * @param acceptQuote the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote accept(
            final String id,
            final AcceptQuote acceptQuote,
            final QuotesAcceptOptions options,
            final RequestOptions requestOptions) {
        return exchangeAccept(id, acceptQuote, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Quote> exchangeAccept(
            final String id,
            final AcceptQuote acceptQuote,
            final QuotesAcceptOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(acceptQuote, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/quotes")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("accept")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(acceptQuote)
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
                .returning(Quote.class);
    }

    /**
     * Cancel a quote
     *
     * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent with
     * its <code>quote.cancelled</code> event.
     *
     * @param id the {@code id} path parameter
     * @param cancelQuote the request body
     * @return the response body
     */
    public Quote cancel(final String id, final CancelQuote cancelQuote) {
        return cancel(id, cancelQuote, QuotesCancelOptions.none(), RequestOptions.none());
    }

    /**
     * Cancel a quote
     *
     * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent with
     * its <code>quote.cancelled</code> event.
     *
     * @param id the {@code id} path parameter
     * @param cancelQuote the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Quote cancel(
            final String id, final CancelQuote cancelQuote, final QuotesCancelOptions options) {
        return cancel(id, cancelQuote, options, RequestOptions.none());
    }

    /**
     * Cancel a quote
     *
     * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent with
     * its <code>quote.cancelled</code> event.
     *
     * @param id the {@code id} path parameter
     * @param cancelQuote the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote cancel(
            final String id, final CancelQuote cancelQuote, final RequestOptions requestOptions) {
        return cancel(id, cancelQuote, QuotesCancelOptions.none(), requestOptions);
    }

    /**
     * Cancel a quote
     *
     * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent with
     * its <code>quote.cancelled</code> event.
     *
     * @param id the {@code id} path parameter
     * @param cancelQuote the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote cancel(
            final String id,
            final CancelQuote cancelQuote,
            final QuotesCancelOptions options,
            final RequestOptions requestOptions) {
        return exchangeCancel(id, cancelQuote, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Quote> exchangeCancel(
            final String id,
            final CancelQuote cancelQuote,
            final QuotesCancelOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(cancelQuote, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/quotes")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("cancel")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(cancelQuote)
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
                .returning(Quote.class);
    }

    /**
     * Convert a quote
     *
     * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then names
     * it in <code>subscription</code>. A quote converts once: one created with <code>
     * create_subscription_on_acceptance</code> converts on its own on acceptance.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Quote convert(final String id) {
        return convert(id, QuotesConvertOptions.none(), RequestOptions.none());
    }

    /**
     * Convert a quote
     *
     * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then names
     * it in <code>subscription</code>. A quote converts once: one created with <code>
     * create_subscription_on_acceptance</code> converts on its own on acceptance.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Quote convert(final String id, final QuotesConvertOptions options) {
        return convert(id, options, RequestOptions.none());
    }

    /**
     * Convert a quote
     *
     * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then names
     * it in <code>subscription</code>. A quote converts once: one created with <code>
     * create_subscription_on_acceptance</code> converts on its own on acceptance.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote convert(final String id, final RequestOptions requestOptions) {
        return convert(id, QuotesConvertOptions.none(), requestOptions);
    }

    /**
     * Convert a quote
     *
     * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then names
     * it in <code>subscription</code>. A quote converts once: one created with <code>
     * create_subscription_on_acceptance</code> converts on its own on acceptance.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote convert(
            final String id,
            final QuotesConvertOptions options,
            final RequestOptions requestOptions) {
        return exchangeConvert(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Quote> exchangeConvert(
            final String id,
            final QuotesConvertOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/quotes")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("convert")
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
                .returning(Quote.class);
    }

    /**
     * Duplicate a quote
     *
     * <p>A new draft selling what the quote sells, and how (its lines, schedule, term, signers and
     * texts), without its number, signatures, sending or conversion; for another <code>customer
     * </code> when one is named, its recipients then left out.
     *
     * @param id the {@code id} path parameter
     * @param duplicateQuote the request body
     * @return the response body
     */
    public Quote duplicate(final String id, final DuplicateQuote duplicateQuote) {
        return duplicate(id, duplicateQuote, QuotesDuplicateOptions.none(), RequestOptions.none());
    }

    /**
     * Duplicate a quote
     *
     * <p>A new draft selling what the quote sells, and how (its lines, schedule, term, signers and
     * texts), without its number, signatures, sending or conversion; for another <code>customer
     * </code> when one is named, its recipients then left out.
     *
     * @param id the {@code id} path parameter
     * @param duplicateQuote the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Quote duplicate(
            final String id,
            final DuplicateQuote duplicateQuote,
            final QuotesDuplicateOptions options) {
        return duplicate(id, duplicateQuote, options, RequestOptions.none());
    }

    /**
     * Duplicate a quote
     *
     * <p>A new draft selling what the quote sells, and how (its lines, schedule, term, signers and
     * texts), without its number, signatures, sending or conversion; for another <code>customer
     * </code> when one is named, its recipients then left out.
     *
     * @param id the {@code id} path parameter
     * @param duplicateQuote the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote duplicate(
            final String id,
            final DuplicateQuote duplicateQuote,
            final RequestOptions requestOptions) {
        return duplicate(id, duplicateQuote, QuotesDuplicateOptions.none(), requestOptions);
    }

    /**
     * Duplicate a quote
     *
     * <p>A new draft selling what the quote sells, and how (its lines, schedule, term, signers and
     * texts), without its number, signatures, sending or conversion; for another <code>customer
     * </code> when one is named, its recipients then left out.
     *
     * @param id the {@code id} path parameter
     * @param duplicateQuote the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Quote duplicate(
            final String id,
            final DuplicateQuote duplicateQuote,
            final QuotesDuplicateOptions options,
            final RequestOptions requestOptions) {
        return exchangeDuplicate(id, duplicateQuote, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Quote> exchangeDuplicate(
            final String id,
            final DuplicateQuote duplicateQuote,
            final QuotesDuplicateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(duplicateQuote, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/quotes")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("duplicate")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(duplicateQuote)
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
                .returning(Quote.class);
    }

    /**
     * Send a quote
     *
     * <p>Publishes a draft (checked as it will convert, and approved when an approval rule asks it)
     * and emails each recipient and manual countersigner their signing link, or only <code>
     * recipient</code>. Answers the quote and the signing link of each signer emailed.
     *
     * @param id the {@code id} path parameter
     * @param sendQuote the request body
     * @return the response body
     */
    public SentQuote send(final String id, final SendQuote sendQuote) {
        return send(id, sendQuote, QuotesSendOptions.none(), RequestOptions.none());
    }

    /**
     * Send a quote
     *
     * <p>Publishes a draft (checked as it will convert, and approved when an approval rule asks it)
     * and emails each recipient and manual countersigner their signing link, or only <code>
     * recipient</code>. Answers the quote and the signing link of each signer emailed.
     *
     * @param id the {@code id} path parameter
     * @param sendQuote the request body
     * @param options the optional parameters
     * @return the response body
     */
    public SentQuote send(
            final String id, final SendQuote sendQuote, final QuotesSendOptions options) {
        return send(id, sendQuote, options, RequestOptions.none());
    }

    /**
     * Send a quote
     *
     * <p>Publishes a draft (checked as it will convert, and approved when an approval rule asks it)
     * and emails each recipient and manual countersigner their signing link, or only <code>
     * recipient</code>. Answers the quote and the signing link of each signer emailed.
     *
     * @param id the {@code id} path parameter
     * @param sendQuote the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SentQuote send(
            final String id, final SendQuote sendQuote, final RequestOptions requestOptions) {
        return send(id, sendQuote, QuotesSendOptions.none(), requestOptions);
    }

    /**
     * Send a quote
     *
     * <p>Publishes a draft (checked as it will convert, and approved when an approval rule asks it)
     * and emails each recipient and manual countersigner their signing link, or only <code>
     * recipient</code>. Answers the quote and the signing link of each signer emailed.
     *
     * @param id the {@code id} path parameter
     * @param sendQuote the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SentQuote send(
            final String id,
            final SendQuote sendQuote,
            final QuotesSendOptions options,
            final RequestOptions requestOptions) {
        return exchangeSend(id, sendQuote, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<SentQuote> exchangeSend(
            final String id,
            final SendQuote sendQuote,
            final QuotesSendOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(sendQuote, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/quotes")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("send")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(sendQuote)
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
                .returning(SentQuote.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List quotes
         *
         * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read
         * on a single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
         *
         * @return the status, headers and page
         */
        public ApiResponse<QuotesListPage> list() {
            return list(QuotesListOptions.none(), RequestOptions.none());
        }

        /**
         * List quotes
         *
         * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read
         * on a single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<QuotesListPage> list(final QuotesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List quotes
         *
         * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read
         * on a single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<QuotesListPage> list(final RequestOptions requestOptions) {
            return list(QuotesListOptions.none(), requestOptions);
        }

        /**
         * List quotes
         *
         * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read
         * on a single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<QuotesListPage> list(
                final QuotesListOptions options, final RequestOptions requestOptions) {
            ApiResponse<QuoteList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a quote
         *
         * <p>A draft quote for the customer (its id or its external id) on a published version of a
         * plan (by code or id), named as <code>POST /subscriptions</code> names a purchase: its
         * option, seat counts, levels, price overrides, own charges, add-ons and coupons, and its
         * price schedule (<code>phases</code>) and contract <code>term</code> (Enterprise). A quote
         * is in its plan's currency; of a plan that bills nothing, in its customer's currency, else
         * the tenant's.
         *
         * @param createQuote the request body
         * @return the status, headers and body
         */
        public ApiResponse<Quote> create(final CreateQuote createQuote) {
            return create(createQuote, QuotesCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a quote
         *
         * <p>A draft quote for the customer (its id or its external id) on a published version of a
         * plan (by code or id), named as <code>POST /subscriptions</code> names a purchase: its
         * option, seat counts, levels, price overrides, own charges, add-ons and coupons, and its
         * price schedule (<code>phases</code>) and contract <code>term</code> (Enterprise). A quote
         * is in its plan's currency; of a plan that bills nothing, in its customer's currency, else
         * the tenant's.
         *
         * @param createQuote the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Quote> create(
                final CreateQuote createQuote, final QuotesCreateOptions options) {
            return create(createQuote, options, RequestOptions.none());
        }

        /**
         * Create a quote
         *
         * <p>A draft quote for the customer (its id or its external id) on a published version of a
         * plan (by code or id), named as <code>POST /subscriptions</code> names a purchase: its
         * option, seat counts, levels, price overrides, own charges, add-ons and coupons, and its
         * price schedule (<code>phases</code>) and contract <code>term</code> (Enterprise). A quote
         * is in its plan's currency; of a plan that bills nothing, in its customer's currency, else
         * the tenant's.
         *
         * @param createQuote the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> create(
                final CreateQuote createQuote, final RequestOptions requestOptions) {
            return create(createQuote, QuotesCreateOptions.none(), requestOptions);
        }

        /**
         * Create a quote
         *
         * <p>A draft quote for the customer (its id or its external id) on a published version of a
         * plan (by code or id), named as <code>POST /subscriptions</code> names a purchase: its
         * option, seat counts, levels, price overrides, own charges, add-ons and coupons, and its
         * price schedule (<code>phases</code>) and contract <code>term</code> (Enterprise). A quote
         * is in its plan's currency; of a plan that bills nothing, in its customer's currency, else
         * the tenant's.
         *
         * @param createQuote the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> create(
                final CreateQuote createQuote,
                final QuotesCreateOptions options,
                final RequestOptions requestOptions) {
            return Quotes.this.exchangeCreate(createQuote, options, requestOptions).sendRaw();
        }

        /**
         * Get a quote
         *
         * <p>Whole: its charges as plans render theirs, add-ons, coupons, minimum, price schedule
         * and term, signers and signatures, totals, and the subscription it converted to or why its
         * conversion failed.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Quote> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a quote
         *
         * <p>Whole: its charges as plans render theirs, add-ons, coupons, minimum, price schedule
         * and term, signers and signatures, totals, and the subscription it converted to or why its
         * conversion failed.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> retrieve(final String id, final RequestOptions requestOptions) {
            return Quotes.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * Replace a quote
         *
         * <p>A draft, or a pending quote nobody signed, written whole again as on create: what the
         * body leaves out is cleared, but <code>payment_methods</code> (kept unless sent, <code>
         * null</code> clears them). Its number is kept unless one is sent. What the API does not
         * write is kept: the document's presentation set in the dashboard (template, cover,
         * attachments, display options, consent text), the descriptions, order, discounts and usage
         * examples of the charges still quoted, the charges whose product its conversion makes, the
         * invoice threshold and the resource. A pending quote is checked as when it was sent (its
         * payment schedule and volume agreement as sent), and with advanced quoting records a
         * revision.
         *
         * @param id the {@code id} path parameter
         * @param createQuote the request body
         * @return the status, headers and body
         */
        public ApiResponse<Quote> update(final String id, final CreateQuote createQuote) {
            return update(id, createQuote, RequestOptions.none());
        }

        /**
         * Replace a quote
         *
         * <p>A draft, or a pending quote nobody signed, written whole again as on create: what the
         * body leaves out is cleared, but <code>payment_methods</code> (kept unless sent, <code>
         * null</code> clears them). Its number is kept unless one is sent. What the API does not
         * write is kept: the document's presentation set in the dashboard (template, cover,
         * attachments, display options, consent text), the descriptions, order, discounts and usage
         * examples of the charges still quoted, the charges whose product its conversion makes, the
         * invoice threshold and the resource. A pending quote is checked as when it was sent (its
         * payment schedule and volume agreement as sent), and with advanced quoting records a
         * revision.
         *
         * @param id the {@code id} path parameter
         * @param createQuote the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> update(
                final String id,
                final CreateQuote createQuote,
                final RequestOptions requestOptions) {
            return Quotes.this.exchangeUpdate(id, createQuote, requestOptions).sendRaw();
        }

        /**
         * Accept a quote
         *
         * <p>Records that a pending quote was accepted for the customer outside the portal (signed
         * on paper, in another signing tool): a signature in the name of <code>name</code>, the
         * signatures still missing (other recipients, countersigners) no longer awaited. Who
         * recorded it is kept with the quote's evidence. A quote created with <code>
         * create_subscription_on_acceptance</code> then converts on its own; another converts with
         * <code>POST /api/v2/quotes/{id}/convert</code>.
         *
         * @param id the {@code id} path parameter
         * @param acceptQuote the request body
         * @return the status, headers and body
         */
        public ApiResponse<Quote> accept(final String id, final AcceptQuote acceptQuote) {
            return accept(id, acceptQuote, QuotesAcceptOptions.none(), RequestOptions.none());
        }

        /**
         * Accept a quote
         *
         * <p>Records that a pending quote was accepted for the customer outside the portal (signed
         * on paper, in another signing tool): a signature in the name of <code>name</code>, the
         * signatures still missing (other recipients, countersigners) no longer awaited. Who
         * recorded it is kept with the quote's evidence. A quote created with <code>
         * create_subscription_on_acceptance</code> then converts on its own; another converts with
         * <code>POST /api/v2/quotes/{id}/convert</code>.
         *
         * @param id the {@code id} path parameter
         * @param acceptQuote the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Quote> accept(
                final String id, final AcceptQuote acceptQuote, final QuotesAcceptOptions options) {
            return accept(id, acceptQuote, options, RequestOptions.none());
        }

        /**
         * Accept a quote
         *
         * <p>Records that a pending quote was accepted for the customer outside the portal (signed
         * on paper, in another signing tool): a signature in the name of <code>name</code>, the
         * signatures still missing (other recipients, countersigners) no longer awaited. Who
         * recorded it is kept with the quote's evidence. A quote created with <code>
         * create_subscription_on_acceptance</code> then converts on its own; another converts with
         * <code>POST /api/v2/quotes/{id}/convert</code>.
         *
         * @param id the {@code id} path parameter
         * @param acceptQuote the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> accept(
                final String id,
                final AcceptQuote acceptQuote,
                final RequestOptions requestOptions) {
            return accept(id, acceptQuote, QuotesAcceptOptions.none(), requestOptions);
        }

        /**
         * Accept a quote
         *
         * <p>Records that a pending quote was accepted for the customer outside the portal (signed
         * on paper, in another signing tool): a signature in the name of <code>name</code>, the
         * signatures still missing (other recipients, countersigners) no longer awaited. Who
         * recorded it is kept with the quote's evidence. A quote created with <code>
         * create_subscription_on_acceptance</code> then converts on its own; another converts with
         * <code>POST /api/v2/quotes/{id}/convert</code>.
         *
         * @param id the {@code id} path parameter
         * @param acceptQuote the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> accept(
                final String id,
                final AcceptQuote acceptQuote,
                final QuotesAcceptOptions options,
                final RequestOptions requestOptions) {
            return Quotes.this.exchangeAccept(id, acceptQuote, options, requestOptions).sendRaw();
        }

        /**
         * Cancel a quote
         *
         * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent
         * with its <code>quote.cancelled</code> event.
         *
         * @param id the {@code id} path parameter
         * @param cancelQuote the request body
         * @return the status, headers and body
         */
        public ApiResponse<Quote> cancel(final String id, final CancelQuote cancelQuote) {
            return cancel(id, cancelQuote, QuotesCancelOptions.none(), RequestOptions.none());
        }

        /**
         * Cancel a quote
         *
         * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent
         * with its <code>quote.cancelled</code> event.
         *
         * @param id the {@code id} path parameter
         * @param cancelQuote the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Quote> cancel(
                final String id, final CancelQuote cancelQuote, final QuotesCancelOptions options) {
            return cancel(id, cancelQuote, options, RequestOptions.none());
        }

        /**
         * Cancel a quote
         *
         * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent
         * with its <code>quote.cancelled</code> event.
         *
         * @param id the {@code id} path parameter
         * @param cancelQuote the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> cancel(
                final String id,
                final CancelQuote cancelQuote,
                final RequestOptions requestOptions) {
            return cancel(id, cancelQuote, QuotesCancelOptions.none(), requestOptions);
        }

        /**
         * Cancel a quote
         *
         * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent
         * with its <code>quote.cancelled</code> event.
         *
         * @param id the {@code id} path parameter
         * @param cancelQuote the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> cancel(
                final String id,
                final CancelQuote cancelQuote,
                final QuotesCancelOptions options,
                final RequestOptions requestOptions) {
            return Quotes.this.exchangeCancel(id, cancelQuote, options, requestOptions).sendRaw();
        }

        /**
         * Convert a quote
         *
         * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then
         * names it in <code>subscription</code>. A quote converts once: one created with <code>
         * create_subscription_on_acceptance</code> converts on its own on acceptance.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Quote> convert(final String id) {
            return convert(id, QuotesConvertOptions.none(), RequestOptions.none());
        }

        /**
         * Convert a quote
         *
         * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then
         * names it in <code>subscription</code>. A quote converts once: one created with <code>
         * create_subscription_on_acceptance</code> converts on its own on acceptance.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Quote> convert(final String id, final QuotesConvertOptions options) {
            return convert(id, options, RequestOptions.none());
        }

        /**
         * Convert a quote
         *
         * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then
         * names it in <code>subscription</code>. A quote converts once: one created with <code>
         * create_subscription_on_acceptance</code> converts on its own on acceptance.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> convert(final String id, final RequestOptions requestOptions) {
            return convert(id, QuotesConvertOptions.none(), requestOptions);
        }

        /**
         * Convert a quote
         *
         * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then
         * names it in <code>subscription</code>. A quote converts once: one created with <code>
         * create_subscription_on_acceptance</code> converts on its own on acceptance.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> convert(
                final String id,
                final QuotesConvertOptions options,
                final RequestOptions requestOptions) {
            return Quotes.this.exchangeConvert(id, options, requestOptions).sendRaw();
        }

        /**
         * Duplicate a quote
         *
         * <p>A new draft selling what the quote sells, and how (its lines, schedule, term, signers
         * and texts), without its number, signatures, sending or conversion; for another <code>
         * customer</code> when one is named, its recipients then left out.
         *
         * @param id the {@code id} path parameter
         * @param duplicateQuote the request body
         * @return the status, headers and body
         */
        public ApiResponse<Quote> duplicate(final String id, final DuplicateQuote duplicateQuote) {
            return duplicate(
                    id, duplicateQuote, QuotesDuplicateOptions.none(), RequestOptions.none());
        }

        /**
         * Duplicate a quote
         *
         * <p>A new draft selling what the quote sells, and how (its lines, schedule, term, signers
         * and texts), without its number, signatures, sending or conversion; for another <code>
         * customer</code> when one is named, its recipients then left out.
         *
         * @param id the {@code id} path parameter
         * @param duplicateQuote the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Quote> duplicate(
                final String id,
                final DuplicateQuote duplicateQuote,
                final QuotesDuplicateOptions options) {
            return duplicate(id, duplicateQuote, options, RequestOptions.none());
        }

        /**
         * Duplicate a quote
         *
         * <p>A new draft selling what the quote sells, and how (its lines, schedule, term, signers
         * and texts), without its number, signatures, sending or conversion; for another <code>
         * customer</code> when one is named, its recipients then left out.
         *
         * @param id the {@code id} path parameter
         * @param duplicateQuote the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> duplicate(
                final String id,
                final DuplicateQuote duplicateQuote,
                final RequestOptions requestOptions) {
            return duplicate(id, duplicateQuote, QuotesDuplicateOptions.none(), requestOptions);
        }

        /**
         * Duplicate a quote
         *
         * <p>A new draft selling what the quote sells, and how (its lines, schedule, term, signers
         * and texts), without its number, signatures, sending or conversion; for another <code>
         * customer</code> when one is named, its recipients then left out.
         *
         * @param id the {@code id} path parameter
         * @param duplicateQuote the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Quote> duplicate(
                final String id,
                final DuplicateQuote duplicateQuote,
                final QuotesDuplicateOptions options,
                final RequestOptions requestOptions) {
            return Quotes.this
                    .exchangeDuplicate(id, duplicateQuote, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Send a quote
         *
         * <p>Publishes a draft (checked as it will convert, and approved when an approval rule asks
         * it) and emails each recipient and manual countersigner their signing link, or only <code>
         * recipient</code>. Answers the quote and the signing link of each signer emailed.
         *
         * @param id the {@code id} path parameter
         * @param sendQuote the request body
         * @return the status, headers and body
         */
        public ApiResponse<SentQuote> send(final String id, final SendQuote sendQuote) {
            return send(id, sendQuote, QuotesSendOptions.none(), RequestOptions.none());
        }

        /**
         * Send a quote
         *
         * <p>Publishes a draft (checked as it will convert, and approved when an approval rule asks
         * it) and emails each recipient and manual countersigner their signing link, or only <code>
         * recipient</code>. Answers the quote and the signing link of each signer emailed.
         *
         * @param id the {@code id} path parameter
         * @param sendQuote the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<SentQuote> send(
                final String id, final SendQuote sendQuote, final QuotesSendOptions options) {
            return send(id, sendQuote, options, RequestOptions.none());
        }

        /**
         * Send a quote
         *
         * <p>Publishes a draft (checked as it will convert, and approved when an approval rule asks
         * it) and emails each recipient and manual countersigner their signing link, or only <code>
         * recipient</code>. Answers the quote and the signing link of each signer emailed.
         *
         * @param id the {@code id} path parameter
         * @param sendQuote the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SentQuote> send(
                final String id, final SendQuote sendQuote, final RequestOptions requestOptions) {
            return send(id, sendQuote, QuotesSendOptions.none(), requestOptions);
        }

        /**
         * Send a quote
         *
         * <p>Publishes a draft (checked as it will convert, and approved when an approval rule asks
         * it) and emails each recipient and manual countersigner their signing link, or only <code>
         * recipient</code>. Answers the quote and the signing link of each signer emailed.
         *
         * @param id the {@code id} path parameter
         * @param sendQuote the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SentQuote> send(
                final String id,
                final SendQuote sendQuote,
                final QuotesSendOptions options,
                final RequestOptions requestOptions) {
            return Quotes.this.exchangeSend(id, sendQuote, options, requestOptions).sendRaw();
        }
    }
}
