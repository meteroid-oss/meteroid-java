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
 * Card and direct debit through the invoicing entity's providers.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OnlinePaymentMethods {
    @JsonProperty("card")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> card = JsonField.missing();

    @JsonProperty("direct_debit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> directDebit = JsonField.missing();

    @JsonProperty("type")
    private String type = "online";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OnlinePaymentMethods() {}

    private OnlinePaymentMethods(Builder builder) {
        this.card = builder.card;
        this.directDebit = builder.directDebit;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OnlinePaymentMethods}.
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
        builder.card = card;
        builder.directDebit = directDebit;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether a card pays; as the invoicing entity offers when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> card() {
        return card.asOptional();
    }

    /**
     * Whether a direct debit pays; as the invoicing entity offers when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> directDebit() {
        return directDebit.asOptional();
    }

    /**
     * <code>online</code>: names this variant of <code>PaymentMethods</code>.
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
        OnlinePaymentMethods that = (OnlinePaymentMethods) o;
        return Objects.equals(card, that.card)
                && Objects.equals(directDebit, that.directDebit)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(card, directDebit, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "OnlinePaymentMethods{"
                + "card="
                + card
                + ", directDebit="
                + directDebit
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OnlinePaymentMethods}. */
    public static final class Builder {
        private JsonField<Boolean> card = JsonField.missing();
        private JsonField<Boolean> directDebit = JsonField.missing();
        private String type = "online";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether a card pays; as the invoicing entity offers when left out.
         *
         * @param card the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder card(Boolean card) {
            this.card = JsonField.ofNullable(card);
            return this;
        }

        /**
         * Whether a direct debit pays; as the invoicing entity offers when left out.
         *
         * @param directDebit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder directDebit(Boolean directDebit) {
            this.directDebit = JsonField.ofNullable(directDebit);
            return this;
        }

        /**
         * <code>online</code>: names this variant of <code>PaymentMethods</code>.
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
         * The {@code OnlinePaymentMethods}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OnlinePaymentMethods build() {
            Utils.checkRequired(type, "type");
            return new OnlinePaymentMethods(this);
        }
    }

    /**
     * Parse {@code json} as {@code OnlinePaymentMethods}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OnlinePaymentMethods fromJson(String json) {
        return Utils.parse(json, OnlinePaymentMethods.class);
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
