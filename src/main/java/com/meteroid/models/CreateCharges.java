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
import java.util.Optional;

/**
 * How a new subscription's charges differ from its plan's.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateCharges {
    @JsonProperty("add")
    private List<Charge> add;

    @JsonProperty("override")
    private List<ChargeOverride> override;

    @JsonProperty("remove")
    private List<String> remove;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateCharges() {}

    private CreateCharges(Builder builder) {
        this.add = Utils.copyList(builder.add);
        this.override = Utils.copyList(builder.override);
        this.remove = Utils.copyList(builder.remove);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateCharges}.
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
        builder.add = Utils.mutableList(add);
        builder.override = Utils.mutableList(override);
        builder.remove = Utils.mutableList(remove);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Charges beside the plan's, each with one price in the subscription's currency, 100 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Charge>> add() {
        return Optional.ofNullable(add);
    }

    /**
     * Plan charges at another price, 100 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ChargeOverride>> override() {
        return Optional.ofNullable(override);
    }

    /**
     * Plan charges left out, by product code.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> remove() {
        return Optional.ofNullable(remove);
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
        CreateCharges that = (CreateCharges) o;
        return Objects.equals(add, that.add)
                && Objects.equals(override, that.override)
                && Objects.equals(remove, that.remove)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(add, override, remove, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateCharges{"
                + "add="
                + add
                + ", override="
                + override
                + ", remove="
                + remove
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateCharges}. */
    public static final class Builder {
        private List<Charge> add;
        private List<ChargeOverride> override;
        private List<String> remove;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Charges beside the plan's, each with one price in the subscription's currency, 100 at
         * most.
         *
         * @param add the value
         * @return this builder
         */
        public Builder add(List<Charge> add) {
            this.add = Utils.mutableList(add);
            return this;
        }

        /**
         * Adds an item to {@code add}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddItem(Charge item) {
            if (this.add == null) {
                this.add = new ArrayList<>();
            }
            this.add.add(item);
            return this;
        }

        /**
         * Plan charges at another price, 100 at most.
         *
         * @param override the value
         * @return this builder
         */
        public Builder override(List<ChargeOverride> override) {
            this.override = Utils.mutableList(override);
            return this;
        }

        /**
         * Adds an item to {@code override}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOverrideItem(ChargeOverride item) {
            if (this.override == null) {
                this.override = new ArrayList<>();
            }
            this.override.add(item);
            return this;
        }

        /**
         * Plan charges left out, by product code.
         *
         * @param remove the value
         * @return this builder
         */
        public Builder remove(List<String> remove) {
            this.remove = Utils.mutableList(remove);
            return this;
        }

        /**
         * Adds an item to {@code remove}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRemoveItem(String item) {
            if (this.remove == null) {
                this.remove = new ArrayList<>();
            }
            this.remove.add(item);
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
         * The {@code CreateCharges}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateCharges build() {
            return new CreateCharges(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateCharges}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateCharges fromJson(String json) {
        return Utils.parse(json, CreateCharges.class);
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
