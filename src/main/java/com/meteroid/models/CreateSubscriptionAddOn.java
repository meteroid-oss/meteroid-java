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
 * An add-on bought with a new subscription or quote: at its catalog price, or at its own (<code>
 * override</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSubscriptionAddOn {
    @JsonProperty("add_on")
    private String addOn;

    @JsonProperty("override")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AddOnOverride> override = JsonField.missing();

    @JsonProperty("quantity")
    private Integer quantity;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSubscriptionAddOn() {}

    private CreateSubscriptionAddOn(Builder builder) {
        this.addOn = builder.addOn;
        this.override = builder.override;
        this.quantity = builder.quantity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSubscriptionAddOn}.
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
        builder.addOn = addOn;
        builder.override = override;
        builder.quantity = quantity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The add-on, by code or id.
     *
     * @return the value, never null
     */
    public String addOn() {
        return Utils.required(addOn, "add_on");
    }

    /**
     * Its price for this subscription in place of its catalog price; the catalog price when left
     * out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AddOnOverride> override() {
        return override.asOptional();
    }

    /**
     * Instances held, a whole number from 1 to 2147483647; 1 when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> quantity() {
        return Optional.ofNullable(quantity);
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
        CreateSubscriptionAddOn that = (CreateSubscriptionAddOn) o;
        return Objects.equals(addOn, that.addOn)
                && Objects.equals(override, that.override)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOn, override, quantity, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSubscriptionAddOn{"
                + "addOn="
                + addOn
                + ", override="
                + override
                + ", quantity="
                + quantity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSubscriptionAddOn}. */
    public static final class Builder {
        private String addOn;
        private JsonField<AddOnOverride> override = JsonField.missing();
        private Integer quantity;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The add-on, by code or id.
         *
         * @param addOn the value
         * @return this builder
         */
        public Builder addOn(String addOn) {
            this.addOn = addOn;
            return this;
        }

        /**
         * Its price for this subscription in place of its catalog price; the catalog price when
         * left out.
         *
         * @param override the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder override(AddOnOverride override) {
            this.override = JsonField.ofNullable(override);
            return this;
        }

        /**
         * Instances held, a whole number from 1 to 2147483647; 1 when left out.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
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
         * The {@code CreateSubscriptionAddOn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSubscriptionAddOn build() {
            Utils.checkRequired(addOn, "add_on");
            return new CreateSubscriptionAddOn(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSubscriptionAddOn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateSubscriptionAddOn fromJson(String json) {
        return Utils.parse(json, CreateSubscriptionAddOn.class);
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
