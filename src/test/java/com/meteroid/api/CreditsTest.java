// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CreditsTest {

    @Test
    void listLedger() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"amount\":-9007199254740993,\"applies_to\":\"usage\",\"balance_after\":9007199254740993,\"effective_at\":\"2023-12-31T23:59:59.999-05:30\",\"grant\":\"credit_grant_id_67\",\"id\":\"ledger_entry_id_39\",\"reason\":\"sample\",\"recorded_at\":\"2023-12-31T23:59:59.999-05:30\",\"sequence\":9007199254740993,\"type\":\"credit\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.credits().listLedger("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/customers/id_or_external_id/credit-ledger"), mock.requests);
    }
}
