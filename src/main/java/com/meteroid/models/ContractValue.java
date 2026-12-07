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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What the subscription the quote converts to is worth, in minor units, before tax and usage.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContractValue {
    @JsonProperty("annual")
    private Long annual;

    @JsonProperty("committed_total")
    private Long committedTotal;

    @JsonProperty("months")
    private Integer months;

    @JsonProperty("phases")
    private List<Long> phases;

    @JsonProperty("term_months")
    private Integer termMonths;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("years")
    private List<Long> years;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContractValue() {}

    private ContractValue(Builder builder) {
        this.annual = builder.annual;
        this.committedTotal = builder.committedTotal;
        this.months = builder.months;
        this.phases = Utils.copyList(builder.phases);
        this.termMonths = builder.termMonths;
        this.total = builder.total;
        this.years = Utils.copyList(builder.years);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContractValue}.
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
        builder.annual = annual;
        builder.committedTotal = committedTotal;
        builder.months = months;
        builder.phases = Utils.mutableList(phases);
        builder.termMonths = termMonths;
        builder.total = total;
        builder.years = Utils.mutableList(years);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A year's worth of <code>total</code>.
     *
     * @return the value, never null
     */
    public Long annual() {
        return Utils.required(annual, "annual");
    }

    /**
     * <code>total</code> with the minimum commitments' shortfalls at no usage.
     *
     * @return the value, never null
     */
    public Long committedTotal() {
        return Utils.required(committedTotal, "committed_total");
    }

    /**
     * The months valued: the term, else at least the first year and the last phase's.
     *
     * @return the value, never null
     */
    public Integer months() {
        return Utils.required(months, "months");
    }

    /**
     * By phase of the price schedule; none for an open-ended last phase.
     *
     * @return the value, never null
     */
    public List<Long> phases() {
        return Utils.required(phases, "phases");
    }

    /**
     * From its start to its end; absent when it has none.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> termMonths() {
        return Optional.ofNullable(termMonths);
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
    }

    /**
     * By contract year from the start; the last one may be partial.
     *
     * @return the value, never null
     */
    public List<Long> years() {
        return Utils.required(years, "years");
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
        ContractValue that = (ContractValue) o;
        return Objects.equals(annual, that.annual)
                && Objects.equals(committedTotal, that.committedTotal)
                && Objects.equals(months, that.months)
                && Objects.equals(phases, that.phases)
                && Objects.equals(termMonths, that.termMonths)
                && Objects.equals(total, that.total)
                && Objects.equals(years, that.years)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                annual,
                committedTotal,
                months,
                phases,
                termMonths,
                total,
                years,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContractValue{"
                + "annual="
                + annual
                + ", committedTotal="
                + committedTotal
                + ", months="
                + months
                + ", phases="
                + phases
                + ", termMonths="
                + termMonths
                + ", total="
                + total
                + ", years="
                + years
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContractValue}. */
    public static final class Builder {
        private Long annual;
        private Long committedTotal;
        private Integer months;
        private List<Long> phases;
        private Integer termMonths;
        private Long total;
        private List<Long> years;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A year's worth of <code>total</code>.
         *
         * @param annual the value
         * @return this builder
         */
        public Builder annual(Long annual) {
            this.annual = annual;
            return this;
        }

        /**
         * <code>total</code> with the minimum commitments' shortfalls at no usage.
         *
         * @param committedTotal the value
         * @return this builder
         */
        public Builder committedTotal(Long committedTotal) {
            this.committedTotal = committedTotal;
            return this;
        }

        /**
         * The months valued: the term, else at least the first year and the last phase's.
         *
         * @param months the value
         * @return this builder
         */
        public Builder months(Integer months) {
            this.months = months;
            return this;
        }

        /**
         * By phase of the price schedule; none for an open-ended last phase.
         *
         * @param phases the value
         * @return this builder
         */
        public Builder phases(List<Long> phases) {
            this.phases = Utils.mutableList(phases);
            return this;
        }

        /**
         * Adds an item to {@code phases}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPhasesItem(Long item) {
            if (this.phases == null) {
                this.phases = new ArrayList<>();
            }
            this.phases.add(item);
            return this;
        }

        /**
         * From its start to its end; absent when it has none.
         *
         * @param termMonths the value
         * @return this builder
         */
        public Builder termMonths(Integer termMonths) {
            this.termMonths = termMonths;
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        /**
         * By contract year from the start; the last one may be partial.
         *
         * @param years the value
         * @return this builder
         */
        public Builder years(List<Long> years) {
            this.years = Utils.mutableList(years);
            return this;
        }

        /**
         * Adds an item to {@code years}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addYearsItem(Long item) {
            if (this.years == null) {
                this.years = new ArrayList<>();
            }
            this.years.add(item);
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
         * The {@code ContractValue}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContractValue build() {
            Utils.checkRequired(annual, "annual");
            Utils.checkRequired(committedTotal, "committed_total");
            Utils.checkRequired(months, "months");
            Utils.checkRequired(phases, "phases");
            Utils.checkRequired(total, "total");
            Utils.checkRequired(years, "years");
            return new ContractValue(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContractValue}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ContractValue fromJson(String json) {
        return Utils.parse(json, ContractValue.class);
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
