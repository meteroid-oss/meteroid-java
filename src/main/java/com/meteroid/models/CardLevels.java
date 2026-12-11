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
 * The usage levels a visitor picks between.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CardLevels {
    @JsonProperty("levels")
    private List<CardLevel> levels;

    @JsonProperty("measures")
    private MetricMeasure measures;

    @JsonProperty("metric_name")
    private String metricName;

    @JsonProperty("more")
    private LevelsMore more;

    @JsonProperty("name")
    private String name;

    @JsonProperty("unit_plural")
    private String unitPlural;

    @JsonProperty("unit_singular")
    private String unitSingular;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CardLevels() {}

    private CardLevels(Builder builder) {
        this.levels = Utils.copyList(builder.levels);
        this.measures = builder.measures;
        this.metricName = builder.metricName;
        this.more = builder.more;
        this.name = builder.name;
        this.unitPlural = builder.unitPlural;
        this.unitSingular = builder.unitSingular;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CardLevels}.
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
        builder.levels = Utils.mutableList(levels);
        builder.measures = measures;
        builder.metricName = metricName;
        builder.more = more;
        builder.name = name;
        builder.unitPlural = unitPlural;
        builder.unitSingular = unitSingular;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * By the usage they include, smallest first.
     *
     * @return the value, never null
     */
    public List<CardLevel> levels() {
        return Utils.required(levels, "levels");
    }

    /**
     * What its metric measures: for money, a level is an amount in the page's currency and its
     * overage rate a share of the amount past it.
     *
     * @return the value, never null
     */
    public MetricMeasure measures() {
        return Utils.required(measures, "measures");
    }

    /**
     * What the charge counts, as its metric names it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> metricName() {
        return Optional.ofNullable(metricName);
    }

    /**
     * A last stop past the largest level, sold by contacting sales; none when the ladder sells
     * nothing so.
     *
     * @return the value, empty when unset
     */
    public Optional<LevelsMore> more() {
        return Optional.ofNullable(more);
    }

    /**
     * The charge's name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The metric's unit, for several ("tokens").
     *
     * @return the value, empty when unset
     */
    public Optional<String> unitPlural() {
        return Optional.ofNullable(unitPlural);
    }

    /**
     * The metric's unit, for one ("token").
     *
     * @return the value, empty when unset
     */
    public Optional<String> unitSingular() {
        return Optional.ofNullable(unitSingular);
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
        CardLevels that = (CardLevels) o;
        return Objects.equals(levels, that.levels)
                && Objects.equals(measures, that.measures)
                && Objects.equals(metricName, that.metricName)
                && Objects.equals(more, that.more)
                && Objects.equals(name, that.name)
                && Objects.equals(unitPlural, that.unitPlural)
                && Objects.equals(unitSingular, that.unitSingular)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                levels,
                measures,
                metricName,
                more,
                name,
                unitPlural,
                unitSingular,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CardLevels{"
                + "levels="
                + levels
                + ", measures="
                + measures
                + ", metricName="
                + metricName
                + ", more="
                + more
                + ", name="
                + name
                + ", unitPlural="
                + unitPlural
                + ", unitSingular="
                + unitSingular
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CardLevels}. */
    public static final class Builder {
        private List<CardLevel> levels;
        private MetricMeasure measures;
        private String metricName;
        private LevelsMore more;
        private String name;
        private String unitPlural;
        private String unitSingular;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * By the usage they include, smallest first.
         *
         * @param levels the value
         * @return this builder
         */
        public Builder levels(List<CardLevel> levels) {
            this.levels = Utils.mutableList(levels);
            return this;
        }

        /**
         * Adds an item to {@code levels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLevelsItem(CardLevel item) {
            if (this.levels == null) {
                this.levels = new ArrayList<>();
            }
            this.levels.add(item);
            return this;
        }

        /**
         * What its metric measures: for money, a level is an amount in the page's currency and its
         * overage rate a share of the amount past it.
         *
         * @param measures the value
         * @return this builder
         */
        public Builder measures(MetricMeasure measures) {
            this.measures = measures;
            return this;
        }

        /**
         * What its metric measures: for money, a level is an amount in the page's currency and its
         * overage rate a share of the amount past it.
         *
         * @param measures the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder measures(String measures) {
            return measures(MetricMeasure.of(measures));
        }

        /**
         * What the charge counts, as its metric names it.
         *
         * @param metricName the value
         * @return this builder
         */
        public Builder metricName(String metricName) {
            this.metricName = metricName;
            return this;
        }

        /**
         * A last stop past the largest level, sold by contacting sales; none when the ladder sells
         * nothing so.
         *
         * @param more the value
         * @return this builder
         */
        public Builder more(LevelsMore more) {
            this.more = more;
            return this;
        }

        /**
         * The charge's name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The metric's unit, for several ("tokens").
         *
         * @param unitPlural the value
         * @return this builder
         */
        public Builder unitPlural(String unitPlural) {
            this.unitPlural = unitPlural;
            return this;
        }

        /**
         * The metric's unit, for one ("token").
         *
         * @param unitSingular the value
         * @return this builder
         */
        public Builder unitSingular(String unitSingular) {
            this.unitSingular = unitSingular;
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
         * The {@code CardLevels}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CardLevels build() {
            Utils.checkRequired(levels, "levels");
            Utils.checkRequired(measures, "measures");
            Utils.checkRequired(name, "name");
            return new CardLevels(this);
        }
    }

    /**
     * Parse {@code json} as {@code CardLevels}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CardLevels fromJson(String json) {
        return Utils.parse(json, CardLevels.class);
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
