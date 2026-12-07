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
 * What to ask for: a feature, a plan, an add-on or a product.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = CreateFeatureRequestItem.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = CreateFeatureRequestItem.Feature.class, name = "feature"),
    @JsonSubTypes.Type(value = CreateFeatureRequestItem.Plan.class, name = "plan"),
    @JsonSubTypes.Type(value = CreateFeatureRequestItem.AddOn.class, name = "add_on"),
    @JsonSubTypes.Type(value = CreateFeatureRequestItem.Product.class, name = "product")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class CreateFeatureRequestItem {

    private CreateFeatureRequestItem() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code feature} variant.
     *
     * @return whether it is
     */
    public final boolean isFeature() {
        return this instanceof Feature;
    }

    /**
     * This value as the {@code feature} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Feature asFeature() {
        if (this instanceof Feature) {
            return (Feature) this;
        }
        throw new IllegalStateException("not the feature variant: " + type());
    }

    /**
     * Whether this is the {@code plan} variant.
     *
     * @return whether it is
     */
    public final boolean isPlan() {
        return this instanceof Plan;
    }

    /**
     * This value as the {@code plan} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Plan asPlan() {
        if (this instanceof Plan) {
            return (Plan) this;
        }
        throw new IllegalStateException("not the plan variant: " + type());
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
     * Whether this is the {@code product} variant.
     *
     * @return whether it is
     */
    public final boolean isProduct() {
        return this instanceof Product;
    }

    /**
     * This value as the {@code product} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Product asProduct() {
        if (this instanceof Product) {
            return (Product) this;
        }
        throw new IllegalStateException("not the product variant: " + type());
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
         * Visits the {@code feature} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFeature(RequestFeature value);

        /**
         * Visits the {@code plan} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPlan(RequestPlan value);

        /**
         * Visits the {@code add_on} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAddOn(RequestAddOn value);

        /**
         * Visits the {@code product} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitProduct(RequestProduct value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown CreateFeatureRequestItem variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code CreateFeatureRequestItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateFeatureRequestItem fromJson(String json) {
        return Utils.parse(json, CreateFeatureRequestItem.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code feature} variant. */
    @JsonTypeName("feature")
    public static final class Feature extends CreateFeatureRequestItem {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RequestFeature data;

        private Feature() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Feature(RequestFeature data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Feature of(RequestFeature data) {
            return new Feature(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "feature";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestFeature data() {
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
            Feature that = (Feature) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Feature{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFeature(data);
        }
    }

    /** The {@code plan} variant. */
    @JsonTypeName("plan")
    public static final class Plan extends CreateFeatureRequestItem {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RequestPlan data;

        private Plan() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Plan(RequestPlan data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Plan of(RequestPlan data) {
            return new Plan(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "plan";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestPlan data() {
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
            Plan that = (Plan) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Plan{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPlan(data);
        }
    }

    /** The {@code add_on} variant. */
    @JsonTypeName("add_on")
    public static final class AddOn extends CreateFeatureRequestItem {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RequestAddOn data;

        private AddOn() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AddOn(RequestAddOn data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AddOn of(RequestAddOn data) {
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
        public RequestAddOn data() {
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

    /** The {@code product} variant. */
    @JsonTypeName("product")
    public static final class Product extends CreateFeatureRequestItem {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RequestProduct data;

        private Product() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Product(RequestProduct data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Product of(RequestProduct data) {
            return new Product(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "product";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RequestProduct data() {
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
            Product that = (Product) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Product{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitProduct(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends CreateFeatureRequestItem {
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
