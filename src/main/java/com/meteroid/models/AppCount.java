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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The count after a report.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AppCount {
    @JsonProperty("applied")
    private Boolean applied;

    @JsonProperty("count")
    private BigDecimal count;

    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("replayed")
    private Boolean replayed;

    @JsonProperty("resource")
    private LevelResource resource;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AppCount() {}

    private AppCount(Builder builder) {
        this.applied = builder.applied;
        this.count = builder.count;
        this.feature = builder.feature;
        this.replayed = builder.replayed;
        this.resource = builder.resource;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AppCount}.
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
        builder.applied = applied;
        builder.count = count;
        builder.feature = feature;
        builder.replayed = replayed;
        builder.resource = resource;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * False for a report older than the last <code>set</code>: recorded, and changing nothing.
     *
     * @return the value, never null
     */
    public Boolean applied() {
        return Utils.required(applied, "applied");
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
     * The {@code feature} property.
     *
     * @return the value, never null
     */
    public FeatureRef feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * The store had the key: its first answer, nothing applied again.
     *
     * @return the value, never null
     */
    public Boolean replayed() {
        return Utils.required(replayed, "replayed");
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
        AppCount that = (AppCount) o;
        return Objects.equals(applied, that.applied)
                && Objects.equals(count, that.count)
                && Objects.equals(feature, that.feature)
                && Objects.equals(replayed, that.replayed)
                && Objects.equals(resource, that.resource)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(applied, count, feature, replayed, resource, additionalProperties);
    }

    @Override
    public String toString() {
        return "AppCount{"
                + "applied="
                + applied
                + ", count="
                + count
                + ", feature="
                + feature
                + ", replayed="
                + replayed
                + ", resource="
                + resource
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AppCount}. */
    public static final class Builder {
        private Boolean applied;
        private BigDecimal count;
        private FeatureRef feature;
        private Boolean replayed;
        private LevelResource resource;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * False for a report older than the last <code>set</code>: recorded, and changing nothing.
         *
         * @param applied the value
         * @return this builder
         */
        public Builder applied(Boolean applied) {
            this.applied = applied;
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
         * The {@code feature} property.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(FeatureRef feature) {
            this.feature = feature;
            return this;
        }

        /**
         * The store had the key: its first answer, nothing applied again.
         *
         * @param replayed the value
         * @return this builder
         */
        public Builder replayed(Boolean replayed) {
            this.replayed = replayed;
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
         * The {@code AppCount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AppCount build() {
            Utils.checkRequired(applied, "applied");
            Utils.checkRequired(count, "count");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(replayed, "replayed");
            return new AppCount(this);
        }
    }

    /**
     * Parse {@code json} as {@code AppCount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AppCount fromJson(String json) {
        return Utils.parse(json, AppCount.class);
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
