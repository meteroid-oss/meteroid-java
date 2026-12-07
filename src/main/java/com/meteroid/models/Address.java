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
 * A postal address; every part may be left out.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Address {
    @JsonProperty("city")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> city = JsonField.missing();

    @JsonProperty("country")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> country = JsonField.missing();

    @JsonProperty("line1")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> line1 = JsonField.missing();

    @JsonProperty("line2")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> line2 = JsonField.missing();

    @JsonProperty("postal_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> postalCode = JsonField.missing();

    @JsonProperty("state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> state = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Address() {}

    private Address(Builder builder) {
        this.city = builder.city;
        this.country = builder.country;
        this.line1 = builder.line1;
        this.line2 = builder.line2;
        this.postalCode = builder.postalCode;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Address}.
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
        builder.city = city;
        builder.country = country;
        builder.line1 = line1;
        builder.line2 = line2;
        builder.postalCode = postalCode;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The city or locality.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> city() {
        return city.asOptional();
    }

    /**
     * ISO 3166-1 alpha-2.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> country() {
        return country.asOptional();
    }

    /**
     * The street and number.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> line1() {
        return line1.asOptional();
    }

    /**
     * The rest of the street address: a building, a suite, a floor.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> line2() {
        return line2.asOptional();
    }

    /**
     * The postal or ZIP code.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> postalCode() {
        return postalCode.asOptional();
    }

    /**
     * State, province or region.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> state() {
        return state.asOptional();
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
        Address that = (Address) o;
        return Objects.equals(city, that.city)
                && Objects.equals(country, that.country)
                && Objects.equals(line1, that.line1)
                && Objects.equals(line2, that.line2)
                && Objects.equals(postalCode, that.postalCode)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, country, line1, line2, postalCode, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "Address{"
                + "city="
                + city
                + ", country="
                + country
                + ", line1="
                + line1
                + ", line2="
                + line2
                + ", postalCode="
                + postalCode
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Address}. */
    public static final class Builder {
        private JsonField<String> city = JsonField.missing();
        private JsonField<String> country = JsonField.missing();
        private JsonField<String> line1 = JsonField.missing();
        private JsonField<String> line2 = JsonField.missing();
        private JsonField<String> postalCode = JsonField.missing();
        private JsonField<String> state = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The city or locality.
         *
         * @param city the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder city(String city) {
            this.city = JsonField.ofNullable(city);
            return this;
        }

        /**
         * ISO 3166-1 alpha-2.
         *
         * @param country the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder country(String country) {
            this.country = JsonField.ofNullable(country);
            return this;
        }

        /**
         * The street and number.
         *
         * @param line1 the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder line1(String line1) {
            this.line1 = JsonField.ofNullable(line1);
            return this;
        }

        /**
         * The rest of the street address: a building, a suite, a floor.
         *
         * @param line2 the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder line2(String line2) {
            this.line2 = JsonField.ofNullable(line2);
            return this;
        }

        /**
         * The postal or ZIP code.
         *
         * @param postalCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder postalCode(String postalCode) {
            this.postalCode = JsonField.ofNullable(postalCode);
            return this;
        }

        /**
         * State, province or region.
         *
         * @param state the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder state(String state) {
            this.state = JsonField.ofNullable(state);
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
         * The {@code Address}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Address build() {
            return new Address(this);
        }
    }

    /**
     * Parse {@code json} as {@code Address}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Address fromJson(String json) {
        return Utils.parse(json, Address.class);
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
