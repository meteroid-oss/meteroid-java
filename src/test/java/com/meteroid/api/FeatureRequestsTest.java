// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FeatureRequestsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_20\",\"name\":\"sample\"},\"id\":\"sample\",\"items\":[{\"type\":\"feature\",\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_56\"},\"id\":\"sample\"}],\"message\":\"sample\",\"source\":\"client\",\"status\":\"declined\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.featureRequests().list();
        assertEquals(List.of("GET /api/v2/feature-requests"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_5\",\"name\":\"sample\"},\"id\":\"sample\",\"items\":[{\"type\":\"feature\",\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_25\"},\"id\":\"sample\"}],\"message\":\"sample\",\"source\":\"api\",\"status\":\"open\"}");
        mock.client
                .featureRequests()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateFeatureRequest.class,
                                "{\"customer\":\"sample\",\"items\":[{\"type\":\"feature\",\"feature\":\"sample\"}]}"));
        assertEquals(List.of("POST /api/v2/feature-requests"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_5\",\"name\":\"sample\"},\"id\":\"sample\",\"items\":[{\"type\":\"feature\",\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_25\"},\"id\":\"sample\"}],\"message\":\"sample\",\"source\":\"api\",\"status\":\"open\"}");
        mock.client.featureRequests().retrieve("id");
        assertEquals(List.of("GET /api/v2/feature-requests/id"), mock.requests);
    }

    @Test
    void accept() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_5\",\"name\":\"sample\"},\"id\":\"sample\",\"items\":[{\"type\":\"feature\",\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_25\"},\"id\":\"sample\"}],\"message\":\"sample\",\"source\":\"api\",\"status\":\"open\"}");
        mock.client
                .featureRequests()
                .accept(
                        "id",
                        PerseidMock.decode(com.meteroid.models.AcceptFeatureRequest.class, "{}"));
        assertEquals(List.of("POST /api/v2/feature-requests/id/accept"), mock.requests);
    }

    @Test
    void decline() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_5\",\"name\":\"sample\"},\"id\":\"sample\",\"items\":[{\"type\":\"feature\",\"feature\":{\"code\":\"sample\",\"id\":\"feature_id_25\"},\"id\":\"sample\"}],\"message\":\"sample\",\"source\":\"api\",\"status\":\"open\"}");
        mock.client
                .featureRequests()
                .decline(
                        "id",
                        PerseidMock.decode(com.meteroid.models.DeclineFeatureRequest.class, "{}"));
        assertEquals(List.of("POST /api/v2/feature-requests/id/decline"), mock.requests);
    }
}
