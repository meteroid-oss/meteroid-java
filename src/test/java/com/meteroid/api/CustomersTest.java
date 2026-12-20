// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CustomersTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"customer_id_39\",\"invoicing\":{\"emails\":[\"sample\"],\"entity\":\"invoicing_entity_id_40\",\"preferred_locales\":[\"sample\"]},\"name\":\"sample\",\"tax\":{\"custom_rates\":[{\"name\":\"sample\",\"rate\":\"-0.000123\",\"tax_code\":\"sample\"}],\"status\":\"reverse_charge\"},\"type\":\"individual\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.customers().list();
        assertEquals(List.of("GET /api/v2/customers"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"customer_id_1\",\"invoicing\":{\"emails\":[\"sample\"],\"entity\":\"invoicing_entity_id_44\",\"preferred_locales\":[\"sample\"]},\"name\":\"sample\",\"tax\":{\"custom_rates\":[{\"name\":\"sample\",\"rate\":\"12345.6789\",\"tax_code\":\"sample\"}],\"status\":\"exempt\"},\"type\":\"company\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .customers()
                .create(PerseidMock.decode(com.meteroid.models.CreateCustomer.class, "{}"));
        assertEquals(List.of("POST /api/v2/customers"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"customer_id_1\",\"invoicing\":{\"emails\":[\"sample\"],\"entity\":\"invoicing_entity_id_44\",\"preferred_locales\":[\"sample\"]},\"name\":\"sample\",\"tax\":{\"custom_rates\":[{\"name\":\"sample\",\"rate\":\"12345.6789\",\"tax_code\":\"sample\"}],\"status\":\"exempt\"},\"type\":\"company\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.customers().retrieve("id_or_external_id");
        assertEquals(List.of("GET /api/v2/customers/id_or_external_id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"customer_id_1\",\"invoicing\":{\"emails\":[\"sample\"],\"entity\":\"invoicing_entity_id_44\",\"preferred_locales\":[\"sample\"]},\"name\":\"sample\",\"tax\":{\"custom_rates\":[{\"name\":\"sample\",\"rate\":\"12345.6789\",\"tax_code\":\"sample\"}],\"status\":\"exempt\"},\"type\":\"company\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .customers()
                .update(
                        "id_or_external_id",
                        PerseidMock.decode(com.meteroid.models.UpdateCustomer.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/customers/id_or_external_id"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"customer_id_1\",\"invoicing\":{\"emails\":[\"sample\"],\"entity\":\"invoicing_entity_id_44\",\"preferred_locales\":[\"sample\"]},\"name\":\"sample\",\"tax\":{\"custom_rates\":[{\"name\":\"sample\",\"rate\":\"12345.6789\",\"tax_code\":\"sample\"}],\"status\":\"exempt\"},\"type\":\"company\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.customers().archive("id_or_external_id");
        assertEquals(List.of("POST /api/v2/customers/id_or_external_id/archive"), mock.requests);
    }

    @Test
    void listPaymentMethodOptions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"available\":false,\"type\":\"direct_debit\"}]}");
        mock.client.customers().listPaymentMethodOptions("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/payment-method-options"),
                mock.requests);
    }

    @Test
    void createPaymentMethodSetup() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"type\":\"direct_debit\",\"url\":\"sample\"}");
        mock.client
                .customers()
                .createPaymentMethodSetup(
                        "id_or_external_id",
                        PerseidMock.decode(
                                com.meteroid.models.PaymentMethodSetupInput.class,
                                "{\"return_url\":\"sample\",\"type\":\"card\"}"));
        assertEquals(
                List.of("POST /api/v2/customers/id_or_external_id/payment-method-setups"),
                mock.requests);
    }

    @Test
    void createPortalToken() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_url\":\"sample\",\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"token\":\"sample\",\"url\":\"sample\"}");
        mock.client
                .customers()
                .createPortalToken(
                        "id_or_external_id",
                        PerseidMock.decode(com.meteroid.models.CreatePortalToken.class, "{}"));
        assertEquals(
                List.of("POST /api/v2/customers/id_or_external_id/portal-token"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"customer_id_1\",\"invoicing\":{\"emails\":[\"sample\"],\"entity\":\"invoicing_entity_id_44\",\"preferred_locales\":[\"sample\"]},\"name\":\"sample\",\"tax\":{\"custom_rates\":[{\"name\":\"sample\",\"rate\":\"12345.6789\",\"tax_code\":\"sample\"}],\"status\":\"exempt\"},\"type\":\"company\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.customers().unarchive("id_or_external_id");
        assertEquals(List.of("POST /api/v2/customers/id_or_external_id/unarchive"), mock.requests);
    }
}
