// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class WebhooksDeliveriesTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attempts\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"endpoint\":\"webhook_endpoint_id_44\",\"event\":\"event_id_47\",\"event_type\":\"sample\",\"id\":\"webhook_delivery_id_13\",\"manual\":true,\"status\":\"in_flight\"}");
        mock.client.webhooks().deliveries().retrieve("id");
        assertEquals(List.of("GET /api/v2/webhooks/deliveries/id"), mock.requests);
    }

    @Test
    void resend() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attempts\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"endpoint\":\"webhook_endpoint_id_44\",\"event\":\"event_id_47\",\"event_type\":\"sample\",\"id\":\"webhook_delivery_id_13\",\"manual\":true,\"status\":\"in_flight\"}");
        mock.client.webhooks().deliveries().resend("id");
        assertEquals(List.of("POST /api/v2/webhooks/deliveries/id/resend"), mock.requests);
    }
}
