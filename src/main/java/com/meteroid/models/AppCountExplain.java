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
import com.meteroid.internal.Utils;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A limit counted by your app: the count, the last <code>set</code> and the adds since.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AppCountExplain {
    @JsonProperty("adds_since")
    private Long addsSince;

    @JsonProperty("adds_sum")
    private BigDecimal addsSum;

    @JsonProperty("count")
    private BigDecimal count;

    @JsonProperty("last_add_at")
    private OffsetDateTime lastAddAt;

    @JsonProperty("last_set")
    private LastSet lastSet;

    @JsonProperty("resource")
    private LevelResource resource;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AppCountExplain() {}

    private AppCountExplain(Builder builder) {
        this.addsSince = builder.addsSince;
        this.addsSum = builder.addsSum;
        this.count = builder.count;
        this.lastAddAt = builder.lastAddAt;
        this.lastSet = builder.lastSet;
        this.resource = builder.resource;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AppCountExplain}.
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
        builder.addsSince = addsSince;
        builder.addsSum = addsSum;
        builder.count = count;
        builder.lastAddAt = lastAddAt;
        builder.lastSet = lastSet;
        builder.resource = resource;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code adds_since} property.
     *
     * @return the value, never null
     */
    public Long addsSince() {
        return Utils.required(addsSince, "adds_since");
    }

    /**
     * The {@code adds_sum} property.
     *
     * @return the value, never null
     */
    public BigDecimal addsSum() {
        return Utils.required(addsSum, "adds_sum");
    }

    /**
     * The {@code count} property.
     *
     * @return the value, never null
     */
    public BigDecimal count() {
        return Utils.required(count, "count");
    }

    /**
     * The {@code last_add_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> lastAddAt() {
        return Optional.ofNullable(lastAddAt);
    }

    /**
     * The {@code last_set} property.
     *
     * @return the value, empty when unset
     */
    public Optional<LastSet> lastSet() {
        return Optional.ofNullable(lastSet);
    }

    /**
     * The resource counted; absent for the customer as a whole.
     *
     * @return the value, empty when unset
     */
    public Optional<LevelResource> resource() {
        return Optional.ofNullable(resource);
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
        AppCountExplain that = (AppCountExplain) o;
        return Objects.equals(addsSince, that.addsSince)
                && Objects.equals(addsSum, that.addsSum)
                && Objects.equals(count, that.count)
                && Objects.equals(lastAddAt, that.lastAddAt)
                && Objects.equals(lastSet, that.lastSet)
                && Objects.equals(resource, that.resource)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addsSince, addsSum, count, lastAddAt, lastSet, resource, additionalProperties);
    }

    @Override
    public String toString() {
        return "AppCountExplain{"
                + "addsSince="
                + addsSince
                + ", addsSum="
                + addsSum
                + ", count="
                + count
                + ", lastAddAt="
                + lastAddAt
                + ", lastSet="
                + lastSet
                + ", resource="
                + resource
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AppCountExplain}. */
    public static final class Builder {
        private Long addsSince;
        private BigDecimal addsSum;
        private BigDecimal count;
        private OffsetDateTime lastAddAt;
        private LastSet lastSet;
        private LevelResource resource;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code adds_since} property.
         *
         * @param addsSince the value
         * @return this builder
         */
        public Builder addsSince(Long addsSince) {
            this.addsSince = addsSince;
            return this;
        }

        /**
         * The {@code adds_sum} property.
         *
         * @param addsSum the value
         * @return this builder
         */
        public Builder addsSum(BigDecimal addsSum) {
            this.addsSum = addsSum;
            return this;
        }

        /**
         * The {@code count} property.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(BigDecimal count) {
            this.count = count;
            return this;
        }

        /**
         * The {@code last_add_at} property.
         *
         * @param lastAddAt the value
         * @return this builder
         */
        public Builder lastAddAt(OffsetDateTime lastAddAt) {
            this.lastAddAt = lastAddAt;
            return this;
        }

        /**
         * The {@code last_set} property.
         *
         * @param lastSet the value
         * @return this builder
         */
        public Builder lastSet(LastSet lastSet) {
            this.lastSet = lastSet;
            return this;
        }

        /**
         * The resource counted; absent for the customer as a whole.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(LevelResource resource) {
            this.resource = resource;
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
         * The {@code AppCountExplain}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AppCountExplain build() {
            Utils.checkRequired(addsSince, "adds_since");
            Utils.checkRequired(addsSum, "adds_sum");
            Utils.checkRequired(count, "count");
            return new AppCountExplain(this);
        }
    }

    /**
     * Parse {@code json} as {@code AppCountExplain}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AppCountExplain fromJson(String json) {
        return Utils.parse(json, AppCountExplain.class);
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
