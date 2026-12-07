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
 * Whose subscriptions bill the metric's events. <code>customer</code>: the customer's own. <code>
 * resource_type</code>: the subscriptions of the resource whose key the event carries (<code>
 * property</code>, else the type's keys, canonical first); an event naming no subscribed resource
 * goes to the customer's own.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = AttributedTo.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = AttributedTo.Customer.class, name = "customer"),
    @JsonSubTypes.Type(value = AttributedTo.ResourceType.class, name = "resource_type")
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
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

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
        throw new IllegalStateException("not the customer variant: " + type());
    }

    /**
     * Whether this is the {@code resource_type} variant.
     *
     * @return whether it is
     */
    public final boolean isResourceType() {
        return this instanceof ResourceType;
    }

    /**
     * This value as the {@code resource_type} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ResourceType asResourceType() {
        if (this instanceof ResourceType) {
            return (ResourceType) this;
        }
        throw new IllegalStateException("not the resource_type variant: " + type());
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
         * Visits the {@code customer} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustomer(CustomerAttribution value);

        /**
         * Visits the {@code resource_type} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitResourceType(ResourceTypeAttribution value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown AttributedTo variant: " + value.type());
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
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CustomerAttribution data;

        private Customer() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Customer(CustomerAttribution data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Customer of(CustomerAttribution data) {
            return new Customer(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "customer";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CustomerAttribution data() {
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

    /** The {@code resource_type} variant. */
    @JsonTypeName("resource_type")
    public static final class ResourceType extends AttributedTo {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ResourceTypeAttribution data;

        private ResourceType() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ResourceType(ResourceTypeAttribution data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ResourceType of(ResourceTypeAttribution data) {
            return new ResourceType(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "resource_type";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ResourceTypeAttribution data() {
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
            ResourceType that = (ResourceType) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ResourceType{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitResourceType(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends AttributedTo {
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
