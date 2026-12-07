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
import java.util.Optional;

/**
 * A managed quantity to create.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateManagedQuantity {
    @JsonProperty("code")
    private String code;

    @JsonProperty("name")
    private String name;

    @JsonProperty("on_decrease")
    private OnDecrease onDecrease;

    @JsonProperty("on_increase")
    private OnIncrease onIncrease;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateManagedQuantity() {}

    private CreateManagedQuantity(Builder builder) {
        this.code = builder.code;
        this.name = builder.name;
        this.onDecrease = builder.onDecrease;
        this.onIncrease = builder.onIncrease;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateManagedQuantity}.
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
        builder.code = code;
        builder.name = name;
        builder.onDecrease = onDecrease;
        builder.onIncrease = onIncrease;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Lowercase letters, digits, <code>_</code> and <code>-</code>, 64 at most; unique per tenant,
     * immutable.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * 1 to 255 characters.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * <code>at_period_end</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<OnDecrease> onDecrease() {
        return Optional.ofNullable(onDecrease);
    }

    /**
     * <code>immediately</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<OnIncrease> onIncrease() {
        return Optional.ofNullable(onIncrease);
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
        CreateManagedQuantity that = (CreateManagedQuantity) o;
        return Objects.equals(code, that.code)
                && Objects.equals(name, that.name)
                && Objects.equals(onDecrease, that.onDecrease)
                && Objects.equals(onIncrease, that.onIncrease)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, name, onDecrease, onIncrease, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateManagedQuantity{"
                + "code="
                + code
                + ", name="
                + name
                + ", onDecrease="
                + onDecrease
                + ", onIncrease="
                + onIncrease
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateManagedQuantity}. */
    public static final class Builder {
        private String code;
        private String name;
        private OnDecrease onDecrease;
        private OnIncrease onIncrease;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Lowercase letters, digits, <code>_</code> and <code>-</code>, 64 at most; unique per
         * tenant, immutable.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * 1 to 255 characters.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <code>at_period_end</code> when left out.
         *
         * @param onDecrease the value
         * @return this builder
         */
        public Builder onDecrease(OnDecrease onDecrease) {
            this.onDecrease = onDecrease;
            return this;
        }

        /**
         * <code>at_period_end</code> when left out.
         *
         * @param onDecrease the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder onDecrease(String onDecrease) {
            return onDecrease(OnDecrease.of(onDecrease));
        }

        /**
         * <code>immediately</code> when left out.
         *
         * @param onIncrease the value
         * @return this builder
         */
        public Builder onIncrease(OnIncrease onIncrease) {
            this.onIncrease = onIncrease;
            return this;
        }

        /**
         * <code>immediately</code> when left out.
         *
         * @param onIncrease the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder onIncrease(String onIncrease) {
            return onIncrease(OnIncrease.of(onIncrease));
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
         * The {@code CreateManagedQuantity}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateManagedQuantity build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(name, "name");
            return new CreateManagedQuantity(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateManagedQuantity}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateManagedQuantity fromJson(String json) {
        return Utils.parse(json, CreateManagedQuantity.class);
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
