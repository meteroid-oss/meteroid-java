// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class EntitlementsTest {

    @Test
    void listForCustomer() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attributes_ignored\":[\"sample\"],\"entitlements\":[{\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_84\"},\"included_by\":\"customer\",\"levels\":[{\"level\":\"resource_type\",\"primary\":true}],\"name\":\"sample\",\"type\":\"value\"}],\"etag\":\"sample\",\"warnings\":[\"sample\"]}");
        mock.client.entitlements().listForCustomer("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/entitlements"), mock.requests);
    }

    @Test
    void check() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allowed\":false,\"as_of\":\"2024-03-15T10:30:45.123+02:00\",\"attributes_ignored\":[\"sample\"],\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_95\"},\"in_overage\":true,\"levels\":[{\"allowed\":true,\"in_overage\":true,\"level\":\"customer\",\"near_limit\":false,\"primary\":false}],\"near_limit\":false,\"usage_source\":\"live\",\"warnings\":[\"sample\"]}");
        mock.client
                .entitlements()
                .check(
                        "id_or_external_id",
                        PerseidMock.decode(
                                com.meteroid.models.CheckEntitlement.class,
                                "{\"feature\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v2/customers/id_or_external_id/entitlements/check"),
                mock.requests);
    }

    @Test
    void retrieveForCustomer() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"custom_properties\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_41\"},\"included_by\":\"customer\",\"levels\":[{\"level\":\"customer\",\"primary\":true}],\"name\":\"sample\",\"type\":\"limit\",\"warnings\":[\"sample\"]}");
        mock.client.entitlements().retrieveForCustomer("id_or_external_id", "feature");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/entitlements/feature"),
                mock.requests);
    }

    @Test
    void checkByQuery() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allowed\":false,\"as_of\":\"2024-03-15T10:30:45.123+02:00\",\"attributes_ignored\":[\"sample\"],\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_95\"},\"in_overage\":true,\"levels\":[{\"allowed\":true,\"in_overage\":true,\"level\":\"customer\",\"near_limit\":false,\"primary\":false}],\"near_limit\":false,\"usage_source\":\"live\",\"warnings\":[\"sample\"]}");
        mock.client.entitlements().checkByQuery("id_or_external_id", "feature");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/entitlements/feature/check"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"cap_at\",\"feature\":\"sample\",\"id\":\"entitlement_id_13\",\"level\":\"customer\",\"owner\":{\"id\":\"sample\",\"type\":\"plan\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"on\"}}");
        mock.client.entitlements().retrieve("id");
        assertEquals(List.of("GET /api/v2/entitlements/id"), mock.requests);
    }

    @Test
    void listHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"effect\":\"cap_at\",\"feature\":\"sample\",\"id\":\"entitlement_id_78\",\"level\":\"resource_type\",\"owner\":{\"id\":\"sample\",\"type\":\"quote\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"value\":{\"type\":\"on\"}}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.entitlements().listHistory("id");
        assertEquals(List.of("GET /api/v2/entitlements/id/history"), mock.requests);
    }

    @Test
    void listForSubscription() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_41\"},\"level\":\"customer\",\"name\":\"sample\",\"type\":\"limit\"}]}");
        mock.client.entitlements().listForSubscription("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/subscriptions/id_or_external_id/entitlements"), mock.requests);
    }

    @Test
    void retrieveForSubscription() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_41\"},\"level\":\"customer\",\"name\":\"sample\",\"type\":\"limit\"}]}");
        mock.client.entitlements().retrieveForSubscription("id_or_external_id", "feature");
        assertEquals(
                List.of("GET /api/v2/subscriptions/id_or_external_id/entitlements/feature"),
                mock.requests);
    }
}
