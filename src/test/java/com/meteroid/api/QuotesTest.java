// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class QuotesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"activation\":\"manual\",\"approval\":\"approved\",\"create_subscription_on_acceptance\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_8\",\"name\":\"sample\"},\"customer_actions\":{},\"id\":\"quote_id_3\",\"invoicing\":{\"auto_finalize\":false,\"charge_automatically\":false,\"net_terms\":2147483647},\"number\":\"sample\",\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_67\"},\"sections\":[{\"body\":\"sample\",\"title\":\"sample\"}],\"signers\":{},\"status\":\"pending\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.quotes().list();
        assertEquals(List.of("GET /api/v2/quotes"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"activation\":\"on_start\",\"approval\":\"not_required\",\"create_subscription_on_acceptance\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_actions\":{},\"id\":\"quote_id_79\",\"invoicing\":{\"auto_finalize\":true,\"charge_automatically\":true,\"net_terms\":2147483647},\"number\":\"sample\",\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_57\"},\"sections\":[{\"body\":\"sample\",\"title\":\"sample\"}],\"signers\":{},\"status\":\"cancelled\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .quotes()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateQuote.class,
                                "{\"customer\":\"sample\",\"plan\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/quotes"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"activation\":\"on_start\",\"approval\":\"not_required\",\"create_subscription_on_acceptance\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_actions\":{},\"id\":\"quote_id_79\",\"invoicing\":{\"auto_finalize\":true,\"charge_automatically\":true,\"net_terms\":2147483647},\"number\":\"sample\",\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_57\"},\"sections\":[{\"body\":\"sample\",\"title\":\"sample\"}],\"signers\":{},\"status\":\"cancelled\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.quotes().retrieve("id");
        assertEquals(List.of("GET /api/v2/quotes/id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"activation\":\"on_start\",\"approval\":\"not_required\",\"create_subscription_on_acceptance\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_actions\":{},\"id\":\"quote_id_79\",\"invoicing\":{\"auto_finalize\":true,\"charge_automatically\":true,\"net_terms\":2147483647},\"number\":\"sample\",\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_57\"},\"sections\":[{\"body\":\"sample\",\"title\":\"sample\"}],\"signers\":{},\"status\":\"cancelled\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .quotes()
                .update(
                        "id",
                        PerseidMock.decode(
                                com.meteroid.models.CreateQuote.class,
                                "{\"customer\":\"sample\",\"plan\":\"sample\"}"));
        assertEquals(List.of("PUT /api/v2/quotes/id"), mock.requests);
    }

    @Test
    void accept() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"activation\":\"on_start\",\"approval\":\"not_required\",\"create_subscription_on_acceptance\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_actions\":{},\"id\":\"quote_id_79\",\"invoicing\":{\"auto_finalize\":true,\"charge_automatically\":true,\"net_terms\":2147483647},\"number\":\"sample\",\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_57\"},\"sections\":[{\"body\":\"sample\",\"title\":\"sample\"}],\"signers\":{},\"status\":\"cancelled\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .quotes()
                .accept(
                        "id",
                        PerseidMock.decode(
                                com.meteroid.models.AcceptQuote.class,
                                "{\"email\":\"alice@example.com\",\"name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/quotes/id/accept"), mock.requests);
    }

    @Test
    void cancel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"activation\":\"on_start\",\"approval\":\"not_required\",\"create_subscription_on_acceptance\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_actions\":{},\"id\":\"quote_id_79\",\"invoicing\":{\"auto_finalize\":true,\"charge_automatically\":true,\"net_terms\":2147483647},\"number\":\"sample\",\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_57\"},\"sections\":[{\"body\":\"sample\",\"title\":\"sample\"}],\"signers\":{},\"status\":\"cancelled\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .quotes()
                .cancel("id", PerseidMock.decode(com.meteroid.models.CancelQuote.class, "{}"));
        assertEquals(List.of("POST /api/v2/quotes/id/cancel"), mock.requests);
    }

    @Test
    void convert() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"activation\":\"on_start\",\"approval\":\"not_required\",\"create_subscription_on_acceptance\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_actions\":{},\"id\":\"quote_id_79\",\"invoicing\":{\"auto_finalize\":true,\"charge_automatically\":true,\"net_terms\":2147483647},\"number\":\"sample\",\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_57\"},\"sections\":[{\"body\":\"sample\",\"title\":\"sample\"}],\"signers\":{},\"status\":\"cancelled\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.quotes().convert("id");
        assertEquals(List.of("POST /api/v2/quotes/id/convert"), mock.requests);
    }

    @Test
    void duplicate() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"activation\":\"on_start\",\"approval\":\"not_required\",\"create_subscription_on_acceptance\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_88\",\"name\":\"sample\"},\"customer_actions\":{},\"id\":\"quote_id_79\",\"invoicing\":{\"auto_finalize\":true,\"charge_automatically\":true,\"net_terms\":2147483647},\"number\":\"sample\",\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_57\"},\"sections\":[{\"body\":\"sample\",\"title\":\"sample\"}],\"signers\":{},\"status\":\"cancelled\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .quotes()
                .duplicate(
                        "id", PerseidMock.decode(com.meteroid.models.DuplicateQuote.class, "{}"));
        assertEquals(List.of("POST /api/v2/quotes/id/duplicate"), mock.requests);
    }

    @Test
    void send() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"quote\":{\"activation\":\"manual\",\"approval\":\"approved\",\"create_subscription_on_acceptance\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"customer\":{\"id\":\"customer_id_8\",\"name\":\"sample\"},\"customer_actions\":{},\"id\":\"quote_id_3\",\"invoicing\":{\"auto_finalize\":false,\"charge_automatically\":false,\"net_terms\":2147483647},\"number\":\"sample\",\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_67\"},\"sections\":[{\"body\":\"sample\",\"title\":\"sample\"}],\"signers\":{},\"status\":\"pending\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"},\"signing_links\":[{\"email\":\"alice@example.com\",\"name\":\"sample\",\"role\":\"countersigner\",\"url\":\"sample\"}]}");
        mock.client
                .quotes()
                .send("id", PerseidMock.decode(com.meteroid.models.SendQuote.class, "{}"));
        assertEquals(List.of("POST /api/v2/quotes/id/send"), mock.requests);
    }
}
