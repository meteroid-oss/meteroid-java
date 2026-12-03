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
 * <code>customer</code>: the customer's own subscriptions bill every event. <code>type</code>: the
 * subscriptions of the resource whose key the event carries (<code>property</code>, else the type's
 * keys, canonical first) bill it; events naming no subscribed resource go to the customer's own
 * subscriptions.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = AttributedTo.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = AttributedTo.Customer.class, name = "customer"),
    @JsonSubTypes.Type(value = AttributedTo.Type.class, name = "type")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class AttributedTo {

    private AttributedTo() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code customer} variant.
     *
     * @return whether it is
     */
    public final boolean isCustomer() {
        return this instanceof Customer;
    }

    /**
     * This value as the {@code customer} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Customer asCustomer() {
        if (this instanceof Customer) {
            return (Customer) this;
        }
        throw new IllegalStateException("not the customer variant: " + kind());
    }

    /**
     * Whether this is the {@code type} variant.
     *
     * @return whether it is
     */
    public final boolean isType() {
        return this instanceof Type;
    }

    /**
     * This value as the {@code type} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Type asType() {
        if (this instanceof Type) {
            return (Type) this;
        }
        throw new IllegalStateException("not the type variant: " + kind());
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
        throw new IllegalStateException("not a known variant: " + kind());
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
         * Visits the {@code customer} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustomer(AttributedToCustomerVariant value);

        /**
         * Visits the {@code type} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitType(AttributedToTypeVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown AttributedTo variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code AttributedTo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AttributedTo fromJson(String json) {
        return Utils.parse(json, AttributedTo.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code customer} variant. */
    @JsonTypeName("customer")
    public static final class Customer extends AttributedTo {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private AttributedToCustomerVariant data;

        private Customer() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Customer(AttributedToCustomerVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Customer of(AttributedToCustomerVariant data) {
            return new Customer(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "customer";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AttributedToCustomerVariant data() {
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
            Customer that = (Customer) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Customer{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCustomer(data);
        }
    }

    /** The {@code type} variant. */
    @JsonTypeName("type")
    public static final class Type extends AttributedTo {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private AttributedToTypeVariant data;

        private Type() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Type(AttributedToTypeVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Type of(AttributedToTypeVariant data) {
            return new Type(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "type";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AttributedToTypeVariant data() {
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
            Type that = (Type) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Type{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitType(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends AttributedTo {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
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
