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
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A count your app reports for a limit it counts: <code>set</code> the count, or <code>add</code>
 * to it (negative to remove), for the customer or for one resource.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReportUsage {
    @JsonProperty("add")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> add = JsonField.missing();

    @JsonProperty("at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> at = JsonField.missing();

    @JsonProperty("resource")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceName> resource = JsonField.missing();

    @JsonProperty("set")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> set = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReportUsage() {}

    private ReportUsage(Builder builder) {
        this.add = builder.add;
        this.at = builder.at;
        this.resource = builder.resource;
        this.set = builder.set;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReportUsage}.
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
        builder.add = add;
        builder.at = at;
        builder.resource = resource;
        builder.set = set;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A change of the count.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> add() {
        return add.asOptional();
    }

    /**
     * When the count was true; the time received by default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> at() {
        return at.asOptional();
    }

    /**
     * The resource counted, stored or not: <code>{"id": …}</code>, or <code>{"type": …, "key": …}
     * </code>. Left out: the customer as a whole.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceName> resource() {
        return resource.asOptional();
    }

    /**
     * The count now, not negative.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> set() {
        return set.asOptional();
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
        ReportUsage that = (ReportUsage) o;
        return Objects.equals(add, that.add)
                && Objects.equals(at, that.at)
                && Objects.equals(resource, that.resource)
                && Objects.equals(set, that.set)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(add, at, resource, set, additionalProperties);
    }

    @Override
    public String toString() {
        return "ReportUsage{"
                + "add="
                + add
                + ", at="
                + at
                + ", resource="
                + resource
                + ", set="
                + set
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReportUsage}. */
    public static final class Builder {
        private JsonField<BigDecimal> add = JsonField.missing();
        private JsonField<OffsetDateTime> at = JsonField.missing();
        private JsonField<ResourceName> resource = JsonField.missing();
        private JsonField<BigDecimal> set = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A change of the count.
         *
         * @param add the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder add(BigDecimal add) {
            this.add = JsonField.ofNullable(add);
            return this;
        }

        /**
         * When the count was true; the time received by default.
         *
         * @param at the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = JsonField.ofNullable(at);
            return this;
        }

        /**
         * The resource counted, stored or not: <code>{"id": …}</code>, or <code>
         * {"type": …, "key": …}</code>. Left out: the customer as a whole.
         *
         * @param resource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resource(ResourceName resource) {
            this.resource = JsonField.ofNullable(resource);
            return this;
        }

        /**
         * The count now, not negative.
         *
         * @param set the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder set(BigDecimal set) {
            this.set = JsonField.ofNullable(set);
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
         * The {@code ReportUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReportUsage build() {
            return new ReportUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReportUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ReportUsage fromJson(String json) {
        return Utils.parse(json, ReportUsage.class);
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
