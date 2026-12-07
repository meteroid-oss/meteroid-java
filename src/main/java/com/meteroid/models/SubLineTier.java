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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The tier a subline prices.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubLineTier {
    @JsonProperty("first_unit")
    private Long firstUnit;

    @JsonProperty("flat_cap")
    private BigDecimal flatCap;

    @JsonProperty("flat_fee")
    private BigDecimal flatFee;

    @JsonProperty("last_unit")
    private Long lastUnit;

    @JsonProperty("mode")
    private TierMode mode;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubLineTier() {}

    private SubLineTier(Builder builder) {
        this.firstUnit = builder.firstUnit;
        this.flatCap = builder.flatCap;
        this.flatFee = builder.flatFee;
        this.lastUnit = builder.lastUnit;
        this.mode = builder.mode;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubLineTier}.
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
        builder.firstUnit = firstUnit;
        builder.flatCap = flatCap;
        builder.flatFee = flatFee;
        builder.lastUnit = lastUnit;
        builder.mode = mode;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The unit the tier starts at.
     *
     * @return the value, never null
     */
    public Long firstUnit() {
        return Utils.required(firstUnit, "first_unit");
    }

    /**
     * The most the tier bills, its flat fee included, in the currency's major unit.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> flatCap() {
        return Optional.ofNullable(flatCap);
    }

    /**
     * The tier's flat fee, billed once the quantity reaches it, in the currency's major unit.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> flatFee() {
        return Optional.ofNullable(flatFee);
    }

    /**
     * Absent for the last tier, which has no upper end.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> lastUnit() {
        return Optional.ofNullable(lastUnit);
    }

    /**
     * How the price reads its tiers.
     *
     * @return the value, never null
     */
    public TierMode mode() {
        return Utils.required(mode, "mode");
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
        SubLineTier that = (SubLineTier) o;
        return Objects.equals(firstUnit, that.firstUnit)
                && Objects.equals(flatCap, that.flatCap)
                && Objects.equals(flatFee, that.flatFee)
                && Objects.equals(lastUnit, that.lastUnit)
                && Objects.equals(mode, that.mode)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstUnit, flatCap, flatFee, lastUnit, mode, additionalProperties);
    }

    @Override
    public String toString() {
        return "SubLineTier{"
                + "firstUnit="
                + firstUnit
                + ", flatCap="
                + flatCap
                + ", flatFee="
                + flatFee
                + ", lastUnit="
                + lastUnit
                + ", mode="
                + mode
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubLineTier}. */
    public static final class Builder {
        private Long firstUnit;
        private BigDecimal flatCap;
        private BigDecimal flatFee;
        private Long lastUnit;
        private TierMode mode;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The unit the tier starts at.
         *
         * @param firstUnit the value
         * @return this builder
         */
        public Builder firstUnit(Long firstUnit) {
            this.firstUnit = firstUnit;
            return this;
        }

        /**
         * The most the tier bills, its flat fee included, in the currency's major unit.
         *
         * @param flatCap the value
         * @return this builder
         */
        public Builder flatCap(BigDecimal flatCap) {
            this.flatCap = flatCap;
            return this;
        }

        /**
         * The tier's flat fee, billed once the quantity reaches it, in the currency's major unit.
         *
         * @param flatFee the value
         * @return this builder
         */
        public Builder flatFee(BigDecimal flatFee) {
            this.flatFee = flatFee;
            return this;
        }

        /**
         * Absent for the last tier, which has no upper end.
         *
         * @param lastUnit the value
         * @return this builder
         */
        public Builder lastUnit(Long lastUnit) {
            this.lastUnit = lastUnit;
            return this;
        }

        /**
         * How the price reads its tiers.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(TierMode mode) {
            this.mode = mode;
            return this;
        }

        /**
         * How the price reads its tiers.
         *
         * @param mode the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder mode(String mode) {
            return mode(TierMode.of(mode));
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
         * The {@code SubLineTier}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubLineTier build() {
            Utils.checkRequired(firstUnit, "first_unit");
            Utils.checkRequired(mode, "mode");
            return new SubLineTier(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubLineTier}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubLineTier fromJson(String json) {
        return Utils.parse(json, SubLineTier.class);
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
