// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ResourcesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"attributes\":{\"alpha\":\"sample\"},\"id\":\"resource_id_2\",\"key\":\"sample\",\"type\":{\"code\":\"sample\",\"id\":\"resource_type_id_60\"}}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.resources().list("id_or_external_id");
        assertEquals(List.of("GET /api/v2/customers/id_or_external_id/resources"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"attributes\":{\"alpha\":\"sample\"},\"id\":\"resource_id_79\",\"key\":\"sample\",\"type\":{\"code\":\"sample\",\"id\":\"resource_type_id_24\"}}");
        mock.client.resources().retrieve("id_or_external_id", "type", "key");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/resources/type/key"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"attributes\":{\"alpha\":\"sample\"},\"id\":\"resource_id_79\",\"key\":\"sample\",\"type\":{\"code\":\"sample\",\"id\":\"resource_type_id_24\"}}");
        mock.client
                .resources()
                .update(
                        "id_or_external_id",
                        "type",
                        "key",
                        PerseidMock.decode(com.meteroid.models.PutResource.class, "{}"));
        assertEquals(
                List.of("PUT /api/v2/customers/id_or_external_id/resources/type/key"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.resources().delete("id_or_external_id", "type", "key");
        assertEquals(
                List.of("DELETE /api/v2/customers/id_or_external_id/resources/type/key"),
                mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"attributes\":{\"alpha\":\"sample\"},\"id\":\"resource_id_79\",\"key\":\"sample\",\"type\":{\"code\":\"sample\",\"id\":\"resource_type_id_24\"}}");
        mock.client.resources().archive("id_or_external_id", "type", "key");
        assertEquals(
                List.of("POST /api/v2/customers/id_or_external_id/resources/type/key/archive"),
                mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"attributes\":{\"alpha\":\"sample\"},\"id\":\"resource_id_79\",\"key\":\"sample\",\"type\":{\"code\":\"sample\",\"id\":\"resource_type_id_24\"}}");
        mock.client.resources().unarchive("id_or_external_id", "type", "key");
        assertEquals(
                List.of("POST /api/v2/customers/id_or_external_id/resources/type/key/unarchive"),
                mock.requests);
    }
}
