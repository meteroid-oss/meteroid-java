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
 * How an amendment changes the subscription's charges.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChargeChanges {
    @JsonProperty("add")
    private List<Charge> add;

    @JsonProperty("edit")
    private List<ChargeOverride> edit;

    @JsonProperty("remove")
    private List<String> remove;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChargeChanges() {}

    private ChargeChanges(Builder builder) {
        this.add = Utils.copyList(builder.add);
        this.edit = Utils.copyList(builder.edit);
        this.remove = Utils.copyList(builder.remove);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChargeChanges}.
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
        builder.edit = Utils.mutableList(edit);
        builder.remove = Utils.mutableList(remove);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Charges beside the plan's, each with one price in the subscription's currency.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Charge>> add() {
        return Optional.ofNullable(add);
    }

    /**
     * Charges of the subscription at another price.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ChargeOverride>> edit() {
        return Optional.ofNullable(edit);
    }

    /**
     * Charges removed, by product code.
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
        ChargeChanges that = (ChargeChanges) o;
        return Objects.equals(add, that.add)
                && Objects.equals(edit, that.edit)
                && Objects.equals(remove, that.remove)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(add, edit, remove, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChargeChanges{"
                + "add="
                + add
                + ", edit="
                + edit
                + ", remove="
                + remove
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChargeChanges}. */
    public static final class Builder {
        private List<Charge> add;
        private List<ChargeOverride> edit;
        private List<String> remove;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Charges beside the plan's, each with one price in the subscription's currency.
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
         * Charges of the subscription at another price.
         *
         * @param edit the value
         * @return this builder
         */
        public Builder edit(List<ChargeOverride> edit) {
            this.edit = Utils.mutableList(edit);
            return this;
        }

        /**
         * Adds an item to {@code edit}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEditItem(ChargeOverride item) {
            if (this.edit == null) {
                this.edit = new ArrayList<>();
            }
            this.edit.add(item);
            return this;
        }

        /**
         * Charges removed, by product code.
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
         * The {@code ChargeChanges}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChargeChanges build() {
            return new ChargeChanges(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChargeChanges}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ChargeChanges fromJson(String json) {
        return Utils.parse(json, ChargeChanges.class);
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
