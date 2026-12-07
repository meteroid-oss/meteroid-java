// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CancellationFlowTest {

    @Test
    void acceptOffer() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{}");
        mock.client.cancellationFlow().acceptOffer("id");
        assertEquals(List.of("POST /api/v2/cancellation-sessions/id/accept"), mock.requests);
    }

    @Test
    void confirm() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"effective_date\":\"1999-12-31\"}");
        mock.client.cancellationFlow().confirm("id");
        assertEquals(List.of("POST /api/v2/cancellation-sessions/id/confirm"), mock.requests);
    }

    @Test
    void submitReason() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{}");
        mock.client
                .cancellationFlow()
                .submitReason(
                        "id",
                        PerseidMock.decode(
                                com.meteroid.models.CancellationReasonInput.class,
                                "{\"reason\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/cancellation-sessions/id/reason"), mock.requests);
    }

    @Test
    void retrieveSettings() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"enabled\":false,\"offer_cooldown_days\":123456789}");
        mock.client.cancellationFlow().retrieveSettings();
        assertEquals(List.of("GET /api/v2/retention-settings"), mock.requests);
    }

    @Test
    void updateSettings() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"enabled\":false,\"offer_cooldown_days\":123456789}");
        mock.client
                .cancellationFlow()
                .updateSettings(
                        PerseidMock.decode(
                                com.meteroid.models.UpdateRetentionSettings.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/retention-settings"), mock.requests);
    }

    @Test
    void start() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"enabled\":false,\"reasons\":[{\"id\":\"sample\",\"label\":\"sample\"}]}");
        mock.client.cancellationFlow().start("id_or_external_id");
        assertEquals(
                List.of("POST /api/v2/subscriptions/id_or_external_id/cancellation-flow"),
                mock.requests);
    }
}
