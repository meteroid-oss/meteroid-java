// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FeaturesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"defaults\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"raise_to\",\"feature\":\"sample\",\"id\":\"entitlement_id_94\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"feature_everyone\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"value\":{\"type\":\"on\"}}],\"id\":\"feature_id_47\",\"name\":\"sample\",\"status\":\"disabled\",\"type\":{\"type\":\"boolean\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.features().list();
        assertEquals(List.of("GET /api/v2/features"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"defaults\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"feature_id_99\",\"name\":\"sample\",\"status\":\"disabled\",\"type\":{\"type\":\"boolean\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .features()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateFeature.class,
                                "{\"code\":\"sample\",\"name\":\"sample\",\"type\":{\"type\":\"boolean\"}}"));
        assertEquals(List.of("POST /api/v2/features"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"defaults\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"feature_id_99\",\"name\":\"sample\",\"status\":\"disabled\",\"type\":{\"type\":\"boolean\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.features().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/features/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"defaults\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"feature_id_99\",\"name\":\"sample\",\"status\":\"disabled\",\"type\":{\"type\":\"boolean\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .features()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateFeature.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/features/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"defaults\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"feature_id_99\",\"name\":\"sample\",\"status\":\"disabled\",\"type\":{\"type\":\"boolean\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.features().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/features/id_or_code/archive"), mock.requests);
    }

    @Test
    void disable() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"defaults\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"feature_id_99\",\"name\":\"sample\",\"status\":\"disabled\",\"type\":{\"type\":\"boolean\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.features().disable("id_or_code");
        assertEquals(List.of("POST /api/v2/features/id_or_code/disable"), mock.requests);
    }

    @Test
    void enable() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"defaults\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"feature_id_99\",\"name\":\"sample\",\"status\":\"disabled\",\"type\":{\"type\":\"boolean\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.features().enable("id_or_code");
        assertEquals(List.of("POST /api/v2/features/id_or_code/enable"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"defaults\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"feature_id_99\",\"name\":\"sample\",\"status\":\"disabled\",\"type\":{\"type\":\"boolean\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.features().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/features/id_or_code/unarchive"), mock.requests);
    }
}
