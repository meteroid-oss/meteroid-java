// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class MetricsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"aggregation\":\"mean\",\"archived\":true,\"attributed_to\":{\"type\":\"customer\"},\"code\":\"sample\",\"counts_money\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"event_code\":\"sample\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_83\"},\"filters\":[{\"op\":\"not_equal\",\"property\":\"sample\",\"values\":[\"sample\"]}],\"id\":\"billable_metric_id_67\",\"name\":\"sample\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.metrics().list();
        assertEquals(List.of("GET /api/v2/metrics"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"aggregation\":\"max\",\"archived\":false,\"attributed_to\":{\"type\":\"customer\"},\"code\":\"sample\",\"counts_money\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"event_code\":\"sample\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_8\"},\"filters\":[{\"op\":\"not_in\",\"property\":\"sample\",\"values\":[\"sample\"]}],\"id\":\"billable_metric_id_31\",\"name\":\"sample\"}");
        mock.client
                .metrics()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateMetric.class,
                                "{\"aggregation\":\"max\",\"name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/metrics"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"aggregation\":\"max\",\"archived\":false,\"attributed_to\":{\"type\":\"customer\"},\"code\":\"sample\",\"counts_money\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"event_code\":\"sample\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_8\"},\"filters\":[{\"op\":\"not_in\",\"property\":\"sample\",\"values\":[\"sample\"]}],\"id\":\"billable_metric_id_31\",\"name\":\"sample\"}");
        mock.client.metrics().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/metrics/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"aggregation\":\"max\",\"archived\":false,\"attributed_to\":{\"type\":\"customer\"},\"code\":\"sample\",\"counts_money\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"event_code\":\"sample\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_8\"},\"filters\":[{\"op\":\"not_in\",\"property\":\"sample\",\"values\":[\"sample\"]}],\"id\":\"billable_metric_id_31\",\"name\":\"sample\"}");
        mock.client
                .metrics()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateMetric.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/metrics/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"aggregation\":\"max\",\"archived\":false,\"attributed_to\":{\"type\":\"customer\"},\"code\":\"sample\",\"counts_money\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"event_code\":\"sample\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_8\"},\"filters\":[{\"op\":\"not_in\",\"property\":\"sample\",\"values\":[\"sample\"]}],\"id\":\"billable_metric_id_31\",\"name\":\"sample\"}");
        mock.client.metrics().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/metrics/id_or_code/archive"), mock.requests);
    }

    @Test
    void previewAttribution() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"additive\":false,\"customer_subscriptions\":\"12345.6789\",\"draft_invoices\":-2147483648,\"from\":\"2024-03-15T10:30:45.123+02:00\",\"not_billed\":\"-0.000123\",\"resource_subscriptions\":\"12345.6789\",\"sampled\":false,\"sampled_customers\":123456789,\"until\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .metrics()
                .previewAttribution(
                        "id_or_code",
                        PerseidMock.decode(
                                com.meteroid.models.PreviewAttribution.class,
                                "{\"attributed_to\":{\"type\":\"customer\"}}"));
        assertEquals(List.of("POST /api/v2/metrics/id_or_code/attribution/preview"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"aggregation\":\"max\",\"archived\":false,\"attributed_to\":{\"type\":\"customer\"},\"code\":\"sample\",\"counts_money\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"event_code\":\"sample\",\"family\":{\"code\":\"sample\",\"id\":\"product_family_id_8\"},\"filters\":[{\"op\":\"not_in\",\"property\":\"sample\",\"values\":[\"sample\"]}],\"id\":\"billable_metric_id_31\",\"name\":\"sample\"}");
        mock.client.metrics().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/metrics/id_or_code/unarchive"), mock.requests);
    }
}
