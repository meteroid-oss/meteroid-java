// this file is @generated
package com.meteroid.api;

import com.meteroid.models.Order;
import com.meteroid.models.QuoteStatus;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class QuotesListOptions {
    private final String customer;
    private final List<QuoteStatus> status;
    private final Integer limit;
    private final String after;
    private final Order order;

    private QuotesListOptions(Builder builder) {
        this.customer = builder.customer;
        this.status = builder.status;
        this.limit = builder.limit;
        this.after = builder.after;
        this.order = builder.order;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static QuotesListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.customer = customer;
        builder.status = status;
        builder.limit = limit;
        builder.after = after;
        builder.order = order;
        return builder;
    }

    /**
     * Only this customer's: its id or its external id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> customer() {
        return Optional.ofNullable(customer);
    }

    /**
     * Only those in one of these statuses: repeat the parameter for several (<code>
     * ?status=draft&amp;status=pending</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<List<QuoteStatus>> status() {
        return Optional.ofNullable(status);
    }

    /**
     * How many items, 1 to 100; 20 by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
        return Optional.ofNullable(limit);
    }

    /**
     * The <code>next_cursor</code> of the previous page; omit it for the first page. Send it back
     * as is, with the same filters and <code>order</code>: pages never repeat or skip an item as
     * the list changes. A cursor from another list is refused (<code>422 validation_failed</code>,
     * <code>invalid</code> at <code>after</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> after() {
        return Optional.ofNullable(after);
    }

    /**
     * <code>desc</code>, newest first (the default), or <code>asc</code>, oldest first.
     *
     * @return the value, empty when unset
     */
    public Optional<Order> order() {
        return Optional.ofNullable(order);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        QuotesListOptions that = (QuotesListOptions) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(status, that.status)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(order, that.order);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, status, limit, after, order);
    }

    @Override
    public String toString() {
        return "QuotesListOptions{"
                + "customer="
                + customer
                + ", status="
                + status
                + ", limit="
                + limit
                + ", after="
                + after
                + ", order="
                + order
                + "}";
    }

    /** Builds {@link QuotesListOptions}. */
    public static final class Builder {
        private String customer;
        private List<QuoteStatus> status;
        private Integer limit;
        private String after;
        private Order order;

        private Builder() {}

        /**
         * Only this customer's: its id or its external id.
         *
         * @param customer the value, null to leave it out
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Only those in one of these statuses: repeat the parameter for several (<code>
         * ?status=draft&amp;status=pending</code>).
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<QuoteStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * How many items, 1 to 100; 20 by default.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The <code>next_cursor</code> of the previous page; omit it for the first page. Send it
         * back as is, with the same filters and <code>order</code>: pages never repeat or skip an
         * item as the list changes. A cursor from another list is refused (<code>
         * 422 validation_failed</code>, <code>invalid</code> at <code>after</code>).
         *
         * @param after the value, null to leave it out
         * @return this builder
         */
        public Builder after(String after) {
            this.after = after;
            return this;
        }

        /**
         * <code>desc</code>, newest first (the default), or <code>asc</code>, oldest first.
         *
         * @param order the value, null to leave it out
         * @return this builder
         */
        public Builder order(Order order) {
            this.order = order;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public QuotesListOptions build() {
            return new QuotesListOptions(this);
        }
    }
}
