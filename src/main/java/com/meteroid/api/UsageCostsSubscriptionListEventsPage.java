// this file is @generated
package com.meteroid.api;

import com.meteroid.Page;
import com.meteroid.models.UsageEvent;
import com.meteroid.models.UsageEventListResponse;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * A page of {@link UsageCostsSubscription#listEvents}: the {@link UsageEvent} items of one
 * response, and the properties of its body, {@link UsageEventListResponse}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class UsageCostsSubscriptionListEventsPage
        extends Page<UsageCostsSubscriptionListEventsPage, UsageEvent> {
    private final UsageEventListResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public UsageCostsSubscriptionListEventsPage(
            UsageEventListResponse body,
            List<UsageEvent> items,
            Supplier<UsageCostsSubscriptionListEventsPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public UsageEventListResponse body() {
        return body;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<UsageEvent> data() {
        return body.data();
    }

    /**
     * Absent on the last page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    @Override
    public String toString() {
        return "UsageCostsSubscriptionListEventsPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
