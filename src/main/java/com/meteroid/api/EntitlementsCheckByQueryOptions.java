// this file is @generated
package com.meteroid.api;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code checkByQuery}, immutable: build them with {@link #builder()}. */
public final class EntitlementsCheckByQueryOptions {
    private final String requested;
    private final String currentCount;
    private final Boolean explain;
    private final String resource;
    private final String resourceType;
    private final String resourceKey;
    private final Map<String, String> attributes;

    private EntitlementsCheckByQueryOptions(Builder builder) {
        this.requested = builder.requested;
        this.currentCount = builder.currentCount;
        this.explain = builder.explain;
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
    public static EntitlementsCheckByQueryOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.requested = requested;
        builder.currentCount = currentCount;
        builder.explain = explain;
        builder.resource = resource;
        builder.resourceType = resourceType;
        builder.resourceKey = resourceKey;
        builder.attributes = attributes;
        return builder;
    }

    /**
     * The units about to be used, a decimal string; 1 by default. <code>0</code> asks whether the
     * customer is still within the limit: refused once usage is already past a limit that refuses,
     * as a credit balance below 0 is.
     *
     * @return the value, empty when unset
     */
    public Optional<String> requested() {
        return Optional.ofNullable(requested);
    }

    /**
     * A limit counted by your app: the count to check, instead of the last one reported.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currentCount() {
        return Optional.ofNullable(currentCount);
    }

    /**
     * Adds how each level's value was made (<code>explain</code> on each level).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> explain() {
        return Optional.ofNullable(explain);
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
        EntitlementsCheckByQueryOptions that = (EntitlementsCheckByQueryOptions) o;
        return Objects.equals(requested, that.requested)
                && Objects.equals(currentCount, that.currentCount)
                && Objects.equals(explain, that.explain)
                && Objects.equals(resource, that.resource)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(resourceKey, that.resourceKey)
                && Objects.equals(attributes, that.attributes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                requested, currentCount, explain, resource, resourceType, resourceKey, attributes);
    }

    @Override
    public String toString() {
        return "EntitlementsCheckByQueryOptions{"
                + "requested="
                + requested
                + ", currentCount="
                + currentCount
                + ", explain="
                + explain
                + ", resource="
                + resource
                + ", resourceType="
                + resourceType
                + ", resourceKey="
                + resourceKey
                + ", attributes="
                + attributes
                + "}";
    }

    /** Builds {@link EntitlementsCheckByQueryOptions}. */
    public static final class Builder {
        private String requested;
        private String currentCount;
        private Boolean explain;
        private String resource;
        private String resourceType;
        private String resourceKey;
        private Map<String, String> attributes;

        private Builder() {}

        /**
         * The units about to be used, a decimal string; 1 by default. <code>0</code> asks whether
         * the customer is still within the limit: refused once usage is already past a limit that
         * refuses, as a credit balance below 0 is.
         *
         * @param requested the value, null to leave it out
         * @return this builder
         */
        public Builder requested(String requested) {
            this.requested = requested;
            return this;
        }

        /**
         * A limit counted by your app: the count to check, instead of the last one reported.
         *
         * @param currentCount the value, null to leave it out
         * @return this builder
         */
        public Builder currentCount(String currentCount) {
            this.currentCount = currentCount;
            return this;
        }

        /**
         * Adds how each level's value was made (<code>explain</code> on each level).
         *
         * @param explain the value, null to leave it out
         * @return this builder
         */
        public Builder explain(Boolean explain) {
            this.explain = explain;
            return this;
        }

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
        public EntitlementsCheckByQueryOptions build() {
            return new EntitlementsCheckByQueryOptions(this);
        }
    }
}
