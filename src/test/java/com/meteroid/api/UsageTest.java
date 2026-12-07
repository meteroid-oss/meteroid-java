// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class UsageTest {

    @Test
    void retrieveUnattributed() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"from\":\"2023-12-31T23:59:59.999-05:30\",\"metrics\":[{\"from\":\"2023-12-31T23:59:59.999-05:30\",\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_88\"},\"name\":\"sample\",\"quantity\":\"12345.6789\",\"subscriptions\":[{\"id\":\"subscription_id_91\"}],\"to\":\"2024-03-15T10:30:45.123+02:00\"}],\"to\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.usage().retrieveUnattributed("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/usage/unattributed"),
                mock.requests);
    }

    @Test
    void retrieveForSubscription() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"from\":\"2024-03-15T10:30:45.123+02:00\",\"metrics\":[{\"groups\":[{\"dimensions\":{\"alpha\":\"sample\"},\"quantity\":\"-0.000123\"}],\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_97\"},\"name\":\"sample\",\"quantity\":\"-0.000123\"}],\"to\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client.usage().retrieveForSubscription("id_or_external_id");
        assertEquals(List.of("GET /api/v2/subscriptions/id_or_external_id/usage"), mock.requests);
    }

    @Test
    void estimate() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"complete\":false,\"computed_at\":\"2024-03-15T10:30:45.123+02:00\",\"metrics\":[{\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_95\"},\"name\":\"sample\"}],\"timestamp\":\"2024-03-15T10:30:45.123+02:00\",\"totals\":[{\"amount_decimal\":\"12345.6789\"}]}");
        mock.client
                .usage()
                .estimate(
                        "id_or_external_id",
                        PerseidMock.decode(
                                com.meteroid.models.EstimateUsage.class, "{\"code\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v2/subscriptions/id_or_external_id/usage/estimate"),
                mock.requests);
    }
}
