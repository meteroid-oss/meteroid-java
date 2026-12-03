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
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A limit counted from a credit balance: the credit in its unit the deciding subscription can
 * spend, as the check read it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditBalanceExplain {
    @JsonProperty("as_of")
    private OffsetDateTime asOf;

    @JsonProperty("balance")
    private BigDecimal balance;

    @JsonProperty("live")
    private Boolean live;

    @JsonProperty("wallet_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> walletId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditBalanceExplain() {}

    private CreditBalanceExplain(Builder builder) {
        this.asOf = builder.asOf;
        this.balance = builder.balance;
        this.live = builder.live;
        this.walletId = builder.walletId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditBalanceExplain}.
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
        builder.asOf = asOf;
        builder.balance = balance;
        builder.live = live;
        builder.walletId = walletId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code as_of} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime asOf() {
        return Utils.required(asOf, "as_of");
    }

    /**
     * Below 0 once the subscription's usage not invoiced yet exceeds its credit (<code>live</code>
     * only); the level's <code>remaining</code> never reads below 0.
     *
     * @return the value, never null
     */
    public BigDecimal balance() {
        return Utils.required(balance, "balance");
    }

    /**
     * The usage not invoiced yet is taken out (Enterprise); else the balance as invoiced.
     *
     * @return the value, never null
     */
    public Boolean live() {
        return Utils.required(live, "live");
    }

    /**
     * Absent without a wallet in the unit, which reads 0.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> walletId() {
        return walletId.asOptional();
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
        CreditBalanceExplain that = (CreditBalanceExplain) o;
        return Objects.equals(asOf, that.asOf)
                && Objects.equals(balance, that.balance)
                && Objects.equals(live, that.live)
                && Objects.equals(walletId, that.walletId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(asOf, balance, live, walletId, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditBalanceExplain{"
                + "asOf="
                + asOf
                + ", balance="
                + balance
                + ", live="
                + live
                + ", walletId="
                + walletId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditBalanceExplain}. */
    public static final class Builder {
        private OffsetDateTime asOf;
        private BigDecimal balance;
        private Boolean live;
        private JsonField<String> walletId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code as_of} property.
         *
         * @param asOf the value
         * @return this builder
         */
        public Builder asOf(OffsetDateTime asOf) {
            this.asOf = asOf;
            return this;
        }

        /**
         * Below 0 once the subscription's usage not invoiced yet exceeds its credit (<code>live
         * </code> only); the level's <code>remaining</code> never reads below 0.
         *
         * @param balance the value
         * @return this builder
         */
        public Builder balance(BigDecimal balance) {
            this.balance = balance;
            return this;
        }

        /**
         * The usage not invoiced yet is taken out (Enterprise); else the balance as invoiced.
         *
         * @param live the value
         * @return this builder
         */
        public Builder live(Boolean live) {
            this.live = live;
            return this;
        }

        /**
         * Absent without a wallet in the unit, which reads 0.
         *
         * @param walletId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder walletId(String walletId) {
            this.walletId = JsonField.ofNullable(walletId);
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
         * The {@code CreditBalanceExplain}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditBalanceExplain build() {
            Utils.checkRequired(asOf, "as_of");
            Utils.checkRequired(balance, "balance");
            Utils.checkRequired(live, "live");
            return new CreditBalanceExplain(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditBalanceExplain}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditBalanceExplain fromJson(String json) {
        return Utils.parse(json, CreditBalanceExplain.class);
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
