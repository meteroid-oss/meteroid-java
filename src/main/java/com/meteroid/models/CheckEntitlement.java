// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.meteroid.internal.JsonField;
import com.meteroid.internal.Utils;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What a check asks. <code>explain</code> and <code>current_count</code> take a secret key.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckEntitlement {
    @JsonProperty("attributes")
    private Map<String, String> attributes;

    @JsonProperty("current_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> currentCount = JsonField.missing();

    @JsonProperty("explain")
    private Boolean explain;

    @JsonProperty("feature")
    private String feature;

    @JsonProperty("requested")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> requested = JsonField.missing();

    @JsonProperty("resource")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceName> resource = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckEntitlement() {}

    private CheckEntitlement(Builder builder) {
        this.attributes = Utils.copyMap(builder.attributes);
        this.currentCount = builder.currentCount;
        this.explain = builder.explain;
        this.feature = builder.feature;
        this.requested = builder.requested;
        this.resource = builder.resource;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckEntitlement}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.attributes = Utils.mutableMap(attributes);
        builder.currentCount = currentCount;
        builder.explain = explain;
        builder.feature = feature;
        builder.requested = requested;
        builder.resource = resource;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Attributes of the resource, <code>{"site.environment": "staging"}</code>, for rows with a
     * <code>condition</code>; a stored resource's own values win.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> attributes() {
        return Optional.ofNullable(attributes);
    }

    /**
     * A limit counted by your app: the count to check, instead of the last one reported.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> currentCount() {
        return currentCount.asOptional();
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
     * The feature, by code or id.
     *
     * @return the value, never null
     */
    public String feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * The units about to be used; 1 by default. <code>0</code> asks whether the customer is still
     * within the limit: refused once usage is already past a limit that refuses, as a credit
     * balance below 0 is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> requested() {
        return requested.asOptional();
    }

    /**
     * The resource the use is for, stored or not: <code>{"id": "res_…"}</code>, or <code>
     * {"type": "site", "key": "s1"}</code>. Left out: the customer as a whole.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceName> resource() {
        return resource.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CheckEntitlement that = (CheckEntitlement) o;
        return Objects.equals(attributes, that.attributes)
                && Objects.equals(currentCount, that.currentCount)
                && Objects.equals(explain, that.explain)
                && Objects.equals(feature, that.feature)
                && Objects.equals(requested, that.requested)
                && Objects.equals(resource, that.resource)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attributes,
                currentCount,
                explain,
                feature,
                requested,
                resource,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckEntitlement{"
                + "attributes="
                + attributes
                + ", currentCount="
                + currentCount
                + ", explain="
                + explain
                + ", feature="
                + feature
                + ", requested="
                + requested
                + ", resource="
                + resource
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckEntitlement}. */
    public static final class Builder {
        private Map<String, String> attributes;
        private JsonField<BigDecimal> currentCount = JsonField.missing();
        private Boolean explain;
        private String feature;
        private JsonField<BigDecimal> requested = JsonField.missing();
        private JsonField<ResourceName> resource = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Attributes of the resource, <code>{"site.environment": "staging"}</code>, for rows with a
         * <code>condition</code>; a stored resource's own values win.
         *
         * @param attributes the value
         * @return this builder
         */
        public Builder attributes(Map<String, String> attributes) {
            this.attributes = Utils.mutableMap(attributes);
            return this;
        }

        /**
         * Puts an entry in {@code attributes}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putAttributesItem(String key, String item) {
            if (this.attributes == null) {
                this.attributes = new LinkedHashMap<>();
            }
            this.attributes.put(key, item);
            return this;
        }

        /**
         * A limit counted by your app: the count to check, instead of the last one reported.
         *
         * @param currentCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currentCount(BigDecimal currentCount) {
            this.currentCount = JsonField.ofNullable(currentCount);
            return this;
        }

        /**
         * Adds how each level's value was made (<code>explain</code> on each level).
         *
         * @param explain the value
         * @return this builder
         */
        public Builder explain(Boolean explain) {
            this.explain = explain;
            return this;
        }

        /**
         * The feature, by code or id.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(String feature) {
            this.feature = feature;
            return this;
        }

        /**
         * The units about to be used; 1 by default. <code>0</code> asks whether the customer is
         * still within the limit: refused once usage is already past a limit that refuses, as a
         * credit balance below 0 is.
         *
         * @param requested the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requested(BigDecimal requested) {
            this.requested = JsonField.ofNullable(requested);
            return this;
        }

        /**
         * The resource the use is for, stored or not: <code>{"id": "res_…"}</code>, or <code>
         * {"type": "site", "key": "s1"}</code>. Left out: the customer as a whole.
         *
         * @param resource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resource(ResourceName resource) {
            this.resource = JsonField.ofNullable(resource);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code CheckEntitlement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckEntitlement build() {
            Utils.checkRequired(feature, "feature");
            return new CheckEntitlement(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckEntitlement}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CheckEntitlement fromJson(String json) {
        return Utils.parse(json, CheckEntitlement.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
