// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AdoptionTest {

    @Test
    void listAccounts() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"sample\",\"customer\":\"customer_id_67\",\"days_stuck\":123456789,\"motion\":\"sample\",\"mrr\":{\"amount\":9007199254740993,\"currency\":\"sample\"},\"name\":\"sample\",\"status\":\"sample\",\"unpaid\":{\"amount\":-9007199254740993,\"currency\":\"sample\"}}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.adoption().listAccounts();
        assertEquals(List.of("GET /api/v2/adoption/accounts"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"activated_step\":\"sample\",\"definition_version\":123456789,\"milestones\":[{\"applicable\":false,\"code\":\"sample\",\"kind\":\"sample\",\"name\":\"sample\",\"outside_definition\":true,\"required\":true}]}");
        mock.client.adoption().retrieve("id_or_external_id");
        assertEquals(List.of("GET /api/v2/customers/id_or_external_id/adoption"), mock.requests);
    }

    @Test
    void reportMilestone() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"code\":\"sample\",\"created\":true,\"reached_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .adoption()
                .reportMilestone(
                        "id_or_external_id",
                        PerseidMock.decode(
                                com.meteroid.models.ReportMilestone.class,
                                "{\"code\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/customers/id_or_external_id/milestones"), mock.requests);
    }

    @Test
    void deleteMilestone() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.adoption().deleteMilestone("id_or_external_id", "code");
        assertEquals(
                List.of("DELETE /api/v2/customers/id_or_external_id/milestones/code"),
                mock.requests);
    }
}
