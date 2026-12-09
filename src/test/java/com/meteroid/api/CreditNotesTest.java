// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CreditNotesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"credited\":-9007199254740993,\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_40\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_92\",\"name\":\"sample\"},\"debt_cancelled\":9007199254740993,\"files\":{\"pdf\":false,\"xml\":true},\"id\":\"credit_note_id_39\",\"invoice\":{\"id\":\"invoice_id_37\",\"number\":\"sample\"},\"number\":\"sample\",\"origin\":\"plan_change\",\"refunded\":-9007199254740993,\"status\":\"finalized\",\"subtotal\":-9007199254740993,\"tax\":-9007199254740993,\"taxes\":[{\"amount\":-9007199254740993,\"name\":\"sample\",\"rate\":\"-0.000123\",\"taxable_amount\":9007199254740993}],\"total\":-9007199254740993,\"type\":\"debt_cancellation\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.creditNotes().list();
        assertEquals(List.of("GET /api/v2/credit-notes"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"credited\":9007199254740993,\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_29\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_2\",\"name\":\"sample\"},\"debt_cancelled\":-9007199254740993,\"files\":{\"pdf\":false,\"xml\":false},\"id\":\"credit_note_id_1\",\"invoice\":{\"id\":\"invoice_id_23\",\"number\":\"sample\"},\"number\":\"sample\",\"origin\":\"cancellation\",\"refunded\":9007199254740993,\"status\":\"finalized\",\"subtotal\":-9007199254740993,\"tax\":9007199254740993,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":-9007199254740993,\"type\":\"debt_cancellation\"}");
        mock.client.creditNotes().retrieve("id");
        assertEquals(List.of("GET /api/v2/credit-notes/id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"credited\":9007199254740993,\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_29\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_2\",\"name\":\"sample\"},\"debt_cancelled\":-9007199254740993,\"files\":{\"pdf\":false,\"xml\":false},\"id\":\"credit_note_id_1\",\"invoice\":{\"id\":\"invoice_id_23\",\"number\":\"sample\"},\"number\":\"sample\",\"origin\":\"cancellation\",\"refunded\":9007199254740993,\"status\":\"finalized\",\"subtotal\":-9007199254740993,\"tax\":9007199254740993,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":-9007199254740993,\"type\":\"debt_cancellation\"}");
        mock.client
                .creditNotes()
                .update("id", PerseidMock.decode(com.meteroid.models.UpdateCreditNote.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/credit-notes/id"), mock.requests);
    }

    @Test
    void finalizeCreditNote() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"credited\":9007199254740993,\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_29\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_2\",\"name\":\"sample\"},\"debt_cancelled\":-9007199254740993,\"files\":{\"pdf\":false,\"xml\":false},\"id\":\"credit_note_id_1\",\"invoice\":{\"id\":\"invoice_id_23\",\"number\":\"sample\"},\"number\":\"sample\",\"origin\":\"cancellation\",\"refunded\":9007199254740993,\"status\":\"finalized\",\"subtotal\":-9007199254740993,\"tax\":9007199254740993,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":-9007199254740993,\"type\":\"debt_cancellation\"}");
        mock.client.creditNotes().finalizeCreditNote("id");
        assertEquals(List.of("POST /api/v2/credit-notes/id/finalize"), mock.requests);
    }

    @Test
    void downloadPdf() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        assertEquals(
                "sample",
                new String(
                        mock.client.creditNotes().downloadPdf("id").bytes(),
                        java.nio.charset.StandardCharsets.UTF_8));
        assertEquals(List.of("GET /api/v2/credit-notes/id/pdf"), mock.requests);
    }

    @Test
    void voidCreditNote() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"credited\":9007199254740993,\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_29\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_2\",\"name\":\"sample\"},\"debt_cancelled\":-9007199254740993,\"files\":{\"pdf\":false,\"xml\":false},\"id\":\"credit_note_id_1\",\"invoice\":{\"id\":\"invoice_id_23\",\"number\":\"sample\"},\"number\":\"sample\",\"origin\":\"cancellation\",\"refunded\":9007199254740993,\"status\":\"finalized\",\"subtotal\":-9007199254740993,\"tax\":9007199254740993,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":-9007199254740993,\"type\":\"debt_cancellation\"}");
        mock.client.creditNotes().voidCreditNote("id");
        assertEquals(List.of("POST /api/v2/credit-notes/id/void"), mock.requests);
    }

    @Test
    void downloadXml() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        assertEquals(
                "sample",
                new String(
                        mock.client.creditNotes().downloadXml("id").bytes(),
                        java.nio.charset.StandardCharsets.UTF_8));
        assertEquals(List.of("GET /api/v2/credit-notes/id/xml"), mock.requests);
    }
}
