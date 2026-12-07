// this file is @generated
package com.meteroid.api;

import com.meteroid.Page;
import com.meteroid.models.FeatureRequest;
import com.meteroid.models.FeatureRequestList;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * A page of {@link FeatureRequests#list}: the {@link FeatureRequest} items of one response, and the
 * properties of its body, {@link FeatureRequestList}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class FeatureRequestsListPage extends Page<FeatureRequestsListPage, FeatureRequest> {
    private final FeatureRequestList body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public FeatureRequestsListPage(
            FeatureRequestList body,
            List<FeatureRequest> items,
            Supplier<FeatureRequestsListPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public FeatureRequestList body() {
        return body;
    }

    /**
     * The items of the page, in the list's order.
     *
     * @return the value, never null
     */
    public List<FeatureRequest> data() {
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
        return "FeatureRequestsListPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
