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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The usage of the last <code>interval</code> <code>unit</code>s, up to now. Sends no alerts.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SlidingWindowReset {
    @JsonProperty("interval")
    private Integer interval;

    @JsonProperty("type")
    private String type = "sliding_window";

    @JsonProperty("unit")
    private Unit unit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SlidingWindowReset() {}

    private SlidingWindowReset(Builder builder) {
        this.interval = builder.interval;
        this.type = builder.type;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SlidingWindowReset}.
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
        builder.interval = interval;
        builder.type = type;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * At least 1.
     *
     * @return the value, never null
     */
    public Integer interval() {
        return Utils.required(interval, "interval");
    }

    /**
     * <code>sliding_window</code>: names this variant of <code>Reset</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The unit of the window.
     *
     * @return the value, never null
     */
    public Unit unit() {
        return Utils.required(unit, "unit");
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
        SlidingWindowReset that = (SlidingWindowReset) o;
        return Objects.equals(interval, that.interval)
                && Objects.equals(type, that.type)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(interval, type, unit, additionalProperties);
    }

    @Override
    public String toString() {
        return "SlidingWindowReset{"
                + "interval="
                + interval
                + ", type="
                + type
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SlidingWindowReset}. */
    public static final class Builder {
        private Integer interval;
        private String type = "sliding_window";
        private Unit unit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * At least 1.
         *
         * @param interval the value
         * @return this builder
         */
        public Builder interval(Integer interval) {
            this.interval = interval;
            return this;
        }

        /**
         * <code>sliding_window</code>: names this variant of <code>Reset</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The unit of the window.
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(Unit unit) {
            this.unit = unit;
            return this;
        }

        /**
         * The unit of the window.
         *
         * @param unit the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder unit(String unit) {
            return unit(Unit.of(unit));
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
         * The {@code SlidingWindowReset}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SlidingWindowReset build() {
            Utils.checkRequired(interval, "interval");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(unit, "unit");
            return new SlidingWindowReset(this);
        }
    }

    /**
     * Parse {@code json} as {@code SlidingWindowReset}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SlidingWindowReset fromJson(String json) {
        return Utils.parse(json, SlidingWindowReset.class);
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
