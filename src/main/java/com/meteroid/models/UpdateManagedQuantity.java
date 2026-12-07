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
 * A merge patch; the code never changes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateManagedQuantity {
    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("on_decrease")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OnDecrease> onDecrease = JsonField.missing();

    @JsonProperty("on_increase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OnIncrease> onIncrease = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateManagedQuantity() {}

    private UpdateManagedQuantity(Builder builder) {
        this.name = builder.name;
        this.onDecrease = builder.onDecrease;
        this.onIncrease = builder.onIncrease;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateManagedQuantity}.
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
        builder.name = name;
        builder.onDecrease = onDecrease;
        builder.onIncrease = onIncrease;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 1 to 255 characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Applies to the changes made from then on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OnDecrease> onDecrease() {
        return onDecrease.asOptional();
    }

    /**
     * Applies to the changes made from then on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OnIncrease> onIncrease() {
        return onIncrease.asOptional();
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
        UpdateManagedQuantity that = (UpdateManagedQuantity) o;
        return Objects.equals(name, that.name)
                && Objects.equals(onDecrease, that.onDecrease)
                && Objects.equals(onIncrease, that.onIncrease)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, onDecrease, onIncrease, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateManagedQuantity{"
                + "name="
                + name
                + ", onDecrease="
                + onDecrease
                + ", onIncrease="
                + onIncrease
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateManagedQuantity}. */
    public static final class Builder {
        private JsonField<String> name = JsonField.missing();
        private JsonField<OnDecrease> onDecrease = JsonField.missing();
        private JsonField<OnIncrease> onIncrease = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 1 to 255 characters.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Applies to the changes made from then on.
         *
         * @param onDecrease the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder onDecrease(OnDecrease onDecrease) {
            this.onDecrease = JsonField.ofNullable(onDecrease);
            return this;
        }

        /**
         * Applies to the changes made from then on.
         *
         * @param onIncrease the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder onIncrease(OnIncrease onIncrease) {
            this.onIncrease = JsonField.ofNullable(onIncrease);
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
         * The {@code UpdateManagedQuantity}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateManagedQuantity build() {
            return new UpdateManagedQuantity(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateManagedQuantity}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateManagedQuantity fromJson(String json) {
        return Utils.parse(json, UpdateManagedQuantity.class);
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
