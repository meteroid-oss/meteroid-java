// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CustomPropertyDefinitionsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"config\":{},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"display_order\":2147483647,\"entity_type\":\"feature\",\"id\":\"custom_property_definition_id_47\",\"key\":\"sample\",\"name\":\"sample\",\"required\":false,\"type\":\"date\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.customPropertyDefinitions().list();
        assertEquals(List.of("GET /api/v2/custom-property-definitions"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"config\":{},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"display_order\":-123456789,\"entity_type\":\"invoice\",\"id\":\"custom_property_definition_id_99\",\"key\":\"sample\",\"name\":\"sample\",\"required\":true,\"type\":\"date\"}");
        mock.client
                .customPropertyDefinitions()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateCustomPropertyDefinition.class,
                                "{\"entity_type\":\"subscription\",\"key\":\"sample\",\"name\":\"sample\",\"type\":\"email\"}"));
        assertEquals(List.of("POST /api/v2/custom-property-definitions"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"config\":{},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"display_order\":-123456789,\"entity_type\":\"invoice\",\"id\":\"custom_property_definition_id_99\",\"key\":\"sample\",\"name\":\"sample\",\"required\":true,\"type\":\"date\"}");
        mock.client.customPropertyDefinitions().retrieve("id");
        assertEquals(List.of("GET /api/v2/custom-property-definitions/id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"config\":{},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"display_order\":-123456789,\"entity_type\":\"invoice\",\"id\":\"custom_property_definition_id_99\",\"key\":\"sample\",\"name\":\"sample\",\"required\":true,\"type\":\"date\"}");
        mock.client
                .customPropertyDefinitions()
                .update(
                        "id",
                        PerseidMock.decode(
                                com.meteroid.models.UpdateCustomPropertyDefinition.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/custom-property-definitions/id"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"config\":{},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"display_order\":-123456789,\"entity_type\":\"invoice\",\"id\":\"custom_property_definition_id_99\",\"key\":\"sample\",\"name\":\"sample\",\"required\":true,\"type\":\"date\"}");
        mock.client.customPropertyDefinitions().archive("id");
        assertEquals(List.of("POST /api/v2/custom-property-definitions/id/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"config\":{},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"display_order\":-123456789,\"entity_type\":\"invoice\",\"id\":\"custom_property_definition_id_99\",\"key\":\"sample\",\"name\":\"sample\",\"required\":true,\"type\":\"date\"}");
        mock.client.customPropertyDefinitions().unarchive("id");
        assertEquals(
                List.of("POST /api/v2/custom-property-definitions/id/unarchive"), mock.requests);
    }
}
