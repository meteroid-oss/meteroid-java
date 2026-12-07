// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class EntitlementsOverridesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"effect\":\"cap_at\",\"feature\":\"sample\",\"id\":\"entitlement_id_78\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"value\":{\"type\":\"on\"}}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.entitlements().overrides().list("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/entitlement-overrides"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"cap_at\",\"feature\":\"sample\",\"id\":\"entitlement_id_13\",\"level\":\"customer\",\"owner\":{\"id\":\"sample\",\"type\":\"plan\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}");
        mock.client
                .entitlements()
                .overrides()
                .create(
                        "id_or_external_id",
                        PerseidMock.decode(
                                com.meteroid.models.CreateEntitlementOverride.class,
                                "{\"feature\":\"sample\",\"value\":{\"type\":\"on\"}}"));
        assertEquals(
                List.of("POST /api/v2/customers/id_or_external_id/entitlement-overrides"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"cap_at\",\"feature\":\"sample\",\"id\":\"entitlement_id_13\",\"level\":\"customer\",\"owner\":{\"id\":\"sample\",\"type\":\"plan\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}");
        mock.client.entitlements().overrides().retrieve("id_or_external_id", "id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/entitlement-overrides/id"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.entitlements().overrides().delete("id_or_external_id", "id");
        assertEquals(
                List.of("DELETE /api/v2/customers/id_or_external_id/entitlement-overrides/id"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"cap_at\",\"feature\":\"sample\",\"id\":\"entitlement_id_13\",\"level\":\"customer\",\"owner\":{\"id\":\"sample\",\"type\":\"plan\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}");
        mock.client
                .entitlements()
                .overrides()
                .update(
                        "id_or_external_id",
                        "id",
                        PerseidMock.decode(
                                com.meteroid.models.UpdateEntitlementOverride.class, "{}"));
        assertEquals(
                List.of("PATCH /api/v2/customers/id_or_external_id/entitlement-overrides/id"),
                mock.requests);
    }
}
