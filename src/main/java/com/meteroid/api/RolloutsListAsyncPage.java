// this file is @generated
package com.meteroid.api;

import com.meteroid.AsyncPage;
import com.meteroid.models.Rollout;
import com.meteroid.models.RolloutList;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link RolloutsAsync#list}: the {@link Rollout} items of one response, and the
 * properties of its body, {@link RolloutList}.
 */
public final class RolloutsListAsyncPage extends AsyncPage<RolloutsListAsyncPage, Rollout> {
    private final RolloutList body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public RolloutsListAsyncPage(
            RolloutList body,
            List<Rollout> items,
            Supplier<CompletableFuture<RolloutsListAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public RolloutList body() {
        return body;
    }

    /**
     * The items of the page, in the list's order.
     *
     * @return the value, never null
     */
    public List<Rollout> data() {
        return body.data();
    }

    /**
     * Whether another page follows: <code>next_cursor</code> is set when it does.
     *
     * @return the value, never null
     */
    public Boolean hasMore() {
        return body.hasMore();
    }

    /**
     * Pass it as <code>after</code> for the next page; null on the last.
     *
     * @return the value, empty when null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    @Override
    public String toString() {
        return "RolloutsListAsyncPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
