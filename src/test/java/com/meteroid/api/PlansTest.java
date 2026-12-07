// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class PlansTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_60\"},\"has_draft\":true,\"id\":\"plan_id_25\",\"listing\":{\"hide_price\":true,\"popular\":false,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.plans().list();
        assertEquals(List.of("GET /api/v2/plans"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client
                .plans()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreatePlan.class,
                                "{\"draft\":{},\"name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/plans"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client.plans().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/plans/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client
                .plans()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdatePlan.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/plans/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client.plans().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/plans/id_or_code/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_24\"},\"has_draft\":false,\"id\":\"plan_id_40\",\"listing\":{\"hide_price\":true,\"popular\":true,\"sales_led\":false,\"unlisted\":true},\"name\":\"sample\",\"status\":\"archived\",\"type\":\"standard\"}");
        mock.client.plans().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/plans/id_or_code/unarchive"), mock.requests);
    }

    @Test
    void listVersions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currency\":\"sample\",\"number\":2147483647,\"status\":\"draft\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.plans().listVersions("id_or_code");
        assertEquals(List.of("GET /api/v2/plans/id_or_code/versions"), mock.requests);
    }
}
