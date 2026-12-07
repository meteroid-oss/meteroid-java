// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class CancellationFlowRetentionReasonsListOptions {
    private final Boolean includeArchived;

    private CancellationFlowRetentionReasonsListOptions(Builder builder) {
        this.includeArchived = builder.includeArchived;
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
    public static CancellationFlowRetentionReasonsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.includeArchived = includeArchived;
        return builder;
    }

    /**
     * The archived too, after the live; false by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeArchived() {
        return Optional.ofNullable(includeArchived);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CancellationFlowRetentionReasonsListOptions that =
                (CancellationFlowRetentionReasonsListOptions) o;
        return Objects.equals(includeArchived, that.includeArchived);
    }

    @Override
    public int hashCode() {
        return Objects.hash(includeArchived);
    }

    @Override
    public String toString() {
        return "CancellationFlowRetentionReasonsListOptions{"
                + "includeArchived="
                + includeArchived
                + "}";
    }

    /** Builds {@link CancellationFlowRetentionReasonsListOptions}. */
    public static final class Builder {
        private Boolean includeArchived;

        private Builder() {}

        /**
         * The archived too, after the live; false by default.
         *
         * @param includeArchived the value, null to leave it out
         * @return this builder
         */
        public Builder includeArchived(Boolean includeArchived) {
            this.includeArchived = includeArchived;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public CancellationFlowRetentionReasonsListOptions build() {
            return new CancellationFlowRetentionReasonsListOptions(this);
        }
    }
}
