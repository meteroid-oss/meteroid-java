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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Rates set and keys removed together, all from one day (today when left out). Keys not listed keep
 * their rates; a repeated batch changes nothing.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetRates {
    @JsonProperty("effective_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> effectiveFrom = JsonField.missing();

    @JsonProperty("rates")
    private List<RateInput> rates;

    @JsonProperty("remove")
    private List<RateRemoval> remove;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetRates() {}

    private SetRates(Builder builder) {
        this.effectiveFrom = builder.effectiveFrom;
        this.rates = Utils.copyList(builder.rates);
        this.remove = Utils.copyList(builder.remove);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetRates}.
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
        builder.effectiveFrom = effectiveFrom;
        builder.rates = Utils.mutableList(rates);
        builder.remove = Utils.mutableList(remove);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The day the whole batch takes effect; today when left out. Only a key's first rate in a
     * currency may start on a past day.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> effectiveFrom() {
        return effectiveFrom.asOptional();
    }

    /**
     * Rates to set, 5,000 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<RateInput>> rates() {
        return Optional.ofNullable(rates);
    }

    /**
     * Keys to remove, 5,000 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<RateRemoval>> remove() {
        return Optional.ofNullable(remove);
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
        SetRates that = (SetRates) o;
        return Objects.equals(effectiveFrom, that.effectiveFrom)
                && Objects.equals(rates, that.rates)
                && Objects.equals(remove, that.remove)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(effectiveFrom, rates, remove, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetRates{"
                + "effectiveFrom="
                + effectiveFrom
                + ", rates="
                + rates
                + ", remove="
                + remove
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetRates}. */
    public static final class Builder {
        private JsonField<LocalDate> effectiveFrom = JsonField.missing();
        private List<RateInput> rates;
        private List<RateRemoval> remove;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The day the whole batch takes effect; today when left out. Only a key's first rate in a
         * currency may start on a past day.
         *
         * @param effectiveFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveFrom(LocalDate effectiveFrom) {
            this.effectiveFrom = JsonField.ofNullable(effectiveFrom);
            return this;
        }

        /**
         * Rates to set, 5,000 at most.
         *
         * @param rates the value
         * @return this builder
         */
        public Builder rates(List<RateInput> rates) {
            this.rates = Utils.mutableList(rates);
            return this;
        }

        /**
         * Adds an item to {@code rates}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRatesItem(RateInput item) {
            if (this.rates == null) {
                this.rates = new ArrayList<>();
            }
            this.rates.add(item);
            return this;
        }

        /**
         * Keys to remove, 5,000 at most.
         *
         * @param remove the value
         * @return this builder
         */
        public Builder remove(List<RateRemoval> remove) {
            this.remove = Utils.mutableList(remove);
            return this;
        }

        /**
         * Adds an item to {@code remove}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRemoveItem(RateRemoval item) {
            if (this.remove == null) {
                this.remove = new ArrayList<>();
            }
            this.remove.add(item);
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
         * The {@code SetRates}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetRates build() {
            return new SetRates(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetRates}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SetRates fromJson(String json) {
        return Utils.parse(json, SetRates.class);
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
