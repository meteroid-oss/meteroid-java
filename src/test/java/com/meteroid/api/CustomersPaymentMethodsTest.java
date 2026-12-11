// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CustomersPaymentMethodsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"default\":true,\"id\":\"customer_payment_method_id_67\",\"label\":\"sample\",\"type\":\"card\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.customers().paymentMethods().list("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/payment-methods"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"default\":true,\"id\":\"customer_payment_method_id_47\",\"label\":\"sample\",\"type\":\"other\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.customers().paymentMethods().retrieve("id_or_external_id", "id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/payment-methods/id"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.customers().paymentMethods().delete("id_or_external_id", "id");
        assertEquals(
                List.of("DELETE /api/v2/customers/id_or_external_id/payment-methods/id"),
                mock.requests);
    }
}
