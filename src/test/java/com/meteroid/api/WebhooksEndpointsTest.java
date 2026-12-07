// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class WebhooksEndpointsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"consecutive_failures\":2147483647,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disabled\":true,\"event_types\":[\"plan.published\"],\"headers\":[{\"name\":\"sample\",\"sensitive\":true,\"set\":true}],\"id\":\"webhook_endpoint_id_39\",\"max_in_flight\":-2147483648,\"needs_setup\":false,\"url\":\"sample\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.webhooks().endpoints().list();
        assertEquals(List.of("GET /api/v2/webhooks/endpoints"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"consecutive_failures\":2147483647,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disabled\":true,\"event_types\":[\"plan.published\"],\"headers\":[{\"name\":\"sample\",\"sensitive\":true,\"set\":true}],\"id\":\"webhook_endpoint_id_39\",\"max_in_flight\":-2147483648,\"needs_setup\":false,\"url\":\"sample\",\"secret\":\"sample\"}");
        mock.client
                .webhooks()
                .endpoints()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateWebhookEndpoint.class,
                                "{\"url\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/webhooks/endpoints"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"consecutive_failures\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disabled\":false,\"event_types\":[\"wallet.auto_top_up_cap_reached\"],\"headers\":[{\"name\":\"sample\",\"sensitive\":false,\"set\":false}],\"id\":\"webhook_endpoint_id_1\",\"max_in_flight\":-2147483648,\"needs_setup\":false,\"url\":\"sample\"}");
        mock.client.webhooks().endpoints().retrieve("id");
        assertEquals(List.of("GET /api/v2/webhooks/endpoints/id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"consecutive_failures\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disabled\":false,\"event_types\":[\"wallet.auto_top_up_cap_reached\"],\"headers\":[{\"name\":\"sample\",\"sensitive\":false,\"set\":false}],\"id\":\"webhook_endpoint_id_1\",\"max_in_flight\":-2147483648,\"needs_setup\":false,\"url\":\"sample\"}");
        mock.client
                .webhooks()
                .endpoints()
                .update(
                        "id",
                        PerseidMock.decode(com.meteroid.models.UpdateWebhookEndpoint.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/webhooks/endpoints/id"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"consecutive_failures\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disabled\":false,\"event_types\":[\"wallet.auto_top_up_cap_reached\"],\"headers\":[{\"name\":\"sample\",\"sensitive\":false,\"set\":false}],\"id\":\"webhook_endpoint_id_1\",\"max_in_flight\":-2147483648,\"needs_setup\":false,\"url\":\"sample\"}");
        mock.client.webhooks().endpoints().archive("id");
        assertEquals(List.of("POST /api/v2/webhooks/endpoints/id/archive"), mock.requests);
    }

    @Test
    void listDeliveries() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"attempts\":-123456789,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"endpoint\":\"webhook_endpoint_id_90\",\"event\":\"event_id_67\",\"event_type\":\"sample\",\"id\":\"webhook_delivery_id_78\",\"manual\":false,\"status\":\"succeeded\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.webhooks().endpoints().listDeliveries("id");
        assertEquals(List.of("GET /api/v2/webhooks/endpoints/id/deliveries"), mock.requests);
    }

    @Test
    void rotateSecret() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"secret\":\"sample\"}");
        mock.client.webhooks().endpoints().rotateSecret("id");
        assertEquals(List.of("POST /api/v2/webhooks/endpoints/id/rotate-secret"), mock.requests);
    }

    @Test
    void retrieveSecret() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"secret\":\"sample\"}");
        mock.client.webhooks().endpoints().retrieveSecret("id");
        assertEquals(List.of("GET /api/v2/webhooks/endpoints/id/secret"), mock.requests);
    }

    @Test
    void test() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attempts\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"endpoint\":\"webhook_endpoint_id_44\",\"event\":\"event_id_47\",\"event_type\":\"sample\",\"id\":\"webhook_delivery_id_13\",\"manual\":true,\"status\":\"in_flight\"}");
        mock.client.webhooks().endpoints().test("id");
        assertEquals(List.of("POST /api/v2/webhooks/endpoints/id/test"), mock.requests);
    }
}
