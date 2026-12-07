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
 * Another price for one charge of the subscription: the charge keeps how it bills its product.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChargeOverride {
    @JsonProperty("cadence")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Cadence> cadence = JsonField.missing();

    @JsonProperty("charge")
    private String charge;

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("price")
    private PriceModel price;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChargeOverride() {}

    private ChargeOverride(Builder builder) {
        this.cadence = builder.cadence;
        this.charge = builder.charge;
        this.name = builder.name;
        this.price = builder.price;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChargeOverride}.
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
        builder.cadence = cadence;
        builder.charge = charge;
        builder.name = name;
        builder.price = price;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The charge's cadence when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Cadence> cadence() {
        return cadence.asOptional();
    }

    /**
     * The charge, by its product's code (or id).
     *
     * @return the value, never null
     */
    public String charge() {
        return Utils.required(charge, "charge");
    }

    /**
     * Its name on invoices; unchanged when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Its price for this subscription, in the subscription's currency and major units.
     *
     * @return the value, never null
     */
    public PriceModel price() {
        return Utils.required(price, "price");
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
        ChargeOverride that = (ChargeOverride) o;
        return Objects.equals(cadence, that.cadence)
                && Objects.equals(charge, that.charge)
                && Objects.equals(name, that.name)
                && Objects.equals(price, that.price)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cadence, charge, name, price, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChargeOverride{"
                + "cadence="
                + cadence
                + ", charge="
                + charge
                + ", name="
                + name
                + ", price="
                + price
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChargeOverride}. */
    public static final class Builder {
        private JsonField<Cadence> cadence = JsonField.missing();
        private String charge;
        private JsonField<String> name = JsonField.missing();
        private PriceModel price;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The charge's cadence when left out.
         *
         * @param cadence the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cadence(Cadence cadence) {
            this.cadence = JsonField.ofNullable(cadence);
            return this;
        }

        /**
         * The charge, by its product's code (or id).
         *
         * @param charge the value
         * @return this builder
         */
        public Builder charge(String charge) {
            this.charge = charge;
            return this;
        }

        /**
         * Its name on invoices; unchanged when left out.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Its price for this subscription, in the subscription's currency and major units.
         *
         * @param price the value
         * @return this builder
         */
        public Builder price(PriceModel price) {
            this.price = price;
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
         * The {@code ChargeOverride}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChargeOverride build() {
            Utils.checkRequired(charge, "charge");
            Utils.checkRequired(price, "price");
            return new ChargeOverride(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChargeOverride}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ChargeOverride fromJson(String json) {
        return Utils.parse(json, ChargeOverride.class);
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
