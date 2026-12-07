// this file is @generated
package com.meteroid.api;

import com.meteroid.models.CouponStatus;
import com.meteroid.models.Order;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class CouponsListOptions {
    private final List<CouponStatus> status;
    private final Boolean includeArchived;
    private final Integer limit;
    private final String after;
    private final Order order;

    private CouponsListOptions(Builder builder) {
        this.status = builder.status;
        this.includeArchived = builder.includeArchived;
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
    public static CouponsListOptions none() {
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
        builder.includeArchived = includeArchived;
        builder.limit = limit;
        builder.after = after;
        builder.order = order;
        return builder;
    }

    /**
     * Only the coupons in one of these statuses (repeat the parameter for several); every coupon
     * not archived when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CouponStatus>> status() {
        return Optional.ofNullable(status);
    }

    /**
     * The archived coupons too; refused with <code>status</code>, which lists <code>archived</code>
     * itself.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeArchived() {
        return Optional.ofNullable(includeArchived);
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
        CouponsListOptions that = (CouponsListOptions) o;
        return Objects.equals(status, that.status)
                && Objects.equals(includeArchived, that.includeArchived)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(order, that.order);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, includeArchived, limit, after, order);
    }

    @Override
    public String toString() {
        return "CouponsListOptions{"
                + "status="
                + status
                + ", includeArchived="
                + includeArchived
                + ", limit="
                + limit
                + ", after="
                + after
                + ", order="
                + order
                + "}";
    }

    /** Builds {@link CouponsListOptions}. */
    public static final class Builder {
        private List<CouponStatus> status;
        private Boolean includeArchived;
        private Integer limit;
        private String after;
        private Order order;

        private Builder() {}

        /**
         * Only the coupons in one of these statuses (repeat the parameter for several); every
         * coupon not archived when left out.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<CouponStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * The archived coupons too; refused with <code>status</code>, which lists <code>archived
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
        public CouponsListOptions build() {
            return new CouponsListOptions(this);
        }
    }
}
