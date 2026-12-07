// this file is @generated
package com.meteroid.api;

import com.meteroid.AsyncPage;
import com.meteroid.models.AdoptionAccount;
import com.meteroid.models.AdoptionAccountList;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * A page of {@link AdoptionAsync#listAccounts}: the {@link AdoptionAccount} items of one response,
 * and the properties of its body, {@link AdoptionAccountList}.
 */
public final class AdoptionListAccountsAsyncPage
        extends AsyncPage<AdoptionListAccountsAsyncPage, AdoptionAccount> {
    private final AdoptionAccountList body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public AdoptionListAccountsAsyncPage(
            AdoptionAccountList body,
            List<AdoptionAccount> items,
            Supplier<CompletableFuture<AdoptionListAccountsAsyncPage>> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public AdoptionAccountList body() {
        return body;
    }

    /**
     * The items of the page, in the list's order.
     *
     * @return the value, never null
     */
    public List<AdoptionAccount> data() {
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
        return "AdoptionListAccountsAsyncPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
