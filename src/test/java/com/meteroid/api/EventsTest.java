// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class EventsTest {

    @Test
    void ingest() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"accepted\":-9007199254740993,\"rejected\":[{\"event_id\":\"sample\",\"index\":-9007199254740993,\"message\":\"sample\",\"path\":\"sample\"}]}");
        mock.client
                .events()
                .ingest(
                        PerseidMock.decode(
                                com.meteroid.models.IngestEvents.class,
                                "{\"events\":[{\"code\":\"sample\",\"customer\":\"sample\",\"event_id\":\"sample\"}]}"));
        assertEquals(List.of("POST /api/v2/events/ingest"), mock.requests);
    }

    @Test
    void amend() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ingested_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .events()
                .amend(
                        "id",
                        PerseidMock.decode(
                                com.meteroid.models.AmendEvent.class,
                                "{\"customer\":\"sample\",\"properties\":{\"alpha\":\"sample\"},\"timestamp\":\"2024-03-15T10:30:45.123+02:00\"}"));
        assertEquals(List.of("POST /api/v2/events/id/amend"), mock.requests);
    }

    @Test
    void voidEvent() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ingested_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .events()
                .voidEvent(
                        "id",
                        PerseidMock.decode(
                                com.meteroid.models.VoidEvent.class, "{\"customer\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/events/id/void"), mock.requests);
    }
}
