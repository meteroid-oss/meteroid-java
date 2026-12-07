// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CreditsWalletsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"credit_on_account\":9007199254740993,\"denies_at_zero\":false,\"low_balance_thresholds\":[-9007199254740993],\"subscription_credit\":[{\"credit_on_account\":9007199254740993,\"subscription\":{\"id\":\"subscription_id_80\"}}],\"upcoming_credit\":-9007199254740993,\"usage_at_zero\":\"follow_plan\",\"usage_only_credit\":-9007199254740993}]}");
        mock.client.credits().wallets().list("id_or_external_id");
        assertEquals(List.of("GET /api/v2/customers/id_or_external_id/wallets"), mock.requests);
    }

    @Test
    void check() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allowed\":false,\"as_of\":\"2024-03-15T10:30:45.123+02:00\",\"balance\":-9007199254740993,\"denies_at_zero\":false,\"exhausted\":true,\"lag_ms\":-9007199254740993}");
        mock.client.credits().wallets().check("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/wallets/check"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"credit_on_account\":9007199254740993,\"denies_at_zero\":true,\"low_balance_thresholds\":[-9007199254740993],\"subscription_credit\":[{\"credit_on_account\":-9007199254740993,\"subscription\":{\"id\":\"subscription_id_62\"}}],\"upcoming_credit\":-9007199254740993,\"usage_at_zero\":\"follow_plan\",\"usage_only_credit\":-9007199254740993}");
        mock.client.credits().wallets().retrieve("id_or_external_id", "wallet");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/wallets/wallet"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"credit_on_account\":9007199254740993,\"denies_at_zero\":true,\"low_balance_thresholds\":[-9007199254740993],\"subscription_credit\":[{\"credit_on_account\":-9007199254740993,\"subscription\":{\"id\":\"subscription_id_62\"}}],\"upcoming_credit\":-9007199254740993,\"usage_at_zero\":\"follow_plan\",\"usage_only_credit\":-9007199254740993}");
        mock.client
                .credits()
                .wallets()
                .update(
                        "id_or_external_id",
                        "wallet",
                        PerseidMock.decode(com.meteroid.models.UpdateWallet.class, "{}"));
        assertEquals(
                List.of("PATCH /api/v2/customers/id_or_external_id/wallets/wallet"), mock.requests);
    }
}
