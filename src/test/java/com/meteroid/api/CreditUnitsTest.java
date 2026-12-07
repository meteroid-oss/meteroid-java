// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CreditUnitsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"credit_unit_id_90\",\"name\":\"sample\",\"plural_name\":\"sample\",\"precision\":2147483647,\"prices\":{\"alpha\":\"-0.000123\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.creditUnits().list();
        assertEquals(List.of("GET /api/v2/credit-units"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"credit_unit_id_44\",\"name\":\"sample\",\"plural_name\":\"sample\",\"precision\":-123456789,\"prices\":{\"alpha\":\"12345.6789\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .creditUnits()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateCreditUnit.class,
                                "{\"code\":\"sample\",\"name\":\"sample\",\"plural_name\":\"sample\",\"precision\":123456789}"));
        assertEquals(List.of("POST /api/v2/credit-units"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"credit_unit_id_44\",\"name\":\"sample\",\"plural_name\":\"sample\",\"precision\":-123456789,\"prices\":{\"alpha\":\"12345.6789\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.creditUnits().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/credit-units/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"credit_unit_id_44\",\"name\":\"sample\",\"plural_name\":\"sample\",\"precision\":-123456789,\"prices\":{\"alpha\":\"12345.6789\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .creditUnits()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateCreditUnit.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/credit-units/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"credit_unit_id_44\",\"name\":\"sample\",\"plural_name\":\"sample\",\"precision\":-123456789,\"prices\":{\"alpha\":\"12345.6789\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.creditUnits().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/credit-units/id_or_code/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"credit_unit_id_44\",\"name\":\"sample\",\"plural_name\":\"sample\",\"precision\":-123456789,\"prices\":{\"alpha\":\"12345.6789\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.creditUnits().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/credit-units/id_or_code/unarchive"), mock.requests);
    }
}
