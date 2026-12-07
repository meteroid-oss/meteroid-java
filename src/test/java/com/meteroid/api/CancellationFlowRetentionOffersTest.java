// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CancellationFlowRetentionOffersTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"archived_at\":\"2023-12-31T23:59:59.999-05:30\",\"coupon\":{\"code\":\"sample\",\"id\":\"coupon_id_41\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"description\":\"sample\",\"id\":\"retention_offer_id_0\",\"kind\":\"contact\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_67\",\"name\":\"sample\"},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_12\"},\"title\":\"sample\",\"unavailable\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client.cancellationFlow().retentionOffers().list();
        assertEquals(List.of("GET /api/v2/retention-offers"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"coupon\":{\"code\":\"sample\",\"id\":\"coupon_id_19\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"description\":\"sample\",\"id\":\"retention_offer_id_90\",\"kind\":\"plan_change\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_50\",\"name\":\"sample\"},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_5\"},\"title\":\"sample\",\"unavailable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .cancellationFlow()
                .retentionOffers()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateRetentionOffer.class,
                                "{\"kind\":\"catalog_offer\",\"title\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/retention-offers"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"coupon\":{\"code\":\"sample\",\"id\":\"coupon_id_19\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"description\":\"sample\",\"id\":\"retention_offer_id_90\",\"kind\":\"plan_change\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_50\",\"name\":\"sample\"},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_5\"},\"title\":\"sample\",\"unavailable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.cancellationFlow().retentionOffers().retrieve("id");
        assertEquals(List.of("GET /api/v2/retention-offers/id"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"coupon\":{\"code\":\"sample\",\"id\":\"coupon_id_19\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"description\":\"sample\",\"id\":\"retention_offer_id_90\",\"kind\":\"plan_change\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_50\",\"name\":\"sample\"},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_5\"},\"title\":\"sample\",\"unavailable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .cancellationFlow()
                .retentionOffers()
                .update(
                        "id",
                        PerseidMock.decode(com.meteroid.models.UpdateRetentionOffer.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/retention-offers/id"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"archived_at\":\"2024-03-15T10:30:45.123+02:00\",\"coupon\":{\"code\":\"sample\",\"id\":\"coupon_id_19\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"description\":\"sample\",\"id\":\"retention_offer_id_90\",\"kind\":\"plan_change\",\"offer\":{\"code\":\"sample\",\"id\":\"offer_id_50\",\"name\":\"sample\"},\"plan\":{\"code\":\"sample\",\"id\":\"plan_id_5\"},\"title\":\"sample\",\"unavailable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client.cancellationFlow().retentionOffers().archive("id");
        assertEquals(List.of("POST /api/v2/retention-offers/id/archive"), mock.requests);
    }
}
