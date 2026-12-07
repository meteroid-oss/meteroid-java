// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What an offer gives, for a window: a <code>discount</code>, promotional <code>credit</code>, an
 * <code>entitlement</code> or an <code>add_on</code>.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = OfferGrant.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = OfferGrant.Discount.class, name = "discount"),
    @JsonSubTypes.Type(value = OfferGrant.Credit.class, name = "credit"),
    @JsonSubTypes.Type(value = OfferGrant.Entitlement.class, name = "entitlement"),
    @JsonSubTypes.Type(value = OfferGrant.AddOn.class, name = "add_on")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class OfferGrant {

    private OfferGrant() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code discount} variant.
     *
     * @return whether it is
     */
    public final boolean isDiscount() {
        return this instanceof Discount;
    }

    /**
     * This value as the {@code discount} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Discount asDiscount() {
        if (this instanceof Discount) {
            return (Discount) this;
        }
        throw new IllegalStateException("not the discount variant: " + type());
    }

    /**
     * Whether this is the {@code credit} variant.
     *
     * @return whether it is
     */
    public final boolean isCredit() {
        return this instanceof Credit;
    }

    /**
     * This value as the {@code credit} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Credit asCredit() {
        if (this instanceof Credit) {
            return (Credit) this;
        }
        throw new IllegalStateException("not the credit variant: " + type());
    }

    /**
     * Whether this is the {@code entitlement} variant.
     *
     * @return whether it is
     */
    public final boolean isEntitlement() {
        return this instanceof Entitlement;
    }

    /**
     * This value as the {@code entitlement} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Entitlement asEntitlement() {
        if (this instanceof Entitlement) {
            return (Entitlement) this;
        }
        throw new IllegalStateException("not the entitlement variant: " + type());
    }

    /**
     * Whether this is the {@code add_on} variant.
     *
     * @return whether it is
     */
    public final boolean isAddOn() {
        return this instanceof AddOn;
    }

    /**
     * This value as the {@code add_on} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AddOn asAddOn() {
        if (this instanceof AddOn) {
            return (AddOn) this;
        }
        throw new IllegalStateException("not the add_on variant: " + type());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + type());
    }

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
         * Visits the {@code discount} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDiscount(OfferDiscountGrant value);

        /**
         * Visits the {@code credit} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCredit(OfferCreditGrant value);

        /**
         * Visits the {@code entitlement} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEntitlement(OfferEntitlementGrant value);

        /**
         * Visits the {@code add_on} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAddOn(OfferAddOnGrant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown OfferGrant variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code OfferGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferGrant fromJson(String json) {
        return Utils.parse(json, OfferGrant.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code discount} variant. */
    @JsonTypeName("discount")
    public static final class Discount extends OfferGrant {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private OfferDiscountGrant data;

        private Discount() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Discount(OfferDiscountGrant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Discount of(OfferDiscountGrant data) {
            return new Discount(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "discount";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public OfferDiscountGrant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Discount that = (Discount) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Discount{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDiscount(data);
        }
    }

    /** The {@code credit} variant. */
    @JsonTypeName("credit")
    public static final class Credit extends OfferGrant {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private OfferCreditGrant data;

        private Credit() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Credit(OfferCreditGrant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Credit of(OfferCreditGrant data) {
            return new Credit(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "credit";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public OfferCreditGrant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Credit that = (Credit) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Credit{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCredit(data);
        }
    }

    /** The {@code entitlement} variant. */
    @JsonTypeName("entitlement")
    public static final class Entitlement extends OfferGrant {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private OfferEntitlementGrant data;

        private Entitlement() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Entitlement(OfferEntitlementGrant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Entitlement of(OfferEntitlementGrant data) {
            return new Entitlement(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "entitlement";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public OfferEntitlementGrant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Entitlement that = (Entitlement) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Entitlement{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEntitlement(data);
        }
    }

    /** The {@code add_on} variant. */
    @JsonTypeName("add_on")
    public static final class AddOn extends OfferGrant {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private OfferAddOnGrant data;

        private AddOn() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AddOn(OfferAddOnGrant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AddOn of(OfferAddOnGrant data) {
            return new AddOn(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "add_on";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public OfferAddOnGrant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AddOn that = (AddOn) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AddOn{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAddOn(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends OfferGrant {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
