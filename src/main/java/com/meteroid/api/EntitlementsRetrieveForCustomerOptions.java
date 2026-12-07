// this file is @generated
package com.meteroid.api;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveForCustomer}, immutable: build them with {@link
 * #builder()}.
 */
public final class EntitlementsRetrieveForCustomerOptions {
    private final String resource;
    private final String resourceType;
    private final String resourceKey;
    private final Map<String, String> attributes;

    private EntitlementsRetrieveForCustomerOptions(Builder builder) {
        this.resource = builder.resource;
        this.resourceType = builder.resourceType;
        this.resourceKey = builder.resourceKey;
        this.attributes = builder.attributes;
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
    public static EntitlementsRetrieveForCustomerOptions none() {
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
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> attributes() {
        return Optional.ofNullable(attributes);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EntitlementsRetrieveForCustomerOptions that = (EntitlementsRetrieveForCustomerOptions) o;
        return Objects.equals(resource, that.resource)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(resourceKey, that.resourceKey)
                && Objects.equals(attributes, that.attributes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resource, resourceType, resourceKey, attributes);
    }

    @Override
    public String toString() {
        return "EntitlementsRetrieveForCustomerOptions{"
                + "resource="
                + resource
                + ", resourceType="
                + resourceType
                + ", resourceKey="
                + resourceKey
                + ", attributes="
                + attributes
                + "}";
    }

    /** Builds {@link EntitlementsRetrieveForCustomerOptions}. */
    public static final class Builder {
        private String resource;
        private String resourceType;
        private String resourceKey;
        private Map<String, String> attributes;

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
         * </code>
         *
         * @param attributes the value, null to leave it out
         * @return this builder
         */
        public Builder attributes(Map<String, String> attributes) {
            this.attributes = attributes;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public EntitlementsRetrieveForCustomerOptions build() {
            return new EntitlementsRetrieveForCustomerOptions(this);
        }
    }
}
