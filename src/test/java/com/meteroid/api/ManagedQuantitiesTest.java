// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ManagedQuantitiesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"managed_quantity_id_90\",\"name\":\"sample\",\"on_decrease\":\"at_period_end\",\"on_increase\":\"immediately\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.managedQuantities().list();
        assertEquals(List.of("GET /api/v2/managed-quantities"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"managed_quantity_id_44\",\"name\":\"sample\",\"on_decrease\":\"at_period_end\",\"on_increase\":\"next_period\"}");
        mock.client
                .managedQuantities()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateManagedQuantity.class,
                                "{\"code\":\"sample\",\"name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/managed-quantities"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"managed_quantity_id_44\",\"name\":\"sample\",\"on_decrease\":\"at_period_end\",\"on_increase\":\"next_period\"}");
        mock.client.managedQuantities().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/managed-quantities/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"managed_quantity_id_44\",\"name\":\"sample\",\"on_decrease\":\"at_period_end\",\"on_increase\":\"next_period\"}");
        mock.client
                .managedQuantities()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateManagedQuantity.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/managed-quantities/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"managed_quantity_id_44\",\"name\":\"sample\",\"on_decrease\":\"at_period_end\",\"on_increase\":\"next_period\"}");
        mock.client.managedQuantities().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/managed-quantities/id_or_code/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"managed_quantity_id_44\",\"name\":\"sample\",\"on_decrease\":\"at_period_end\",\"on_increase\":\"next_period\"}");
        mock.client.managedQuantities().unarchive("id_or_code");
        assertEquals(
                List.of("POST /api/v2/managed-quantities/id_or_code/unarchive"), mock.requests);
    }
}
