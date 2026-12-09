// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreateInvoice;
import com.meteroid.models.Invoice;
import com.meteroid.models.InvoiceList;
import com.meteroid.models.InvoicePaymentLink;
import com.meteroid.models.MarkPaid;
import com.meteroid.models.UpdateInvoice;
import com.meteroid.streaming.BinaryResponse;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code invoices} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class InvoicesAsync {
    private final Invoices sync;
    private final WithRawResponse withRawResponse;

    private final InvoicesPaymentsAsync payments;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public InvoicesAsync(Invoices sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.payments = new InvoicesPaymentsAsync(sync.payments());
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
     * The {@code payments} operations.
     *
     * @return the operations
     */
    public InvoicesPaymentsAsync payments() {
        return payments;
    }

    /**
     * List invoices
     *
     * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (lines, payments, credit notes). An invoice merged into
     * a consolidated one is listed under its subscription only.
     *
     * @return the page, once received
     */
    public CompletableFuture<InvoicesListAsyncPage> list() {
        return list(InvoicesListOptions.none(), RequestOptions.none());
    }

    /**
     * List invoices
     *
     * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (lines, payments, credit notes). An invoice merged into
     * a consolidated one is listed under its subscription only.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<InvoicesListAsyncPage> list(final InvoicesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List invoices
     *
     * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (lines, payments, credit notes). An invoice merged into
     * a consolidated one is listed under its subscription only.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<InvoicesListAsyncPage> list(final RequestOptions requestOptions) {
        return list(InvoicesListOptions.none(), requestOptions);
    }

    /**
     * List invoices
     *
     * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (lines, payments, credit notes). An invoice merged into
     * a consolidated one is listed under its subscription only.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<InvoicesListAsyncPage> list(
            final InvoicesListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private InvoicesListAsyncPage pageOfList(
            InvoiceList response,
            final InvoicesListOptions options,
            final RequestOptions requestOptions) {
        List<Invoice> items = Invoices.itemsOfList(response);
        String next = Invoices.nextOfList(response, items, options.after().orElse(null));
        return new InvoicesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    /**
     * Create a one-off invoice
     *
     * <p>An invoice written by hand to a customer, beside any subscription: its lines priced as
     * <code>quantity × unit_price</code>, each taxed at its <code>tax_rate</code>, totalled by the
     * store as the dashboard's editor prices them. A draft unless <code>status: finalized</code>,
     * which issues it at once. An <code>Idempotency-Key</code> is required: a retry never bills
     * twice.
     *
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createInvoice the request body
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> create(
            final String idempotencyKey, final CreateInvoice createInvoice) {
        return create(idempotencyKey, createInvoice, RequestOptions.none());
    }

    /**
     * Create a one-off invoice
     *
     * <p>An invoice written by hand to a customer, beside any subscription: its lines priced as
     * <code>quantity × unit_price</code>, each taxed at its <code>tax_rate</code>, totalled by the
     * store as the dashboard's editor prices them. A draft unless <code>status: finalized</code>,
     * which issues it at once. An <code>Idempotency-Key</code> is required: a retry never bills
     * twice.
     *
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param createInvoice the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> create(
            final String idempotencyKey,
            final CreateInvoice createInvoice,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(idempotencyKey, createInvoice, requestOptions).sendAsync();
    }

    /**
     * Get an invoice
     *
     * <p>With its lines as they were billed (tiers, packages, dimension rates and levels as
     * sublines), its taxes, coupons, payments and credit notes. A draft reads as it would be issued
     * today.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get an invoice
     *
     * <p>With its lines as they were billed (tiers, packages, dimension rates and levels as
     * sublines), its taxes, coupons, payments and credit notes. A draft reads as it would be issued
     * today.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * Update an invoice
     *
     * <p>A JSON merge patch. Custom properties change at any status, <code>auto_collection</code>
     * on a draft or an unpaid issued invoice. On a draft, the lines, memo, purchase order and due
     * date change too: <code>lines</code> is the whole list, kept lines named by <code>id</code>,
     * each priced as <code>quantity × unit_price</code>. The draft then finalizes from these lines,
     * no longer from usage. Refused while a payment of the draft is in progress, and on a draft
     * billing usage in credits.
     *
     * @param id the {@code id} path parameter
     * @param updateInvoice the request body
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> update(final String id, final UpdateInvoice updateInvoice) {
        return update(id, updateInvoice, RequestOptions.none());
    }

    /**
     * Update an invoice
     *
     * <p>A JSON merge patch. Custom properties change at any status, <code>auto_collection</code>
     * on a draft or an unpaid issued invoice. On a draft, the lines, memo, purchase order and due
     * date change too: <code>lines</code> is the whole list, kept lines named by <code>id</code>,
     * each priced as <code>quantity × unit_price</code>. The draft then finalizes from these lines,
     * no longer from usage. Refused while a payment of the draft is in progress, and on a draft
     * billing usage in credits.
     *
     * @param id the {@code id} path parameter
     * @param updateInvoice the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> update(
            final String id,
            final UpdateInvoice updateInvoice,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, updateInvoice, requestOptions).sendAsync();
    }

    /**
     * Finalize a draft
     *
     * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
     * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> finalizeInvoice(final String id) {
        return finalizeInvoice(id, InvoicesFinalizeOptions.none(), RequestOptions.none());
    }

    /**
     * Finalize a draft
     *
     * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
     * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> finalizeInvoice(
            final String id, final InvoicesFinalizeOptions options) {
        return finalizeInvoice(id, options, RequestOptions.none());
    }

    /**
     * Finalize a draft
     *
     * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
     * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> finalizeInvoice(
            final String id, final RequestOptions requestOptions) {
        return finalizeInvoice(id, InvoicesFinalizeOptions.none(), requestOptions);
    }

    /**
     * Finalize a draft
     *
     * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
     * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> finalizeInvoice(
            final String id,
            final InvoicesFinalizeOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeFinalize(id, options, requestOptions).sendAsync();
    }

    /**
     * Mark an invoice paid
     *
     * <p>Records the whole amount due as received outside Meteroid (a transfer, a check): the
     * invoice is paid, a written-off one <code>finalized</code> again. A part of it is recorded
     * with <code>POST …/payments</code>.
     *
     * @param id the {@code id} path parameter
     * @param markPaid the request body
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> markPaid(final String id, final MarkPaid markPaid) {
        return markPaid(id, markPaid, InvoicesMarkPaidOptions.none(), RequestOptions.none());
    }

    /**
     * Mark an invoice paid
     *
     * <p>Records the whole amount due as received outside Meteroid (a transfer, a check): the
     * invoice is paid, a written-off one <code>finalized</code> again. A part of it is recorded
     * with <code>POST …/payments</code>.
     *
     * @param id the {@code id} path parameter
     * @param markPaid the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> markPaid(
            final String id, final MarkPaid markPaid, final InvoicesMarkPaidOptions options) {
        return markPaid(id, markPaid, options, RequestOptions.none());
    }

    /**
     * Mark an invoice paid
     *
     * <p>Records the whole amount due as received outside Meteroid (a transfer, a check): the
     * invoice is paid, a written-off one <code>finalized</code> again. A part of it is recorded
     * with <code>POST …/payments</code>.
     *
     * @param id the {@code id} path parameter
     * @param markPaid the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> markPaid(
            final String id, final MarkPaid markPaid, final RequestOptions requestOptions) {
        return markPaid(id, markPaid, InvoicesMarkPaidOptions.none(), requestOptions);
    }

    /**
     * Mark an invoice paid
     *
     * <p>Records the whole amount due as received outside Meteroid (a transfer, a check): the
     * invoice is paid, a written-off one <code>finalized</code> again. A part of it is recorded
     * with <code>POST …/payments</code>.
     *
     * @param id the {@code id} path parameter
     * @param markPaid the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> markPaid(
            final String id,
            final MarkPaid markPaid,
            final InvoicesMarkPaidOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeMarkPaid(id, markPaid, options, requestOptions).sendAsync();
    }

    /**
     * Mark an invoice uncollectible
     *
     * <p>Writes off an issued invoice and stops its reminders. Marking it again changes nothing.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> markUncollectible(final String id) {
        return markUncollectible(
                id, InvoicesMarkUncollectibleOptions.none(), RequestOptions.none());
    }

    /**
     * Mark an invoice uncollectible
     *
     * <p>Writes off an issued invoice and stops its reminders. Marking it again changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> markUncollectible(
            final String id, final InvoicesMarkUncollectibleOptions options) {
        return markUncollectible(id, options, RequestOptions.none());
    }

    /**
     * Mark an invoice uncollectible
     *
     * <p>Writes off an issued invoice and stops its reminders. Marking it again changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> markUncollectible(
            final String id, final RequestOptions requestOptions) {
        return markUncollectible(id, InvoicesMarkUncollectibleOptions.none(), requestOptions);
    }

    /**
     * Mark an invoice uncollectible
     *
     * <p>Writes off an issued invoice and stops its reminders. Marking it again changes nothing.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> markUncollectible(
            final String id,
            final InvoicesMarkUncollectibleOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeMarkUncollectible(id, options, requestOptions).sendAsync();
    }

    /**
     * Issue a payment link
     *
     * <p>The hosted page where the customer pays an issued, unpaid invoice, as in its email and
     * PDF. Refused for a draft, void or written-off invoice (<code>invoice_not_finalized</code>),
     * and for one paid, carried forward or consolidated (<code>conflict</code>). Safe to retry: it
     * returns the same link while it lasts.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<InvoicePaymentLink> createPaymentLink(final String id) {
        return createPaymentLink(id, RequestOptions.none());
    }

    /**
     * Issue a payment link
     *
     * <p>The hosted page where the customer pays an issued, unpaid invoice, as in its email and
     * PDF. Refused for a draft, void or written-off invoice (<code>invoice_not_finalized</code>),
     * and for one paid, carried forward or consolidated (<code>conflict</code>). Safe to retry: it
     * returns the same link while it lasts.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InvoicePaymentLink> createPaymentLink(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeCreatePaymentLink(id, requestOptions).sendAsync();
    }

    /**
     * Download an invoice's PDF <code>404</code> until it is generated, shortly after the invoice
     * is issued: see <code>files.pdf</code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> downloadPdf(final String id) {
        return downloadPdf(id, RequestOptions.none());
    }

    /**
     * Download an invoice's PDF <code>404</code> until it is generated, shortly after the invoice
     * is issued: see <code>files.pdf</code>.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> downloadPdf(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeDownloadPdf(id, requestOptions).sendAsync();
    }

    /**
     * Refresh a draft
     *
     * <p>Prices the draft again against the usage, credits, coupons and tax as they are now (drafts
     * are also refreshed in the background; this forces it, after late events for instance). A
     * one-off draft keeps its lines as written: its customer details (unless overridden), its tax
     * (by the customer's tax status) and its totals are computed again. Refused while a payment of
     * it is in progress, or once it is merged into a consolidated invoice.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> refresh(final String id) {
        return refresh(id, InvoicesRefreshOptions.none(), RequestOptions.none());
    }

    /**
     * Refresh a draft
     *
     * <p>Prices the draft again against the usage, credits, coupons and tax as they are now (drafts
     * are also refreshed in the background; this forces it, after late events for instance). A
     * one-off draft keeps its lines as written: its customer details (unless overridden), its tax
     * (by the customer's tax status) and its totals are computed again. Refused while a payment of
     * it is in progress, or once it is merged into a consolidated invoice.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> refresh(
            final String id, final InvoicesRefreshOptions options) {
        return refresh(id, options, RequestOptions.none());
    }

    /**
     * Refresh a draft
     *
     * <p>Prices the draft again against the usage, credits, coupons and tax as they are now (drafts
     * are also refreshed in the background; this forces it, after late events for instance). A
     * one-off draft keeps its lines as written: its customer details (unless overridden), its tax
     * (by the customer's tax status) and its totals are computed again. Refused while a payment of
     * it is in progress, or once it is merged into a consolidated invoice.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> refresh(
            final String id, final RequestOptions requestOptions) {
        return refresh(id, InvoicesRefreshOptions.none(), requestOptions);
    }

    /**
     * Refresh a draft
     *
     * <p>Prices the draft again against the usage, credits, coupons and tax as they are now (drafts
     * are also refreshed in the background; this forces it, after late events for instance). A
     * one-off draft keeps its lines as written: its customer details (unless overridden), its tax
     * (by the customer's tax status) and its totals are computed again. Refused while a payment of
     * it is in progress, or once it is merged into a consolidated invoice.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> refresh(
            final String id,
            final InvoicesRefreshOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRefresh(id, options, requestOptions).sendAsync();
    }

    /**
     * Void an invoice
     *
     * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is given
     * back as the store voids it (credit it granted lapses).
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> voidInvoice(final String id) {
        return voidInvoice(id, InvoicesVoidOptions.none(), RequestOptions.none());
    }

    /**
     * Void an invoice
     *
     * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is given
     * back as the store voids it (credit it granted lapses).
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> voidInvoice(
            final String id, final InvoicesVoidOptions options) {
        return voidInvoice(id, options, RequestOptions.none());
    }

    /**
     * Void an invoice
     *
     * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is given
     * back as the store voids it (credit it granted lapses).
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> voidInvoice(
            final String id, final RequestOptions requestOptions) {
        return voidInvoice(id, InvoicesVoidOptions.none(), requestOptions);
    }

    /**
     * Void an invoice
     *
     * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is given
     * back as the store voids it (credit it granted lapses).
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Invoice> voidInvoice(
            final String id,
            final InvoicesVoidOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeVoid(id, options, requestOptions).sendAsync();
    }

    /**
     * Download an invoice's e-invoice
     *
     * <p>The structured e-invoice (EN 16931 XML) issued with it; for Factur-X, the same XML is in
     * the PDF. <code>404</code> when e-invoicing is off or the invoice could not be issued as one:
     * see <code>einvoicing_status</code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> downloadXml(final String id) {
        return downloadXml(id, RequestOptions.none());
    }

    /**
     * Download an invoice's e-invoice
     *
     * <p>The structured e-invoice (EN 16931 XML) issued with it; for Factur-X, the same XML is in
     * the PDF. <code>404</code> when e-invoicing is off or the invoice could not be issued as one:
     * see <code>einvoicing_status</code>.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> downloadXml(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeDownloadXml(id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code payments} operations.
         *
         * @return the operations
         */
        public InvoicesPaymentsAsync.WithRawResponse payments() {
            return InvoicesAsync.this.payments.withRawResponse();
        }

        /**
         * List invoices
         *
         * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
         * without what is read on a single one (lines, payments, credit notes). An invoice merged
         * into a consolidated one is listed under its subscription only.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<InvoicesListAsyncPage>> list() {
            return list(InvoicesListOptions.none(), RequestOptions.none());
        }

        /**
         * List invoices
         *
         * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
         * without what is read on a single one (lines, payments, credit notes). An invoice merged
         * into a consolidated one is listed under its subscription only.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<InvoicesListAsyncPage>> list(
                final InvoicesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List invoices
         *
         * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
         * without what is read on a single one (lines, payments, credit notes). An invoice merged
         * into a consolidated one is listed under its subscription only.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<InvoicesListAsyncPage>> list(
                final RequestOptions requestOptions) {
            return list(InvoicesListOptions.none(), requestOptions);
        }

        /**
         * List invoices
         *
         * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
         * without what is read on a single one (lines, payments, credit notes). An invoice merged
         * into a consolidated one is listed under its subscription only.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<InvoicesListAsyncPage>> list(
                final InvoicesListOptions options, final RequestOptions requestOptions) {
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
         * Create a one-off invoice
         *
         * <p>An invoice written by hand to a customer, beside any subscription: its lines priced as
         * <code>quantity × unit_price</code>, each taxed at its <code>tax_rate</code>, totalled by
         * the store as the dashboard's editor prices them. A draft unless <code>status: finalized
         * </code>, which issues it at once. An <code>Idempotency-Key</code> is required: a retry
         * never bills twice.
         *
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createInvoice the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> create(
                final String idempotencyKey, final CreateInvoice createInvoice) {
            return create(idempotencyKey, createInvoice, RequestOptions.none());
        }

        /**
         * Create a one-off invoice
         *
         * <p>An invoice written by hand to a customer, beside any subscription: its lines priced as
         * <code>quantity × unit_price</code>, each taxed at its <code>tax_rate</code>, totalled by
         * the store as the dashboard's editor prices them. A draft unless <code>status: finalized
         * </code>, which issues it at once. An <code>Idempotency-Key</code> is required: a retry
         * never bills twice.
         *
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param createInvoice the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> create(
                final String idempotencyKey,
                final CreateInvoice createInvoice,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(idempotencyKey, createInvoice, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get an invoice
         *
         * <p>With its lines as they were billed (tiers, packages, dimension rates and levels as
         * sublines), its taxes, coupons, payments and credit notes. A draft reads as it would be
         * issued today.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get an invoice
         *
         * <p>With its lines as they were billed (tiers, packages, dimension rates and levels as
         * sublines), its taxes, coupons, payments and credit notes. A draft reads as it would be
         * issued today.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * Update an invoice
         *
         * <p>A JSON merge patch. Custom properties change at any status, <code>auto_collection
         * </code> on a draft or an unpaid issued invoice. On a draft, the lines, memo, purchase
         * order and due date change too: <code>lines</code> is the whole list, kept lines named by
         * <code>id</code>, each priced as <code>quantity × unit_price</code>. The draft then
         * finalizes from these lines, no longer from usage. Refused while a payment of the draft is
         * in progress, and on a draft billing usage in credits.
         *
         * @param id the {@code id} path parameter
         * @param updateInvoice the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> update(
                final String id, final UpdateInvoice updateInvoice) {
            return update(id, updateInvoice, RequestOptions.none());
        }

        /**
         * Update an invoice
         *
         * <p>A JSON merge patch. Custom properties change at any status, <code>auto_collection
         * </code> on a draft or an unpaid issued invoice. On a draft, the lines, memo, purchase
         * order and due date change too: <code>lines</code> is the whole list, kept lines named by
         * <code>id</code>, each priced as <code>quantity × unit_price</code>. The draft then
         * finalizes from these lines, no longer from usage. Refused while a payment of the draft is
         * in progress, and on a draft billing usage in credits.
         *
         * @param id the {@code id} path parameter
         * @param updateInvoice the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> update(
                final String id,
                final UpdateInvoice updateInvoice,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, updateInvoice, requestOptions).sendRawAsync();
        }

        /**
         * Finalize a draft
         *
         * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
         * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> finalizeInvoice(final String id) {
            return finalizeInvoice(id, InvoicesFinalizeOptions.none(), RequestOptions.none());
        }

        /**
         * Finalize a draft
         *
         * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
         * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> finalizeInvoice(
                final String id, final InvoicesFinalizeOptions options) {
            return finalizeInvoice(id, options, RequestOptions.none());
        }

        /**
         * Finalize a draft
         *
         * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
         * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> finalizeInvoice(
                final String id, final RequestOptions requestOptions) {
            return finalizeInvoice(id, InvoicesFinalizeOptions.none(), requestOptions);
        }

        /**
         * Finalize a draft
         *
         * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
         * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> finalizeInvoice(
                final String id,
                final InvoicesFinalizeOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeFinalize(id, options, requestOptions).sendRawAsync();
        }

        /**
         * Mark an invoice paid
         *
         * <p>Records the whole amount due as received outside Meteroid (a transfer, a check): the
         * invoice is paid, a written-off one <code>finalized</code> again. A part of it is recorded
         * with <code>POST …/payments</code>.
         *
         * @param id the {@code id} path parameter
         * @param markPaid the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> markPaid(
                final String id, final MarkPaid markPaid) {
            return markPaid(id, markPaid, InvoicesMarkPaidOptions.none(), RequestOptions.none());
        }

        /**
         * Mark an invoice paid
         *
         * <p>Records the whole amount due as received outside Meteroid (a transfer, a check): the
         * invoice is paid, a written-off one <code>finalized</code> again. A part of it is recorded
         * with <code>POST …/payments</code>.
         *
         * @param id the {@code id} path parameter
         * @param markPaid the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> markPaid(
                final String id, final MarkPaid markPaid, final InvoicesMarkPaidOptions options) {
            return markPaid(id, markPaid, options, RequestOptions.none());
        }

        /**
         * Mark an invoice paid
         *
         * <p>Records the whole amount due as received outside Meteroid (a transfer, a check): the
         * invoice is paid, a written-off one <code>finalized</code> again. A part of it is recorded
         * with <code>POST …/payments</code>.
         *
         * @param id the {@code id} path parameter
         * @param markPaid the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> markPaid(
                final String id, final MarkPaid markPaid, final RequestOptions requestOptions) {
            return markPaid(id, markPaid, InvoicesMarkPaidOptions.none(), requestOptions);
        }

        /**
         * Mark an invoice paid
         *
         * <p>Records the whole amount due as received outside Meteroid (a transfer, a check): the
         * invoice is paid, a written-off one <code>finalized</code> again. A part of it is recorded
         * with <code>POST …/payments</code>.
         *
         * @param id the {@code id} path parameter
         * @param markPaid the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> markPaid(
                final String id,
                final MarkPaid markPaid,
                final InvoicesMarkPaidOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeMarkPaid(id, markPaid, options, requestOptions).sendRawAsync();
        }

        /**
         * Mark an invoice uncollectible
         *
         * <p>Writes off an issued invoice and stops its reminders. Marking it again changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> markUncollectible(final String id) {
            return markUncollectible(
                    id, InvoicesMarkUncollectibleOptions.none(), RequestOptions.none());
        }

        /**
         * Mark an invoice uncollectible
         *
         * <p>Writes off an issued invoice and stops its reminders. Marking it again changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> markUncollectible(
                final String id, final InvoicesMarkUncollectibleOptions options) {
            return markUncollectible(id, options, RequestOptions.none());
        }

        /**
         * Mark an invoice uncollectible
         *
         * <p>Writes off an issued invoice and stops its reminders. Marking it again changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> markUncollectible(
                final String id, final RequestOptions requestOptions) {
            return markUncollectible(id, InvoicesMarkUncollectibleOptions.none(), requestOptions);
        }

        /**
         * Mark an invoice uncollectible
         *
         * <p>Writes off an issued invoice and stops its reminders. Marking it again changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> markUncollectible(
                final String id,
                final InvoicesMarkUncollectibleOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeMarkUncollectible(id, options, requestOptions).sendRawAsync();
        }

        /**
         * Issue a payment link
         *
         * <p>The hosted page where the customer pays an issued, unpaid invoice, as in its email and
         * PDF. Refused for a draft, void or written-off invoice (<code>invoice_not_finalized</code>
         * ), and for one paid, carried forward or consolidated (<code>conflict</code>). Safe to
         * retry: it returns the same link while it lasts.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvoicePaymentLink>> createPaymentLink(
                final String id) {
            return createPaymentLink(id, RequestOptions.none());
        }

        /**
         * Issue a payment link
         *
         * <p>The hosted page where the customer pays an issued, unpaid invoice, as in its email and
         * PDF. Refused for a draft, void or written-off invoice (<code>invoice_not_finalized</code>
         * ), and for one paid, carried forward or consolidated (<code>conflict</code>). Safe to
         * retry: it returns the same link while it lasts.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InvoicePaymentLink>> createPaymentLink(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeCreatePaymentLink(id, requestOptions).sendRawAsync();
        }

        /**
         * Download an invoice's PDF <code>404</code> until it is generated, shortly after the
         * invoice is issued: see <code>files.pdf</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> downloadPdf(final String id) {
            return downloadPdf(id, RequestOptions.none());
        }

        /**
         * Download an invoice's PDF <code>404</code> until it is generated, shortly after the
         * invoice is issued: see <code>files.pdf</code>.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> downloadPdf(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeDownloadPdf(id, requestOptions).sendRawAsync();
        }

        /**
         * Refresh a draft
         *
         * <p>Prices the draft again against the usage, credits, coupons and tax as they are now
         * (drafts are also refreshed in the background; this forces it, after late events for
         * instance). A one-off draft keeps its lines as written: its customer details (unless
         * overridden), its tax (by the customer's tax status) and its totals are computed again.
         * Refused while a payment of it is in progress, or once it is merged into a consolidated
         * invoice.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> refresh(final String id) {
            return refresh(id, InvoicesRefreshOptions.none(), RequestOptions.none());
        }

        /**
         * Refresh a draft
         *
         * <p>Prices the draft again against the usage, credits, coupons and tax as they are now
         * (drafts are also refreshed in the background; this forces it, after late events for
         * instance). A one-off draft keeps its lines as written: its customer details (unless
         * overridden), its tax (by the customer's tax status) and its totals are computed again.
         * Refused while a payment of it is in progress, or once it is merged into a consolidated
         * invoice.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> refresh(
                final String id, final InvoicesRefreshOptions options) {
            return refresh(id, options, RequestOptions.none());
        }

        /**
         * Refresh a draft
         *
         * <p>Prices the draft again against the usage, credits, coupons and tax as they are now
         * (drafts are also refreshed in the background; this forces it, after late events for
         * instance). A one-off draft keeps its lines as written: its customer details (unless
         * overridden), its tax (by the customer's tax status) and its totals are computed again.
         * Refused while a payment of it is in progress, or once it is merged into a consolidated
         * invoice.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> refresh(
                final String id, final RequestOptions requestOptions) {
            return refresh(id, InvoicesRefreshOptions.none(), requestOptions);
        }

        /**
         * Refresh a draft
         *
         * <p>Prices the draft again against the usage, credits, coupons and tax as they are now
         * (drafts are also refreshed in the background; this forces it, after late events for
         * instance). A one-off draft keeps its lines as written: its customer details (unless
         * overridden), its tax (by the customer's tax status) and its totals are computed again.
         * Refused while a payment of it is in progress, or once it is merged into a consolidated
         * invoice.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> refresh(
                final String id,
                final InvoicesRefreshOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRefresh(id, options, requestOptions).sendRawAsync();
        }

        /**
         * Void an invoice
         *
         * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is
         * given back as the store voids it (credit it granted lapses).
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> voidInvoice(final String id) {
            return voidInvoice(id, InvoicesVoidOptions.none(), RequestOptions.none());
        }

        /**
         * Void an invoice
         *
         * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is
         * given back as the store voids it (credit it granted lapses).
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> voidInvoice(
                final String id, final InvoicesVoidOptions options) {
            return voidInvoice(id, options, RequestOptions.none());
        }

        /**
         * Void an invoice
         *
         * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is
         * given back as the store voids it (credit it granted lapses).
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> voidInvoice(
                final String id, final RequestOptions requestOptions) {
            return voidInvoice(id, InvoicesVoidOptions.none(), requestOptions);
        }

        /**
         * Void an invoice
         *
         * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is
         * given back as the store voids it (credit it granted lapses).
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Invoice>> voidInvoice(
                final String id,
                final InvoicesVoidOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeVoid(id, options, requestOptions).sendRawAsync();
        }

        /**
         * Download an invoice's e-invoice
         *
         * <p>The structured e-invoice (EN 16931 XML) issued with it; for Factur-X, the same XML is
         * in the PDF. <code>404</code> when e-invoicing is off or the invoice could not be issued
         * as one: see <code>einvoicing_status</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> downloadXml(final String id) {
            return downloadXml(id, RequestOptions.none());
        }

        /**
         * Download an invoice's e-invoice
         *
         * <p>The structured e-invoice (EN 16931 XML) issued with it; for Factur-X, the same XML is
         * in the PDF. <code>404</code> when e-invoicing is off or the invoice could not be issued
         * as one: see <code>einvoicing_status</code>.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> downloadXml(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeDownloadXml(id, requestOptions).sendRawAsync();
        }
    }
}
