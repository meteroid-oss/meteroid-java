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

/**
 * A count to come: a decrease waiting for the period's end, an increase waiting for its payment or
 * for the next period.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PendingQuantity {
    @JsonProperty("effective_at")
    private OffsetDateTime effectiveAt;

    @JsonProperty("value")
    private BigDecimal value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PendingQuantity() {}

    private PendingQuantity(Builder builder) {
        this.effectiveAt = builder.effectiveAt;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PendingQuantity}.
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
        builder.effectiveAt = effectiveAt;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When it applies; possibly past for an increase waiting for its payment.
     *
     * @return the value, never null
     */
    public OffsetDateTime effectiveAt() {
        return Utils.required(effectiveAt, "effective_at");
    }

    /**
     * The count once it applies.
     *
     * @return the value, never null
     */
    public BigDecimal value() {
        return Utils.required(value, "value");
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
        PendingQuantity that = (PendingQuantity) o;
        return Objects.equals(effectiveAt, that.effectiveAt)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(effectiveAt, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "PendingQuantity{"
                + "effectiveAt="
                + effectiveAt
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PendingQuantity}. */
    public static final class Builder {
        private OffsetDateTime effectiveAt;
        private BigDecimal value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When it applies; possibly past for an increase waiting for its payment.
         *
         * @param effectiveAt the value
         * @return this builder
         */
        public Builder effectiveAt(OffsetDateTime effectiveAt) {
            this.effectiveAt = effectiveAt;
            return this;
        }

        /**
         * The count once it applies.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(BigDecimal value) {
            this.value = value;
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
         * The {@code PendingQuantity}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PendingQuantity build() {
            Utils.checkRequired(effectiveAt, "effective_at");
            Utils.checkRequired(value, "value");
            return new PendingQuantity(this);
        }
    }

    /**
     * Parse {@code json} as {@code PendingQuantity}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PendingQuantity fromJson(String json) {
        return Utils.parse(json, PendingQuantity.class);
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
