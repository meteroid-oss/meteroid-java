// this file is @generated
package com.meteroid.api;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listEntitlements}, immutable: build them with {@link #builder()}.
 */
public final class CustomersListEntitlementsOptions {
    private final Map<String, String> resources;
    private final String ifNoneMatch;

    private CustomersListEntitlementsOptions(Builder builder) {
        this.resources = builder.resources;
        this.ifNoneMatch = builder.ifNoneMatch;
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
    public static CustomersListEntitlementsOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.resources = resources;
        builder.ifNoneMatch = ifNoneMatch;
        return builder;
    }

    /**
     * At most one resource, as <code>resources[&lt;key&gt;]=&lt;value&gt;</code>
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> resources() {
        return Optional.ofNullable(resources);
    }

    /**
     * The <code>ETag</code> of a previous answer
     *
     * @return the value, empty when unset
     */
    public Optional<String> ifNoneMatch() {
        return Optional.ofNullable(ifNoneMatch);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CustomersListEntitlementsOptions that = (CustomersListEntitlementsOptions) o;
        return Objects.equals(resources, that.resources)
                && Objects.equals(ifNoneMatch, that.ifNoneMatch);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resources, ifNoneMatch);
    }

    @Override
    public String toString() {
        return "CustomersListEntitlementsOptions{"
                + "resources="
                + resources
                + ", ifNoneMatch="
                + ifNoneMatch
                + "}";
    }

    /** Builds {@link CustomersListEntitlementsOptions}. */
    public static final class Builder {
        private Map<String, String> resources;
        private String ifNoneMatch;

        private Builder() {}

        /**
         * At most one resource, as <code>resources[&lt;key&gt;]=&lt;value&gt;</code>
         *
         * @param resources the value, null to leave it out
         * @return this builder
         */
        public Builder resources(Map<String, String> resources) {
            this.resources = resources;
            return this;
        }

        /**
         * The <code>ETag</code> of a previous answer
         *
         * @param ifNoneMatch the value, null to leave it out
         * @return this builder
         */
        public Builder ifNoneMatch(String ifNoneMatch) {
            this.ifNoneMatch = ifNoneMatch;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public CustomersListEntitlementsOptions build() {
            return new CustomersListEntitlementsOptions(this);
        }
    }
}
