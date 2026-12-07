// this file is @generated
package com.meteroid.api;

import com.meteroid.Page;
import com.meteroid.models.Customer;
import com.meteroid.models.CustomerList;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * A page of {@link Customers#list}: the {@link Customer} items of one response, and the properties
 * of its body, {@link CustomerList}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class CustomersListPage extends Page<CustomersListPage, Customer> {
    private final CustomerList body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public CustomersListPage(
            CustomerList body, List<Customer> items, Supplier<CustomersListPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public CustomerList body() {
        return body;
    }

    /**
     * The items of the page, in the list's order.
     *
     * @return the value, never null
     */
    public List<Customer> data() {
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
        return "CustomersListPage{body=" + body + ", hasNextPage=" + hasNextPage() + "}";
    }
}
