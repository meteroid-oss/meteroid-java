// this file is @generated
package com.meteroid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RolloutsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"counts\":{\"applied\":-9007199254740993,\"blocked\":-9007199254740993,\"changed\":-9007199254740993,\"failed\":-9007199254740993,\"left_out\":-9007199254740993,\"notices_sent\":9007199254740993,\"preparing\":9007199254740993,\"ready\":9007199254740993,\"sales_led\":9007199254740993,\"self_serve\":-9007199254740993,\"superseded\":9007199254740993,\"to_review\":-9007199254740993,\"total\":-9007199254740993,\"withdrawn\":-9007199254740993,\"written\":9007199254740993},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"currencies\":[\"sample\"],\"id\":\"sample\",\"kind\":\"indexation\",\"name\":\"sample\",\"retire_source\":false,\"revision\":-2147483648,\"settings\":{\"contract_cap\":\"contract_uplift\",\"delay_months\":-2147483648,\"negotiated\":\"list\",\"notice_days\":-2147483648,\"notify\":false,\"ramp\":false,\"review_days\":123456789,\"review_default\":\"accept\",\"sales_led\":\"automatic\"},\"source_plan\":{\"code\":\"sample\",\"id\":\"plan_id_2\"},\"source_versions\":[2147483647],\"status\":\"draft\",\"totals\":[{\"after_monthly_amount\":-9007199254740993,\"before_monthly_amount\":9007199254740993,\"currency\":\"sample\",\"subscriptions\":9007199254740993}]}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.rollouts().list();
        assertEquals(List.of("GET /api/v2/rollouts"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"applied\":-9007199254740993,\"blocked\":-9007199254740993,\"changed\":9007199254740993,\"failed\":9007199254740993,\"left_out\":-9007199254740993,\"notices_sent\":9007199254740993,\"preparing\":9007199254740993,\"ready\":-9007199254740993,\"sales_led\":-9007199254740993,\"self_serve\":-9007199254740993,\"superseded\":-9007199254740993,\"to_review\":-9007199254740993,\"total\":-9007199254740993,\"withdrawn\":-9007199254740993,\"written\":-9007199254740993},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currencies\":[\"sample\"],\"id\":\"sample\",\"kind\":\"indexation\",\"name\":\"sample\",\"retire_source\":false,\"revision\":2147483647,\"settings\":{\"contract_cap\":\"contract_uplift\",\"delay_months\":2147483647,\"negotiated\":\"keep_discount\",\"notice_days\":2147483647,\"notify\":false,\"ramp\":false,\"review_days\":2147483647,\"review_default\":\"keep\",\"sales_led\":\"automatic\"},\"source_plan\":{\"code\":\"sample\",\"id\":\"plan_id_40\"},\"source_versions\":[-2147483648],\"status\":\"scheduled\",\"totals\":[{\"after_monthly_amount\":-9007199254740993,\"before_monthly_amount\":9007199254740993,\"currency\":\"sample\",\"subscriptions\":9007199254740993}]}");
        mock.client
                .rollouts()
                .create(
                        PerseidMock.decode(
                                com.meteroid.models.CreateRollout.class,
                                "{\"kind\":\"plan_move\",\"name\":\"sample\",\"source_plan\":\"sample\"}"));
        assertEquals(List.of("POST /api/v2/rollouts"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"applied\":-9007199254740993,\"blocked\":-9007199254740993,\"changed\":9007199254740993,\"failed\":9007199254740993,\"left_out\":-9007199254740993,\"notices_sent\":9007199254740993,\"preparing\":9007199254740993,\"ready\":-9007199254740993,\"sales_led\":-9007199254740993,\"self_serve\":-9007199254740993,\"superseded\":-9007199254740993,\"to_review\":-9007199254740993,\"total\":-9007199254740993,\"withdrawn\":-9007199254740993,\"written\":-9007199254740993},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currencies\":[\"sample\"],\"id\":\"sample\",\"kind\":\"indexation\",\"name\":\"sample\",\"retire_source\":false,\"revision\":2147483647,\"settings\":{\"contract_cap\":\"contract_uplift\",\"delay_months\":2147483647,\"negotiated\":\"keep_discount\",\"notice_days\":2147483647,\"notify\":false,\"ramp\":false,\"review_days\":2147483647,\"review_default\":\"keep\",\"sales_led\":\"automatic\"},\"source_plan\":{\"code\":\"sample\",\"id\":\"plan_id_40\"},\"source_versions\":[-2147483648],\"status\":\"scheduled\",\"totals\":[{\"after_monthly_amount\":-9007199254740993,\"before_monthly_amount\":9007199254740993,\"currency\":\"sample\",\"subscriptions\":9007199254740993}]}");
        mock.client.rollouts().retrieve("id");
        assertEquals(List.of("GET /api/v2/rollouts/id"), mock.requests);
    }

    @Test
    void cancel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"applied\":-9007199254740993,\"blocked\":-9007199254740993,\"changed\":9007199254740993,\"failed\":9007199254740993,\"left_out\":-9007199254740993,\"notices_sent\":9007199254740993,\"preparing\":9007199254740993,\"ready\":-9007199254740993,\"sales_led\":-9007199254740993,\"self_serve\":-9007199254740993,\"superseded\":-9007199254740993,\"to_review\":-9007199254740993,\"total\":-9007199254740993,\"withdrawn\":-9007199254740993,\"written\":-9007199254740993},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currencies\":[\"sample\"],\"id\":\"sample\",\"kind\":\"indexation\",\"name\":\"sample\",\"retire_source\":false,\"revision\":2147483647,\"settings\":{\"contract_cap\":\"contract_uplift\",\"delay_months\":2147483647,\"negotiated\":\"keep_discount\",\"notice_days\":2147483647,\"notify\":false,\"ramp\":false,\"review_days\":2147483647,\"review_default\":\"keep\",\"sales_led\":\"automatic\"},\"source_plan\":{\"code\":\"sample\",\"id\":\"plan_id_40\"},\"source_versions\":[-2147483648],\"status\":\"scheduled\",\"totals\":[{\"after_monthly_amount\":-9007199254740993,\"before_monthly_amount\":9007199254740993,\"currency\":\"sample\",\"subscriptions\":9007199254740993}]}");
        mock.client
                .rollouts()
                .cancel("id", PerseidMock.decode(com.meteroid.models.CancelRollout.class, "{}"));
        assertEquals(List.of("POST /api/v2/rollouts/id/cancel"), mock.requests);
    }

    @Test
    void schedule() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"applied\":-9007199254740993,\"blocked\":-9007199254740993,\"changed\":9007199254740993,\"failed\":9007199254740993,\"left_out\":-9007199254740993,\"notices_sent\":9007199254740993,\"preparing\":9007199254740993,\"ready\":-9007199254740993,\"sales_led\":-9007199254740993,\"self_serve\":-9007199254740993,\"superseded\":-9007199254740993,\"to_review\":-9007199254740993,\"total\":-9007199254740993,\"withdrawn\":-9007199254740993,\"written\":-9007199254740993},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"currencies\":[\"sample\"],\"id\":\"sample\",\"kind\":\"indexation\",\"name\":\"sample\",\"retire_source\":false,\"revision\":2147483647,\"settings\":{\"contract_cap\":\"contract_uplift\",\"delay_months\":2147483647,\"negotiated\":\"keep_discount\",\"notice_days\":2147483647,\"notify\":false,\"ramp\":false,\"review_days\":2147483647,\"review_default\":\"keep\",\"sales_led\":\"automatic\"},\"source_plan\":{\"code\":\"sample\",\"id\":\"plan_id_40\"},\"source_versions\":[-2147483648],\"status\":\"scheduled\",\"totals\":[{\"after_monthly_amount\":-9007199254740993,\"before_monthly_amount\":9007199254740993,\"currency\":\"sample\",\"subscriptions\":9007199254740993}]}");
        mock.client
                .rollouts()
                .schedule(
                        "id",
                        PerseidMock.decode(
                                com.meteroid.models.ScheduleRollout.class,
                                "{\"revision\":-2147483648}"));
        assertEquals(List.of("POST /api/v2/rollouts/id/schedule"), mock.requests);
    }

    @Test
    void listSubscriptions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"customer\":{\"id\":\"customer_id_20\",\"name\":\"sample\"},\"notify\":true,\"review\":\"none\",\"segment_reasons\":[\"contract\"],\"status\":\"failed\",\"subscription\":{\"id\":\"subscription_id_49\"}}],\"has_more\":true,\"next_cursor\":\"sample\"}");
        mock.client.rollouts().listSubscriptions("id");
        assertEquals(List.of("GET /api/v2/rollouts/id/subscriptions"), mock.requests);
    }

    @Test
    void listSubscriptionPriceChanges() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"currency\":\"sample\",\"effective_date\":\"2024-02-29\",\"lines\":[{\"change\":\"repriced\",\"name\":\"sample\",\"usage\":true}],\"period_months\":2147483647,\"rollout\":\"sample\"}]}");
        mock.client.rollouts().listSubscriptionPriceChanges("id_or_external_id");
        assertEquals(
                List.of("GET /api/v2/subscriptions/id_or_external_id/price-changes"),
                mock.requests);
    }
}
