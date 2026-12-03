// this file is @generated
package com.meteroid.api;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code checkEntitlement}, immutable: build them with {@link #builder()}.
 */
public final class ChecksCheckEntitlementOptions {
    private final BigDecimal requested;
    private final BigDecimal currentCount;
    private final Boolean explain;
    private final String subscriptionId;
    private final Map<String, String> resources;
    private final Map<String, String> attributes;
    private final Map<String, String> group;

    private ChecksCheckEntitlementOptions(Builder builder) {
        this.requested = builder.requested;
        this.currentCount = builder.currentCount;
        this.explain = builder.explain;
        this.subscriptionId = builder.subscriptionId;
        this.resources = builder.resources;
        this.attributes = builder.attributes;
        this.group = builder.group;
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
    public static ChecksCheckEntitlementOptions none() {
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
        builder.subscriptionId = subscriptionId;
        builder.resources = resources;
        builder.attributes = attributes;
        builder.group = group;
        return builder;
    }

    /**
     * Units about to be consumed. Defaults to 1. <code>0</code> asks whether the customer is still
     * within the limit: refused once usage is already past a limit that refuses, as a credit
     * balance below 0 is.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> requested() {
        return Optional.ofNullable(requested);
    }

    /**
     * Limits counted by your app: replaces the stored count for this request. Server key only.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> currentCount() {
        return Optional.ofNullable(currentCount);
    }

    /**
     * Adds how each level's value was built. Server key only.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> explain() {
        return Optional.ofNullable(explain);
    }

    /**
     * Deprecated: also applies that subscription's credit at zero, as before. The subscription
     * deciding the feature still answers for its value.
     *
     * @return the value, empty when unset
     */
    public Optional<String> subscriptionId() {
        return Optional.ofNullable(subscriptionId);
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
     * Asserted attributes, as <code>attributes[&lt;type&gt;.&lt;attribute&gt;]=&lt;value&gt;</code>
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> attributes() {
        return Optional.ofNullable(attributes);
    }

    /**
     * No longer supported: limits are not grouped, and a check sending <code>
     * group[&lt;property&gt;]</code> is refused with 400
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> group() {
        return Optional.ofNullable(group);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChecksCheckEntitlementOptions that = (ChecksCheckEntitlementOptions) o;
        return Objects.equals(requested, that.requested)
                && Objects.equals(currentCount, that.currentCount)
                && Objects.equals(explain, that.explain)
                && Objects.equals(subscriptionId, that.subscriptionId)
                && Objects.equals(resources, that.resources)
                && Objects.equals(attributes, that.attributes)
                && Objects.equals(group, that.group);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                requested, currentCount, explain, subscriptionId, resources, attributes, group);
    }

    @Override
    public String toString() {
        return "ChecksCheckEntitlementOptions{"
                + "requested="
                + requested
                + ", currentCount="
                + currentCount
                + ", explain="
                + explain
                + ", subscriptionId="
                + subscriptionId
                + ", resources="
                + resources
                + ", attributes="
                + attributes
                + ", group="
                + group
                + "}";
    }

    /** Builds {@link ChecksCheckEntitlementOptions}. */
    public static final class Builder {
        private BigDecimal requested;
        private BigDecimal currentCount;
        private Boolean explain;
        private String subscriptionId;
        private Map<String, String> resources;
        private Map<String, String> attributes;
        private Map<String, String> group;

        private Builder() {}

        /**
         * Units about to be consumed. Defaults to 1. <code>0</code> asks whether the customer is
         * still within the limit: refused once usage is already past a limit that refuses, as a
         * credit balance below 0 is.
         *
         * @param requested the value, null to leave it out
         * @return this builder
         */
        public Builder requested(BigDecimal requested) {
            this.requested = requested;
            return this;
        }

        /**
         * Limits counted by your app: replaces the stored count for this request. Server key only.
         *
         * @param currentCount the value, null to leave it out
         * @return this builder
         */
        public Builder currentCount(BigDecimal currentCount) {
            this.currentCount = currentCount;
            return this;
        }

        /**
         * Adds how each level's value was built. Server key only.
         *
         * @param explain the value, null to leave it out
         * @return this builder
         */
        public Builder explain(Boolean explain) {
            this.explain = explain;
            return this;
        }

        /**
         * Deprecated: also applies that subscription's credit at zero, as before. The subscription
         * deciding the feature still answers for its value.
         *
         * @param subscriptionId the value, null to leave it out
         * @return this builder
         */
        public Builder subscriptionId(String subscriptionId) {
            this.subscriptionId = subscriptionId;
            return this;
        }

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
         * No longer supported: limits are not grouped, and a check sending <code>
         * group[&lt;property&gt;]</code> is refused with 400
         *
         * @param group the value, null to leave it out
         * @return this builder
         */
        public Builder group(Map<String, String> group) {
            this.group = group;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ChecksCheckEntitlementOptions build() {
            return new ChecksCheckEntitlementOptions(this);
        }
    }
}
