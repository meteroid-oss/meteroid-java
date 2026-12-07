// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class PricingPagesTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cards\":[{\"free\":false,\"hide_price\":true,\"highlights\":[\"sample\"],\"name\":\"sample\",\"options\":[\"sample\"],\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_49\"},\"popular\":false,\"sales_led\":false}],\"currencies\":[\"sample\"],\"currency\":\"sample\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_95\"},\"name\":\"sample\",\"options\":[{\"alias\":\"sample\",\"name\":\"sample\"}]}");
        mock.client.pricingPages().retrieve("family");
        assertEquals(List.of("GET /api/v2/pricing-pages/family"), mock.requests);
    }
}
