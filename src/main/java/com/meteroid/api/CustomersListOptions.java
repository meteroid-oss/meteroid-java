// this file is @generated
package com.meteroid.api;

import com.meteroid.models.Order;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class CustomersListOptions {
    private final String search;
    private final Boolean includeArchived;
    private final OffsetDateTime updatedAfter;
    private final OffsetDateTime createdAfter;
    private final OffsetDateTime createdBefore;
    private final Integer limit;
    private final String after;
    private final Order order;

    private CustomersListOptions(Builder builder) {
        this.search = builder.search;
        this.includeArchived = builder.includeArchived;
        this.updatedAfter = builder.updatedAfter;
        this.createdAfter = builder.createdAfter;
        this.createdBefore = builder.createdBefore;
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
    public static CustomersListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.search = search;
        builder.includeArchived = includeArchived;
        builder.updatedAfter = updatedAfter;
        builder.createdAfter = createdAfter;
        builder.createdBefore = createdBefore;
        builder.limit = limit;
        builder.after = after;
        builder.order = order;
        return builder;
    }

    /**
     * Matched anywhere in the name, the external id or the email, ignoring case.
     *
     * @return the value, empty when unset
     */
    public Optional<String> search() {
        return Optional.ofNullable(search);
    }

    /**
     * The archived customers too; <code>false</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeArchived() {
        return Optional.ofNullable(includeArchived);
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
        CustomersListOptions that = (CustomersListOptions) o;
        return Objects.equals(search, that.search)
                && Objects.equals(includeArchived, that.includeArchived)
                && Objects.equals(updatedAfter, that.updatedAfter)
                && Objects.equals(createdAfter, that.createdAfter)
                && Objects.equals(createdBefore, that.createdBefore)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(order, that.order);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                search,
                includeArchived,
                updatedAfter,
                createdAfter,
                createdBefore,
                limit,
                after,
                order);
    }

    @Override
    public String toString() {
        return "CustomersListOptions{"
                + "search="
                + search
                + ", includeArchived="
                + includeArchived
                + ", updatedAfter="
                + updatedAfter
                + ", createdAfter="
                + createdAfter
                + ", createdBefore="
                + createdBefore
                + ", limit="
                + limit
                + ", after="
                + after
                + ", order="
                + order
                + "}";
    }

    /** Builds {@link CustomersListOptions}. */
    public static final class Builder {
        private String search;
        private Boolean includeArchived;
        private OffsetDateTime updatedAfter;
        private OffsetDateTime createdAfter;
        private OffsetDateTime createdBefore;
        private Integer limit;
        private String after;
        private Order order;

        private Builder() {}

        /**
         * Matched anywhere in the name, the external id or the email, ignoring case.
         *
         * @param search the value, null to leave it out
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * The archived customers too; <code>false</code> by default.
         *
         * @param includeArchived the value, null to leave it out
         * @return this builder
         */
        public Builder includeArchived(Boolean includeArchived) {
            this.includeArchived = includeArchived;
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
        public CustomersListOptions build() {
            return new CustomersListOptions(this);
        }
    }
}
