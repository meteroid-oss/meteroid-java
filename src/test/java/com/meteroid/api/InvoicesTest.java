// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class InvoicesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"amount_due\":-9007199254740993,\"amount_paid\":-9007199254740993,\"applied_credits\":9007199254740993,\"auto_collection\":true,\"carried_balance\":-9007199254740993,\"coupons\":[{\"amount\":-9007199254740993,\"name\":\"sample\"}],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_8\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_83\",\"name\":\"sample\"},\"discount\":9007199254740993,\"files\":{\"pdf\":false,\"xml\":false},\"id\":\"invoice_id_67\",\"invoice_date\":\"1999-12-31\",\"net_terms\":2147483647,\"payment_status\":\"paid\",\"period_start\":\"2024-02-29\",\"promotional_credits\":9007199254740993,\"status\":\"uncollectible\",\"subtotal\":9007199254740993,\"tax\":-9007199254740993,\"tax_inclusive\":true,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"-0.000123\",\"taxable_amount\":9007199254740993}],\"total\":-9007199254740993,\"type\":\"one_off\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.invoices().list();
        assertEquals(List.of("GET /api/v2/invoices"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"amount_due\":-9007199254740993,\"amount_paid\":9007199254740993,\"applied_credits\":-9007199254740993,\"auto_collection\":true,\"carried_balance\":-9007199254740993,\"coupons\":[{\"amount\":-9007199254740993,\"name\":\"sample\"}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_31\",\"name\":\"sample\"},\"discount\":-9007199254740993,\"files\":{\"pdf\":true,\"xml\":true},\"id\":\"invoice_id_81\",\"invoice_date\":\"2024-02-29\",\"net_terms\":123456789,\"payment_status\":\"carried\",\"period_start\":\"1999-12-31\",\"promotional_credits\":-9007199254740993,\"status\":\"finalized\",\"subtotal\":9007199254740993,\"tax\":9007199254740993,\"tax_inclusive\":true,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":9007199254740993,\"type\":\"final\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.invoices().retrieve("id");
        assertEquals(List.of("GET /api/v2/invoices/id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"amount_due\":-9007199254740993,\"amount_paid\":9007199254740993,\"applied_credits\":-9007199254740993,\"auto_collection\":true,\"carried_balance\":-9007199254740993,\"coupons\":[{\"amount\":-9007199254740993,\"name\":\"sample\"}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_31\",\"name\":\"sample\"},\"discount\":-9007199254740993,\"files\":{\"pdf\":true,\"xml\":true},\"id\":\"invoice_id_81\",\"invoice_date\":\"2024-02-29\",\"net_terms\":123456789,\"payment_status\":\"carried\",\"period_start\":\"1999-12-31\",\"promotional_credits\":-9007199254740993,\"status\":\"finalized\",\"subtotal\":9007199254740993,\"tax\":9007199254740993,\"tax_inclusive\":true,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":9007199254740993,\"type\":\"final\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .invoices()
                .update("id", PerseidMock.decode(com.meteroid.models.UpdateInvoice.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/invoices/id"), mock.requests);
    }

    @Test
    void finalizeInvoice() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"amount_due\":-9007199254740993,\"amount_paid\":9007199254740993,\"applied_credits\":-9007199254740993,\"auto_collection\":true,\"carried_balance\":-9007199254740993,\"coupons\":[{\"amount\":-9007199254740993,\"name\":\"sample\"}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_31\",\"name\":\"sample\"},\"discount\":-9007199254740993,\"files\":{\"pdf\":true,\"xml\":true},\"id\":\"invoice_id_81\",\"invoice_date\":\"2024-02-29\",\"net_terms\":123456789,\"payment_status\":\"carried\",\"period_start\":\"1999-12-31\",\"promotional_credits\":-9007199254740993,\"status\":\"finalized\",\"subtotal\":9007199254740993,\"tax\":9007199254740993,\"tax_inclusive\":true,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":9007199254740993,\"type\":\"final\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.invoices().finalizeInvoice("id");
        assertEquals(List.of("POST /api/v2/invoices/id/finalize"), mock.requests);
    }

    @Test
    void markPaid() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"amount_due\":-9007199254740993,\"amount_paid\":9007199254740993,\"applied_credits\":-9007199254740993,\"auto_collection\":true,\"carried_balance\":-9007199254740993,\"coupons\":[{\"amount\":-9007199254740993,\"name\":\"sample\"}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_31\",\"name\":\"sample\"},\"discount\":-9007199254740993,\"files\":{\"pdf\":true,\"xml\":true},\"id\":\"invoice_id_81\",\"invoice_date\":\"2024-02-29\",\"net_terms\":123456789,\"payment_status\":\"carried\",\"period_start\":\"1999-12-31\",\"promotional_credits\":-9007199254740993,\"status\":\"finalized\",\"subtotal\":9007199254740993,\"tax\":9007199254740993,\"tax_inclusive\":true,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":9007199254740993,\"type\":\"final\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .invoices()
                .markPaid("id", PerseidMock.decode(com.meteroid.models.MarkPaid.class, "{}"));
        assertEquals(List.of("POST /api/v2/invoices/id/mark-paid"), mock.requests);
    }

    @Test
    void markUncollectible() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"amount_due\":-9007199254740993,\"amount_paid\":9007199254740993,\"applied_credits\":-9007199254740993,\"auto_collection\":true,\"carried_balance\":-9007199254740993,\"coupons\":[{\"amount\":-9007199254740993,\"name\":\"sample\"}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_31\",\"name\":\"sample\"},\"discount\":-9007199254740993,\"files\":{\"pdf\":true,\"xml\":true},\"id\":\"invoice_id_81\",\"invoice_date\":\"2024-02-29\",\"net_terms\":123456789,\"payment_status\":\"carried\",\"period_start\":\"1999-12-31\",\"promotional_credits\":-9007199254740993,\"status\":\"finalized\",\"subtotal\":9007199254740993,\"tax\":9007199254740993,\"tax_inclusive\":true,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":9007199254740993,\"type\":\"final\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.invoices().markUncollectible("id");
        assertEquals(List.of("POST /api/v2/invoices/id/mark-uncollectible"), mock.requests);
    }

    @Test
    void createPaymentLink() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"url\":\"sample\"}");
        mock.client.invoices().createPaymentLink("id");
        assertEquals(List.of("POST /api/v2/invoices/id/payment-link"), mock.requests);
    }

    @Test
    void downloadPdf() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        assertEquals(
                "sample",
                new String(
                        mock.client.invoices().downloadPdf("id").bytes(),
                        java.nio.charset.StandardCharsets.UTF_8));
        assertEquals(List.of("GET /api/v2/invoices/id/pdf"), mock.requests);
    }

    @Test
    void refresh() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"amount_due\":-9007199254740993,\"amount_paid\":9007199254740993,\"applied_credits\":-9007199254740993,\"auto_collection\":true,\"carried_balance\":-9007199254740993,\"coupons\":[{\"amount\":-9007199254740993,\"name\":\"sample\"}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_31\",\"name\":\"sample\"},\"discount\":-9007199254740993,\"files\":{\"pdf\":true,\"xml\":true},\"id\":\"invoice_id_81\",\"invoice_date\":\"2024-02-29\",\"net_terms\":123456789,\"payment_status\":\"carried\",\"period_start\":\"1999-12-31\",\"promotional_credits\":-9007199254740993,\"status\":\"finalized\",\"subtotal\":9007199254740993,\"tax\":9007199254740993,\"tax_inclusive\":true,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":9007199254740993,\"type\":\"final\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.invoices().refresh("id");
        assertEquals(List.of("POST /api/v2/invoices/id/refresh"), mock.requests);
    }

    @Test
    void voidInvoice() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"amount_due\":-9007199254740993,\"amount_paid\":9007199254740993,\"applied_credits\":-9007199254740993,\"auto_collection\":true,\"carried_balance\":-9007199254740993,\"coupons\":[{\"amount\":-9007199254740993,\"name\":\"sample\"}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_details\":{\"id\":\"customer_id_31\",\"name\":\"sample\"},\"discount\":-9007199254740993,\"files\":{\"pdf\":true,\"xml\":true},\"id\":\"invoice_id_81\",\"invoice_date\":\"2024-02-29\",\"net_terms\":123456789,\"payment_status\":\"carried\",\"period_start\":\"1999-12-31\",\"promotional_credits\":-9007199254740993,\"status\":\"finalized\",\"subtotal\":9007199254740993,\"tax\":9007199254740993,\"tax_inclusive\":true,\"taxes\":[{\"amount\":9007199254740993,\"name\":\"sample\",\"rate\":\"12345.6789\",\"taxable_amount\":9007199254740993}],\"total\":9007199254740993,\"type\":\"final\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.invoices().voidInvoice("id");
        assertEquals(List.of("POST /api/v2/invoices/id/void"), mock.requests);
    }

    @Test
    void downloadXml() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        assertEquals(
                "sample",
                new String(
                        mock.client.invoices().downloadXml("id").bytes(),
                        java.nio.charset.StandardCharsets.UTF_8));
        assertEquals(List.of("GET /api/v2/invoices/id/xml"), mock.requests);
    }
}
