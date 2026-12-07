// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CheckoutSessionsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"add_ons\":[{\"add_on\":{\"code\":\"sample\",\"id\":\"add_on_id_61\"},\"quantity\":-123456789}],\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_60\"}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"customer\":{\"id\":\"customer_id_67\",\"name\":\"sample\"},\"id\":\"checkout_session_id_39\",\"invoicing\":{\"auto_finalize\":false,\"charge_automatically\":false},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_69\"},\"status\":\"awaiting_payment\",\"type\":\"subscription_activation\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.checkoutSessions().list();
        assertEquals(List.of("GET /api/v2/checkout-sessions"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"add_ons\":[{\"add_on\":{\"code\":\"sample\",\"id\":\"add_on_id_53\"},\"quantity\":-2147483648}],\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_24\"}],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_50\",\"name\":\"sample\"},\"id\":\"checkout_session_id_1\",\"invoicing\":{\"auto_finalize\":false,\"charge_automatically\":true},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_32\"},\"status\":\"completed\",\"type\":\"plan_change\"}");
        mock.client
                .checkoutSessions()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateCheckoutSession.class,
                                "{\"customer\":\"sample\",\"plan\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/checkout-sessions"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"add_ons\":[{\"add_on\":{\"code\":\"sample\",\"id\":\"add_on_id_53\"},\"quantity\":-2147483648}],\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_24\"}],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_50\",\"name\":\"sample\"},\"id\":\"checkout_session_id_1\",\"invoicing\":{\"auto_finalize\":false,\"charge_automatically\":true},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_32\"},\"status\":\"completed\",\"type\":\"plan_change\"}");
        mock.client.checkoutSessions().retrieve("id");
        assertEquals(List.of("GET /api/v2/checkout-sessions/id"), mock.requests);
    }

    @Test
    void cancel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"add_ons\":[{\"add_on\":{\"code\":\"sample\",\"id\":\"add_on_id_53\"},\"quantity\":-2147483648}],\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_24\"}],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_50\",\"name\":\"sample\"},\"id\":\"checkout_session_id_1\",\"invoicing\":{\"auto_finalize\":false,\"charge_automatically\":true},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_32\"},\"status\":\"completed\",\"type\":\"plan_change\"}");
        mock.client.checkoutSessions().cancel("id");
        assertEquals(List.of("POST /api/v2/checkout-sessions/id/cancel"), mock.requests);
    }

    @Test
    void complete() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"add_ons\":[{\"add_on\":{\"code\":\"sample\",\"id\":\"add_on_id_53\"},\"quantity\":-2147483648}],\"coupons\":[{\"code\":\"sample\",\"id\":\"coupon_id_24\"}],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_50\",\"name\":\"sample\"},\"id\":\"checkout_session_id_1\",\"invoicing\":{\"auto_finalize\":false,\"charge_automatically\":true},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_32\"},\"status\":\"completed\",\"type\":\"plan_change\"}");
        mock.client.checkoutSessions().complete("id");
        assertEquals(List.of("POST /api/v2/checkout-sessions/id/complete"), mock.requests);
    }
}
