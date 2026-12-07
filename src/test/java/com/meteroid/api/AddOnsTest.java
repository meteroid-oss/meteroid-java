// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AddOnsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"charge\":{\"product\":\"sample\"},\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"entitlements\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"raise_to\",\"feature\":\"sample\",\"id\":\"entitlement_id_94\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"feature_everyone\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"value\":{\"type\":\"on\"}}],\"id\":\"add_on_id_78\",\"name\":\"sample\",\"self_serviceable\":false}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.addOns().list();
        assertEquals(List.of("GET /api/v2/add-ons"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"charge\":{\"product\":\"sample\"},\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"entitlements\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"add_on_id_13\",\"name\":\"sample\",\"self_serviceable\":true}");
        mock.client
                .addOns()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateAddOn.class,
                                "{\"charge\":{\"product\":\"sample\"},\"name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/add-ons"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"charge\":{\"product\":\"sample\"},\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"entitlements\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"add_on_id_13\",\"name\":\"sample\",\"self_serviceable\":true}");
        mock.client.addOns().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/add-ons/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"charge\":{\"product\":\"sample\"},\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"entitlements\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"add_on_id_13\",\"name\":\"sample\",\"self_serviceable\":true}");
        mock.client
                .addOns()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateAddOn.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/add-ons/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"charge\":{\"product\":\"sample\"},\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"entitlements\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"add_on_id_13\",\"name\":\"sample\",\"self_serviceable\":true}");
        mock.client.addOns().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/add-ons/id_or_code/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"charge\":{\"product\":\"sample\"},\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"entitlements\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"set\",\"feature\":\"sample\",\"id\":\"entitlement_id_58\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}],\"id\":\"add_on_id_13\",\"name\":\"sample\",\"self_serviceable\":true}");
        mock.client.addOns().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/add-ons/id_or_code/unarchive"), mock.requests);
    }
}
