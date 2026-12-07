// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code listAccounts}, immutable: build them with {@link #builder()}. */
public final class AdoptionListAccountsOptions {
    private final String status;
    private final String reason;
    private final Integer createdWithinDays;
    private final String motion;
    private final String source;
    private final String campaign;
    private final String plan;
    private final String owner;
    private final String search;
    private final String sort;
    private final Integer limit;
    private final String after;

    private AdoptionListAccountsOptions(Builder builder) {
        this.status = builder.status;
        this.reason = builder.reason;
        this.createdWithinDays = builder.createdWithinDays;
        this.motion = builder.motion;
        this.source = builder.source;
        this.campaign = builder.campaign;
        this.plan = builder.plan;
        this.owner = builder.owner;
        this.search = builder.search;
        this.sort = builder.sort;
        this.limit = builder.limit;
        this.after = builder.after;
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
    public static AdoptionListAccountsOptions none() {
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
        builder.reason = reason;
        builder.createdWithinDays = createdWithinDays;
        builder.motion = motion;
        builder.source = source;
        builder.campaign = campaign;
        builder.plan = plan;
        builder.owner = owner;
        builder.search = search;
        builder.sort = sort;
        builder.limit = limit;
        builder.after = after;
        return builder;
    }

    /**
     * <code>in_progress</code>, <code>stalled</code> or <code>completed</code>, comma separated;
     * every status when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<String> status() {
        return Optional.ofNullable(status);
    }

    /**
     * Stall reasons, comma separated.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * Customers created in the last N days; all time when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> createdWithinDays() {
        return Optional.ofNullable(createdWithinDays);
    }

    /**
     * <code>self_serve</code>, <code>sales</code>, <code>partner</code> or <code>unknown</code>,
     * comma separated.
     *
     * @return the value, empty when unset
     */
    public Optional<String> motion() {
        return Optional.ofNullable(motion);
    }

    /**
     * Sources recorded on the first touch, comma separated.
     *
     * @return the value, empty when unset
     */
    public Optional<String> source() {
        return Optional.ofNullable(source);
    }

    /**
     * Campaigns recorded on the first touch, comma separated.
     *
     * @return the value, empty when unset
     */
    public Optional<String> campaign() {
        return Optional.ofNullable(campaign);
    }

    /**
     * Plan ids of the current subscription, comma separated.
     *
     * @return the value, empty when unset
     */
    public Optional<String> plan() {
        return Optional.ofNullable(plan);
    }

    /**
     * Owner user ids, comma separated.
     *
     * @return the value, empty when unset
     */
    public Optional<String> owner() {
        return Optional.ofNullable(owner);
    }

    /**
     * Matches the name or the external id.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * <code>value</code> (money at stake first, the default), <code>days_stuck</code>, <code>
     * created</code> or <code>name</code>. <code>created</code> and <code>name</code> keep their
     * order between the hourly recomputations, for syncing.
     *
     * @return the value, empty when unset
     */
    public Optional<String> sort() {
        return Optional.ofNullable(sort);
    }

    /**
     * 1 to 1000; 100 by default.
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdoptionListAccountsOptions that = (AdoptionListAccountsOptions) o;
        return Objects.equals(status, that.status)
                && Objects.equals(reason, that.reason)
                && Objects.equals(createdWithinDays, that.createdWithinDays)
                && Objects.equals(motion, that.motion)
                && Objects.equals(source, that.source)
                && Objects.equals(campaign, that.campaign)
                && Objects.equals(plan, that.plan)
                && Objects.equals(owner, that.owner)
                && Objects.equals(search, that.search)
                && Objects.equals(sort, that.sort)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                status,
                reason,
                createdWithinDays,
                motion,
                source,
                campaign,
                plan,
                owner,
                search,
                sort,
                limit,
                after);
    }

    @Override
    public String toString() {
        return "AdoptionListAccountsOptions{"
                + "status="
                + status
                + ", reason="
                + reason
                + ", createdWithinDays="
                + createdWithinDays
                + ", motion="
                + motion
                + ", source="
                + source
                + ", campaign="
                + campaign
                + ", plan="
                + plan
                + ", owner="
                + owner
                + ", search="
                + search
                + ", sort="
                + sort
                + ", limit="
                + limit
                + ", after="
                + after
                + "}";
    }

    /** Builds {@link AdoptionListAccountsOptions}. */
    public static final class Builder {
        private String status;
        private String reason;
        private Integer createdWithinDays;
        private String motion;
        private String source;
        private String campaign;
        private String plan;
        private String owner;
        private String search;
        private String sort;
        private Integer limit;
        private String after;

        private Builder() {}

        /**
         * <code>in_progress</code>, <code>stalled</code> or <code>completed</code>, comma
         * separated; every status when left out.
         *
         * @param status the value, null to leave it out
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Stall reasons, comma separated.
         *
         * @param reason the value, null to leave it out
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * Customers created in the last N days; all time when left out.
         *
         * @param createdWithinDays the value, null to leave it out
         * @return this builder
         */
        public Builder createdWithinDays(Integer createdWithinDays) {
            this.createdWithinDays = createdWithinDays;
            return this;
        }

        /**
         * <code>self_serve</code>, <code>sales</code>, <code>partner</code> or <code>unknown</code>
         * , comma separated.
         *
         * @param motion the value, null to leave it out
         * @return this builder
         */
        public Builder motion(String motion) {
            this.motion = motion;
            return this;
        }

        /**
         * Sources recorded on the first touch, comma separated.
         *
         * @param source the value, null to leave it out
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * Campaigns recorded on the first touch, comma separated.
         *
         * @param campaign the value, null to leave it out
         * @return this builder
         */
        public Builder campaign(String campaign) {
            this.campaign = campaign;
            return this;
        }

        /**
         * Plan ids of the current subscription, comma separated.
         *
         * @param plan the value, null to leave it out
         * @return this builder
         */
        public Builder plan(String plan) {
            this.plan = plan;
            return this;
        }

        /**
         * Owner user ids, comma separated.
         *
         * @param owner the value, null to leave it out
         * @return this builder
         */
        public Builder owner(String owner) {
            this.owner = owner;
            return this;
        }

        /**
         * Matches the name or the external id.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * <code>value</code> (money at stake first, the default), <code>days_stuck</code>, <code>
         * created</code> or <code>name</code>. <code>created</code> and <code>name</code> keep
         * their order between the hourly recomputations, for syncing.
         *
         * @param sort the value, null to leave it out
         * @return this builder
         */
        public Builder sort(String sort) {
            this.sort = sort;
            return this;
        }

        /**
         * 1 to 1000; 100 by default.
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
         * The parameters.
         *
         * @return immutable parameters
         */
        public AdoptionListAccountsOptions build() {
            return new AdoptionListAccountsOptions(this);
        }
    }
}
