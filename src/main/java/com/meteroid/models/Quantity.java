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
 * How many units a charge bills, by <code>type</code>: <code>fixed</code>, a count set on the plan;
 * <code>managed</code>, a count each subscription holds and changes (seats); <code>metered</code>,
 * the usage a metric measures.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = Quantity.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Quantity.Fixed.class, name = "fixed"),
    @JsonSubTypes.Type(value = Quantity.Managed.class, name = "managed"),
    @JsonSubTypes.Type(value = Quantity.Metered.class, name = "metered")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class Quantity {

    private Quantity() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code fixed} variant.
     *
     * @return whether it is
     */
    public final boolean isFixed() {
        return this instanceof Fixed;
    }

    /**
     * This value as the {@code fixed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Fixed asFixed() {
        if (this instanceof Fixed) {
            return (Fixed) this;
        }
        throw new IllegalStateException("not the fixed variant: " + type());
    }

    /**
     * Whether this is the {@code managed} variant.
     *
     * @return whether it is
     */
    public final boolean isManaged() {
        return this instanceof Managed;
    }

    /**
     * This value as the {@code managed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Managed asManaged() {
        if (this instanceof Managed) {
            return (Managed) this;
        }
        throw new IllegalStateException("not the managed variant: " + type());
    }

    /**
     * Whether this is the {@code metered} variant.
     *
     * @return whether it is
     */
    public final boolean isMetered() {
        return this instanceof Metered;
    }

    /**
     * This value as the {@code metered} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Metered asMetered() {
        if (this instanceof Metered) {
            return (Metered) this;
        }
        throw new IllegalStateException("not the metered variant: " + type());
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
         * Visits the {@code fixed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFixed(FixedQuantity value);

        /**
         * Visits the {@code managed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitManaged(ManagedQuantityRef value);

        /**
         * Visits the {@code metered} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMetered(MeteredQuantity value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown Quantity variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code Quantity}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Quantity fromJson(String json) {
        return Utils.parse(json, Quantity.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code fixed} variant. */
    @JsonTypeName("fixed")
    public static final class Fixed extends Quantity {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private FixedQuantity data;

        private Fixed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Fixed(FixedQuantity data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Fixed of(FixedQuantity data) {
            return new Fixed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "fixed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public FixedQuantity data() {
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
            Fixed that = (Fixed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Fixed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFixed(data);
        }
    }

    /** The {@code managed} variant. */
    @JsonTypeName("managed")
    public static final class Managed extends Quantity {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ManagedQuantityRef data;

        private Managed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Managed(ManagedQuantityRef data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Managed of(ManagedQuantityRef data) {
            return new Managed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "managed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ManagedQuantityRef data() {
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
            Managed that = (Managed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Managed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitManaged(data);
        }
    }

    /** The {@code metered} variant. */
    @JsonTypeName("metered")
    public static final class Metered extends Quantity {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private MeteredQuantity data;

        private Metered() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Metered(MeteredQuantity data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Metered of(MeteredQuantity data) {
            return new Metered(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "metered";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MeteredQuantity data() {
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
            Metered that = (Metered) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Metered{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMetered(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends Quantity {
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
