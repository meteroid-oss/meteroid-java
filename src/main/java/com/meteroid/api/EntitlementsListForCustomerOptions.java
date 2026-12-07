// this file is @generated
package com.meteroid.api;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listForCustomer}, immutable: build them with {@link #builder()}.
 */
public final class EntitlementsListForCustomerOptions {
    private final String resource;
    private final String resourceType;
    private final String resourceKey;
    private final Map<String, String> attributes;
    private final String ifNoneMatch;

    private EntitlementsListForCustomerOptions(Builder builder) {
        this.resource = builder.resource;
        this.resourceType = builder.resourceType;
        this.resourceKey = builder.resourceKey;
        this.attributes = builder.attributes;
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
    public static EntitlementsListForCustomerOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.resource = resource;
        builder.resourceType = resourceType;
        builder.resourceKey = resourceKey;
        builder.attributes = attributes;
        builder.ifNoneMatch = ifNoneMatch;
        return builder;
    }

    /**
     * A stored resource of the customer, by id
     *
     * @return the value, empty when unset
     */
    public Optional<String> resource() {
        return Optional.ofNullable(resource);
    }

    /**
     * With <code>resource[key]</code>: a resource, stored or not, by its type's code
     *
     * @return the value, empty when unset
     */
    public Optional<String> resourceType() {
        return Optional.ofNullable(resourceType);
    }

    /**
     * With <code>resource[type]</code>: the resource's key value
     *
     * @return the value, empty when unset
     */
    public Optional<String> resourceKey() {
        return Optional.ofNullable(resourceKey);
    }

    /**
     * Asserted attributes, as <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>
     * ; a stored resource's own win
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> attributes() {
        return Optional.ofNullable(attributes);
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
        EntitlementsListForCustomerOptions that = (EntitlementsListForCustomerOptions) o;
        return Objects.equals(resource, that.resource)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(resourceKey, that.resourceKey)
                && Objects.equals(attributes, that.attributes)
                && Objects.equals(ifNoneMatch, that.ifNoneMatch);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resource, resourceType, resourceKey, attributes, ifNoneMatch);
    }

    @Override
    public String toString() {
        return "EntitlementsListForCustomerOptions{"
                + "resource="
                + resource
                + ", resourceType="
                + resourceType
                + ", resourceKey="
                + resourceKey
                + ", attributes="
                + attributes
                + ", ifNoneMatch="
                + ifNoneMatch
                + "}";
    }

    /** Builds {@link EntitlementsListForCustomerOptions}. */
    public static final class Builder {
        private String resource;
        private String resourceType;
        private String resourceKey;
        private Map<String, String> attributes;
        private String ifNoneMatch;

        private Builder() {}

        /**
         * A stored resource of the customer, by id
         *
         * @param resource the value, null to leave it out
         * @return this builder
         */
        public Builder resource(String resource) {
            this.resource = resource;
            return this;
        }

        /**
         * With <code>resource[key]</code>: a resource, stored or not, by its type's code
         *
         * @param resourceType the value, null to leave it out
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * With <code>resource[type]</code>: the resource's key value
         *
         * @param resourceKey the value, null to leave it out
         * @return this builder
         */
        public Builder resourceKey(String resourceKey) {
            this.resourceKey = resourceKey;
            return this;
        }

        /**
         * Asserted attributes, as <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;
         * </code>; a stored resource's own win
         *
         * @param attributes the value, null to leave it out
         * @return this builder
         */
        public Builder attributes(Map<String, String> attributes) {
            this.attributes = attributes;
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
        public EntitlementsListForCustomerOptions build() {
            return new EntitlementsListForCustomerOptions(this);
        }
    }
}
