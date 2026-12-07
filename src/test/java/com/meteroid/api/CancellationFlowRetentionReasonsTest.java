// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CancellationFlowRetentionReasonsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"archived_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"retention_reason_id_90\",\"label\":\"sample\",\"offer\":\"retention_offer_id_0\",\"position\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client.cancellationFlow().retentionReasons().list();
        assertEquals(List.of("GET /api/v2/retention-reasons"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"retention_reason_id_44\",\"label\":\"sample\",\"offer\":\"retention_offer_id_90\",\"position\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .cancellationFlow()
                .retentionReasons()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateRetentionReason.class,
                                "{\"label\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/retention-reasons"), mock.requests);
    }

    @Test
    void reorder() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"archived_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"retention_reason_id_90\",\"label\":\"sample\",\"offer\":\"retention_offer_id_0\",\"position\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client
                .cancellationFlow()
                .retentionReasons()
                .reorder(
                        PerseidMock.decode(
                                com.meteroid.models.ReorderRetentionReasons.class,
                                "{\"ids\":[\"sample\"]}"));
        assertEquals(List.of("POST /api/v2/retention-reasons/reorder"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"retention_reason_id_44\",\"label\":\"sample\",\"offer\":\"retention_offer_id_90\",\"position\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.cancellationFlow().retentionReasons().retrieve("id");
        assertEquals(List.of("GET /api/v2/retention-reasons/id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"retention_reason_id_44\",\"label\":\"sample\",\"offer\":\"retention_offer_id_90\",\"position\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .cancellationFlow()
                .retentionReasons()
                .update(
                        "id",
                        PerseidMock.decode(com.meteroid.models.UpdateRetentionReason.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/retention-reasons/id"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"retention_reason_id_44\",\"label\":\"sample\",\"offer\":\"retention_offer_id_90\",\"position\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.cancellationFlow().retentionReasons().archive("id");
        assertEquals(List.of("POST /api/v2/retention-reasons/id/archive"), mock.requests);
    }
}
