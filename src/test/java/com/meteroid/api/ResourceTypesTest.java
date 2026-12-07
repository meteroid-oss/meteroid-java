// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ResourceTypesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"attributes\":{\"alpha\":[\"sample\"]},\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"resource_type_id_0\",\"keys\":[\"sample\"],\"name\":\"sample\",\"plural_name\":\"sample\"}]}");
        mock.client.resourceTypes().list();
        assertEquals(List.of("GET /api/v2/resource-types"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"attributes\":{\"alpha\":[\"sample\"]},\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"resource_type_id_90\",\"keys\":[\"sample\"],\"name\":\"sample\",\"plural_name\":\"sample\"}");
        mock.client
                .resourceTypes()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateResourceType.class,
                                "{\"code\":\"sample\",\"keys\":[\"sample\"],\"name\":\"sample\",\"plural_name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/resource-types"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"attributes\":{\"alpha\":[\"sample\"]},\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"resource_type_id_90\",\"keys\":[\"sample\"],\"name\":\"sample\",\"plural_name\":\"sample\"}");
        mock.client.resourceTypes().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/resource-types/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"attributes\":{\"alpha\":[\"sample\"]},\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"resource_type_id_90\",\"keys\":[\"sample\"],\"name\":\"sample\",\"plural_name\":\"sample\"}");
        mock.client
                .resourceTypes()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateResourceType.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/resource-types/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"attributes\":{\"alpha\":[\"sample\"]},\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"resource_type_id_90\",\"keys\":[\"sample\"],\"name\":\"sample\",\"plural_name\":\"sample\"}");
        mock.client.resourceTypes().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/resource-types/id_or_code/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"attributes\":{\"alpha\":[\"sample\"]},\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"resource_type_id_90\",\"keys\":[\"sample\"],\"name\":\"sample\",\"plural_name\":\"sample\"}");
        mock.client.resourceTypes().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/resource-types/id_or_code/unarchive"), mock.requests);
    }
}
