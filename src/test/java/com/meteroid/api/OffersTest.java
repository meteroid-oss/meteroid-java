// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OffersTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"archived_at\":\"2023-12-31T23:59:59.999-05:30\",\"catalog\":true,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"eligibility\":{\"once_per\":\"plan\"},\"grants\":[{\"type\":\"discount\",\"add_ons\":[{\"code\":\"sample\",\"id\":\"add_on_id_11\"}],\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"id\":\"offer_grant_id_95\",\"window\":{\"duration\":{\"type\":\"forever\"},\"from\":\"start\"}}],\"id\":\"offer_id_47\",\"name\":\"sample\",\"trial\":{\"at_end\":{\"type\":\"convert\"},\"days\":-2147483648,\"entitlements_from\":{\"code\":\"sample\",\"id\":\"plan_id_20\"},\"missing_payment_method\":{\"type\":\"await_payment\"},\"payment_method\":\"optional\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"used_by\":{\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_90\"}],\"plans\":[{\"code\":\"sample\",\"id\":\"plan_id_33\"}],\"subscriptions\":9007199254740993}}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.offers().list();
        assertEquals(List.of("GET /api/v2/offers"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"catalog\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"eligibility\":{\"once_per\":\"product_family\"},\"grants\":[{\"type\":\"discount\",\"add_ons\":[{\"code\":\"sample\",\"id\":\"add_on_id_62\"}],\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"id\":\"offer_grant_id_57\",\"window\":{\"duration\":{\"type\":\"forever\"},\"from\":\"billing_start\"}}],\"id\":\"offer_id_99\",\"name\":\"sample\",\"trial\":{\"at_end\":{\"type\":\"convert\"},\"days\":123456789,\"entitlements_from\":{\"code\":\"sample\",\"id\":\"plan_id_68\"},\"missing_payment_method\":{\"type\":\"await_payment\"},\"payment_method\":\"required\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"used_by\":{\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_33\"}],\"plans\":[{\"code\":\"sample\",\"id\":\"plan_id_5\"}],\"subscriptions\":-9007199254740993}}");
        mock.client
                .offers()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateOffer.class, "{\"name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/offers"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"catalog\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"eligibility\":{\"once_per\":\"product_family\"},\"grants\":[{\"type\":\"discount\",\"add_ons\":[{\"code\":\"sample\",\"id\":\"add_on_id_62\"}],\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"id\":\"offer_grant_id_57\",\"window\":{\"duration\":{\"type\":\"forever\"},\"from\":\"billing_start\"}}],\"id\":\"offer_id_99\",\"name\":\"sample\",\"trial\":{\"at_end\":{\"type\":\"convert\"},\"days\":123456789,\"entitlements_from\":{\"code\":\"sample\",\"id\":\"plan_id_68\"},\"missing_payment_method\":{\"type\":\"await_payment\"},\"payment_method\":\"required\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"used_by\":{\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_33\"}],\"plans\":[{\"code\":\"sample\",\"id\":\"plan_id_5\"}],\"subscriptions\":-9007199254740993}}");
        mock.client.offers().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/offers/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"catalog\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"eligibility\":{\"once_per\":\"product_family\"},\"grants\":[{\"type\":\"discount\",\"add_ons\":[{\"code\":\"sample\",\"id\":\"add_on_id_62\"}],\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"id\":\"offer_grant_id_57\",\"window\":{\"duration\":{\"type\":\"forever\"},\"from\":\"billing_start\"}}],\"id\":\"offer_id_99\",\"name\":\"sample\",\"trial\":{\"at_end\":{\"type\":\"convert\"},\"days\":123456789,\"entitlements_from\":{\"code\":\"sample\",\"id\":\"plan_id_68\"},\"missing_payment_method\":{\"type\":\"await_payment\"},\"payment_method\":\"required\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"used_by\":{\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_33\"}],\"plans\":[{\"code\":\"sample\",\"id\":\"plan_id_5\"}],\"subscriptions\":-9007199254740993}}");
        mock.client
                .offers()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateOffer.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/offers/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"catalog\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"eligibility\":{\"once_per\":\"product_family\"},\"grants\":[{\"type\":\"discount\",\"add_ons\":[{\"code\":\"sample\",\"id\":\"add_on_id_62\"}],\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"id\":\"offer_grant_id_57\",\"window\":{\"duration\":{\"type\":\"forever\"},\"from\":\"billing_start\"}}],\"id\":\"offer_id_99\",\"name\":\"sample\",\"trial\":{\"at_end\":{\"type\":\"convert\"},\"days\":123456789,\"entitlements_from\":{\"code\":\"sample\",\"id\":\"plan_id_68\"},\"missing_payment_method\":{\"type\":\"await_payment\"},\"payment_method\":\"required\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"used_by\":{\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_33\"}],\"plans\":[{\"code\":\"sample\",\"id\":\"plan_id_5\"}],\"subscriptions\":-9007199254740993}}");
        mock.client.offers().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/offers/id_or_code/archive"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"catalog\":false,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"eligibility\":{\"once_per\":\"product_family\"},\"grants\":[{\"type\":\"discount\",\"add_ons\":[{\"code\":\"sample\",\"id\":\"add_on_id_62\"}],\"discount\":{\"type\":\"percentage\",\"percent\":\"12345.6789\"},\"id\":\"offer_grant_id_57\",\"window\":{\"duration\":{\"type\":\"forever\"},\"from\":\"billing_start\"}}],\"id\":\"offer_id_99\",\"name\":\"sample\",\"trial\":{\"at_end\":{\"type\":\"convert\"},\"days\":123456789,\"entitlements_from\":{\"code\":\"sample\",\"id\":\"plan_id_68\"},\"missing_payment_method\":{\"type\":\"await_payment\"},\"payment_method\":\"required\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"used_by\":{\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_33\"}],\"plans\":[{\"code\":\"sample\",\"id\":\"plan_id_5\"}],\"subscriptions\":-9007199254740993}}");
        mock.client.offers().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/offers/id_or_code/unarchive"), mock.requests);
    }
}
