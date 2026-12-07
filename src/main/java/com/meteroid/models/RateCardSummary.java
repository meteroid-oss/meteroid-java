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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A rate card as lists read it, without its rates: read a card for them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RateCardSummary {
    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("credit_unit")
    private CreditUnitRef creditUnit;

    @JsonProperty("denomination")
    private Denomination denomination;

    @JsonProperty("dimensions")
    private List<String> dimensions;

    @JsonProperty("id")
    private String id;

    @JsonProperty("metric")
    private MetricRef metric;

    @JsonProperty("name")
    private String name;

    @JsonProperty("on_unmatched")
    private Unmatched onUnmatched;

    @JsonProperty("unit_size")
    private BigDecimal unitSize;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RateCardSummary() {}

    private RateCardSummary(Builder builder) {
        this.archived = builder.archived;
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.creditUnit = builder.creditUnit;
        this.denomination = builder.denomination;
        this.dimensions = Utils.copyList(builder.dimensions);
        this.id = builder.id;
        this.metric = builder.metric;
        this.name = builder.name;
        this.onUnmatched = builder.onUnmatched;
        this.unitSize = builder.unitSize;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RateCardSummary}.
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
        builder.archived = archived;
        builder.code = code;
        builder.createdAt = createdAt;
        builder.creditUnit = creditUnit;
        builder.denomination = denomination;
        builder.dimensions = Utils.mutableList(dimensions);
        builder.id = id;
        builder.metric = metric;
        builder.name = name;
        builder.onUnmatched = onUnmatched;
        builder.unitSize = unitSize;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Archived: it prices no new charge; the prices it rates keep rating.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * The {@code code} property.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The credit unit the rates are in, on a <code>credit_unit</code> card.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditUnitRef> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * The {@code denomination} property.
     *
     * @return the value, never null
     */
    public Denomination denomination() {
        return Utils.required(denomination, "denomination");
    }

    /**
     * The event properties a rate's <code>key</code> matches, in its order.
     *
     * @return the value, never null
     */
    public List<String> dimensions() {
        return Utils.required(dimensions, "dimensions");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The metric rated.
     *
     * @return the value, never null
     */
    public MetricRef metric() {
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
     * What usage no key matches does: <code>hold</code> keeps the invoice waiting until it is
     * rated, <code>ignore</code> leaves it unbilled.
     *
     * @return the value, never null
     */
    public Unmatched onUnmatched() {
        return Utils.required(onUnmatched, "on_unmatched");
    }

    /**
     * Rates are per this many units (1000000: per 1M tokens).
     *
     * @return the value, never null
     */
    public BigDecimal unitSize() {
        return Utils.required(unitSize, "unit_size");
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
        RateCardSummary that = (RateCardSummary) o;
        return Objects.equals(archived, that.archived)
                && Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(denomination, that.denomination)
                && Objects.equals(dimensions, that.dimensions)
                && Objects.equals(id, that.id)
                && Objects.equals(metric, that.metric)
                && Objects.equals(name, that.name)
                && Objects.equals(onUnmatched, that.onUnmatched)
                && Objects.equals(unitSize, that.unitSize)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                archived,
                code,
                createdAt,
                creditUnit,
                denomination,
                dimensions,
                id,
                metric,
                name,
                onUnmatched,
                unitSize,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RateCardSummary{"
                + "archived="
                + archived
                + ", code="
                + code
                + ", createdAt="
                + createdAt
                + ", creditUnit="
                + creditUnit
                + ", denomination="
                + denomination
                + ", dimensions="
                + dimensions
                + ", id="
                + id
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

    /** Builds {@link RateCardSummary}. */
    public static final class Builder {
        private Boolean archived;
        private String code;
        private OffsetDateTime createdAt;
        private CreditUnitRef creditUnit;
        private Denomination denomination;
        private List<String> dimensions;
        private String id;
        private MetricRef metric;
        private String name;
        private Unmatched onUnmatched;
        private BigDecimal unitSize;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Archived: it prices no new charge; the prices it rates keep rating.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * The {@code code} property.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The credit unit the rates are in, on a <code>credit_unit</code> card.
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(CreditUnitRef creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * The {@code denomination} property.
         *
         * @param denomination the value
         * @return this builder
         */
        public Builder denomination(Denomination denomination) {
            this.denomination = denomination;
            return this;
        }

        /**
         * The {@code denomination} property.
         *
         * @param denomination the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder denomination(String denomination) {
            return denomination(Denomination.of(denomination));
        }

        /**
         * The event properties a rate's <code>key</code> matches, in its order.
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The metric rated.
         *
         * @param metric the value
         * @return this builder
         */
        public Builder metric(MetricRef metric) {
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
         * What usage no key matches does: <code>hold</code> keeps the invoice waiting until it is
         * rated, <code>ignore</code> leaves it unbilled.
         *
         * @param onUnmatched the value
         * @return this builder
         */
        public Builder onUnmatched(Unmatched onUnmatched) {
            this.onUnmatched = onUnmatched;
            return this;
        }

        /**
         * What usage no key matches does: <code>hold</code> keeps the invoice waiting until it is
         * rated, <code>ignore</code> leaves it unbilled.
         *
         * @param onUnmatched the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder onUnmatched(String onUnmatched) {
            return onUnmatched(Unmatched.of(onUnmatched));
        }

        /**
         * Rates are per this many units (1000000: per 1M tokens).
         *
         * @param unitSize the value
         * @return this builder
         */
        public Builder unitSize(BigDecimal unitSize) {
            this.unitSize = unitSize;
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
         * The {@code RateCardSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RateCardSummary build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(denomination, "denomination");
            Utils.checkRequired(dimensions, "dimensions");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(metric, "metric");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(onUnmatched, "on_unmatched");
            Utils.checkRequired(unitSize, "unit_size");
            return new RateCardSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code RateCardSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RateCardSummary fromJson(String json) {
        return Utils.parse(json, RateCardSummary.class);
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
