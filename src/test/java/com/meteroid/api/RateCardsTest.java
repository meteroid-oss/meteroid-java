// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RateCardsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"denomination\":\"credit_unit\",\"dimensions\":[\"sample\"],\"id\":\"rate_card_id_78\",\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_67\"},\"name\":\"sample\",\"on_unmatched\":\"ignore\",\"unit_size\":\"-0.000123\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.rateCards().list();
        assertEquals(List.of("GET /api/v2/rate-cards"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"denomination\":\"credit_unit\",\"dimensions\":[\"sample\"],\"id\":\"rate_card_id_78\",\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_67\"},\"name\":\"sample\",\"on_unmatched\":\"ignore\",\"unit_size\":\"-0.000123\",\"at\":\"2024-02-29\",\"rates\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}],\"scheduled\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}]}");
        mock.client
                .rateCards()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateRateCard.class,
                                "{\"code\":\"sample\",\"dimensions\":[\"sample\"],\"metric\":\"sample\",\"name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/rate-cards"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"denomination\":\"credit_unit\",\"dimensions\":[\"sample\"],\"id\":\"rate_card_id_78\",\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_67\"},\"name\":\"sample\",\"on_unmatched\":\"ignore\",\"unit_size\":\"-0.000123\",\"at\":\"2024-02-29\",\"rates\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}],\"scheduled\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}]}");
        mock.client.rateCards().retrieve("id_or_code");
        assertEquals(List.of("GET /api/v2/rate-cards/id_or_code"), mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"denomination\":\"credit_unit\",\"dimensions\":[\"sample\"],\"id\":\"rate_card_id_78\",\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_67\"},\"name\":\"sample\",\"on_unmatched\":\"ignore\",\"unit_size\":\"-0.000123\",\"at\":\"2024-02-29\",\"rates\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}],\"scheduled\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}]}");
        mock.client
                .rateCards()
                .update(
                        "id_or_code",
                        PerseidMock.decode(com.meteroid.models.UpdateRateCard.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/rate-cards/id_or_code"), mock.requests);
    }

    @Test
    void archive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"denomination\":\"credit_unit\",\"dimensions\":[\"sample\"],\"id\":\"rate_card_id_78\",\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_67\"},\"name\":\"sample\",\"on_unmatched\":\"ignore\",\"unit_size\":\"-0.000123\",\"at\":\"2024-02-29\",\"rates\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}],\"scheduled\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}]}");
        mock.client.rateCards().archive("id_or_code");
        assertEquals(List.of("POST /api/v2/rate-cards/id_or_code/archive"), mock.requests);
    }

    @Test
    void listChanges() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"actor\":{\"type\":\"user\"},\"id\":\"entity_activity_id_2\",\"kind\":\"created\",\"occurred_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.rateCards().listChanges("id_or_code");
        assertEquals(List.of("GET /api/v2/rate-cards/id_or_code/changes"), mock.requests);
    }

    @Test
    void updateRates() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"inserted\":-9007199254740993,\"rate_card\":{\"archived\":true,\"code\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"denomination\":\"money\",\"dimensions\":[\"sample\"],\"id\":\"rate_card_id_33\",\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_85\"},\"name\":\"sample\",\"on_unmatched\":\"hold\",\"unit_size\":\"12345.6789\",\"at\":\"1999-12-31\",\"rates\":[{\"effective_from\":\"2024-02-29\",\"key\":[\"sample\"]}],\"scheduled\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}]},\"removed\":-9007199254740993,\"replaced\":9007199254740993,\"unchanged\":-9007199254740993}");
        mock.client
                .rateCards()
                .updateRates(
                        "id_or_code", PerseidMock.decode(com.meteroid.models.SetRates.class, "{}"));
        assertEquals(List.of("PATCH /api/v2/rate-cards/id_or_code/rates"), mock.requests);
    }

    @Test
    void unarchive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"archived\":false,\"code\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"denomination\":\"credit_unit\",\"dimensions\":[\"sample\"],\"id\":\"rate_card_id_78\",\"metric\":{\"code\":\"sample\",\"id\":\"billable_metric_id_67\"},\"name\":\"sample\",\"on_unmatched\":\"ignore\",\"unit_size\":\"-0.000123\",\"at\":\"2024-02-29\",\"rates\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}],\"scheduled\":[{\"effective_from\":\"1999-12-31\",\"key\":[\"sample\"]}]}");
        mock.client.rateCards().unarchive("id_or_code");
        assertEquals(List.of("POST /api/v2/rate-cards/id_or_code/unarchive"), mock.requests);
    }
}
