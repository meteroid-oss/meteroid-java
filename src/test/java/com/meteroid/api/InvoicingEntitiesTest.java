// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class InvoicingEntitiesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"accounting_currency\":\"sample\",\"address\":{},\"country\":\"country_code_2\",\"default\":true,\"id\":\"invoicing_entity_id_67\",\"legal_name\":\"sample\",\"net_terms\":-123456789}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.invoicingEntities().list();
        assertEquals(List.of("GET /api/v2/invoicing-entities"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"accounting_currency\":\"sample\",\"address\":{},\"country\":\"country_code_79\",\"default\":true,\"id\":\"invoicing_entity_id_47\",\"legal_name\":\"sample\",\"net_terms\":123456789}");
        mock.client.invoicingEntities().retrieve("id");
        assertEquals(List.of("GET /api/v2/invoicing-entities/id"), mock.requests);
    }
}
