// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SpendLimitsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"action\":\"stop\",\"amount\":-9007199254740993,\"archived\":true,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"id\":\"spend_limit_id_25\",\"notify_customer\":false,\"set_by\":\"customer\",\"status\":\"reached\",\"threshold_percents\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":2147483647}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.spendLimits().list("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/spend-limits"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"action\":\"stop\",\"amount\":9007199254740993,\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"id\":\"spend_limit_id_40\",\"notify_customer\":false,\"set_by\":\"customer\",\"status\":\"reached\",\"threshold_percents\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-2147483648}");
        mock.client
                .spendLimits()
                .create(
                        "id_or_external_id",
                        PerseidMock.decode(
                                com.meteroid.models.CreateSpendLimit.class,
                                "{\"amount\":9007199254740993,\"currency\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v2/customers/id_or_external_id/spend-limits"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"action\":\"stop\",\"amount\":9007199254740993,\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"id\":\"spend_limit_id_40\",\"notify_customer\":false,\"set_by\":\"customer\",\"status\":\"reached\",\"threshold_percents\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-2147483648}");
        mock.client.spendLimits().retrieve("id_or_external_id", "id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/spend-limits/id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"action\":\"stop\",\"amount\":9007199254740993,\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"id\":\"spend_limit_id_40\",\"notify_customer\":false,\"set_by\":\"customer\",\"status\":\"reached\",\"threshold_percents\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-2147483648}");
        mock.client
                .spendLimits()
                .update(
                        "id_or_external_id",
                        "id",
                        PerseidMock.decode(com.meteroid.models.UpdateSpendLimit.class, "{}"));
        assertEquals(
                List.of("PATCH /api/v2/customers/id_or_external_id/spend-limits/id"),
                mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"action\":\"stop\",\"amount\":9007199254740993,\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"id\":\"spend_limit_id_40\",\"notify_customer\":false,\"set_by\":\"customer\",\"status\":\"reached\",\"threshold_percents\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-2147483648}");
        mock.client.spendLimits().archive("id_or_external_id", "id");
        assertEquals(
                List.of("POST /api/v2/customers/id_or_external_id/spend-limits/id/archive"),
                mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"action\":\"stop\",\"amount\":9007199254740993,\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currency\":\"sample\",\"id\":\"spend_limit_id_40\",\"notify_customer\":false,\"set_by\":\"customer\",\"status\":\"reached\",\"threshold_percents\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-2147483648}");
        mock.client.spendLimits().unarchive("id_or_external_id", "id");
        assertEquals(
                List.of("POST /api/v2/customers/id_or_external_id/spend-limits/id/unarchive"),
                mock.requests);
    }
}
