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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An instrument the customer saved with a payment provider.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PaymentMethod {
    @JsonProperty("account_number_hint")
    private String accountNumberHint;

    @JsonProperty("card")
    private PaymentCard card;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("default")
    private Boolean default_;

    @JsonProperty("id")
    private String id;

    @JsonProperty("label")
    private String label;

    @JsonProperty("type")
    private PaymentMethodType type;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PaymentMethod() {}

    private PaymentMethod(Builder builder) {
        this.accountNumberHint = builder.accountNumberHint;
        this.card = builder.card;
        this.createdAt = builder.createdAt;
        this.default_ = builder.default_;
        this.id = builder.id;
        this.label = builder.label;
        this.type = builder.type;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PaymentMethod}.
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
        builder.accountNumberHint = accountNumberHint;
        builder.card = card;
        builder.createdAt = createdAt;
        builder.default_ = default_;
        builder.id = id;
        builder.label = label;
        builder.type = type;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The end of a bank account's number, for a debit or a transfer.
     *
     * @return the value, empty when unset
     */
    public Optional<String> accountNumberHint() {
        return Optional.ofNullable(accountNumberHint);
    }

    /**
     * A card's details; absent on another type.
     *
     * @return the value, empty when unset
     */
    public Optional<PaymentCard> card() {
        return Optional.ofNullable(card);
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The customer's default: what an invoice, a top-up or an automatic top-up is charged with when
     * it names none. One payment method of a customer at most.
     *
     * @return the value, never null
     */
    public Boolean default_() {
        return Utils.required(default_, "default");
    }

    /**
     * Its id: what a top-up's <code>payment_method</code> names.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * As the customer knows it: <code>Visa •••• 4242</code>, <code>SEPA Direct Debit •••• 1234
     * </code>.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public PaymentMethodType type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        PaymentMethod that = (PaymentMethod) o;
        return Objects.equals(accountNumberHint, that.accountNumberHint)
                && Objects.equals(card, that.card)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(default_, that.default_)
                && Objects.equals(id, that.id)
                && Objects.equals(label, that.label)
                && Objects.equals(type, that.type)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accountNumberHint,
                card,
                createdAt,
                default_,
                id,
                label,
                type,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PaymentMethod{"
                + "accountNumberHint="
                + accountNumberHint
                + ", card="
                + card
                + ", createdAt="
                + createdAt
                + ", default_="
                + default_
                + ", id="
                + id
                + ", label="
                + label
                + ", type="
                + type
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PaymentMethod}. */
    public static final class Builder {
        private String accountNumberHint;
        private PaymentCard card;
        private OffsetDateTime createdAt;
        private Boolean default_;
        private String id;
        private String label;
        private PaymentMethodType type;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The end of a bank account's number, for a debit or a transfer.
         *
         * @param accountNumberHint the value
         * @return this builder
         */
        public Builder accountNumberHint(String accountNumberHint) {
            this.accountNumberHint = accountNumberHint;
            return this;
        }

        /**
         * A card's details; absent on another type.
         *
         * @param card the value
         * @return this builder
         */
        public Builder card(PaymentCard card) {
            this.card = card;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The customer's default: what an invoice, a top-up or an automatic top-up is charged with
         * when it names none. One payment method of a customer at most.
         *
         * @param default_ the value
         * @return this builder
         */
        public Builder default_(Boolean default_) {
            this.default_ = default_;
            return this;
        }

        /**
         * Its id: what a top-up's <code>payment_method</code> names.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * As the customer knows it: <code>Visa •••• 4242</code>, <code>SEPA Direct Debit •••• 1234
         * </code>.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(PaymentMethodType type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(PaymentMethodType.of(type));
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code PaymentMethod}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PaymentMethod build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(default_, "default");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(label, "label");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(updatedAt, "updated_at");
            return new PaymentMethod(this);
        }
    }

    /**
     * Parse {@code json} as {@code PaymentMethod}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PaymentMethod fromJson(String json) {
        return Utils.parse(json, PaymentMethod.class);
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
