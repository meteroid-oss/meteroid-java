// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ProductsEntitlementsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_53\",\"name\":\"sample\"},\"value\":{\"type\":\"BOOLEAN\",\"enabled\":false}}]}");
        mock.client.products().entitlements().list("product_id");
        assertEquals(List.of("GET /api/v1/products/product_id/entitlements"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"effect\":\"RAISE_TO\",\"feature_id\":\"feature_id_67\",\"id\":\"entitlement_id_0\",\"level\":\"FEATURE\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"value\":{\"type\":\"BOOLEAN\",\"enabled\":true}}]}");
        mock.client
                .products()
                .entitlements()
                .create(
                        "product_id",
                        PerseidMock.decode(
                                com.meteroid.models.CreateEntitlementsRequest.class,
                                "{\"entitlements\":[{\"feature_id\":\"feature_id_2\",\"value\":{\"type\":\"BOOLEAN\",\"enabled\":true}}]}"));
        assertEquals(List.of("POST /api/v1/products/product_id/entitlements"), mock.requests);
    }
}
