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
 * The rule in effect for usage priced in one credit unit: the version's own, or the one a feature
 * counted from the unit sets with its <code>at_limit</code> (<code>allow_and_bill</code> keeps the
 * version's cap on the unit). A customer's wallet can override it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditRule {
    @JsonProperty("at_zero")
    private AtZero atZero;

    @JsonProperty("cap")
    private BigDecimal cap;

    @JsonProperty("credit_unit")
    private String creditUnit;

    @JsonProperty("set_by")
    private String setBy;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditRule() {}

    private CreditRule(Builder builder) {
        this.atZero = builder.atZero;
        this.cap = builder.cap;
        this.creditUnit = builder.creditUnit;
        this.setBy = builder.setBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditRule}.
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
        builder.atZero = atZero;
        builder.cap = cap;
        builder.creditUnit = creditUnit;
        builder.setBy = setBy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What the usage does once the credit runs out.
     *
     * @return the value, never null
     */
    public AtZero atZero() {
        return Utils.required(atZero, "at_zero");
    }

    /**
     * <code>allow_and_bill</code> only: credits invoiced past zero per billing period, then
     * refused; absent: no cap.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> cap() {
        return Optional.ofNullable(cap);
    }

    /**
     * The credit unit, by code.
     *
     * @return the value, never null
     */
    public String creditUnit() {
        return Utils.required(creditUnit, "credit_unit");
    }

    /**
     * The feature counted from the unit that sets the rule, by code; absent: the version's own.
     *
     * @return the value, empty when unset
     */
    public Optional<String> setBy() {
        return Optional.ofNullable(setBy);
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
        CreditRule that = (CreditRule) o;
        return Objects.equals(atZero, that.atZero)
                && Objects.equals(cap, that.cap)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(setBy, that.setBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(atZero, cap, creditUnit, setBy, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditRule{"
                + "atZero="
                + atZero
                + ", cap="
                + cap
                + ", creditUnit="
                + creditUnit
                + ", setBy="
                + setBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditRule}. */
    public static final class Builder {
        private AtZero atZero;
        private BigDecimal cap;
        private String creditUnit;
        private String setBy;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What the usage does once the credit runs out.
         *
         * @param atZero the value
         * @return this builder
         */
        public Builder atZero(AtZero atZero) {
            this.atZero = atZero;
            return this;
        }

        /**
         * What the usage does once the credit runs out.
         *
         * @param atZero the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder atZero(String atZero) {
            return atZero(AtZero.of(atZero));
        }

        /**
         * <code>allow_and_bill</code> only: credits invoiced past zero per billing period, then
         * refused; absent: no cap.
         *
         * @param cap the value
         * @return this builder
         */
        public Builder cap(BigDecimal cap) {
            this.cap = cap;
            return this;
        }

        /**
         * The credit unit, by code.
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(String creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * The feature counted from the unit that sets the rule, by code; absent: the version's own.
         *
         * @param setBy the value
         * @return this builder
         */
        public Builder setBy(String setBy) {
            this.setBy = setBy;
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
         * The {@code CreditRule}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditRule build() {
            Utils.checkRequired(atZero, "at_zero");
            Utils.checkRequired(creditUnit, "credit_unit");
            return new CreditRule(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditRule}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditRule fromJson(String json) {
        return Utils.parse(json, CreditRule.class);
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
