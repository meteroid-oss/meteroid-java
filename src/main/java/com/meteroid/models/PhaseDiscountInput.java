// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.meteroid.internal.JsonField;
import com.meteroid.internal.Utils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PhaseDiscountInput {
    @JsonProperty("add_ons")
    private List<PhaseDiscountInputAddOns> addOns;

    @JsonProperty("discount")
    private DiscountValue discount;

    @JsonProperty("months")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> months = JsonField.missing();

    @JsonProperty("type")
    private String type = "discount";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PhaseDiscountInput() {}

    private PhaseDiscountInput(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.discount = builder.discount;
        this.months = builder.months;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PhaseDiscountInput}.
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
        builder.months = months;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Only these add-ons' lines, by code or id (or as read); the whole invoice when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PhaseDiscountInputAddOns>> addOns() {
        return Optional.ofNullable(addOns);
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
     * 1 to 120, shorter than the phase; the whole phase when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> months() {
        return months.asOptional();
    }

    /**
     * <code>discount</code>: names this variant of <code>PhasePromotionInput</code>.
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
        PhaseDiscountInput that = (PhaseDiscountInput) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(discount, that.discount)
                && Objects.equals(months, that.months)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addOns, discount, months, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "PhaseDiscountInput{"
                + "addOns="
                + addOns
                + ", discount="
                + discount
                + ", months="
                + months
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PhaseDiscountInput}. */
    public static final class Builder {
        private List<PhaseDiscountInputAddOns> addOns;
        private DiscountValue discount;
        private JsonField<Integer> months = JsonField.missing();
        private String type = "discount";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Only these add-ons' lines, by code or id (or as read); the whole invoice when left out.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<PhaseDiscountInputAddOns> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(PhaseDiscountInputAddOns item) {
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
         * 1 to 120, shorter than the phase; the whole phase when left out.
         *
         * @param months the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder months(Integer months) {
            this.months = JsonField.ofNullable(months);
            return this;
        }

        /**
         * <code>discount</code>: names this variant of <code>PhasePromotionInput</code>.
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
         * The {@code PhaseDiscountInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PhaseDiscountInput build() {
            Utils.checkRequired(discount, "discount");
            Utils.checkRequired(type, "type");
            return new PhaseDiscountInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code PhaseDiscountInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PhaseDiscountInput fromJson(String json) {
        return Utils.parse(json, PhaseDiscountInput.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /**
     * One of a JSON string or {@link CatalogRefInput}, told apart by JSON type: {@code of...}
     * builds one, {@code is...} and {@code as...} read it, and so does {@link #accept} with a
     * {@link Visitor}.
     */
    @JsonDeserialize(using = PhaseDiscountInputAddOns.Deserializer.class)
    public abstract static class PhaseDiscountInputAddOns {
        private PhaseDiscountInputAddOns() {}

        /**
         * The value, as sent.
         *
         * @return the value of the variant
         */
        @JsonValue
        public abstract Object getValue();

        /**
         * Calls the method of {@code visitor} for this variant.
         *
         * @param <R> the result type
         * @param visitor the visitor
         * @return the result of the visitor
         */
        public abstract <R> R accept(Visitor<R> visitor);

        /**
         * A function of each variant, called by {@link #accept}.
         *
         * @param <R> the result type
         */
        public interface Visitor<R> {
            /**
             * Visits the {@code string} variant.
             *
             * @param value the value
             * @return the result
             */
            R visitString(String value);

            /**
             * Visits the {@code catalog_ref_input} variant.
             *
             * @param value the value
             * @return the result
             */
            R visitCatalogRefInput(CatalogRefInput value);
        }

        /**
         * The {@code string} variant.
         *
         * @param value the value
         * @return the union holding it
         */
        public static PhaseDiscountInputAddOns ofString(String value) {
            return new OfString(Objects.requireNonNull(value, "value"));
        }

        /**
         * Whether this is the {@code string} variant.
         *
         * @return whether it is
         */
        public boolean isString() {
            return this instanceof OfString;
        }

        /**
         * The value of the {@code string} variant.
         *
         * @return the value
         * @throws IllegalStateException if this is another variant
         */
        public String asString() {
            if (this instanceof OfString) {
                return ((OfString) this).value;
            }
            throw new IllegalStateException("not the string variant: " + this);
        }

        /**
         * The {@code catalog_ref_input} variant.
         *
         * @param value the value
         * @return the union holding it
         */
        public static PhaseDiscountInputAddOns ofCatalogRefInput(CatalogRefInput value) {
            return new OfCatalogRefInput(Objects.requireNonNull(value, "value"));
        }

        /**
         * Whether this is the {@code catalog_ref_input} variant.
         *
         * @return whether it is
         */
        public boolean isCatalogRefInput() {
            return this instanceof OfCatalogRefInput;
        }

        /**
         * The value of the {@code catalog_ref_input} variant.
         *
         * @return the value
         * @throws IllegalStateException if this is another variant
         */
        public CatalogRefInput asCatalogRefInput() {
            if (this instanceof OfCatalogRefInput) {
                return ((OfCatalogRefInput) this).value;
            }
            throw new IllegalStateException("not the catalog_ref_input variant: " + this);
        }

        /**
         * The id: the string, or the {@code id} of the expanded object.
         *
         * @return the id, null for other values
         */
        public String id() {
            if (this instanceof OfString) {
                return ((OfString) this).value;
            }
            if (this instanceof OfCatalogRefInput) {
                return Utils.optional(((OfCatalogRefInput) this).value.id()).orElse(null);
            }
            return null;
        }

        /** The {@code string} variant. */
        public static final class OfString extends PhaseDiscountInputAddOns {
            private final String value;

            private OfString(String value) {
                this.value = value;
            }

            @Override
            @JsonValue
            public String getValue() {
                return value;
            }

            @Override
            public <R> R accept(Visitor<R> visitor) {
                return visitor.visitString(value);
            }

            @Override
            public boolean equals(Object o) {
                return o instanceof OfString && value.equals(((OfString) o).value);
            }

            @Override
            public int hashCode() {
                return value.hashCode();
            }

            @Override
            public String toString() {
                return "PhaseDiscountInputAddOns.OfString{" + value + "}";
            }
        }

        /** The {@code catalog_ref_input} variant. */
        public static final class OfCatalogRefInput extends PhaseDiscountInputAddOns {
            private final CatalogRefInput value;

            private OfCatalogRefInput(CatalogRefInput value) {
                this.value = value;
            }

            @Override
            @JsonValue
            public CatalogRefInput getValue() {
                return value;
            }

            @Override
            public <R> R accept(Visitor<R> visitor) {
                return visitor.visitCatalogRefInput(value);
            }

            @Override
            public boolean equals(Object o) {
                return o instanceof OfCatalogRefInput
                        && value.equals(((OfCatalogRefInput) o).value);
            }

            @Override
            public int hashCode() {
                return value.hashCode();
            }

            @Override
            public String toString() {
                return "PhaseDiscountInputAddOns.OfCatalogRefInput{" + value + "}";
            }
        }

        static final class Deserializer extends Utils.UnionDeserializer<PhaseDiscountInputAddOns> {
            private static final long serialVersionUID = 1L;

            Deserializer() {
                super(PhaseDiscountInputAddOns.class);
            }

            @Override
            protected PhaseDiscountInputAddOns decode(JsonNode node, DeserializationContext ctxt)
                    throws IOException {
                if (node.isObject()) {
                    return new OfCatalogRefInput(
                            read(node, ctxt, new TypeReference<CatalogRefInput>() {}));
                }
                if (node.isTextual()) {
                    return new OfString(read(node, ctxt, new TypeReference<String>() {}));
                }
                return null;
            }
        }
    }
}
