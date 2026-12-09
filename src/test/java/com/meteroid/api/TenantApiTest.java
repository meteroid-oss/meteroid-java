// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class TenantApiTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available_currencies\":[\"sample\"],\"currency\":\"sample\",\"environment\":\"staging\",\"id\":\"tenant_id_44\",\"livemode\":false,\"name\":\"sample\"}");
        mock.client.tenantApi().retrieve();
        assertEquals(List.of("GET /api/v2/tenant"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available_currencies\":[\"sample\"],\"currency\":\"sample\",\"environment\":\"staging\",\"id\":\"tenant_id_44\",\"livemode\":false,\"name\":\"sample\"}");
        mock.client
                .tenantApi()
                .update(PerseidMock.decode(com.meteroid.models.UpdateTenant.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/tenant"), mock.requests);
    }
}
