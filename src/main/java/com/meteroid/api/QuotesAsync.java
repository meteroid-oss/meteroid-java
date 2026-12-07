// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.AcceptQuote;
import com.meteroid.models.CancelQuote;
import com.meteroid.models.CreateQuote;
import com.meteroid.models.DuplicateQuote;
import com.meteroid.models.Quote;
import com.meteroid.models.QuoteList;
import com.meteroid.models.SendQuote;
import com.meteroid.models.SentQuote;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code quotes} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class QuotesAsync {
    private final Quotes sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public QuotesAsync(Quotes sync) {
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
     * List quotes
     *
     * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read on a
     * single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
     *
     * @return the page, once received
     */
    public CompletableFuture<QuotesListAsyncPage> list() {
        return list(QuotesListOptions.none(), RequestOptions.none());
    }

    /**
     * List quotes
     *
     * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read on a
     * single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<QuotesListAsyncPage> list(final QuotesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List quotes
     *
     * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read on a
     * single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<QuotesListAsyncPage> list(final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<QuotesListAsyncPage> list(
            final QuotesListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private QuotesListAsyncPage pageOfList(
            QuoteList response,
            final QuotesListOptions options,
            final RequestOptions requestOptions) {
        List<Quote> items = Quotes.itemsOfList(response);
        String next = Quotes.nextOfList(response, items, options.after().orElse(null));
        return new QuotesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> create(final CreateQuote createQuote) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> create(
            final CreateQuote createQuote, final QuotesCreateOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> create(
            final CreateQuote createQuote, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> create(
            final CreateQuote createQuote,
            final QuotesCreateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createQuote, options, requestOptions).sendAsync();
    }

    /**
     * Get a quote
     *
     * <p>Whole: its charges as plans render theirs, add-ons, coupons, minimum, price schedule and
     * term, signers and signatures, totals, and the subscription it converted to or why its
     * conversion failed.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Quote> retrieve(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> retrieve(final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> update(final String id, final CreateQuote createQuote) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> update(
            final String id, final CreateQuote createQuote, final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, createQuote, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> accept(final String id, final AcceptQuote acceptQuote) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> accept(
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> accept(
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> accept(
            final String id,
            final AcceptQuote acceptQuote,
            final QuotesAcceptOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeAccept(id, acceptQuote, options, requestOptions).sendAsync();
    }

    /**
     * Cancel a quote
     *
     * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent with
     * its <code>quote.cancelled</code> event.
     *
     * @param id the {@code id} path parameter
     * @param cancelQuote the request body
     * @return the response body, once received
     */
    public CompletableFuture<Quote> cancel(final String id, final CancelQuote cancelQuote) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> cancel(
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> cancel(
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> cancel(
            final String id,
            final CancelQuote cancelQuote,
            final QuotesCancelOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCancel(id, cancelQuote, options, requestOptions).sendAsync();
    }

    /**
     * Convert a quote
     *
     * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then names
     * it in <code>subscription</code>. A quote converts once: one created with <code>
     * create_subscription_on_acceptance</code> converts on its own on acceptance.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Quote> convert(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> convert(final String id, final QuotesConvertOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> convert(final String id, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> convert(
            final String id,
            final QuotesConvertOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeConvert(id, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> duplicate(
            final String id, final DuplicateQuote duplicateQuote) {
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> duplicate(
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> duplicate(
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
     * @return the response body, once received
     */
    public CompletableFuture<Quote> duplicate(
            final String id,
            final DuplicateQuote duplicateQuote,
            final QuotesDuplicateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDuplicate(id, duplicateQuote, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<SentQuote> send(final String id, final SendQuote sendQuote) {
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
     * @return the response body, once received
     */
    public CompletableFuture<SentQuote> send(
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
     * @return the response body, once received
     */
    public CompletableFuture<SentQuote> send(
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
     * @return the response body, once received
     */
    public CompletableFuture<SentQuote> send(
            final String id,
            final SendQuote sendQuote,
            final QuotesSendOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeSend(id, sendQuote, options, requestOptions).sendAsync();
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<QuotesListAsyncPage>> list() {
            return list(QuotesListOptions.none(), RequestOptions.none());
        }

        /**
         * List quotes
         *
         * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read
         * on a single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<QuotesListAsyncPage>> list(
                final QuotesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List quotes
         *
         * <p>The tenant's quotes, newest first unless <code>order=asc</code>, without what is read
         * on a single one (charges, add-ons, coupons, minimum, schedule, term, signatures, totals).
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<QuotesListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<QuotesListAsyncPage>> list(
                final QuotesListOptions options, final RequestOptions requestOptions) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> create(final CreateQuote createQuote) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> create(
                final CreateQuote createQuote,
                final QuotesCreateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createQuote, options, requestOptions).sendRawAsync();
        }

        /**
         * Get a quote
         *
         * <p>Whole: its charges as plans render theirs, add-ons, coupons, minimum, price schedule
         * and term, signers and signatures, totals, and the subscription it converted to or why its
         * conversion failed.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> retrieve(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> update(
                final String id, final CreateQuote createQuote) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> update(
                final String id,
                final CreateQuote createQuote,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, createQuote, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> accept(
                final String id, final AcceptQuote acceptQuote) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> accept(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> accept(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> accept(
                final String id,
                final AcceptQuote acceptQuote,
                final QuotesAcceptOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeAccept(id, acceptQuote, options, requestOptions).sendRawAsync();
        }

        /**
         * Cancel a quote
         *
         * <p>A draft or pending quote withdrawn: it can no longer be signed. The reason is sent
         * with its <code>quote.cancelled</code> event.
         *
         * @param id the {@code id} path parameter
         * @param cancelQuote the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> cancel(
                final String id, final CancelQuote cancelQuote) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> cancel(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> cancel(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> cancel(
                final String id,
                final CancelQuote cancelQuote,
                final QuotesCancelOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCancel(id, cancelQuote, options, requestOptions).sendRawAsync();
        }

        /**
         * Convert a quote
         *
         * <p>Creates the subscription an accepted quote sells, as it was accepted; the quote then
         * names it in <code>subscription</code>. A quote converts once: one created with <code>
         * create_subscription_on_acceptance</code> converts on its own on acceptance.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> convert(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> convert(
                final String id, final QuotesConvertOptions options) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> convert(
                final String id, final RequestOptions requestOptions) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> convert(
                final String id,
                final QuotesConvertOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeConvert(id, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> duplicate(
                final String id, final DuplicateQuote duplicateQuote) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> duplicate(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> duplicate(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Quote>> duplicate(
                final String id,
                final DuplicateQuote duplicateQuote,
                final QuotesDuplicateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDuplicate(id, duplicateQuote, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SentQuote>> send(
                final String id, final SendQuote sendQuote) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SentQuote>> send(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SentQuote>> send(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SentQuote>> send(
                final String id,
                final SendQuote sendQuote,
                final QuotesSendOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeSend(id, sendQuote, options, requestOptions).sendRawAsync();
        }
    }
}
