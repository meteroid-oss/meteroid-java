// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ConnectedAccountsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"connected_organization\":\"organization_id_9\",\"connected_tenant\":\"tenant_id_39\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"connected_account_id_90\",\"invitation\":{\"country\":\"country_code_95\",\"email\":\"alice@example.com\",\"organization_name\":\"sample\"},\"metadata\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"onboarding_completed_at\":\"2024-03-15T10:30:45.123+02:00\",\"onboarding_mode\":\"full\",\"platform_customer\":{\"id\":\"customer_id_12\",\"name\":\"sample\"},\"revoked_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"suspended\",\"type\":\"express\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.connectedAccounts().list();
        assertEquals(List.of("GET /api/v2/connected-accounts"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connected_organization\":\"organization_id_9\",\"connected_tenant\":\"tenant_id_39\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"connected_account_id_90\",\"invitation\":{\"country\":\"country_code_95\",\"email\":\"alice@example.com\",\"organization_name\":\"sample\"},\"metadata\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"onboarding_completed_at\":\"2024-03-15T10:30:45.123+02:00\",\"onboarding_mode\":\"full\",\"platform_customer\":{\"id\":\"customer_id_12\",\"name\":\"sample\"},\"revoked_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"suspended\",\"type\":\"express\",\"onboarding_link\":{\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"url\":\"sample\"}}");
        mock.client
                .connectedAccounts()
                .create(PerseidMock.decode(com.meteroid.models.CreateConnectedAccount.class, "{}"));
        assertEquals(List.of("POST /api/v2/connected-accounts"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connected_organization\":\"organization_id_35\",\"connected_tenant\":\"tenant_id_0\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"connected_account_id_44\",\"invitation\":{\"country\":\"country_code_78\",\"email\":\"alice@example.com\",\"organization_name\":\"sample\"},\"metadata\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"onboarding_completed_at\":\"2023-12-31T23:59:59.999-05:30\",\"onboarding_mode\":\"express\",\"platform_customer\":{\"id\":\"customer_id_5\",\"name\":\"sample\"},\"revoked_at\":\"2024-03-15T10:30:45.123+02:00\",\"status\":\"active\",\"type\":\"standard\"}");
        mock.client.connectedAccounts().retrieve("id");
        assertEquals(List.of("GET /api/v2/connected-accounts/id"), mock.requests);
    }

    @Test
    void disconnect() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.connectedAccounts().disconnect("id");
        assertEquals(List.of("DELETE /api/v2/connected-accounts/id"), mock.requests);
    }

    @Test
    void createOnboardingLink() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"url\":\"sample\"}");
        mock.client
                .connectedAccounts()
                .createOnboardingLink(
                        "id",
                        PerseidMock.decode(com.meteroid.models.CreateOnboardingLink.class, "{}"));
        assertEquals(List.of("POST /api/v2/connected-accounts/id/onboarding-links"), mock.requests);
    }
}
