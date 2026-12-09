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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The tenant: its environment and the currencies it bills in.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Tenant {
    @JsonProperty("available_currencies")
    private List<String> availableCurrencies;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("environment")
    private TenantEnvironment environment;

    @JsonProperty("id")
    private String id;

    @JsonProperty("livemode")
    private Boolean livemode;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Tenant() {}

    private Tenant(Builder builder) {
        this.availableCurrencies = Utils.copyList(builder.availableCurrencies);
        this.currency = builder.currency;
        this.environment = builder.environment;
        this.id = builder.id;
        this.livemode = builder.livemode;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Tenant}.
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
        builder.availableCurrencies = Utils.mutableList(availableCurrencies);
        builder.currency = currency;
        builder.environment = environment;
        builder.id = id;
        builder.livemode = livemode;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The currencies its customers, plans and invoices may be in (ISO 4217).
     *
     * @return the value, never null
     */
    public List<String> availableCurrencies() {
        return Utils.required(availableCurrencies, "available_currencies");
    }

    /**
     * Its reporting currency (ISO 4217).
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The {@code environment} property.
     *
     * @return the value, never null
     */
    public TenantEnvironment environment() {
        return Utils.required(environment, "environment");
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
     * Whether it is live: a <code>production</code> environment, whose invoices and payments are
     * real.
     *
     * @return the value, never null
     */
    public Boolean livemode() {
        return Utils.required(livemode, "livemode");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        Tenant that = (Tenant) o;
        return Objects.equals(availableCurrencies, that.availableCurrencies)
                && Objects.equals(currency, that.currency)
                && Objects.equals(environment, that.environment)
                && Objects.equals(id, that.id)
                && Objects.equals(livemode, that.livemode)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                availableCurrencies,
                currency,
                environment,
                id,
                livemode,
                name,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Tenant{"
                + "availableCurrencies="
                + availableCurrencies
                + ", currency="
                + currency
                + ", environment="
                + environment
                + ", id="
                + id
                + ", livemode="
                + livemode
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Tenant}. */
    public static final class Builder {
        private List<String> availableCurrencies;
        private String currency;
        private TenantEnvironment environment;
        private String id;
        private Boolean livemode;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The currencies its customers, plans and invoices may be in (ISO 4217).
         *
         * @param availableCurrencies the value
         * @return this builder
         */
        public Builder availableCurrencies(List<String> availableCurrencies) {
            this.availableCurrencies = Utils.mutableList(availableCurrencies);
            return this;
        }

        /**
         * Adds an item to {@code available_currencies}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAvailableCurrenciesItem(String item) {
            if (this.availableCurrencies == null) {
                this.availableCurrencies = new ArrayList<>();
            }
            this.availableCurrencies.add(item);
            return this;
        }

        /**
         * Its reporting currency (ISO 4217).
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The {@code environment} property.
         *
         * @param environment the value
         * @return this builder
         */
        public Builder environment(TenantEnvironment environment) {
            this.environment = environment;
            return this;
        }

        /**
         * The {@code environment} property.
         *
         * @param environment the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder environment(String environment) {
            return environment(TenantEnvironment.of(environment));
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
         * Whether it is live: a <code>production</code> environment, whose invoices and payments
         * are real.
         *
         * @param livemode the value
         * @return this builder
         */
        public Builder livemode(Boolean livemode) {
            this.livemode = livemode;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code Tenant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Tenant build() {
            Utils.checkRequired(availableCurrencies, "available_currencies");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(environment, "environment");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(livemode, "livemode");
            Utils.checkRequired(name, "name");
            return new Tenant(this);
        }
    }

    /**
     * Parse {@code json} as {@code Tenant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Tenant fromJson(String json) {
        return Utils.parse(json, Tenant.class);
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
