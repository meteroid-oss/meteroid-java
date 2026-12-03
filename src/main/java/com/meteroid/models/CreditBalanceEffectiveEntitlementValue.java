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
 * A limit counted from a credit balance: whether it may draw on the balance, and what is left.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditBalanceEffectiveEntitlementValue {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("remaining")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> remaining = JsonField.missing();

    @JsonProperty("type")
    private String type = "CREDIT_BALANCE";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditBalanceEffectiveEntitlementValue() {}

    private CreditBalanceEffectiveEntitlementValue(Builder builder) {
        this.enabled = builder.enabled;
        this.remaining = builder.remaining;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditBalanceEffectiveEntitlementValue}.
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
        builder.enabled = enabled;
        builder.remaining = remaining;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The credit in the feature's unit the deciding subscription can spend, never below 0.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> remaining() {
        return remaining.asOptional();
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        CreditBalanceEffectiveEntitlementValue that = (CreditBalanceEffectiveEntitlementValue) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(remaining, that.remaining)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, remaining, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditBalanceEffectiveEntitlementValue{"
                + "enabled="
                + enabled
                + ", remaining="
                + remaining
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditBalanceEffectiveEntitlementValue}. */
    public static final class Builder {
        private Boolean enabled;
        private JsonField<BigDecimal> remaining = JsonField.missing();
        private String type = "CREDIT_BALANCE";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The credit in the feature's unit the deciding subscription can spend, never below 0.
         *
         * @param remaining the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder remaining(BigDecimal remaining) {
            this.remaining = JsonField.ofNullable(remaining);
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code CreditBalanceEffectiveEntitlementValue}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditBalanceEffectiveEntitlementValue build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(type, "type");
            return new CreditBalanceEffectiveEntitlementValue(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditBalanceEffectiveEntitlementValue}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditBalanceEffectiveEntitlementValue fromJson(String json) {
        return Utils.parse(json, CreditBalanceEffectiveEntitlementValue.class);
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
