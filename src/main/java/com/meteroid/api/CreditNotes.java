// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreditNote;
import com.meteroid.models.CreditNoteList;
import com.meteroid.models.CreditNoteStatus;
import com.meteroid.models.IssueCreditNote;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateCreditNote;
import com.meteroid.streaming.BinaryResponse;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

/**
 * The {@code credit_notes} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class CreditNotes {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CreditNotes(MeteroidHttpClient client) {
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
     * List credit notes
     *
     * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by cursor,
     * without their lines.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditNotesListPage list() {
        return list(CreditNotesListOptions.none(), RequestOptions.none());
    }

    /**
     * List credit notes
     *
     * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by cursor,
     * without their lines.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditNotesListPage list(final CreditNotesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List credit notes
     *
     * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by cursor,
     * without their lines.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditNotesListPage list(final RequestOptions requestOptions) {
        return list(CreditNotesListOptions.none(), requestOptions);
    }

    /**
     * List credit notes
     *
     * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by cursor,
     * without their lines.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CreditNotesListPage list(
            final CreditNotesListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<CreditNoteList> exchangeList(
            final CreditNotesListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/credit-notes");
        String value1 = options.customer().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("customer", value1);
        }
        String value2 = options.invoice().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("invoice", value2);
        }
        String value3 = options.subscription().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("subscription", value3);
        }
        List<CreditNoteStatus> value4 = options.status().orElse(null);
        if (value4 != null) {
            Utils.addExplodedQueryParameter(url, "status", value4);
        }
        OffsetDateTime value5 = options.createdAfter().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("created_after", Utils.serializeQueryParam(value5));
        }
        OffsetDateTime value6 = options.createdBefore().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("created_before", Utils.serializeQueryParam(value6));
        }
        Integer value7 = options.limit().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value7));
        }
        String value8 = options.after().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("after", value8);
        }
        Order value9 = options.order().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value9));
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
                .returning(CreditNoteList.class);
    }

    private CreditNotesListPage pageOfList(
            CreditNoteList response,
            final CreditNotesListOptions options,
            final RequestOptions requestOptions) {
        List<CreditNote> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new CreditNotesListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<CreditNote> itemsOfList(CreditNoteList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(CreditNoteList response, List<CreditNote> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Issue a credit note
     *
     * <p>Credits a finalized invoice, by line (<code>lines</code>, each by its id on the invoice)
     * or in full, as the dashboard does: the credit goes back as <code>type</code> says (to the
     * customer's balance, refunded, or the invoice's debt cancelled), its tax reversed as it was
     * charged. Finalized at once unless <code>status: draft</code>. A refund note gives its money
     * back as it is issued when <code>refund</code> says how: through the payment provider, or
     * recorded as refunded outside Meteroid; its <code>refund_status</code> follows. An <code>
     * Idempotency-Key</code> is required: a retry never credits twice.
     *
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param issueCreditNote the request body
     * @return the response body
     */
    public CreditNote create(final String idempotencyKey, final IssueCreditNote issueCreditNote) {
        return create(idempotencyKey, issueCreditNote, RequestOptions.none());
    }

    /**
     * Issue a credit note
     *
     * <p>Credits a finalized invoice, by line (<code>lines</code>, each by its id on the invoice)
     * or in full, as the dashboard does: the credit goes back as <code>type</code> says (to the
     * customer's balance, refunded, or the invoice's debt cancelled), its tax reversed as it was
     * charged. Finalized at once unless <code>status: draft</code>. A refund note gives its money
     * back as it is issued when <code>refund</code> says how: through the payment provider, or
     * recorded as refunded outside Meteroid; its <code>refund_status</code> follows. An <code>
     * Idempotency-Key</code> is required: a retry never credits twice.
     *
     * @param idempotencyKey the {@code Idempotency-Key} required parameter
     * @param issueCreditNote the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditNote create(
            final String idempotencyKey,
            final IssueCreditNote issueCreditNote,
            final RequestOptions requestOptions) {
        return exchangeCreate(idempotencyKey, issueCreditNote, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditNote> exchangeCreate(
            final String idempotencyKey,
            final IssueCreditNote issueCreditNote,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idempotencyKey, "Idempotency-Key");
        Objects.requireNonNull(issueCreditNote, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/credit-notes").build();
        Headers.Builder headers = new Headers.Builder();
        headers.set("Idempotency-Key", Utils.serializeQueryParam(idempotencyKey));
        return client.call("POST", url)
                .headers(headers.build())
                .json(issueCreditNote)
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
                .returning(CreditNote.class);
    }

    /**
     * Get a credit note
     *
     * <p>With its lines, rendered as an invoice's.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CreditNote retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a credit note
     *
     * <p>With its lines, rendered as an invoice's.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditNote retrieve(final String id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditNote> exchangeRetrieve(
            final String id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/credit-notes")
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
                .returning(CreditNote.class);
    }

    /**
     * Update a credit note
     *
     * <p>A JSON merge patch of its custom properties.
     *
     * @param id the {@code id} path parameter
     * @param updateCreditNote the request body
     * @return the response body
     */
    public CreditNote update(final String id, final UpdateCreditNote updateCreditNote) {
        return update(id, updateCreditNote, RequestOptions.none());
    }

    /**
     * Update a credit note
     *
     * <p>A JSON merge patch of its custom properties.
     *
     * @param id the {@code id} path parameter
     * @param updateCreditNote the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditNote update(
            final String id,
            final UpdateCreditNote updateCreditNote,
            final RequestOptions requestOptions) {
        return exchangeUpdate(id, updateCreditNote, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditNote> exchangeUpdate(
            final String id,
            final UpdateCreditNote updateCreditNote,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateCreditNote, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/credit-notes")
                        .addPathSegment(Utils.pathSegment("id", id))
                        .build();
        return client.call("PATCH", url)
                .json(updateCreditNote)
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
                .returning(CreditNote.class);
    }

    /**
     * Finalize a draft credit note
     *
     * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says (to
     * the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard issues a
     * draft.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CreditNote finalizeCreditNote(final String id) {
        return finalizeCreditNote(id, CreditNotesFinalizeOptions.none(), RequestOptions.none());
    }

    /**
     * Finalize a draft credit note
     *
     * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says (to
     * the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard issues a
     * draft.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CreditNote finalizeCreditNote(
            final String id, final CreditNotesFinalizeOptions options) {
        return finalizeCreditNote(id, options, RequestOptions.none());
    }

    /**
     * Finalize a draft credit note
     *
     * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says (to
     * the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard issues a
     * draft.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditNote finalizeCreditNote(final String id, final RequestOptions requestOptions) {
        return finalizeCreditNote(id, CreditNotesFinalizeOptions.none(), requestOptions);
    }

    /**
     * Finalize a draft credit note
     *
     * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says (to
     * the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard issues a
     * draft.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditNote finalizeCreditNote(
            final String id,
            final CreditNotesFinalizeOptions options,
            final RequestOptions requestOptions) {
        return exchangeFinalize(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditNote> exchangeFinalize(
            final String id,
            final CreditNotesFinalizeOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/credit-notes")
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
                .returning(CreditNote.class);
    }

    /**
     * Download a credit note's PDF <code>404</code> until it is generated, shortly after the note
     * is finalized: see <code>files.pdf</code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse downloadPdf(final String id) {
        return downloadPdf(id, RequestOptions.none());
    }

    /**
     * Download a credit note's PDF <code>404</code> until it is generated, shortly after the note
     * is finalized: see <code>files.pdf</code>.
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
                        .addPathSegments("api/v2/credit-notes")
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
     * Void a credit note
     *
     * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is taken
     * back and its invoice owes again what the note credited. A <code>credit_note.voided</code>
     * webhook follows. Refused for the note of a voided invoice, and for one whose money was
     * refunded or whose cancelled debt was carried to a later invoice.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public CreditNote voidCreditNote(final String id) {
        return voidCreditNote(id, CreditNotesVoidOptions.none(), RequestOptions.none());
    }

    /**
     * Void a credit note
     *
     * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is taken
     * back and its invoice owes again what the note credited. A <code>credit_note.voided</code>
     * webhook follows. Refused for the note of a voided invoice, and for one whose money was
     * refunded or whose cancelled debt was carried to a later invoice.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CreditNote voidCreditNote(final String id, final CreditNotesVoidOptions options) {
        return voidCreditNote(id, options, RequestOptions.none());
    }

    /**
     * Void a credit note
     *
     * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is taken
     * back and its invoice owes again what the note credited. A <code>credit_note.voided</code>
     * webhook follows. Refused for the note of a voided invoice, and for one whose money was
     * refunded or whose cancelled debt was carried to a later invoice.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditNote voidCreditNote(final String id, final RequestOptions requestOptions) {
        return voidCreditNote(id, CreditNotesVoidOptions.none(), requestOptions);
    }

    /**
     * Void a credit note
     *
     * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is taken
     * back and its invoice owes again what the note credited. A <code>credit_note.voided</code>
     * webhook follows. Refused for the note of a voided invoice, and for one whose money was
     * refunded or whose cancelled debt was carried to a later invoice.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditNote voidCreditNote(
            final String id,
            final CreditNotesVoidOptions options,
            final RequestOptions requestOptions) {
        return exchangeVoid(id, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CreditNote> exchangeVoid(
            final String id,
            final CreditNotesVoidOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/credit-notes")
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
                .returning(CreditNote.class);
    }

    /**
     * Download a credit note's e-invoice
     *
     * <p>The structured e-invoice (EN 16931 XML) issued with it. <code>404</code> when it was not
     * issued as one.
     *
     * @param id the {@code id} path parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse downloadXml(final String id) {
        return downloadXml(id, RequestOptions.none());
    }

    /**
     * Download a credit note's e-invoice
     *
     * <p>The structured e-invoice (EN 16931 XML) issued with it. <code>404</code> when it was not
     * issued as one.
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
                        .addPathSegments("api/v2/credit-notes")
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
         * List credit notes
         *
         * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by
         * cursor, without their lines.
         *
         * @return the status, headers and page
         */
        public ApiResponse<CreditNotesListPage> list() {
            return list(CreditNotesListOptions.none(), RequestOptions.none());
        }

        /**
         * List credit notes
         *
         * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by
         * cursor, without their lines.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<CreditNotesListPage> list(final CreditNotesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List credit notes
         *
         * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by
         * cursor, without their lines.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CreditNotesListPage> list(final RequestOptions requestOptions) {
            return list(CreditNotesListOptions.none(), requestOptions);
        }

        /**
         * List credit notes
         *
         * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by
         * cursor, without their lines.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CreditNotesListPage> list(
                final CreditNotesListOptions options, final RequestOptions requestOptions) {
            ApiResponse<CreditNoteList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Issue a credit note
         *
         * <p>Credits a finalized invoice, by line (<code>lines</code>, each by its id on the
         * invoice) or in full, as the dashboard does: the credit goes back as <code>type</code>
         * says (to the customer's balance, refunded, or the invoice's debt cancelled), its tax
         * reversed as it was charged. Finalized at once unless <code>status: draft</code>. A refund
         * note gives its money back as it is issued when <code>refund</code> says how: through the
         * payment provider, or recorded as refunded outside Meteroid; its <code>refund_status
         * </code> follows. An <code>Idempotency-Key</code> is required: a retry never credits
         * twice.
         *
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param issueCreditNote the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> create(
                final String idempotencyKey, final IssueCreditNote issueCreditNote) {
            return create(idempotencyKey, issueCreditNote, RequestOptions.none());
        }

        /**
         * Issue a credit note
         *
         * <p>Credits a finalized invoice, by line (<code>lines</code>, each by its id on the
         * invoice) or in full, as the dashboard does: the credit goes back as <code>type</code>
         * says (to the customer's balance, refunded, or the invoice's debt cancelled), its tax
         * reversed as it was charged. Finalized at once unless <code>status: draft</code>. A refund
         * note gives its money back as it is issued when <code>refund</code> says how: through the
         * payment provider, or recorded as refunded outside Meteroid; its <code>refund_status
         * </code> follows. An <code>Idempotency-Key</code> is required: a retry never credits
         * twice.
         *
         * @param idempotencyKey the {@code Idempotency-Key} required parameter
         * @param issueCreditNote the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> create(
                final String idempotencyKey,
                final IssueCreditNote issueCreditNote,
                final RequestOptions requestOptions) {
            return CreditNotes.this
                    .exchangeCreate(idempotencyKey, issueCreditNote, requestOptions)
                    .sendRaw();
        }

        /**
         * Get a credit note
         *
         * <p>With its lines, rendered as an invoice's.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a credit note
         *
         * <p>With its lines, rendered as an invoice's.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> retrieve(
                final String id, final RequestOptions requestOptions) {
            return CreditNotes.this.exchangeRetrieve(id, requestOptions).sendRaw();
        }

        /**
         * Update a credit note
         *
         * <p>A JSON merge patch of its custom properties.
         *
         * @param id the {@code id} path parameter
         * @param updateCreditNote the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> update(
                final String id, final UpdateCreditNote updateCreditNote) {
            return update(id, updateCreditNote, RequestOptions.none());
        }

        /**
         * Update a credit note
         *
         * <p>A JSON merge patch of its custom properties.
         *
         * @param id the {@code id} path parameter
         * @param updateCreditNote the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> update(
                final String id,
                final UpdateCreditNote updateCreditNote,
                final RequestOptions requestOptions) {
            return CreditNotes.this.exchangeUpdate(id, updateCreditNote, requestOptions).sendRaw();
        }

        /**
         * Finalize a draft credit note
         *
         * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says
         * (to the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard
         * issues a draft.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> finalizeCreditNote(final String id) {
            return finalizeCreditNote(id, CreditNotesFinalizeOptions.none(), RequestOptions.none());
        }

        /**
         * Finalize a draft credit note
         *
         * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says
         * (to the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard
         * issues a draft.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> finalizeCreditNote(
                final String id, final CreditNotesFinalizeOptions options) {
            return finalizeCreditNote(id, options, RequestOptions.none());
        }

        /**
         * Finalize a draft credit note
         *
         * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says
         * (to the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard
         * issues a draft.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> finalizeCreditNote(
                final String id, final RequestOptions requestOptions) {
            return finalizeCreditNote(id, CreditNotesFinalizeOptions.none(), requestOptions);
        }

        /**
         * Finalize a draft credit note
         *
         * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says
         * (to the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard
         * issues a draft.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> finalizeCreditNote(
                final String id,
                final CreditNotesFinalizeOptions options,
                final RequestOptions requestOptions) {
            return CreditNotes.this.exchangeFinalize(id, options, requestOptions).sendRaw();
        }

        /**
         * Download a credit note's PDF <code>404</code> until it is generated, shortly after the
         * note is finalized: see <code>files.pdf</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> downloadPdf(final String id) {
            return downloadPdf(id, RequestOptions.none());
        }

        /**
         * Download a credit note's PDF <code>404</code> until it is generated, shortly after the
         * note is finalized: see <code>files.pdf</code>.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> downloadPdf(
                final String id, final RequestOptions requestOptions) {
            return CreditNotes.this.exchangeDownloadPdf(id, requestOptions).sendRaw();
        }

        /**
         * Void a credit note
         *
         * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is
         * taken back and its invoice owes again what the note credited. A <code>credit_note.voided
         * </code> webhook follows. Refused for the note of a voided invoice, and for one whose
         * money was refunded or whose cancelled debt was carried to a later invoice.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> voidCreditNote(final String id) {
            return voidCreditNote(id, CreditNotesVoidOptions.none(), RequestOptions.none());
        }

        /**
         * Void a credit note
         *
         * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is
         * taken back and its invoice owes again what the note credited. A <code>credit_note.voided
         * </code> webhook follows. Refused for the note of a voided invoice, and for one whose
         * money was refunded or whose cancelled debt was carried to a later invoice.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> voidCreditNote(
                final String id, final CreditNotesVoidOptions options) {
            return voidCreditNote(id, options, RequestOptions.none());
        }

        /**
         * Void a credit note
         *
         * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is
         * taken back and its invoice owes again what the note credited. A <code>credit_note.voided
         * </code> webhook follows. Refused for the note of a voided invoice, and for one whose
         * money was refunded or whose cancelled debt was carried to a later invoice.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> voidCreditNote(
                final String id, final RequestOptions requestOptions) {
            return voidCreditNote(id, CreditNotesVoidOptions.none(), requestOptions);
        }

        /**
         * Void a credit note
         *
         * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is
         * taken back and its invoice owes again what the note credited. A <code>credit_note.voided
         * </code> webhook follows. Refused for the note of a voided invoice, and for one whose
         * money was refunded or whose cancelled debt was carried to a later invoice.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditNote> voidCreditNote(
                final String id,
                final CreditNotesVoidOptions options,
                final RequestOptions requestOptions) {
            return CreditNotes.this.exchangeVoid(id, options, requestOptions).sendRaw();
        }

        /**
         * Download a credit note's e-invoice
         *
         * <p>The structured e-invoice (EN 16931 XML) issued with it. <code>404</code> when it was
         * not issued as one.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> downloadXml(final String id) {
            return downloadXml(id, RequestOptions.none());
        }

        /**
         * Download a credit note's e-invoice
         *
         * <p>The structured e-invoice (EN 16931 XML) issued with it. <code>404</code> when it was
         * not issued as one.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> downloadXml(
                final String id, final RequestOptions requestOptions) {
            return CreditNotes.this.exchangeDownloadXml(id, requestOptions).sendRaw();
        }
    }
}
