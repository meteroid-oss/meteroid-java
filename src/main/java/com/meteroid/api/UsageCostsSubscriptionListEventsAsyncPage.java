// this file is @generated
package com.meteroid.api;

import com.meteroid.AsyncPage;
import com.meteroid.models.UsageEvent;
import com.meteroid.models.UsageEventListResponse;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link UsageCostsSubscriptionAsync#listEvents}: the {@link UsageEvent} items of one
 * response, and the properties of its body, {@link UsageEventListResponse}.
 */
public final class UsageCostsSubscriptionListEventsAsyncPage
        extends AsyncPage<UsageCostsSubscriptionListEventsAsyncPage, UsageEvent> {
    private final UsageEventListResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public UsageCostsSubscriptionListEventsAsyncPage(
            UsageEventListResponse body,
            List<UsageEvent> items,
            Supplier<CompletableFuture<UsageCostsSubscriptionListEventsAsyncPage>> next) {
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
        return "UsageCostsSubscriptionListEventsAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
