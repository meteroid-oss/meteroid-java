// this file is @generated
package com.meteroid.api;

import com.meteroid.models.CheckoutStatus;
import com.meteroid.models.Order;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class CheckoutSessionsListOptions {
    private final Integer limit;
    private final String after;
    private final Order order;
    private final String customer;
    private final String subscription;
    private final List<CheckoutStatus> status;

    private CheckoutSessionsListOptions(Builder builder) {
        this.limit = builder.limit;
        this.after = builder.after;
        this.order = builder.order;
        this.customer = builder.customer;
        this.subscription = builder.subscription;
        this.status = builder.status;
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
    public static CheckoutSessionsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.limit = limit;
        builder.after = after;
        builder.order = order;
        builder.customer = customer;
        builder.subscription = subscription;
        builder.status = status;
        return builder;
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

    /**
     * The customer's id, or its external id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> customer() {
        return Optional.ofNullable(customer);
    }

    /**
     * Only the sessions of this subscription, by id or external id: the one an <code>on_checkout
     * </code> subscription was created with, or one that created it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * Only the sessions in one of these statuses: repeat the parameter for several (<code>
     * ?status=created&amp;status=awaiting_payment</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<List<CheckoutStatus>> status() {
        return Optional.ofNullable(status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CheckoutSessionsListOptions that = (CheckoutSessionsListOptions) o;
        return Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(order, that.order)
                && Objects.equals(customer, that.customer)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limit, after, order, customer, subscription, status);
    }

    @Override
    public String toString() {
        return "CheckoutSessionsListOptions{"
                + "limit="
                + limit
                + ", after="
                + after
                + ", order="
                + order
                + ", customer="
                + customer
                + ", subscription="
                + subscription
                + ", status="
                + status
                + "}";
    }

    /** Builds {@link CheckoutSessionsListOptions}. */
    public static final class Builder {
        private Integer limit;
        private String after;
        private Order order;
        private String customer;
        private String subscription;
        private List<CheckoutStatus> status;

        private Builder() {}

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
         * The customer's id, or its external id.
         *
         * @param customer the value, null to leave it out
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Only the sessions of this subscription, by id or external id: the one an <code>
         * on_checkout</code> subscription was created with, or one that created it.
         *
         * @param subscription the value, null to leave it out
         * @return this builder
         */
        public Builder subscription(String subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * Only the sessions in one of these statuses: repeat the parameter for several (<code>
         * ?status=created&amp;status=awaiting_payment</code>).
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<CheckoutStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public CheckoutSessionsListOptions build() {
            return new CheckoutSessionsListOptions(this);
        }
    }
}
