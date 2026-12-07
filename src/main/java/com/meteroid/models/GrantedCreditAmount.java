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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What the owner's credit charges of one kind grant of the unit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GrantedCreditAmount {
    @JsonProperty("amount")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> amount = JsonField.missing();

    @JsonProperty("cadence")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Cadence> cadence = JsonField.missing();

    @JsonProperty("cadence_varies")
    private Boolean cadenceVaries;

    @JsonProperty("expires_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Expiry> expiresAfter = JsonField.missing();

    @JsonProperty("expiry_varies")
    private Boolean expiryVaries;

    @JsonProperty("locked")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CreditsLocked> locked = JsonField.missing();

    @JsonProperty("paid")
    private Boolean paid;

    @JsonProperty("varies")
    private Boolean varies;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GrantedCreditAmount() {}

    private GrantedCreditAmount(Builder builder) {
        this.amount = builder.amount;
        this.cadence = builder.cadence;
        this.cadenceVaries = builder.cadenceVaries;
        this.expiresAfter = builder.expiresAfter;
        this.expiryVaries = builder.expiryVaries;
        this.locked = builder.locked;
        this.paid = builder.paid;
        this.varies = builder.varies;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GrantedCreditAmount}.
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
        builder.amount = amount;
        builder.cadence = cadence;
        builder.cadenceVaries = cadenceVaries;
        builder.expiresAfter = expiresAfter;
        builder.expiryVaries = expiryVaries;
        builder.locked = locked;
        builder.paid = paid;
        builder.varies = varies;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Credits, the charges' sum; absent when it varies.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> amount() {
        return amount.asOptional();
    }

    /**
     * How often they are granted, as every price granting them bills; absent for those granted
     * once, or when the prices differ (<code>cadence_varies</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Cadence> cadence() {
        return cadence.asOptional();
    }

    /**
     * The {@code cadence_varies} property.
     *
     * @return the value, never null
     */
    public Boolean cadenceVaries() {
        return Utils.required(cadenceVaries, "cadence_varies");
    }

    /**
     * When they expire, as every price granting them says; absent when they never expire, or when
     * the prices differ (<code>expiry_varies</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Expiry> expiresAfter() {
        return expiresAfter.asOptional();
    }

    /**
     * The {@code expiry_varies} property.
     *
     * @return the value, never null
     */
    public Boolean expiryVaries() {
        return Utils.required(expiryVaries, "expiry_varies");
    }

    /**
     * Why the dashboard does not edit them from the grant; absent, it does. Through the API, edit
     * the charge.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CreditsLocked> locked() {
        return locked.asOptional();
    }

    /**
     * A price of the charges is not zero: a credit pack, rather than included credits.
     *
     * @return the value, never null
     */
    public Boolean paid() {
        return Utils.required(paid, "paid");
    }

    /**
     * The credits differ between the charge's prices: no single amount.
     *
     * @return the value, never null
     */
    public Boolean varies() {
        return Utils.required(varies, "varies");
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
        GrantedCreditAmount that = (GrantedCreditAmount) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(cadence, that.cadence)
                && Objects.equals(cadenceVaries, that.cadenceVaries)
                && Objects.equals(expiresAfter, that.expiresAfter)
                && Objects.equals(expiryVaries, that.expiryVaries)
                && Objects.equals(locked, that.locked)
                && Objects.equals(paid, that.paid)
                && Objects.equals(varies, that.varies)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                cadence,
                cadenceVaries,
                expiresAfter,
                expiryVaries,
                locked,
                paid,
                varies,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GrantedCreditAmount{"
                + "amount="
                + amount
                + ", cadence="
                + cadence
                + ", cadenceVaries="
                + cadenceVaries
                + ", expiresAfter="
                + expiresAfter
                + ", expiryVaries="
                + expiryVaries
                + ", locked="
                + locked
                + ", paid="
                + paid
                + ", varies="
                + varies
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GrantedCreditAmount}. */
    public static final class Builder {
        private JsonField<BigDecimal> amount = JsonField.missing();
        private JsonField<Cadence> cadence = JsonField.missing();
        private Boolean cadenceVaries;
        private JsonField<Expiry> expiresAfter = JsonField.missing();
        private Boolean expiryVaries;
        private JsonField<CreditsLocked> locked = JsonField.missing();
        private Boolean paid;
        private Boolean varies;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Credits, the charges' sum; absent when it varies.
         *
         * @param amount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder amount(BigDecimal amount) {
            this.amount = JsonField.ofNullable(amount);
            return this;
        }

        /**
         * How often they are granted, as every price granting them bills; absent for those granted
         * once, or when the prices differ (<code>cadence_varies</code>).
         *
         * @param cadence the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cadence(Cadence cadence) {
            this.cadence = JsonField.ofNullable(cadence);
            return this;
        }

        /**
         * The {@code cadence_varies} property.
         *
         * @param cadenceVaries the value
         * @return this builder
         */
        public Builder cadenceVaries(Boolean cadenceVaries) {
            this.cadenceVaries = cadenceVaries;
            return this;
        }

        /**
         * When they expire, as every price granting them says; absent when they never expire, or
         * when the prices differ (<code>expiry_varies</code>).
         *
         * @param expiresAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAfter(Expiry expiresAfter) {
            this.expiresAfter = JsonField.ofNullable(expiresAfter);
            return this;
        }

        /**
         * The {@code expiry_varies} property.
         *
         * @param expiryVaries the value
         * @return this builder
         */
        public Builder expiryVaries(Boolean expiryVaries) {
            this.expiryVaries = expiryVaries;
            return this;
        }

        /**
         * Why the dashboard does not edit them from the grant; absent, it does. Through the API,
         * edit the charge.
         *
         * @param locked the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder locked(CreditsLocked locked) {
            this.locked = JsonField.ofNullable(locked);
            return this;
        }

        /**
         * A price of the charges is not zero: a credit pack, rather than included credits.
         *
         * @param paid the value
         * @return this builder
         */
        public Builder paid(Boolean paid) {
            this.paid = paid;
            return this;
        }

        /**
         * The credits differ between the charge's prices: no single amount.
         *
         * @param varies the value
         * @return this builder
         */
        public Builder varies(Boolean varies) {
            this.varies = varies;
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
         * The {@code GrantedCreditAmount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GrantedCreditAmount build() {
            Utils.checkRequired(cadenceVaries, "cadence_varies");
            Utils.checkRequired(expiryVaries, "expiry_varies");
            Utils.checkRequired(paid, "paid");
            Utils.checkRequired(varies, "varies");
            return new GrantedCreditAmount(this);
        }
    }

    /**
     * Parse {@code json} as {@code GrantedCreditAmount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static GrantedCreditAmount fromJson(String json) {
        return Utils.parse(json, GrantedCreditAmount.class);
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
