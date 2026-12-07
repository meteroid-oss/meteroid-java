// this file is @generated
package com.meteroid.api;

import com.meteroid.models.FeatureStatus;
import com.meteroid.models.LimitCountedBy;
import com.meteroid.models.Order;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class FeaturesListOptions {
    private final String product;
    private final List<FeatureStatus> status;
    private final Boolean includeArchived;
    private final String appliesPer;
    private final LimitCountedBy countedBy;
    private final Integer limit;
    private final String after;
    private final Order order;

    private FeaturesListOptions(Builder builder) {
        this.product = builder.product;
        this.status = builder.status;
        this.includeArchived = builder.includeArchived;
        this.appliesPer = builder.appliesPer;
        this.countedBy = builder.countedBy;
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
    public static FeaturesListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.product = product;
        builder.status = status;
        builder.includeArchived = includeArchived;
        builder.appliesPer = appliesPer;
        builder.countedBy = countedBy;
        builder.limit = limit;
        builder.after = after;
        builder.order = order;
        return builder;
    }

    /**
     * Only the features of this product, by code or id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> product() {
        return Optional.ofNullable(product);
    }

    /**
     * Only the features of these statuses (repeatable); archived ones are left out unless asked.
     *
     * @return the value, empty when unset
     */
    public Optional<List<FeatureStatus>> status() {
        return Optional.ofNullable(status);
    }

    /**
     * The archived features too; refused with <code>status</code>, which lists <code>archived
     * </code> itself.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeArchived() {
        return Optional.ofNullable(includeArchived);
    }

    /**
     * Only the features applying per this resource type (by code or id), or <code>customer</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> appliesPer() {
        return Optional.ofNullable(appliesPer);
    }

    /**
     * Only the limits counted this way: <code>events</code>, <code>app</code> or <code>credits
     * </code>.
     *
     * @return the value, empty when unset
     */
    public Optional<LimitCountedBy> countedBy() {
        return Optional.ofNullable(countedBy);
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
        FeaturesListOptions that = (FeaturesListOptions) o;
        return Objects.equals(product, that.product)
                && Objects.equals(status, that.status)
                && Objects.equals(includeArchived, that.includeArchived)
                && Objects.equals(appliesPer, that.appliesPer)
                && Objects.equals(countedBy, that.countedBy)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(order, that.order);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                product, status, includeArchived, appliesPer, countedBy, limit, after, order);
    }

    @Override
    public String toString() {
        return "FeaturesListOptions{"
                + "product="
                + product
                + ", status="
                + status
                + ", includeArchived="
                + includeArchived
                + ", appliesPer="
                + appliesPer
                + ", countedBy="
                + countedBy
                + ", limit="
                + limit
                + ", after="
                + after
                + ", order="
                + order
                + "}";
    }

    /** Builds {@link FeaturesListOptions}. */
    public static final class Builder {
        private String product;
        private List<FeatureStatus> status;
        private Boolean includeArchived;
        private String appliesPer;
        private LimitCountedBy countedBy;
        private Integer limit;
        private String after;
        private Order order;

        private Builder() {}

        /**
         * Only the features of this product, by code or id.
         *
         * @param product the value, null to leave it out
         * @return this builder
         */
        public Builder product(String product) {
            this.product = product;
            return this;
        }

        /**
         * Only the features of these statuses (repeatable); archived ones are left out unless
         * asked.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<FeatureStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * The archived features too; refused with <code>status</code>, which lists <code>archived
         * </code> itself.
         *
         * @param includeArchived the value, null to leave it out
         * @return this builder
         */
        public Builder includeArchived(Boolean includeArchived) {
            this.includeArchived = includeArchived;
            return this;
        }

        /**
         * Only the features applying per this resource type (by code or id), or <code>customer
         * </code>.
         *
         * @param appliesPer the value, null to leave it out
         * @return this builder
         */
        public Builder appliesPer(String appliesPer) {
            this.appliesPer = appliesPer;
            return this;
        }

        /**
         * Only the limits counted this way: <code>events</code>, <code>app</code> or <code>credits
         * </code>.
         *
         * @param countedBy the value, null to leave it out
         * @return this builder
         */
        public Builder countedBy(LimitCountedBy countedBy) {
            this.countedBy = countedBy;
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
        public FeaturesListOptions build() {
            return new FeaturesListOptions(this);
        }
    }
}
