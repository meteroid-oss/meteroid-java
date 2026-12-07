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

import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A spend limit whose usage charges reached its amount (Enterprise edition).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SpendLimitReached {
    @JsonProperty("action")
    private String action;

    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("id")
    private String id;

    @JsonProperty("resets_at")
    private LocalDate resetsAt;

    @JsonProperty("set_by")
    private String setBy;

    @JsonProperty("spend")
    private Long spend;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpendLimitReached() {}

    private SpendLimitReached(Builder builder) {
        this.action = builder.action;
        this.amount = builder.amount;
        this.currency = builder.currency;
        this.id = builder.id;
        this.resetsAt = builder.resetsAt;
        this.setBy = builder.setBy;
        this.spend = builder.spend;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpendLimitReached}.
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
        builder.action = action;
        builder.amount = amount;
        builder.currency = currency;
        builder.id = id;
        builder.resetsAt = resetsAt;
        builder.setBy = setBy;
        builder.spend = spend;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * In minor units of <code>currency</code>.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The {@code currency} property.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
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
     * When the earliest current billing period ends.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> resetsAt() {
        return Optional.ofNullable(resetsAt);
    }

    /**
     * The {@code set_by} property.
     *
     * @return the value, never null
     */
    public String setBy() {
        return Utils.required(setBy, "set_by");
    }

    /**
     * Usage charges of the current billing periods, in minor units.
     *
     * @return the value, never null
     */
    public Long spend() {
        return Utils.required(spend, "spend");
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
        SpendLimitReached that = (SpendLimitReached) o;
        return Objects.equals(action, that.action)
                && Objects.equals(amount, that.amount)
                && Objects.equals(currency, that.currency)
                && Objects.equals(id, that.id)
                && Objects.equals(resetsAt, that.resetsAt)
                && Objects.equals(setBy, that.setBy)
                && Objects.equals(spend, that.spend)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action, amount, currency, id, resetsAt, setBy, spend, additionalProperties);
    }

    @Override
    public String toString() {
        return "SpendLimitReached{"
                + "action="
                + action
                + ", amount="
                + amount
                + ", currency="
                + currency
                + ", id="
                + id
                + ", resetsAt="
                + resetsAt
                + ", setBy="
                + setBy
                + ", spend="
                + spend
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpendLimitReached}. */
    public static final class Builder {
        private String action;
        private Long amount;
        private String currency;
        private String id;
        private LocalDate resetsAt;
        private String setBy;
        private Long spend;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * In minor units of <code>currency</code>.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The {@code currency} property.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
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
         * When the earliest current billing period ends.
         *
         * @param resetsAt the value
         * @return this builder
         */
        public Builder resetsAt(LocalDate resetsAt) {
            this.resetsAt = resetsAt;
            return this;
        }

        /**
         * The {@code set_by} property.
         *
         * @param setBy the value
         * @return this builder
         */
        public Builder setBy(String setBy) {
            this.setBy = setBy;
            return this;
        }

        /**
         * Usage charges of the current billing periods, in minor units.
         *
         * @param spend the value
         * @return this builder
         */
        public Builder spend(Long spend) {
            this.spend = spend;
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
         * The {@code SpendLimitReached}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpendLimitReached build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(setBy, "set_by");
            Utils.checkRequired(spend, "spend");
            return new SpendLimitReached(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpendLimitReached}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SpendLimitReached fromJson(String json) {
        return Utils.parse(json, SpendLimitReached.class);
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
