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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A row's part in a level's value.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Contribution {
    @JsonProperty("condition")
    private Map<String, List<String>> condition;

    @JsonProperty("discarded")
    private DiscardReason discarded;

    @JsonProperty("effect")
    private EntitlementEffect effect;

    @JsonProperty("entitlement")
    private String entitlement;

    @JsonProperty("owner")
    private EntitlementOwner owner;

    @JsonProperty("policy_override")
    private Boolean policyOverride;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("running")
    private EntitlementValue running;

    @JsonProperty("tier")
    private EntitlementTier tier;

    @JsonProperty("units")
    private Integer units;

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Contribution() {}

    private Contribution(Builder builder) {
        this.condition = Utils.copyMap(builder.condition);
        this.discarded = builder.discarded;
        this.effect = builder.effect;
        this.entitlement = builder.entitlement;
        this.owner = builder.owner;
        this.policyOverride = builder.policyOverride;
        this.quantity = builder.quantity;
        this.running = builder.running;
        this.tier = builder.tier;
        this.units = builder.units;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Contribution}.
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
        builder.condition = Utils.mutableMap(condition);
        builder.discarded = discarded;
        builder.effect = effect;
        builder.entitlement = entitlement;
        builder.owner = owner;
        builder.policyOverride = policyOverride;
        builder.quantity = quantity;
        builder.running = running;
        builder.tier = tier;
        builder.units = units;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code condition} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, List<String>>> condition() {
        return Optional.ofNullable(condition);
    }

    /**
     * The {@code discarded} property.
     *
     * @return the value, empty when unset
     */
    public Optional<DiscardReason> discarded() {
        return Optional.ofNullable(discarded);
    }

    /**
     * The {@code effect} property.
     *
     * @return the value, never null
     */
    public EntitlementEffect effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * The {@code entitlement} property.
     *
     * @return the value, never null
     */
    public String entitlement() {
        return Utils.required(entitlement, "entitlement");
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, never null
     */
    public EntitlementOwner owner() {
        return Utils.required(owner, "owner");
    }

    /**
     * The row gives its limit a policy of its own.
     *
     * @return the value, never null
     */
    public Boolean policyOverride() {
        return Utils.required(policyOverride, "policy_override");
    }

    /**
     * An add-on's instances bought; 1 for other rows.
     *
     * @return the value, never null
     */
    public Integer quantity() {
        return Utils.required(quantity, "quantity");
    }

    /**
     * The value once this row applied; absent when it changed nothing (<code>discarded</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<EntitlementValue> running() {
        return Optional.ofNullable(running);
    }

    /**
     * The {@code tier} property.
     *
     * @return the value, never null
     */
    public EntitlementTier tier() {
        return Utils.required(tier, "tier");
    }

    /**
     * A limit per unit of a managed quantity: the units the deciding subscription holds, which
     * multiply <code>value</code> (<code>running</code> is the product).
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> units() {
        return Optional.ofNullable(units);
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public EntitlementValue value() {
        return Utils.required(value, "value");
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
        Contribution that = (Contribution) o;
        return Objects.equals(condition, that.condition)
                && Objects.equals(discarded, that.discarded)
                && Objects.equals(effect, that.effect)
                && Objects.equals(entitlement, that.entitlement)
                && Objects.equals(owner, that.owner)
                && Objects.equals(policyOverride, that.policyOverride)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(running, that.running)
                && Objects.equals(tier, that.tier)
                && Objects.equals(units, that.units)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                condition,
                discarded,
                effect,
                entitlement,
                owner,
                policyOverride,
                quantity,
                running,
                tier,
                units,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Contribution{"
                + "condition="
                + condition
                + ", discarded="
                + discarded
                + ", effect="
                + effect
                + ", entitlement="
                + entitlement
                + ", owner="
                + owner
                + ", policyOverride="
                + policyOverride
                + ", quantity="
                + quantity
                + ", running="
                + running
                + ", tier="
                + tier
                + ", units="
                + units
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Contribution}. */
    public static final class Builder {
        private Map<String, List<String>> condition;
        private DiscardReason discarded;
        private EntitlementEffect effect;
        private String entitlement;
        private EntitlementOwner owner;
        private Boolean policyOverride;
        private Integer quantity;
        private EntitlementValue running;
        private EntitlementTier tier;
        private Integer units;
        private EntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code condition} property.
         *
         * @param condition the value
         * @return this builder
         */
        public Builder condition(Map<String, List<String>> condition) {
            this.condition = Utils.mutableMap(condition);
            return this;
        }

        /**
         * Puts an entry in {@code condition}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putConditionItem(String key, List<String> item) {
            if (this.condition == null) {
                this.condition = new LinkedHashMap<>();
            }
            this.condition.put(key, item);
            return this;
        }

        /**
         * The {@code discarded} property.
         *
         * @param discarded the value
         * @return this builder
         */
        public Builder discarded(DiscardReason discarded) {
            this.discarded = discarded;
            return this;
        }

        /**
         * The {@code discarded} property.
         *
         * @param discarded the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder discarded(String discarded) {
            return discarded(DiscardReason.of(discarded));
        }

        /**
         * The {@code effect} property.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(EntitlementEffect effect) {
            this.effect = effect;
            return this;
        }

        /**
         * The {@code effect} property.
         *
         * @param effect the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder effect(String effect) {
            return effect(EntitlementEffect.of(effect));
        }

        /**
         * The {@code entitlement} property.
         *
         * @param entitlement the value
         * @return this builder
         */
        public Builder entitlement(String entitlement) {
            this.entitlement = entitlement;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value
         * @return this builder
         */
        public Builder owner(EntitlementOwner owner) {
            this.owner = owner;
            return this;
        }

        /**
         * The row gives its limit a policy of its own.
         *
         * @param policyOverride the value
         * @return this builder
         */
        public Builder policyOverride(Boolean policyOverride) {
            this.policyOverride = policyOverride;
            return this;
        }

        /**
         * An add-on's instances bought; 1 for other rows.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * The value once this row applied; absent when it changed nothing (<code>discarded</code>).
         *
         * @param running the value
         * @return this builder
         */
        public Builder running(EntitlementValue running) {
            this.running = running;
            return this;
        }

        /**
         * The {@code tier} property.
         *
         * @param tier the value
         * @return this builder
         */
        public Builder tier(EntitlementTier tier) {
            this.tier = tier;
            return this;
        }

        /**
         * The {@code tier} property.
         *
         * @param tier the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder tier(String tier) {
            return tier(EntitlementTier.of(tier));
        }

        /**
         * A limit per unit of a managed quantity: the units the deciding subscription holds, which
         * multiply <code>value</code> (<code>running</code> is the product).
         *
         * @param units the value
         * @return this builder
         */
        public Builder units(Integer units) {
            this.units = units;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(EntitlementValue value) {
            this.value = value;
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
         * The {@code Contribution}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Contribution build() {
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(entitlement, "entitlement");
            Utils.checkRequired(owner, "owner");
            Utils.checkRequired(policyOverride, "policy_override");
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(tier, "tier");
            Utils.checkRequired(value, "value");
            return new Contribution(this);
        }
    }

    /**
     * Parse {@code json} as {@code Contribution}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Contribution fromJson(String json) {
        return Utils.parse(json, Contribution.class);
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
