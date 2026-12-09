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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A JSON merge patch of the tenant.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateTenant {
    @JsonProperty("available_currencies")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> availableCurrencies = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateTenant() {}

    private UpdateTenant(Builder builder) {
        this.availableCurrencies = builder.availableCurrencies.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateTenant}.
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
        builder.availableCurrencies = availableCurrencies.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Replaced whole (ISO 4217, at least one). A currency removed is refused to new customers,
     * plans and invoices; what is already in it keeps it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> availableCurrencies() {
        return availableCurrencies.asOptional();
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
        UpdateTenant that = (UpdateTenant) o;
        return Objects.equals(availableCurrencies, that.availableCurrencies)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(availableCurrencies, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateTenant{"
                + "availableCurrencies="
                + availableCurrencies
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateTenant}. */
    public static final class Builder {
        private JsonField<List<String>> availableCurrencies = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Replaced whole (ISO 4217, at least one). A currency removed is refused to new customers,
         * plans and invoices; what is already in it keeps it.
         *
         * @param availableCurrencies the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder availableCurrencies(List<String> availableCurrencies) {
            this.availableCurrencies = JsonField.ofNullable(Utils.mutableList(availableCurrencies));
            return this;
        }

        /**
         * Adds an item to {@code available_currencies}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAvailableCurrenciesItem(String item) {
            List<String> items = this.availableCurrencies.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.availableCurrencies = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code UpdateTenant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateTenant build() {
            return new UpdateTenant(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateTenant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateTenant fromJson(String json) {
        return Utils.parse(json, UpdateTenant.class);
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
