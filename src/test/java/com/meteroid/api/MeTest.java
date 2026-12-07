// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class MeTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"instance\":{\"edition\":\"oss\"},\"key\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"api_token_id_5\",\"kind\":\"secret_key\",\"name\":\"sample\"},\"organization\":{\"id\":\"organization_id_56\",\"name\":\"sample\"},\"tenant\":{\"currency\":\"sample\",\"environment\":\"development\",\"id\":\"tenant_id_30\",\"livemode\":true,\"name\":\"sample\"}}");
        mock.client.me().retrieve();
        assertEquals(List.of("GET /api/v2/me"), mock.requests);
    }
}
