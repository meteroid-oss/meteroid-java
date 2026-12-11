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
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A credit grant on the subscription.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionCreditGrant {
    @JsonProperty("amount_decimal")
    private BigDecimal amountDecimal;

    @JsonProperty("amounts_decimal")
    private Map<String, BigDecimal> amountsDecimal;

    @JsonProperty("applied_at")
    private OffsetDateTime appliedAt;

    @JsonProperty("credit_grant")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String creditGrant;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("dates")
    private GrantDates dates;

    @JsonProperty("id")
    private String id;

    @JsonProperty("scope")
    private CreditScope scope;

    @JsonProperty("source")
    private OfferGrantSource source;

    @JsonProperty("status")
    private SubscriptionGrantStatus status;

    @JsonProperty("type")
    private String type = "credit";

    @JsonProperty("window")
    private OfferGrantWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionCreditGrant() {}

    private SubscriptionCreditGrant(Builder builder) {
        this.amountDecimal = builder.amountDecimal;
        this.amountsDecimal = Utils.copyMap(builder.amountsDecimal);
        this.appliedAt = builder.appliedAt;
        this.creditGrant = builder.creditGrant;
        this.currency = builder.currency;
        this.dates = builder.dates;
        this.id = builder.id;
        this.scope = builder.scope;
        this.source = builder.source;
        this.status = builder.status;
        this.type = builder.type;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionCreditGrant}.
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
        builder.amountDecimal = amountDecimal;
        builder.amountsDecimal = Utils.mutableMap(amountsDecimal);
        builder.appliedAt = appliedAt;
        builder.creditGrant = creditGrant;
        builder.currency = currency;
        builder.dates = dates;
        builder.id = id;
        builder.scope = scope;
        builder.source = source;
        builder.status = status;
        builder.type = type;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In the major unit of <code>currency</code>.
     *
     * @return the value, never null
     */
    public BigDecimal amountDecimal() {
        return Utils.required(amountDecimal, "amount_decimal");
    }

    /**
     * The amount in other currencies, by ISO 4217 code: a subscription in a currency with no amount
     * is not given it.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> amountsDecimal() {
        return Optional.ofNullable(amountsDecimal);
    }

    /**
     * The {@code applied_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime appliedAt() {
        return Utils.required(appliedAt, "applied_at");
    }

    /**
     * The credit grant funded; null until the subscription starts.
     *
     * @return the value, empty when null
     */
    public Optional<String> creditGrant() {
        return Optional.ofNullable(creditGrant);
    }

    /**
     * ISO 4217.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The {@code dates} property.
     *
     * @return the value, never null
     */
    public GrantDates dates() {
        return Utils.required(dates, "dates");
    }

    /**
     * The offer's grant.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public CreditScope scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public OfferGrantSource source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public SubscriptionGrantStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * <code>credit</code>: names this variant of <code>SubscriptionGrant</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code window} property.
     *
     * @return the value, never null
     */
    public OfferGrantWindow window() {
        return Utils.required(window, "window");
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
        SubscriptionCreditGrant that = (SubscriptionCreditGrant) o;
        return Objects.equals(amountDecimal, that.amountDecimal)
                && Objects.equals(amountsDecimal, that.amountsDecimal)
                && Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(creditGrant, that.creditGrant)
                && Objects.equals(currency, that.currency)
                && Objects.equals(dates, that.dates)
                && Objects.equals(id, that.id)
                && Objects.equals(scope, that.scope)
                && Objects.equals(source, that.source)
                && Objects.equals(status, that.status)
                && Objects.equals(type, that.type)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amountDecimal,
                amountsDecimal,
                appliedAt,
                creditGrant,
                currency,
                dates,
                id,
                scope,
                source,
                status,
                type,
                window,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionCreditGrant{"
                + "amountDecimal="
                + amountDecimal
                + ", amountsDecimal="
                + amountsDecimal
                + ", appliedAt="
                + appliedAt
                + ", creditGrant="
                + creditGrant
                + ", currency="
                + currency
                + ", dates="
                + dates
                + ", id="
                + id
                + ", scope="
                + scope
                + ", source="
                + source
                + ", status="
                + status
                + ", type="
                + type
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionCreditGrant}. */
    public static final class Builder {
        private BigDecimal amountDecimal;
        private Map<String, BigDecimal> amountsDecimal;
        private OffsetDateTime appliedAt;
        private String creditGrant;
        private String currency;
        private GrantDates dates;
        private String id;
        private CreditScope scope;
        private OfferGrantSource source;
        private SubscriptionGrantStatus status;
        private String type = "credit";
        private OfferGrantWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In the major unit of <code>currency</code>.
         *
         * @param amountDecimal the value
         * @return this builder
         */
        public Builder amountDecimal(BigDecimal amountDecimal) {
            this.amountDecimal = amountDecimal;
            return this;
        }

        /**
         * The amount in other currencies, by ISO 4217 code: a subscription in a currency with no
         * amount is not given it.
         *
         * @param amountsDecimal the value
         * @return this builder
         */
        public Builder amountsDecimal(Map<String, BigDecimal> amountsDecimal) {
            this.amountsDecimal = Utils.mutableMap(amountsDecimal);
            return this;
        }

        /**
         * Puts an entry in {@code amounts_decimal}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putAmountsDecimalItem(String key, BigDecimal item) {
            if (this.amountsDecimal == null) {
                this.amountsDecimal = new LinkedHashMap<>();
            }
            this.amountsDecimal.put(key, item);
            return this;
        }

        /**
         * The {@code applied_at} property.
         *
         * @param appliedAt the value
         * @return this builder
         */
        public Builder appliedAt(OffsetDateTime appliedAt) {
            this.appliedAt = appliedAt;
            return this;
        }

        /**
         * The credit grant funded; null until the subscription starts.
         *
         * @param creditGrant the value
         * @return this builder
         */
        public Builder creditGrant(String creditGrant) {
            this.creditGrant = creditGrant;
            return this;
        }

        /**
         * ISO 4217.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The {@code dates} property.
         *
         * @param dates the value
         * @return this builder
         */
        public Builder dates(GrantDates dates) {
            this.dates = dates;
            return this;
        }

        /**
         * The offer's grant.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(CreditScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder scope(String scope) {
            return scope(CreditScope.of(scope));
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(OfferGrantSource source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(SubscriptionGrantStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(SubscriptionGrantStatus.of(status));
        }

        /**
         * <code>credit</code>: names this variant of <code>SubscriptionGrant</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code window} property.
         *
         * @param window the value
         * @return this builder
         */
        public Builder window(OfferGrantWindow window) {
            this.window = window;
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
         * The {@code SubscriptionCreditGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionCreditGrant build() {
            Utils.checkRequired(amountDecimal, "amount_decimal");
            Utils.checkRequired(appliedAt, "applied_at");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(dates, "dates");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(window, "window");
            return new SubscriptionCreditGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionCreditGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionCreditGrant fromJson(String json) {
        return Utils.parse(json, SubscriptionCreditGrant.class);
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
