// this file is @generated
package com.meteroid.api;

import com.meteroid.models.Order;
import com.meteroid.models.SubscriptionStatus;
import com.meteroid.models.TrialListParam;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class SubscriptionsListOptions {
    private final String customer;
    private final String plan;
    private final List<SubscriptionStatus> status;
    private final OffsetDateTime updatedAfter;
    private final OffsetDateTime createdAfter;
    private final OffsetDateTime createdBefore;
    private final TrialListParam trial;
    private final Integer trialEndsWithinDays;
    private final Integer limit;
    private final String after;
    private final Order order;

    private SubscriptionsListOptions(Builder builder) {
        this.customer = builder.customer;
        this.plan = builder.plan;
        this.status = builder.status;
        this.updatedAfter = builder.updatedAfter;
        this.createdAfter = builder.createdAfter;
        this.createdBefore = builder.createdBefore;
        this.trial = builder.trial;
        this.trialEndsWithinDays = builder.trialEndsWithinDays;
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
    public static SubscriptionsListOptions none() {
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
        builder.plan = plan;
        builder.status = status;
        builder.updatedAfter = updatedAfter;
        builder.createdAfter = createdAfter;
        builder.createdBefore = createdBefore;
        builder.trial = trial;
        builder.trialEndsWithinDays = trialEndsWithinDays;
        builder.limit = limit;
        builder.after = after;
        builder.order = order;
        return builder;
    }

    /**
     * Only this customer's: its id or external id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> customer() {
        return Optional.ofNullable(customer);
    }

    /**
     * Only those on this plan, by code or id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> plan() {
        return Optional.ofNullable(plan);
    }

    /**
     * Only those in one of these statuses: repeat the parameter for several (<code>
     * ?status=active&amp;status=trial_active</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<List<SubscriptionStatus>> status() {
        return Optional.ofNullable(status);
    }

    /**
     * Only those changed after this moment (RFC 3339), to sync changes since a last read. A change
     * can commit under a time earlier than one already read: ask from the latest <code>updated_at
     * </code> read minus 5 minutes, and skip what reads again unchanged.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> updatedAfter() {
        return Optional.ofNullable(updatedAfter);
    }

    /**
     * Only those created after this moment (RFC 3339).
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> createdAfter() {
        return Optional.ofNullable(createdAfter);
    }

    /**
     * Only those created before this moment (RFC 3339).
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> createdBefore() {
        return Optional.ofNullable(createdBefore);
    }

    /**
     * Only those whose trial is ending (running, ending within <code>trial_ends_within_days</code>
     * ), awaiting a decision or awaiting payment.
     *
     * @return the value, empty when unset
     */
    public Optional<TrialListParam> trial() {
        return Optional.ofNullable(trial);
    }

    /**
     * With <code>trial=ending</code>: within this many days from today, 1 to 3650; 7 by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> trialEndsWithinDays() {
        return Optional.ofNullable(trialEndsWithinDays);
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
        SubscriptionsListOptions that = (SubscriptionsListOptions) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(plan, that.plan)
                && Objects.equals(status, that.status)
                && Objects.equals(updatedAfter, that.updatedAfter)
                && Objects.equals(createdAfter, that.createdAfter)
                && Objects.equals(createdBefore, that.createdBefore)
                && Objects.equals(trial, that.trial)
                && Objects.equals(trialEndsWithinDays, that.trialEndsWithinDays)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(order, that.order);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customer,
                plan,
                status,
                updatedAfter,
                createdAfter,
                createdBefore,
                trial,
                trialEndsWithinDays,
                limit,
                after,
                order);
    }

    @Override
    public String toString() {
        return "SubscriptionsListOptions{"
                + "customer="
                + customer
                + ", plan="
                + plan
                + ", status="
                + status
                + ", updatedAfter="
                + updatedAfter
                + ", createdAfter="
                + createdAfter
                + ", createdBefore="
                + createdBefore
                + ", trial="
                + trial
                + ", trialEndsWithinDays="
                + trialEndsWithinDays
                + ", limit="
                + limit
                + ", after="
                + after
                + ", order="
                + order
                + "}";
    }

    /** Builds {@link SubscriptionsListOptions}. */
    public static final class Builder {
        private String customer;
        private String plan;
        private List<SubscriptionStatus> status;
        private OffsetDateTime updatedAfter;
        private OffsetDateTime createdAfter;
        private OffsetDateTime createdBefore;
        private TrialListParam trial;
        private Integer trialEndsWithinDays;
        private Integer limit;
        private String after;
        private Order order;

        private Builder() {}

        /**
         * Only this customer's: its id or external id.
         *
         * @param customer the value, null to leave it out
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Only those on this plan, by code or id.
         *
         * @param plan the value, null to leave it out
         * @return this builder
         */
        public Builder plan(String plan) {
            this.plan = plan;
            return this;
        }

        /**
         * Only those in one of these statuses: repeat the parameter for several (<code>
         * ?status=active&amp;status=trial_active</code>).
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(List<SubscriptionStatus> status) {
            this.status = status;
            return this;
        }

        /**
         * Only those changed after this moment (RFC 3339), to sync changes since a last read. A
         * change can commit under a time earlier than one already read: ask from the latest <code>
         * updated_at</code> read minus 5 minutes, and skip what reads again unchanged.
         *
         * @param updatedAfter the value, null to leave it out
         * @return this builder
         */
        public Builder updatedAfter(OffsetDateTime updatedAfter) {
            this.updatedAfter = updatedAfter;
            return this;
        }

        /**
         * Only those created after this moment (RFC 3339).
         *
         * @param createdAfter the value, null to leave it out
         * @return this builder
         */
        public Builder createdAfter(OffsetDateTime createdAfter) {
            this.createdAfter = createdAfter;
            return this;
        }

        /**
         * Only those created before this moment (RFC 3339).
         *
         * @param createdBefore the value, null to leave it out
         * @return this builder
         */
        public Builder createdBefore(OffsetDateTime createdBefore) {
            this.createdBefore = createdBefore;
            return this;
        }

        /**
         * Only those whose trial is ending (running, ending within <code>trial_ends_within_days
         * </code>), awaiting a decision or awaiting payment.
         *
         * @param trial the value, null to leave it out
         * @return this builder
         */
        public Builder trial(TrialListParam trial) {
            this.trial = trial;
            return this;
        }

        /**
         * With <code>trial=ending</code>: within this many days from today, 1 to 3650; 7 by
         * default.
         *
         * @param trialEndsWithinDays the value, null to leave it out
         * @return this builder
         */
        public Builder trialEndsWithinDays(Integer trialEndsWithinDays) {
            this.trialEndsWithinDays = trialEndsWithinDays;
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
        public SubscriptionsListOptions build() {
            return new SubscriptionsListOptions(this);
        }
    }
}
