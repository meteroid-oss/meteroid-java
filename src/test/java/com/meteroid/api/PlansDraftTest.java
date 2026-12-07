// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class PlansDraftTest {

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client
                .plans()
                .draft()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.PlanDraft.class, "{}"));
        assertEquals(List.of("PUT /api/v2/plans/id_or_code/draft"), mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.plans().draft().delete("id_or_code");
        assertEquals(List.of("DELETE /api/v2/plans/id_or_code/draft"), mock.requests);
    }

    @Test
    void updatePhases() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client
                .plans()
                .draft()
                .updatePhases(
                        "id_or_code",
                        PerseidMock.decode(
                                com.meteroid.models.PlanPhasesInput.class,
                                "{\"phases\":[{\"offset_months\":123456789}]}"));
        assertEquals(List.of("PUT /api/v2/plans/id_or_code/draft/phases"), mock.requests);
    }

    @Test
    void publish() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client.plans().draft().publish("id_or_code");
        assertEquals(List.of("POST /api/v2/plans/id_or_code/draft/publish"), mock.requests);
    }

    @Test
    void updateTerm() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client
                .plans()
                .draft()
                .updateTerm(
                        "id_or_code",
                        PerseidMock.decode(
                                com.meteroid.models.QuoteTerm.class,
                                "{\"term_months\":-2147483648}"));
        assertEquals(List.of("PUT /api/v2/plans/id_or_code/draft/term"), mock.requests);
    }

    @Test
    void deleteTerm() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client.plans().draft().deleteTerm("id_or_code");
        assertEquals(List.of("DELETE /api/v2/plans/id_or_code/draft/term"), mock.requests);
    }
}
