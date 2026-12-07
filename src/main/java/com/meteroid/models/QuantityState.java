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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A managed quantity the subscription holds (seats).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuantityState {
    @JsonProperty("held")
    private BigDecimal held;

    @JsonProperty("pending")
    private List<PendingQuantity> pending;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuantityState() {}

    private QuantityState(Builder builder) {
        this.held = builder.held;
        this.pending = Utils.copyList(builder.pending);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuantityState}.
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
        builder.held = held;
        builder.pending = Utils.mutableList(pending);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The count in force now, as a decimal string.
     *
     * @return the value, never null
     */
    public BigDecimal held() {
        return Utils.required(held, "held");
    }

    /**
     * The counts to come, soonest first, each the count once it applies.
     *
     * @return the value, never null
     */
    public List<PendingQuantity> pending() {
        return Utils.required(pending, "pending");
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
        QuantityState that = (QuantityState) o;
        return Objects.equals(held, that.held)
                && Objects.equals(pending, that.pending)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(held, pending, additionalProperties);
    }

    @Override
    public String toString() {
        return "QuantityState{"
                + "held="
                + held
                + ", pending="
                + pending
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuantityState}. */
    public static final class Builder {
        private BigDecimal held;
        private List<PendingQuantity> pending;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The count in force now, as a decimal string.
         *
         * @param held the value
         * @return this builder
         */
        public Builder held(BigDecimal held) {
            this.held = held;
            return this;
        }

        /**
         * The counts to come, soonest first, each the count once it applies.
         *
         * @param pending the value
         * @return this builder
         */
        public Builder pending(List<PendingQuantity> pending) {
            this.pending = Utils.mutableList(pending);
            return this;
        }

        /**
         * Adds an item to {@code pending}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPendingItem(PendingQuantity item) {
            if (this.pending == null) {
                this.pending = new ArrayList<>();
            }
            this.pending.add(item);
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
         * The {@code QuantityState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuantityState build() {
            Utils.checkRequired(held, "held");
            Utils.checkRequired(pending, "pending");
            return new QuantityState(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuantityState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static QuantityState fromJson(String json) {
        return Utils.parse(json, QuantityState.class);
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
