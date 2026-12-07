// this file is @generated
package com.meteroid.api;

import com.meteroid.models.CustomPropertyEntity;
import com.meteroid.models.Order;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class CustomPropertyDefinitionsListOptions {
    private final CustomPropertyEntity entityType;
    private final Boolean includeArchived;
    private final Integer limit;
    private final String after;
    private final Order order;

    private CustomPropertyDefinitionsListOptions(Builder builder) {
        this.entityType = builder.entityType;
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
    public static CustomPropertyDefinitionsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.entityType = entityType;
        builder.includeArchived = includeArchived;
        builder.limit = limit;
        builder.after = after;
        builder.order = order;
        return builder;
    }

    /**
     * Only the definitions of this entity type.
     *
     * @return the value, empty when unset
     */
    public Optional<CustomPropertyEntity> entityType() {
        return Optional.ofNullable(entityType);
    }

    /**
     * Archived definitions too.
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
        CustomPropertyDefinitionsListOptions that = (CustomPropertyDefinitionsListOptions) o;
        return Objects.equals(entityType, that.entityType)
                && Objects.equals(includeArchived, that.includeArchived)
                && Objects.equals(limit, that.limit)
                && Objects.equals(after, that.after)
                && Objects.equals(order, that.order);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entityType, includeArchived, limit, after, order);
    }

    @Override
    public String toString() {
        return "CustomPropertyDefinitionsListOptions{"
                + "entityType="
                + entityType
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

    /** Builds {@link CustomPropertyDefinitionsListOptions}. */
    public static final class Builder {
        private CustomPropertyEntity entityType;
        private Boolean includeArchived;
        private Integer limit;
        private String after;
        private Order order;

        private Builder() {}

        /**
         * Only the definitions of this entity type.
         *
         * @param entityType the value, null to leave it out
         * @return this builder
         */
        public Builder entityType(CustomPropertyEntity entityType) {
            this.entityType = entityType;
            return this;
        }

        /**
         * Archived definitions too.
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
        public CustomPropertyDefinitionsListOptions build() {
            return new CustomPropertyDefinitionsListOptions(this);
        }
    }
}
