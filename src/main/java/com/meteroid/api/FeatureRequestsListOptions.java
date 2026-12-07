// this file is @generated
package com.meteroid.api;

import com.meteroid.models.FeatureRequestStatus;
import com.meteroid.models.Order;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class FeatureRequestsListOptions {
    private final List<FeatureRequestStatus> status;
    private final String customer;
    private final String feature;
    private final String plan;
    private final String addOn;
    private final String product;
    private final Integer limit;
    private final String after;
    private final Order order;

    private FeatureRequestsListOptions(Builder builder) {
        this.status = builder.status;
        this.customer = builder.customer;
        this.feature = builder.feature;
        this.plan = builder.plan;
        this.addOn = builder.addOn;
        this.product = builder.product;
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
    public static FeatureRequestsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.status = status;
        builder.customer = customer;
        builder.feature = feature;
        builder.plan = plan;
        builder.addOn = addOn;
        builder.product = product;
        builder.limit = limit;
        builder.after = after;
        builder.order = order;
        return builder;
    }

    /**
     * Only those in one of these statuses: repeat the parameter for several.
     *
     * @return the value, empty when unset
     */
    public Optional<List<FeatureRequestStatus>> status() {
        return Optional.ofNullable(status);
    }

    /**
     * Only the customer's (id or external id).
     *
     * @return the value, empty when unset
     */
    public Optional<String> customer() {
        return Optional.ofNullable(customer);
    }

    /**
     * Only those asking for this feature (code or id).
     *
     * @return the value, empty when unset
     */
    public Optional<String> feature() {
        return Optional.ofNullable(feature);
    }

    /**
     * Only those asking for this plan (code or id).
     *
     * @return the value, empty when unset
     */
    public Optional<String> plan() {
        return Optional.ofNullable(plan);
    }

    /**
     * Only those asking for this add-on (code or id).
     *
     * @return the value, empty when unset
     */
    public Optional<String> addOn() {
        return Optional.ofNullable(addOn);
    }

    /**
     * Only those asking for this product (code or id).
     *
     * @return the value, empty when unset
     */
    public Optional<String> product() {
        return Optional.ofNullable(product);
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
        FeatureRequestsListOptions that = (FeatureRequestsListOptions) o;
        return Objects.equals(status, that.status)
                && Objects.equals(customer, that.customer)
                && Objects.equals(feature, that.feature)
                && Objects.equals(plan, that.plan)
                && Objects.equals(addOn, that.addOn)
                && Objects.equals(product, that.product)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(order, that.order);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, customer, feature, plan, addOn, product, limit, after, order);
    }

    @Override
    public String toString() {
        return "FeatureRequestsListOptions{"
                + "status="
                + status
                + ", customer="
                + customer
                + ", feature="
                + feature
                + ", plan="
                + plan
                + ", addOn="
                + addOn
                + ", product="
                + product
                + ", limit="
                + limit
                + ", after="
                + after
                + ", order="
                + order
                + "}";
    }

    /** Builds {@link FeatureRequestsListOptions}. */
    public static final class Builder {
        private List<FeatureRequestStatus> status;
        private String customer;
        private String feature;
        private String plan;
        private String addOn;
        private String product;
        private Integer limit;
        private String after;
        private Order order;

        private Builder() {}

        /**
         * Only those in one of these statuses: repeat the parameter for several.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<FeatureRequestStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * Only the customer's (id or external id).
         *
         * @param customer the value, null to leave it out
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Only those asking for this feature (code or id).
         *
         * @param feature the value, null to leave it out
         * @return this builder
         */
        public Builder feature(String feature) {
            this.feature = feature;
            return this;
        }

        /**
         * Only those asking for this plan (code or id).
         *
         * @param plan the value, null to leave it out
         * @return this builder
         */
        public Builder plan(String plan) {
            this.plan = plan;
            return this;
        }

        /**
         * Only those asking for this add-on (code or id).
         *
         * @param addOn the value, null to leave it out
         * @return this builder
         */
        public Builder addOn(String addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * Only those asking for this product (code or id).
         *
         * @param product the value, null to leave it out
         * @return this builder
         */
        public Builder product(String product) {
            this.product = product;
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
        public FeatureRequestsListOptions build() {
            return new FeatureRequestsListOptions(this);
        }
    }
}
