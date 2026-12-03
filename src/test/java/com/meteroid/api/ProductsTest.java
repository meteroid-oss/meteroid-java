// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ProductsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"catalog\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"product_id_47\",\"name\":\"sample\",\"product_family_id\":\"product_family_id_39\"}],\"pagination_meta\":{\"page\":-123456789,\"per_page\":-123456789,\"total_items\":-9007199254740993,\"total_pages\":123456789}}");
        mock.client.products().list();
        assertEquals(List.of("GET /api/v1/products"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"catalog\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"product_id_99\",\"name\":\"sample\",\"product_family_id\":\"product_family_id_1\"}");
        mock.client
                .products()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateProductRequest.class,
                                "{\"name\":\"sample\",\"product_family_id\":\"product_family_id_47\"}"));
        assertEquals(List.of("POST /api/v1/products"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"catalog\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"product_id_99\",\"name\":\"sample\",\"product_family_id\":\"product_family_id_1\"}");
        mock.client.products().retrieve("product_id");
        assertEquals(List.of("GET /api/v1/products/product_id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"catalog\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"product_id_99\",\"name\":\"sample\",\"product_family_id\":\"product_family_id_1\"}");
        mock.client
                .products()
                .update(
                        "product_id",
                        PerseidMock.decode(com.meteroid.models.UpdateProductRequest.class, "{}"));
        assertEquals(List.of("PATCH /api/v1/products/product_id"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.products().archive("product_id");
        assertEquals(List.of("POST /api/v1/products/product_id/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.products().unarchive("product_id");
        assertEquals(List.of("POST /api/v1/products/product_id/unarchive"), mock.requests);
    }
}
