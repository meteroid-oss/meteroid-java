// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class LicensesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"auto_issued\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_41\",\"name\":\"sample\"},\"delivery\":\"online\",\"ephemeral_hours\":-2147483648,\"has_activation_code\":true,\"id\":\"license_id_78\",\"instance_id\":\"sample\",\"last_refreshed_at\":\"2023-12-31T23:59:59.999-05:30\",\"metadata\":{\"alpha\":\"sample\"},\"revoked_at\":\"2023-12-31T23:59:59.999-05:30\",\"revoked_immediately\":false,\"status\":\"revoked\",\"subscription\":{\"id\":\"subscription_id_8\"},\"validity_days\":-123456789}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.licenses().list();
        assertEquals(List.of("GET /api/v2/licenses"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_issued\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_41\",\"name\":\"sample\"},\"delivery\":\"online\",\"ephemeral_hours\":-2147483648,\"has_activation_code\":true,\"id\":\"license_id_78\",\"instance_id\":\"sample\",\"last_refreshed_at\":\"2023-12-31T23:59:59.999-05:30\",\"metadata\":{\"alpha\":\"sample\"},\"revoked_at\":\"2023-12-31T23:59:59.999-05:30\",\"revoked_immediately\":false,\"status\":\"revoked\",\"subscription\":{\"id\":\"subscription_id_8\"},\"validity_days\":-123456789}");
        mock.client
                .licenses()
                .create(PerseidMock.decode(com.meteroid.models.CreateLicense.class, "{}"));
        assertEquals(List.of("POST /api/v2/licenses"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_issued\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"customer\":{\"id\":\"customer_id_19\",\"name\":\"sample\"},\"delivery\":\"offline\",\"ephemeral_hours\":-2147483648,\"has_activation_code\":true,\"id\":\"license_id_13\",\"instance_id\":\"sample\",\"last_refreshed_at\":\"2023-12-31T23:59:59.999-05:30\",\"metadata\":{\"alpha\":\"sample\"},\"revoked_at\":\"2023-12-31T23:59:59.999-05:30\",\"revoked_immediately\":true,\"status\":\"pending\",\"subscription\":{\"id\":\"subscription_id_88\"},\"validity_days\":-123456789}");
        mock.client.licenses().retrieve("id");
        assertEquals(List.of("GET /api/v2/licenses/id"), mock.requests);
    }

    @Test
    void retrieveActivationCode() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"activation_code\":\"sample\"}");
        mock.client.licenses().retrieveActivationCode("id");
        assertEquals(List.of("GET /api/v2/licenses/id/activation-code"), mock.requests);
    }

    @Test
    void revoke() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_issued\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"customer\":{\"id\":\"customer_id_19\",\"name\":\"sample\"},\"delivery\":\"offline\",\"ephemeral_hours\":-2147483648,\"has_activation_code\":true,\"id\":\"license_id_13\",\"instance_id\":\"sample\",\"last_refreshed_at\":\"2023-12-31T23:59:59.999-05:30\",\"metadata\":{\"alpha\":\"sample\"},\"revoked_at\":\"2023-12-31T23:59:59.999-05:30\",\"revoked_immediately\":true,\"status\":\"pending\",\"subscription\":{\"id\":\"subscription_id_88\"},\"validity_days\":-123456789}");
        mock.client
                .licenses()
                .revoke("id", PerseidMock.decode(com.meteroid.models.RevokeLicense.class, "{}"));
        assertEquals(List.of("POST /api/v2/licenses/id/revoke"), mock.requests);
    }

    @Test
    void signOffline() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"license\":{\"auto_issued\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"customer\":{\"id\":\"customer_id_41\",\"name\":\"sample\"},\"delivery\":\"online\",\"ephemeral_hours\":-2147483648,\"has_activation_code\":true,\"id\":\"license_id_78\",\"instance_id\":\"sample\",\"last_refreshed_at\":\"2023-12-31T23:59:59.999-05:30\",\"metadata\":{\"alpha\":\"sample\"},\"revoked_at\":\"2023-12-31T23:59:59.999-05:30\",\"revoked_immediately\":false,\"status\":\"revoked\",\"subscription\":{\"id\":\"subscription_id_8\"},\"validity_days\":-123456789},\"offline_license\":\"sample\"}");
        mock.client
                .licenses()
                .signOffline(
                        "id",
                        PerseidMock.decode(com.meteroid.models.SignOfflineLicense.class, "{}"));
        assertEquals(List.of("POST /api/v2/licenses/id/sign-offline"), mock.requests);
    }

    @Test
    void listSigningKeys() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"endpoints\":{\"activate_url\":\"sample\",\"events_url\":\"sample\",\"jwks_url\":\"sample\",\"refresh_url\":\"sample\"},\"keys\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"kid\":\"sample\",\"public_key_pem\":\"sample\",\"retired_at\":\"2024-03-15T10:30:45.123+02:00\",\"status\":\"active\"}]}");
        mock.client.licenses().listSigningKeys();
        assertEquals(List.of("GET /api/v2/licensing/signing-keys"), mock.requests);
    }
}
