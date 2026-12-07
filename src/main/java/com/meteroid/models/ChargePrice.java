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
 * A price of a charge in an option, a currency and a cadence.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChargePrice {
    @JsonProperty("cadence")
    private Cadence cadence;

    @JsonProperty("credit_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PriceCreditUnit> creditUnit = JsonField.missing();

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("grant")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CreditGrant> grant = JsonField.missing();

    @JsonProperty("model")
    private PriceModel model;

    @JsonProperty("option")
    private String option;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChargePrice() {}

    private ChargePrice(Builder builder) {
        this.cadence = builder.cadence;
        this.creditUnit = builder.creditUnit;
        this.currency = builder.currency;
        this.grant = builder.grant;
        this.model = builder.model;
        this.option = builder.option;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChargePrice}.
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
        builder.creditUnit = creditUnit;
        builder.currency = currency;
        builder.grant = grant;
        builder.model = model;
        builder.option = option;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Monthly when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Cadence> cadence() {
        return Optional.ofNullable(cadence);
    }

    /**
     * The credit unit the price's amounts are in; none: money.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PriceCreditUnit> creditUnit() {
        return creditUnit.asOptional();
    }

    /**
     * ISO 4217, read upper-case. One price per option, currency and cadence; one cadence per option
     * and currency.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * A credit pack's grant: what one pack bought gives.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CreditGrant> grant() {
        return grant.asOptional();
    }

    /**
     * How the price turns the charge's quantity into an amount.
     *
     * @return the value, never null
     */
    public PriceModel model() {
        return Utils.required(model, "model");
    }

    /**
     * The option's alias, or <code>*</code> for every option of the version. An add-on's are <code>
     * *</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> option() {
        return Optional.ofNullable(option);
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
        ChargePrice that = (ChargePrice) o;
        return Objects.equals(cadence, that.cadence)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(currency, that.currency)
                && Objects.equals(grant, that.grant)
                && Objects.equals(model, that.model)
                && Objects.equals(option, that.option)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cadence, creditUnit, currency, grant, model, option, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChargePrice{"
                + "cadence="
                + cadence
                + ", creditUnit="
                + creditUnit
                + ", currency="
                + currency
                + ", grant="
                + grant
                + ", model="
                + model
                + ", option="
                + option
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChargePrice}. */
    public static final class Builder {
        private Cadence cadence;
        private JsonField<PriceCreditUnit> creditUnit = JsonField.missing();
        private String currency;
        private JsonField<CreditGrant> grant = JsonField.missing();
        private PriceModel model;
        private String option;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Monthly when left out.
         *
         * @param cadence the value
         * @return this builder
         */
        public Builder cadence(Cadence cadence) {
            this.cadence = cadence;
            return this;
        }

        /**
         * Monthly when left out.
         *
         * @param cadence the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder cadence(String cadence) {
            return cadence(Cadence.of(cadence));
        }

        /**
         * The credit unit the price's amounts are in; none: money.
         *
         * @param creditUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditUnit(PriceCreditUnit creditUnit) {
            this.creditUnit = JsonField.ofNullable(creditUnit);
            return this;
        }

        /**
         * ISO 4217, read upper-case. One price per option, currency and cadence; one cadence per
         * option and currency.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * A credit pack's grant: what one pack bought gives.
         *
         * @param grant the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grant(CreditGrant grant) {
            this.grant = JsonField.ofNullable(grant);
            return this;
        }

        /**
         * How the price turns the charge's quantity into an amount.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(PriceModel model) {
            this.model = model;
            return this;
        }

        /**
         * The option's alias, or <code>*</code> for every option of the version. An add-on's are
         * <code>*</code>.
         *
         * @param option the value
         * @return this builder
         */
        public Builder option(String option) {
            this.option = option;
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
         * The {@code ChargePrice}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChargePrice build() {
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(model, "model");
            return new ChargePrice(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChargePrice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ChargePrice fromJson(String json) {
        return Utils.parse(json, ChargePrice.class);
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
