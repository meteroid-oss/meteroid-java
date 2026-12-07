// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CouponsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"applies_to\":{},\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disabled\":true,\"discount\":{\"type\":\"percentage\",\"percent\":\"-0.000123\"},\"duration\":{\"type\":\"forever\"},\"id\":\"coupon_id_39\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_82\",\"name\":\"sample\"},\"redemption_count\":-2147483648,\"reusable\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.coupons().list();
        assertEquals(List.of("GET /api/v2/coupons"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"applies_to\":{},\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disabled\":true,\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"duration\":{\"type\":\"forever\"},\"id\":\"coupon_id_1\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_38\",\"name\":\"sample\"},\"redemption_count\":-2147483648,\"reusable\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .coupons()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateCoupon.class, "{\"code\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/coupons"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"applies_to\":{},\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disabled\":true,\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"duration\":{\"type\":\"forever\"},\"id\":\"coupon_id_1\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_38\",\"name\":\"sample\"},\"redemption_count\":-2147483648,\"reusable\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.coupons().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/coupons/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"applies_to\":{},\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disabled\":true,\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"duration\":{\"type\":\"forever\"},\"id\":\"coupon_id_1\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_38\",\"name\":\"sample\"},\"redemption_count\":-2147483648,\"reusable\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .coupons()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateCoupon.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/coupons/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"applies_to\":{},\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disabled\":true,\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"duration\":{\"type\":\"forever\"},\"id\":\"coupon_id_1\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_38\",\"name\":\"sample\"},\"redemption_count\":-2147483648,\"reusable\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.coupons().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/coupons/id_or_code/archive"), mock.requests);
    }

    @Test
    void check() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"coupon\":{\"code\":\"sample\",\"id\":\"coupon_id_39\"},\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_5\",\"name\":\"sample\"},\"refusal\":{\"code\":\"already_applied\",\"message\":\"sample\",\"reason\":\"expired\"},\"valid\":true}");
        mock.client
                .coupons()
                .check(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.CheckCoupon.class, "{}"));
        assertEquals(List.of("POST /api/v2/coupons/id_or_code/check"), mock.requests);
    }

    @Test
    void disable() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"applies_to\":{},\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disabled\":true,\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"duration\":{\"type\":\"forever\"},\"id\":\"coupon_id_1\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_38\",\"name\":\"sample\"},\"redemption_count\":-2147483648,\"reusable\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.coupons().disable("id_or_code");
        assertEquals(List.of("POST /api/v2/coupons/id_or_code/disable"), mock.requests);
    }

    @Test
    void enable() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"applies_to\":{},\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disabled\":true,\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"duration\":{\"type\":\"forever\"},\"id\":\"coupon_id_1\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_38\",\"name\":\"sample\"},\"redemption_count\":-2147483648,\"reusable\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.coupons().enable("id_or_code");
        assertEquals(List.of("POST /api/v2/coupons/id_or_code/enable"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"applies_to\":{},\"archived\":true,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disabled\":true,\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"duration\":{\"type\":\"forever\"},\"id\":\"coupon_id_1\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_38\",\"name\":\"sample\"},\"redemption_count\":-2147483648,\"reusable\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.coupons().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/coupons/id_or_code/unarchive"), mock.requests);
    }
}
