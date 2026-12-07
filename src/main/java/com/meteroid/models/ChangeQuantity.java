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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A new count of a managed quantity: <code>set</code> or <code>delta</code>, not both.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChangeQuantity {
    @JsonProperty("activation")
    private SeatActivation activation;

    @JsonProperty("delta")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> delta = JsonField.missing();

    @JsonProperty("set")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> set = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangeQuantity() {}

    private ChangeQuantity(Builder builder) {
        this.activation = builder.activation;
        this.delta = builder.delta;
        this.set = builder.set;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangeQuantity}.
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
        builder.activation = activation;
        builder.delta = delta;
        builder.set = set;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When an increase is in force: <code>immediate</code> (the default) or <code>on_payment</code>
     * of its invoice. A decrease follows the quantity's policy either way.
     *
     * @return the value, empty when unset
     */
    public Optional<SeatActivation> activation() {
        return Optional.ofNullable(activation);
    }

    /**
     * The change of the count: <code>"+1"</code>, <code>"-2"</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> delta() {
        return delta.asOptional();
    }

    /**
     * The count to hold.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> set() {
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
        ChangeQuantity that = (ChangeQuantity) o;
        return Objects.equals(activation, that.activation)
                && Objects.equals(delta, that.delta)
                && Objects.equals(set, that.set)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(activation, delta, set, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangeQuantity{"
                + "activation="
                + activation
                + ", delta="
                + delta
                + ", set="
                + set
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangeQuantity}. */
    public static final class Builder {
        private SeatActivation activation;
        private JsonField<String> delta = JsonField.missing();
        private JsonField<String> set = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When an increase is in force: <code>immediate</code> (the default) or <code>on_payment
         * </code> of its invoice. A decrease follows the quantity's policy either way.
         *
         * @param activation the value
         * @return this builder
         */
        public Builder activation(SeatActivation activation) {
            this.activation = activation;
            return this;
        }

        /**
         * The change of the count: <code>"+1"</code>, <code>"-2"</code>.
         *
         * @param delta the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder delta(String delta) {
            this.delta = JsonField.ofNullable(delta);
            return this;
        }

        /**
         * The count to hold.
         *
         * @param set the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder set(String set) {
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
         * The {@code ChangeQuantity}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangeQuantity build() {
            return new ChangeQuantity(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangeQuantity}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ChangeQuantity fromJson(String json) {
        return Utils.parse(json, ChangeQuantity.class);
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
