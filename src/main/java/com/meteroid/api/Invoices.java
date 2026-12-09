// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateInvoice;
import com.meteroid.models.Invoice;
import com.meteroid.models.InvoiceList;
import com.meteroid.models.InvoicePaymentLink;
import com.meteroid.models.InvoiceStatus;
import com.meteroid.models.MarkPaid;
import com.meteroid.models.Order;
import com.meteroid.models.PaymentStatus;
import com.meteroid.models.UpdateInvoice;
import com.meteroid.streaming.BinaryResponse;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

/**
 * The {@code invoices} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Invoices {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final InvoicesPayments payments;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Invoices(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.payments = new InvoicesPayments(client);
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
    public InvoicesPayments payments() {
        return payments;
    }

    /**
     * List invoices
     *
     * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
     * without what is read on a single one (lines, payments, credit notes). An invoice merged into
     * a consolidated one is listed under its subscription only.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public InvoicesListPage list() {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public InvoicesListPage list(final InvoicesListOptions options) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public InvoicesListPage list(final RequestOptions requestOptions) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public InvoicesListPage list(
            final InvoicesListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<InvoiceList> exchangeList(
            final InvoicesListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/invoices");
        String value1 = options.customer().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("customer", value1);
        }
        String value2 = options.subscription().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("subscription", value2);
        }
        List<InvoiceStatus> value3 = options.status().orElse(null);
        if (value3 != null) {
            Utils.addExplodedQueryParameter(url, "status", value3);
        }
        List<PaymentStatus> value4 = options.paymentStatus().orElse(null);
        if (value4 != null) {
            Utils.addExplodedQueryParameter(url, "payment_status", value4);
        }
        String value5 = options.currency().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("currency", value5);
        }
        OffsetDateTime value6 = options.issuedAfter().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("issued_after", Utils.serializeQueryParam(value6));
        }
        OffsetDateTime value7 = options.updatedAfter().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("updated_after", Utils.serializeQueryParam(value7));
        }
        OffsetDateTime value8 = options.createdAfter().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("created_after", Utils.serializeQueryParam(value8));
        }
        OffsetDateTime value9 = options.createdBefore().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("created_before", Utils.serializeQueryParam(value9));
        }
        Integer value10 = options.limit().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value10));
        }
        String value11 = options.after().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("after", value11);
        }
        Order value12 = options.order().orElse(null);
        if (value12 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value12));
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
                .returning(InvoiceList.class);
    }

    private InvoicesListPage pageOfList(
            InvoiceList response,
            final InvoicesListOptions options,
            final RequestOptions requestOptions) {
        List<Invoice> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new InvoicesListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Invoice> itemsOfList(InvoiceList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(InvoiceList response, List<Invoice> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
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
     * @return the response body
     */
    public Invoice create(final String idempotencyKey, final CreateInvoice createInvoice) {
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
     * @return the response body
     */
    public Invoice create(
            final String idempotencyKey,
            final CreateInvoice createInvoice,
            final RequestOptions requestOptions) {
        return exchangeCreate(idempotencyKey, createInvoice, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeCreate(
            final String idempotencyKey,
            final CreateInvoice createInvoice,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(createInvoice, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/invoices").build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(createInvoice)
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
                .returning(Invoice.class);
    }

    /**
     * Get an invoice
     *
     * <p>With its lines as they were billed (tiers, packages, dimension rates and levels as
     * sublines), its taxes, coupons, payments and credit notes. A draft reads as it would be issued
     * today.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Invoice retrieve(final String id) {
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
     * @return the response body
     */
    public Invoice retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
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
                .returning(Invoice.class);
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
     * @return the response body
     */
    public Invoice update(final String id, final UpdateInvoice updateInvoice) {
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
     * @return the response body
     */
    public Invoice update(
            final String id,
            final UpdateInvoice updateInvoice,
            final RequestOptions requestOptions) {
        return exchangeUpdate(id, updateInvoice, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeUpdate(
            final String id,
            final UpdateInvoice updateInvoice,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateInvoice, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PATCH", url)
                .json(updateInvoice)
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
                .returning(Invoice.class);
    }

    /**
     * Finalize a draft
     *
     * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
     * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Invoice finalizeInvoice(final String id) {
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
     * @return the response body
     */
    public Invoice finalizeInvoice(final String id, final InvoicesFinalizeOptions options) {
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
     * @return the response body
     */
    public Invoice finalizeInvoice(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public Invoice finalizeInvoice(
            final String id,
            final InvoicesFinalizeOptions options,
            final RequestOptions requestOptions) {
        return exchangeFinalize(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeFinalize(
            final String id,
            final InvoicesFinalizeOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("finalize")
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
                .returning(Invoice.class);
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
     * @return the response body
     */
    public Invoice markPaid(final String id, final MarkPaid markPaid) {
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
     * @return the response body
     */
    public Invoice markPaid(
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
     * @return the response body
     */
    public Invoice markPaid(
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
     * @return the response body
     */
    public Invoice markPaid(
            final String id,
            final MarkPaid markPaid,
            final InvoicesMarkPaidOptions options,
            final RequestOptions requestOptions) {
        return exchangeMarkPaid(id, markPaid, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeMarkPaid(
            final String id,
            final MarkPaid markPaid,
            final InvoicesMarkPaidOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(markPaid, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("mark-paid")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(markPaid)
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
                .returning(Invoice.class);
    }

    /**
     * Mark an invoice uncollectible
     *
     * <p>Writes off an issued invoice and stops its reminders. Marking it again changes nothing.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Invoice markUncollectible(final String id) {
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
     * @return the response body
     */
    public Invoice markUncollectible(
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
     * @return the response body
     */
    public Invoice markUncollectible(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public Invoice markUncollectible(
            final String id,
            final InvoicesMarkUncollectibleOptions options,
            final RequestOptions requestOptions) {
        return exchangeMarkUncollectible(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeMarkUncollectible(
            final String id,
            final InvoicesMarkUncollectibleOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("mark-uncollectible")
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
                .returning(Invoice.class);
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
     * @return the response body
     */
    public InvoicePaymentLink createPaymentLink(final String id) {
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
     * @return the response body
     */
    public InvoicePaymentLink createPaymentLink(
            final String id, final RequestOptions requestOptions) {
        return exchangeCreatePaymentLink(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<InvoicePaymentLink> exchangeCreatePaymentLink(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("payment-link")
                        .build();
        return client.call("POST", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(InvoicePaymentLink.class);
    }

    /**
     * Download an invoice's PDF <code>404</code> until it is generated, shortly after the invoice
     * is issued: see <code>files.pdf</code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse downloadPdf(final String id) {
        return downloadPdf(id, RequestOptions.none());
    }

    /**
     * Download an invoice's PDF <code>404</code> until it is generated, shortly after the invoice
     * is issued: see <code>files.pdf</code>.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse downloadPdf(final String id, final RequestOptions requestOptions) {
        return exchangeDownloadPdf(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<BinaryResponse> exchangeDownloadPdf(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("pdf")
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
                .returningBinary();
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
     * @return the response body
     */
    public Invoice refresh(final String id) {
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
     * @return the response body
     */
    public Invoice refresh(final String id, final InvoicesRefreshOptions options) {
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
     * @return the response body
     */
    public Invoice refresh(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public Invoice refresh(
            final String id,
            final InvoicesRefreshOptions options,
            final RequestOptions requestOptions) {
        return exchangeRefresh(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeRefresh(
            final String id,
            final InvoicesRefreshOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("refresh")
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
                .returning(Invoice.class);
    }

    /**
     * Void an invoice
     *
     * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is given
     * back as the store voids it (credit it granted lapses).
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public Invoice voidInvoice(final String id) {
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
     * @return the response body
     */
    public Invoice voidInvoice(final String id, final InvoicesVoidOptions options) {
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
     * @return the response body
     */
    public Invoice voidInvoice(final String id, final RequestOptions requestOptions) {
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
     * @return the response body
     */
    public Invoice voidInvoice(
            final String id,
            final InvoicesVoidOptions options,
            final RequestOptions requestOptions) {
        return exchangeVoid(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Invoice> exchangeVoid(
            final String id,
            final InvoicesVoidOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("void")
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
                .returning(Invoice.class);
    }

    /**
     * Download an invoice's e-invoice
     *
     * <p>The structured e-invoice (EN 16931 XML) issued with it; for Factur-X, the same XML is in
     * the PDF. <code>404</code> when e-invoicing is off or the invoice could not be issued as one:
     * see <code>einvoicing_status</code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse downloadXml(final String id) {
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse downloadXml(final String id, final RequestOptions requestOptions) {
        return exchangeDownloadXml(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<BinaryResponse> exchangeDownloadXml(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/invoices")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .addPathSegments("xml")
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
                .returningBinary();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code payments} operations.
         *
         * @return the operations
         */
        public InvoicesPayments.WithRawResponse payments() {
            return Invoices.this.payments.withRawResponse();
        }

        /**
         * List invoices
         *
         * <p>The tenant's invoices, newest first unless <code>order=asc</code>, paged by cursor,
         * without what is read on a single one (lines, payments, credit notes). An invoice merged
         * into a consolidated one is listed under its subscription only.
         *
         * @return the status, headers and page
         */
        public ApiResponse<InvoicesListPage> list() {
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
         * @return the status, headers and page
         */
        public ApiResponse<InvoicesListPage> list(final InvoicesListOptions options) {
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
         * @return the status, headers and page
         */
        public ApiResponse<InvoicesListPage> list(final RequestOptions requestOptions) {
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
         * @return the status, headers and page
         */
        public ApiResponse<InvoicesListPage> list(
                final InvoicesListOptions options, final RequestOptions requestOptions) {
            ApiResponse<InvoiceList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> create(
                final String idempotencyKey,
                final CreateInvoice createInvoice,
                final RequestOptions requestOptions) {
            return Invoices.this
                    .exchangeCreate(idempotencyKey, createInvoice, requestOptions)
                    .sendRaw();
        }

        /**
         * Get an invoice
         *
         * <p>With its lines as they were billed (tiers, packages, dimension rates and levels as
         * sublines), its taxes, coupons, payments and credit notes. A draft reads as it would be
         * issued today.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> retrieve(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> retrieve(final String id, final RequestOptions requestOptions) {
            return Invoices.this.exchangeRetrieve(id, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> update(final String id, final UpdateInvoice updateInvoice) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> update(
                final String id,
                final UpdateInvoice updateInvoice,
                final RequestOptions requestOptions) {
            return Invoices.this.exchangeUpdate(id, updateInvoice, requestOptions).sendRaw();
        }

        /**
         * Finalize a draft
         *
         * <p>Issues it now: priced a last time, numbered, dated, then sent and collected as its
         * subscription or customer says. Its PDF follows shortly (<code>files.pdf</code>).
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> finalizeInvoice(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> finalizeInvoice(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> finalizeInvoice(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> finalizeInvoice(
                final String id,
                final InvoicesFinalizeOptions options,
                final RequestOptions requestOptions) {
            return Invoices.this.exchangeFinalize(id, options, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> markPaid(final String id, final MarkPaid markPaid) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> markPaid(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> markPaid(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> markPaid(
                final String id,
                final MarkPaid markPaid,
                final InvoicesMarkPaidOptions options,
                final RequestOptions requestOptions) {
            return Invoices.this.exchangeMarkPaid(id, markPaid, options, requestOptions).sendRaw();
        }

        /**
         * Mark an invoice uncollectible
         *
         * <p>Writes off an issued invoice and stops its reminders. Marking it again changes
         * nothing.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> markUncollectible(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> markUncollectible(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> markUncollectible(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> markUncollectible(
                final String id,
                final InvoicesMarkUncollectibleOptions options,
                final RequestOptions requestOptions) {
            return Invoices.this.exchangeMarkUncollectible(id, options, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<InvoicePaymentLink> createPaymentLink(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<InvoicePaymentLink> createPaymentLink(
                final String id, final RequestOptions requestOptions) {
            return Invoices.this.exchangeCreatePaymentLink(id, requestOptions).sendRaw();
        }

        /**
         * Download an invoice's PDF <code>404</code> until it is generated, shortly after the
         * invoice is issued: see <code>files.pdf</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> downloadPdf(final String id) {
            return downloadPdf(id, RequestOptions.none());
        }

        /**
         * Download an invoice's PDF <code>404</code> until it is generated, shortly after the
         * invoice is issued: see <code>files.pdf</code>.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> downloadPdf(
                final String id, final RequestOptions requestOptions) {
            return Invoices.this.exchangeDownloadPdf(id, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> refresh(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> refresh(final String id, final InvoicesRefreshOptions options) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> refresh(final String id, final RequestOptions requestOptions) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> refresh(
                final String id,
                final InvoicesRefreshOptions options,
                final RequestOptions requestOptions) {
            return Invoices.this.exchangeRefresh(id, options, requestOptions).sendRaw();
        }

        /**
         * Void an invoice
         *
         * <p>Cancels an issued invoice: nothing more is collected on it, and what it billed is
         * given back as the store voids it (credit it granted lapses).
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> voidInvoice(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> voidInvoice(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> voidInvoice(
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
         * @return the status, headers and body
         */
        public ApiResponse<Invoice> voidInvoice(
                final String id,
                final InvoicesVoidOptions options,
                final RequestOptions requestOptions) {
            return Invoices.this.exchangeVoid(id, options, requestOptions).sendRaw();
        }

        /**
         * Download an invoice's e-invoice
         *
         * <p>The structured e-invoice (EN 16931 XML) issued with it; for Factur-X, the same XML is
         * in the PDF. <code>404</code> when e-invoicing is off or the invoice could not be issued
         * as one: see <code>einvoicing_status</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> downloadXml(final String id) {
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> downloadXml(
                final String id, final RequestOptions requestOptions) {
            return Invoices.this.exchangeDownloadXml(id, requestOptions).sendRaw();
        }
    }
}
