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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A merge patch. <code>prices</code> replaces every price of the charge; how it bills never
 * changes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateAddOn {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("entitlements")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<EntitlementInput>> entitlements = JsonField.missing();

    @JsonProperty("max_instances")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxInstances = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("prices")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ChargePrice>> prices = JsonField.missing();

    @JsonProperty("self_serviceable")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> selfServiceable = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateAddOn() {}

    private UpdateAddOn(Builder builder) {
        this.description = builder.description;
        this.entitlements = builder.entitlements.map(Utils::copyList);
        this.maxInstances = builder.maxInstances;
        this.name = builder.name;
        this.prices = builder.prices.map(Utils::copyList);
        this.selfServiceable = builder.selfServiceable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateAddOn}.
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
        builder.description = description;
        builder.entitlements = entitlements.map(Utils::mutableList);
        builder.maxInstances = maxInstances;
        builder.name = name;
        builder.prices = prices.map(Utils::mutableList);
        builder.selfServiceable = selfServiceable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 4,096 characters at most; <code>null</code> clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Replaces its rows: one sent the same keeps its id and history, one changed is succeeded, one
     * left out is revoked; <code>[]</code> revokes them all.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<EntitlementInput>> entitlements() {
        return entitlements.asOptional();
    }

    /**
     * How many a subscription may hold, 1 or more; <code>null</code>: no limit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxInstances() {
        return maxInstances.asOptional();
    }

    /**
     * 1 to 255 characters; it cannot be cleared.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Replaces every price of the charge: one per currency and cadence, each <code>*</code>. Prices
     * billing the add-on another way than it bills are refused (<code>not_expressible</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ChargePrice>> prices() {
        return prices.asOptional();
    }

    /**
     * Customers may add it themselves (portal, checkout).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> selfServiceable() {
        return selfServiceable.asOptional();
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
        UpdateAddOn that = (UpdateAddOn) o;
        return Objects.equals(description, that.description)
                && Objects.equals(entitlements, that.entitlements)
                && Objects.equals(maxInstances, that.maxInstances)
                && Objects.equals(name, that.name)
                && Objects.equals(prices, that.prices)
                && Objects.equals(selfServiceable, that.selfServiceable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description,
                entitlements,
                maxInstances,
                name,
                prices,
                selfServiceable,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateAddOn{"
                + "description="
                + description
                + ", entitlements="
                + entitlements
                + ", maxInstances="
                + maxInstances
                + ", name="
                + name
                + ", prices="
                + prices
                + ", selfServiceable="
                + selfServiceable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateAddOn}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<List<EntitlementInput>> entitlements = JsonField.missing();
        private JsonField<Integer> maxInstances = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<List<ChargePrice>> prices = JsonField.missing();
        private JsonField<Boolean> selfServiceable = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 4,096 characters at most; <code>null</code> clears it.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Replaces its rows: one sent the same keeps its id and history, one changed is succeeded,
         * one left out is revoked; <code>[]</code> revokes them all.
         *
         * @param entitlements the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entitlements(List<EntitlementInput> entitlements) {
            this.entitlements = JsonField.ofNullable(Utils.mutableList(entitlements));
            return this;
        }

        /**
         * Adds an item to {@code entitlements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementsItem(EntitlementInput item) {
            List<EntitlementInput> items = this.entitlements.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.entitlements = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * How many a subscription may hold, 1 or more; <code>null</code>: no limit.
         *
         * @param maxInstances the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxInstances(Integer maxInstances) {
            this.maxInstances = JsonField.ofNullable(maxInstances);
            return this;
        }

        /**
         * 1 to 255 characters; it cannot be cleared.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Replaces every price of the charge: one per currency and cadence, each <code>*</code>.
         * Prices billing the add-on another way than it bills are refused (<code>not_expressible
         * </code>).
         *
         * @param prices the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prices(List<ChargePrice> prices) {
            this.prices = JsonField.ofNullable(Utils.mutableList(prices));
            return this;
        }

        /**
         * Adds an item to {@code prices}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPricesItem(ChargePrice item) {
            List<ChargePrice> items = this.prices.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.prices = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Customers may add it themselves (portal, checkout).
         *
         * @param selfServiceable the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder selfServiceable(Boolean selfServiceable) {
            this.selfServiceable = JsonField.ofNullable(selfServiceable);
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
         * The {@code UpdateAddOn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateAddOn build() {
            return new UpdateAddOn(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateAddOn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateAddOn fromJson(String json) {
        return Utils.parse(json, UpdateAddOn.class);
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
