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
 * A move of a usage-levels charge to another of its levels.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChangeLevel {
    @JsonProperty("included")
    private BigDecimal included;

    @JsonProperty("when")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<When> when = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangeLevel() {}

    private ChangeLevel(Builder builder) {
        this.included = builder.included;
        this.when = builder.when;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangeLevel}.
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
        builder.included = included;
        builder.when = when;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The usage the level includes, one of the charge's levels.
     *
     * @return the value, never null
     */
    public BigDecimal included() {
        return Utils.required(included, "included");
    }

    /**
     * A higher level applies <code>immediate</code>, a lower one at <code>period_end</code>;
     * checked when sent, and as the direction says when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<When> when() {
        return when.asOptional();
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
        ChangeLevel that = (ChangeLevel) o;
        return Objects.equals(included, that.included)
                && Objects.equals(when, that.when)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(included, when, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangeLevel{"
                + "included="
                + included
                + ", when="
                + when
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangeLevel}. */
    public static final class Builder {
        private BigDecimal included;
        private JsonField<When> when = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The usage the level includes, one of the charge's levels.
         *
         * @param included the value
         * @return this builder
         */
        public Builder included(BigDecimal included) {
            this.included = included;
            return this;
        }

        /**
         * A higher level applies <code>immediate</code>, a lower one at <code>period_end</code>;
         * checked when sent, and as the direction says when left out.
         *
         * @param when the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder when(When when) {
            this.when = JsonField.ofNullable(when);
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
         * The {@code ChangeLevel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangeLevel build() {
            Utils.checkRequired(included, "included");
            return new ChangeLevel(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangeLevel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ChangeLevel fromJson(String json) {
        return Utils.parse(json, ChangeLevel.class);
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
