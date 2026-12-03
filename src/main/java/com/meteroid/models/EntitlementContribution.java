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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One row's part in a level's value.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EntitlementContribution {
    @JsonProperty("condition")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, List<String>>> condition = JsonField.missing();

    @JsonProperty("discarded")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DiscardReason> discarded = JsonField.missing();

    @JsonProperty("effect")
    private EntitlementEffect effect;

    @JsonProperty("entitlement_id")
    private String entitlementId;

    @JsonProperty("policy_override")
    private Boolean policyOverride;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("running")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementValue> running = JsonField.missing();

    @JsonProperty("source")
    private String source;

    @JsonProperty("source_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceName = JsonField.missing();

    @JsonProperty("tier")
    private EntitlementTier tier;

    @JsonProperty("units")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> units = JsonField.missing();

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EntitlementContribution() {}

    private EntitlementContribution(Builder builder) {
        this.condition = builder.condition.map(Utils::copyMap);
        this.discarded = builder.discarded;
        this.effect = builder.effect;
        this.entitlementId = builder.entitlementId;
        this.policyOverride = builder.policyOverride;
        this.quantity = builder.quantity;
        this.running = builder.running;
        this.source = builder.source;
        this.sourceName = builder.sourceName;
        this.tier = builder.tier;
        this.units = builder.units;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EntitlementContribution}.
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
        builder.condition = condition.map(Utils::mutableMap);
        builder.discarded = discarded;
        builder.effect = effect;
        builder.entitlementId = entitlementId;
        builder.policyOverride = policyOverride;
        builder.quantity = quantity;
        builder.running = running;
        builder.source = source;
        builder.sourceName = sourceName;
        builder.tier = tier;
        builder.units = units;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code condition} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, List<String>>> condition() {
        return condition.asOptional();
    }

    /**
     * The {@code discarded} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DiscardReason> discarded() {
        return discarded.asOptional();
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
     * The {@code entitlement_id} property.
     *
     * @return the value, never null
     */
    public String entitlementId() {
        return Utils.required(entitlementId, "entitlement_id");
    }

    /**
     * The {@code policy_override} property.
     *
     * @return the value, never null
     */
    public Boolean policyOverride() {
        return Utils.required(policyOverride, "policy_override");
    }

    /**
     * The {@code quantity} property.
     *
     * @return the value, never null
     */
    public Integer quantity() {
        return Utils.required(quantity, "quantity");
    }

    /**
     * The value after this row; absent when it was discarded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementValue> running() {
        return running.asOptional();
    }

    /**
     * The entity holding the row, as <code>&lt;type&gt;:&lt;id&gt;</code>.
     *
     * @return the value, never null
     */
    public String source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code source_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourceName() {
        return sourceName.asOptional();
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
     * A limit counted per unit of a managed quantity: the units held, which multiply <code>value
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> units() {
        return units.asOptional();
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
        EntitlementContribution that = (EntitlementContribution) o;
        return Objects.equals(condition, that.condition)
                && Objects.equals(discarded, that.discarded)
                && Objects.equals(effect, that.effect)
                && Objects.equals(entitlementId, that.entitlementId)
                && Objects.equals(policyOverride, that.policyOverride)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(running, that.running)
                && Objects.equals(source, that.source)
                && Objects.equals(sourceName, that.sourceName)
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
                entitlementId,
                policyOverride,
                quantity,
                running,
                source,
                sourceName,
                tier,
                units,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EntitlementContribution{"
                + "condition="
                + condition
                + ", discarded="
                + discarded
                + ", effect="
                + effect
                + ", entitlementId="
                + entitlementId
                + ", policyOverride="
                + policyOverride
                + ", quantity="
                + quantity
                + ", running="
                + running
                + ", source="
                + source
                + ", sourceName="
                + sourceName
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

    /** Builds {@link EntitlementContribution}. */
    public static final class Builder {
        private JsonField<Map<String, List<String>>> condition = JsonField.missing();
        private JsonField<DiscardReason> discarded = JsonField.missing();
        private EntitlementEffect effect;
        private String entitlementId;
        private Boolean policyOverride;
        private Integer quantity;
        private JsonField<EntitlementValue> running = JsonField.missing();
        private String source;
        private JsonField<String> sourceName = JsonField.missing();
        private EntitlementTier tier;
        private JsonField<Integer> units = JsonField.missing();
        private EntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code condition} property.
         *
         * @param condition the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder condition(Map<String, List<String>> condition) {
            this.condition = JsonField.ofNullable(Utils.mutableMap(condition));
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
            Map<String, List<String>> items = this.condition.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.condition = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code discarded} property.
         *
         * @param discarded the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder discarded(DiscardReason discarded) {
            this.discarded = JsonField.ofNullable(discarded);
            return this;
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
         * The {@code entitlement_id} property.
         *
         * @param entitlementId the value
         * @return this builder
         */
        public Builder entitlementId(String entitlementId) {
            this.entitlementId = entitlementId;
            return this;
        }

        /**
         * The {@code policy_override} property.
         *
         * @param policyOverride the value
         * @return this builder
         */
        public Builder policyOverride(Boolean policyOverride) {
            this.policyOverride = policyOverride;
            return this;
        }

        /**
         * The {@code quantity} property.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * The value after this row; absent when it was discarded.
         *
         * @param running the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder running(EntitlementValue running) {
            this.running = JsonField.ofNullable(running);
            return this;
        }

        /**
         * The entity holding the row, as <code>&lt;type&gt;:&lt;id&gt;</code>.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code source_name} property.
         *
         * @param sourceName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceName(String sourceName) {
            this.sourceName = JsonField.ofNullable(sourceName);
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
         * A limit counted per unit of a managed quantity: the units held, which multiply <code>
         * value</code>.
         *
         * @param units the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder units(Integer units) {
            this.units = JsonField.ofNullable(units);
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
         * The {@code EntitlementContribution}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EntitlementContribution build() {
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(entitlementId, "entitlement_id");
            Utils.checkRequired(policyOverride, "policy_override");
            Utils.checkRequired(quantity, "quantity");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(tier, "tier");
            Utils.checkRequired(value, "value");
            return new EntitlementContribution(this);
        }
    }

    /**
     * Parse {@code json} as {@code EntitlementContribution}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EntitlementContribution fromJson(String json) {
        return Utils.parse(json, EntitlementContribution.class);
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
