// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ProductFamiliesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"product_family_id_90\",\"name\":\"sample\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.productFamilies().list();
        assertEquals(List.of("GET /api/v2/product-families"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"product_family_id_44\",\"name\":\"sample\"}");
        mock.client
                .productFamilies()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateProductFamily.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/product-families"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"product_family_id_44\",\"name\":\"sample\"}");
        mock.client.productFamilies().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/product-families/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"product_family_id_44\",\"name\":\"sample\"}");
        mock.client
                .productFamilies()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateProductFamily.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/product-families/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"product_family_id_44\",\"name\":\"sample\"}");
        mock.client.productFamilies().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/product-families/id_or_code/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"product_family_id_44\",\"name\":\"sample\"}");
        mock.client.productFamilies().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/product-families/id_or_code/unarchive"), mock.requests);
    }
}
