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
 * A discount on each invoice in its window, on the whole invoice or only on some add-ons' lines.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferDiscountGrant {
    @JsonProperty("add_ons")
    private List<AddOnRef> addOns;

    @JsonProperty("discount")
    private DiscountValue discount;

    @JsonProperty("id")
    private String id;

    @JsonProperty("type")
    private String type = "discount";

    @JsonProperty("window")
    private OfferGrantWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferDiscountGrant() {}

    private OfferDiscountGrant(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.discount = builder.discount;
        this.id = builder.id;
        this.type = builder.type;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferDiscountGrant}.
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
        builder.addOns = Utils.mutableList(addOns);
        builder.discount = discount;
        builder.id = id;
        builder.type = type;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Only these add-ons' lines; the whole invoice when empty.
     *
     * @return the value, never null
     */
    public List<AddOnRef> addOns() {
        return Utils.required(addOns, "add_ons");
    }

    /**
     * The {@code discount} property.
     *
     * @return the value, never null
     */
    public DiscountValue discount() {
        return Utils.required(discount, "discount");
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
     * <code>discount</code>: names this variant of <code>OfferGrant</code>.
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
        OfferDiscountGrant that = (OfferDiscountGrant) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(discount, that.discount)
                && Objects.equals(id, that.id)
                && Objects.equals(type, that.type)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOns, discount, id, type, window, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferDiscountGrant{"
                + "addOns="
                + addOns
                + ", discount="
                + discount
                + ", id="
                + id
                + ", type="
                + type
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferDiscountGrant}. */
    public static final class Builder {
        private List<AddOnRef> addOns;
        private DiscountValue discount;
        private String id;
        private String type = "discount";
        private OfferGrantWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Only these add-ons' lines; the whole invoice when empty.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<AddOnRef> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(AddOnRef item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * The {@code discount} property.
         *
         * @param discount the value
         * @return this builder
         */
        public Builder discount(DiscountValue discount) {
            this.discount = discount;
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
         * <code>discount</code>: names this variant of <code>OfferGrant</code>.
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
         * The {@code OfferDiscountGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferDiscountGrant build() {
            Utils.checkRequired(addOns, "add_ons");
            Utils.checkRequired(discount, "discount");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(window, "window");
            return new OfferDiscountGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferDiscountGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferDiscountGrant fromJson(String json) {
        return Utils.parse(json, OfferDiscountGrant.class);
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
