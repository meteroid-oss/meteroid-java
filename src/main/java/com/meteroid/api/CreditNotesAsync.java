// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.models.CreditNote;
import com.meteroid.models.CreditNoteList;
import com.meteroid.models.IssueCreditNote;
import com.meteroid.models.UpdateCreditNote;
import com.meteroid.streaming.BinaryResponse;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code credit_notes} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CreditNotesAsync {
    private final CreditNotes sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CreditNotesAsync(CreditNotes sync) {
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
     * List credit notes
     *
     * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by cursor,
     * without their lines.
     *
     * @return the page, once received
     */
    public CompletableFuture<CreditNotesListAsyncPage> list() {
        return list(CreditNotesListOptions.none(), RequestOptions.none());
    }

    /**
     * List credit notes
     *
     * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by cursor,
     * without their lines.
     *
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<CreditNotesListAsyncPage> list(final CreditNotesListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List credit notes
     *
     * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by cursor,
     * without their lines.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<CreditNotesListAsyncPage> list(final RequestOptions requestOptions) {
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
     * @return the page, once received
     */
    public CompletableFuture<CreditNotesListAsyncPage> list(
            final CreditNotesListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeList(options, requestOptions)
                .sendAsync()
                .thenApply(response -> pageOfList(response, options, requestOptions));
    }

    private CreditNotesListAsyncPage pageOfList(
            CreditNoteList response,
            final CreditNotesListOptions options,
            final RequestOptions requestOptions) {
        List<CreditNote> items = CreditNotes.itemsOfList(response);
        String next = CreditNotes.nextOfList(response, items, options.after().orElse(null));
        return new CreditNotesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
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
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> create(
            final String idempotencyKey, final IssueCreditNote issueCreditNote) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> create(
            final String idempotencyKey,
            final IssueCreditNote issueCreditNote,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(idempotencyKey, issueCreditNote, requestOptions).sendAsync();
    }

    /**
     * Get a credit note
     *
     * <p>With its lines, rendered as an invoice's.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> retrieve(final String id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * Get a credit note
     *
     * <p>With its lines, rendered as an invoice's.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> retrieve(
            final String id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * Update a credit note
     *
     * <p>A JSON merge patch of its custom properties.
     *
     * @param id the {@code id} path parameter
     * @param updateCreditNote the request body
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> update(
            final String id,
            final UpdateCreditNote updateCreditNote,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, updateCreditNote, requestOptions).sendAsync();
    }

    /**
     * Finalize a draft credit note
     *
     * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says (to
     * the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard issues a
     * draft.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> finalizeCreditNote(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> finalizeCreditNote(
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
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> finalizeCreditNote(
            final String id, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> finalizeCreditNote(
            final String id,
            final CreditNotesFinalizeOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeFinalize(id, options, requestOptions).sendAsync();
    }

    /**
     * Download a credit note's PDF <code>404</code> until it is generated, shortly after the note
     * is finalized: see <code>files.pdf</code>.
     *
     * @param id the {@code id} path parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> downloadPdf(final String id) {
        return downloadPdf(id, RequestOptions.none());
    }

    /**
     * Download a credit note's PDF <code>404</code> until it is generated, shortly after the note
     * is finalized: see <code>files.pdf</code>.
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
     * Void a credit note
     *
     * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is taken
     * back and its invoice owes again what the note credited. A <code>credit_note.voided</code>
     * webhook follows. Refused for the note of a voided invoice, and for one whose money was
     * refunded or whose cancelled debt was carried to a later invoice.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> voidCreditNote(final String id) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> voidCreditNote(
            final String id, final CreditNotesVoidOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> voidCreditNote(
            final String id, final RequestOptions requestOptions) {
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
     * @return the response body, once received
     */
    public CompletableFuture<CreditNote> voidCreditNote(
            final String id,
            final CreditNotesVoidOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeVoid(id, options, requestOptions).sendAsync();
    }

    /**
     * Download a credit note's e-invoice
     *
     * <p>The structured e-invoice (EN 16931 XML) issued with it. <code>404</code> when it was not
     * issued as one.
     *
     * @param id the {@code id} path parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> downloadXml(final String id) {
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
         * List credit notes
         *
         * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by
         * cursor, without their lines.
         *
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditNotesListAsyncPage>> list() {
            return list(CreditNotesListOptions.none(), RequestOptions.none());
        }

        /**
         * List credit notes
         *
         * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by
         * cursor, without their lines.
         *
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditNotesListAsyncPage>> list(
                final CreditNotesListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List credit notes
         *
         * <p>The tenant's credit notes, newest first unless <code>order=asc</code>, paged by
         * cursor, without their lines.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditNotesListAsyncPage>> list(
                final RequestOptions requestOptions) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<CreditNotesListAsyncPage>> list(
                final CreditNotesListOptions options, final RequestOptions requestOptions) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> create(
                final String idempotencyKey,
                final IssueCreditNote issueCreditNote,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(idempotencyKey, issueCreditNote, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get a credit note
         *
         * <p>With its lines, rendered as an invoice's.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> retrieve(final String id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * Get a credit note
         *
         * <p>With its lines, rendered as an invoice's.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> retrieve(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * Update a credit note
         *
         * <p>A JSON merge patch of its custom properties.
         *
         * @param id the {@code id} path parameter
         * @param updateCreditNote the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> update(
                final String id,
                final UpdateCreditNote updateCreditNote,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, updateCreditNote, requestOptions).sendRawAsync();
        }

        /**
         * Finalize a draft credit note
         *
         * <p>Issues it now: numbered and dated, its credit applied as its <code>type</code> says
         * (to the customer's balance, refunded, or the invoice's debt cancelled), as the dashboard
         * issues a draft.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> finalizeCreditNote(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> finalizeCreditNote(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> finalizeCreditNote(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> finalizeCreditNote(
                final String id,
                final CreditNotesFinalizeOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeFinalize(id, options, requestOptions).sendRawAsync();
        }

        /**
         * Download a credit note's PDF <code>404</code> until it is generated, shortly after the
         * note is finalized: see <code>files.pdf</code>.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> downloadPdf(final String id) {
            return downloadPdf(id, RequestOptions.none());
        }

        /**
         * Download a credit note's PDF <code>404</code> until it is generated, shortly after the
         * note is finalized: see <code>files.pdf</code>.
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
         * Void a credit note
         *
         * <p>Cancels a finalized credit note: the credit it returned to the customer's balance is
         * taken back and its invoice owes again what the note credited. A <code>credit_note.voided
         * </code> webhook follows. Refused for the note of a voided invoice, and for one whose
         * money was refunded or whose cancelled debt was carried to a later invoice.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> voidCreditNote(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> voidCreditNote(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> voidCreditNote(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditNote>> voidCreditNote(
                final String id,
                final CreditNotesVoidOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeVoid(id, options, requestOptions).sendRawAsync();
        }

        /**
         * Download a credit note's e-invoice
         *
         * <p>The structured e-invoice (EN 16931 XML) issued with it. <code>404</code> when it was
         * not issued as one.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> downloadXml(final String id) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> downloadXml(
                final String id, final RequestOptions requestOptions) {
            return sync.exchangeDownloadXml(id, requestOptions).sendRawAsync();
        }
    }
}
