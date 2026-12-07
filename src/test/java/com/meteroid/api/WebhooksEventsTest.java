// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class WebhooksEventsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"type\":\"addon.archived\",\"api_version\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data\":{\"archived\":false,\"charge\":{\"product\":\"sample\"},\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"entitlements\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"effect\":\"raise_to\",\"feature\":\"sample\",\"id\":\"entitlement_id_9\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"plan\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"value\":{\"type\":\"on\"}}],\"id\":\"add_on_id_35\",\"name\":\"sample\",\"self_serviceable\":false},\"id\":\"event_id_90\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.webhooks().events().list();
        assertEquals(List.of("GET /api/v2/webhooks/events"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"type\":\"addon.archived\",\"api_version\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data\":{\"archived\":true,\"charge\":{\"product\":\"sample\"},\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"entitlements\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"raise_to\",\"feature\":\"sample\",\"id\":\"entitlement_id_12\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"feature\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"value\":{\"type\":\"on\"}}],\"id\":\"add_on_id_73\",\"name\":\"sample\",\"self_serviceable\":true},\"id\":\"event_id_44\"}");
        mock.client.webhooks().events().retrieve("id");
        assertEquals(List.of("GET /api/v2/webhooks/events/id"), mock.requests);
    }
}
