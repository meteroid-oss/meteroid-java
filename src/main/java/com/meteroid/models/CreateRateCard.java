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

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A card and what it rates, fixed once created; its rates are set with <code>PATCH …/rates</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateRateCard {
    @JsonProperty("code")
    private String code;

    @JsonProperty("credit_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> creditUnit = JsonField.missing();

    @JsonProperty("denomination")
    private DenominationInput denomination;

    @JsonProperty("dimensions")
    private List<String> dimensions;

    @JsonProperty("metric")
    private String metric;

    @JsonProperty("name")
    private String name;

    @JsonProperty("on_unmatched")
    private Unmatched onUnmatched;

    @JsonProperty("unit_size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> unitSize = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateRateCard() {}

    private CreateRateCard(Builder builder) {
        this.code = builder.code;
        this.creditUnit = builder.creditUnit;
        this.denomination = builder.denomination;
        this.dimensions = Utils.copyList(builder.dimensions);
        this.metric = builder.metric;
        this.name = builder.name;
        this.onUnmatched = builder.onUnmatched;
        this.unitSize = builder.unitSize;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateRateCard}.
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
        builder.creditUnit = creditUnit;
        builder.denomination = denomination;
        builder.dimensions = Utils.mutableList(dimensions);
        builder.metric = metric;
        builder.name = name;
        builder.onUnmatched = onUnmatched;
        builder.unitSize = unitSize;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Unique per tenant, immutable.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The credit unit, by id, of a <code>credit_unit</code> card.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> creditUnit() {
        return creditUnit.asOptional();
    }

    /**
     * The {@code denomination} property.
     *
     * @return the value, empty when unset
     */
    public Optional<DenominationInput> denomination() {
        return Optional.ofNullable(denomination);
    }

    /**
     * One to four distinct event properties.
     *
     * @return the value, never null
     */
    public List<String> dimensions() {
        return Utils.required(dimensions, "dimensions");
    }

    /**
     * The metric rated, by code or id: one that adds up (a sum or a count).
     *
     * @return the value, never null
     */
    public String metric() {
        return Utils.required(metric, "metric");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * What usage no key matches does: <code>hold</code> (the default) keeps the invoice waiting
     * until it is rated, <code>ignore</code> leaves it unbilled.
     *
     * @return the value, empty when unset
     */
    public Optional<Unmatched> onUnmatched() {
        return Optional.ofNullable(onUnmatched);
    }

    /**
     * Rates are per this many units; 1 when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> unitSize() {
        return unitSize.asOptional();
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
        CreateRateCard that = (CreateRateCard) o;
        return Objects.equals(code, that.code)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(denomination, that.denomination)
                && Objects.equals(dimensions, that.dimensions)
                && Objects.equals(metric, that.metric)
                && Objects.equals(name, that.name)
                && Objects.equals(onUnmatched, that.onUnmatched)
                && Objects.equals(unitSize, that.unitSize)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                code,
                creditUnit,
                denomination,
                dimensions,
                metric,
                name,
                onUnmatched,
                unitSize,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateRateCard{"
                + "code="
                + code
                + ", creditUnit="
                + creditUnit
                + ", denomination="
                + denomination
                + ", dimensions="
                + dimensions
                + ", metric="
                + metric
                + ", name="
                + name
                + ", onUnmatched="
                + onUnmatched
                + ", unitSize="
                + unitSize
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateRateCard}. */
    public static final class Builder {
        private String code;
        private JsonField<String> creditUnit = JsonField.missing();
        private DenominationInput denomination;
        private List<String> dimensions;
        private String metric;
        private String name;
        private Unmatched onUnmatched;
        private JsonField<BigDecimal> unitSize = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Unique per tenant, immutable.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The credit unit, by id, of a <code>credit_unit</code> card.
         *
         * @param creditUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditUnit(String creditUnit) {
            this.creditUnit = JsonField.ofNullable(creditUnit);
            return this;
        }

        /**
         * The {@code denomination} property.
         *
         * @param denomination the value
         * @return this builder
         */
        public Builder denomination(DenominationInput denomination) {
            this.denomination = denomination;
            return this;
        }

        /**
         * One to four distinct event properties.
         *
         * @param dimensions the value
         * @return this builder
         */
        public Builder dimensions(List<String> dimensions) {
            this.dimensions = Utils.mutableList(dimensions);
            return this;
        }

        /**
         * Adds an item to {@code dimensions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDimensionsItem(String item) {
            if (this.dimensions == null) {
                this.dimensions = new ArrayList<>();
            }
            this.dimensions.add(item);
            return this;
        }

        /**
         * The metric rated, by code or id: one that adds up (a sum or a count).
         *
         * @param metric the value
         * @return this builder
         */
        public Builder metric(String metric) {
            this.metric = metric;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * What usage no key matches does: <code>hold</code> (the default) keeps the invoice waiting
         * until it is rated, <code>ignore</code> leaves it unbilled.
         *
         * @param onUnmatched the value
         * @return this builder
         */
        public Builder onUnmatched(Unmatched onUnmatched) {
            this.onUnmatched = onUnmatched;
            return this;
        }

        /**
         * What usage no key matches does: <code>hold</code> (the default) keeps the invoice waiting
         * until it is rated, <code>ignore</code> leaves it unbilled.
         *
         * @param onUnmatched the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder onUnmatched(String onUnmatched) {
            return onUnmatched(Unmatched.of(onUnmatched));
        }

        /**
         * Rates are per this many units; 1 when left out.
         *
         * @param unitSize the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unitSize(BigDecimal unitSize) {
            this.unitSize = JsonField.ofNullable(unitSize);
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
         * The {@code CreateRateCard}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateRateCard build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(dimensions, "dimensions");
            Utils.checkRequired(metric, "metric");
            Utils.checkRequired(name, "name");
            return new CreateRateCard(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateRateCard}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateRateCard fromJson(String json) {
        return Utils.parse(json, CreateRateCard.class);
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
