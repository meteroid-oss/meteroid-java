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
                        "{\"data\":[{\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"defaults\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"effect\":\"RAISE_TO\",\"feature_id\":\"feature_id_76\",\"id\":\"entitlement_id_37\",\"level\":\"FEATURE\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"BOOLEAN\",\"enabled\":false}}],\"id\":\"feature_id_78\",\"kind\":\"LIMIT\",\"name\":\"sample\",\"status\":\"ACTIVE\"}],\"pagination_meta\":{\"page\":-123456789,\"per_page\":-123456789,\"total_items\":-9007199254740993,\"total_pages\":123456789}}");
        mock.client.features().list();
        assertEquals(List.of("GET /api/v1/features"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"defaults\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"effect\":\"ADD\",\"feature_id\":\"feature_id_98\",\"id\":\"entitlement_id_79\",\"level\":\"CUSTOMER\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"BOOLEAN\",\"enabled\":false}}],\"id\":\"feature_id_13\",\"kind\":\"LIMIT\",\"name\":\"sample\",\"status\":\"ACTIVE\"}");
        mock.client
                .features()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateFeatureRequest.class,
                                "{\"code\":\"sample\",\"name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/features"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"defaults\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"effect\":\"ADD\",\"feature_id\":\"feature_id_98\",\"id\":\"entitlement_id_79\",\"level\":\"CUSTOMER\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"BOOLEAN\",\"enabled\":false}}],\"id\":\"feature_id_13\",\"kind\":\"LIMIT\",\"name\":\"sample\",\"status\":\"ACTIVE\"}");
        mock.client.features().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v1/features/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"defaults\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"effect\":\"ADD\",\"feature_id\":\"feature_id_98\",\"id\":\"entitlement_id_79\",\"level\":\"CUSTOMER\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"BOOLEAN\",\"enabled\":false}}],\"id\":\"feature_id_13\",\"kind\":\"LIMIT\",\"name\":\"sample\",\"status\":\"ACTIVE\"}");
        mock.client
                .features()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateFeatureRequest.class, "{}"));
        assertEquals(List.of("PATCH /api/v1/features/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.features().archive("id_or_code");
        assertEquals(List.of("POST /api/v1/features/id_or_code/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.features().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v1/features/id_or_code/unarchive"), mock.requests);
    }
}
