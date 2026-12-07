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
 * What a feature is. Its type, <code>value_type</code>, <code>counted_by</code>, <code>metric
 * </code> and <code>credit_unit</code> are fixed once created.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = FeatureType.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = FeatureType.Boolean.class, name = "boolean"),
    @JsonSubTypes.Type(value = FeatureType.Value.class, name = "value"),
    @JsonSubTypes.Type(value = FeatureType.Limit.class, name = "limit")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class FeatureType {

    private FeatureType() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code boolean} variant.
     *
     * @return whether it is
     */
    public final boolean isBoolean() {
        return this instanceof Boolean;
    }

    /**
     * This value as the {@code boolean} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Boolean asBoolean() {
        if (this instanceof Boolean) {
            return (Boolean) this;
        }
        throw new IllegalStateException("not the boolean variant: " + type());
    }

    /**
     * Whether this is the {@code value} variant.
     *
     * @return whether it is
     */
    public final boolean isValue() {
        return this instanceof Value;
    }

    /**
     * This value as the {@code value} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Value asValue() {
        if (this instanceof Value) {
            return (Value) this;
        }
        throw new IllegalStateException("not the value variant: " + type());
    }

    /**
     * Whether this is the {@code limit} variant.
     *
     * @return whether it is
     */
    public final boolean isLimit() {
        return this instanceof Limit;
    }

    /**
     * This value as the {@code limit} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Limit asLimit() {
        if (this instanceof Limit) {
            return (Limit) this;
        }
        throw new IllegalStateException("not the limit variant: " + type());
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
         * Visits the {@code boolean} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitBoolean(BooleanFeature value);

        /**
         * Visits the {@code value} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitValue(ValueFeature value);

        /**
         * Visits the {@code limit} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitLimit(LimitFeature value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown FeatureType variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code FeatureType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static FeatureType fromJson(String json) {
        return Utils.parse(json, FeatureType.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code boolean} variant. */
    @JsonTypeName("boolean")
    public static final class Boolean extends FeatureType {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private BooleanFeature data;

        private Boolean() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Boolean(BooleanFeature data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Boolean of(BooleanFeature data) {
            return new Boolean(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "boolean";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public BooleanFeature data() {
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
            Boolean that = (Boolean) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Boolean{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitBoolean(data);
        }
    }

    /** The {@code value} variant. */
    @JsonTypeName("value")
    public static final class Value extends FeatureType {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ValueFeature data;

        private Value() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Value(ValueFeature data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Value of(ValueFeature data) {
            return new Value(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "value";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ValueFeature data() {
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
            Value that = (Value) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Value{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitValue(data);
        }
    }

    /** The {@code limit} variant. */
    @JsonTypeName("limit")
    public static final class Limit extends FeatureType {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private LimitFeature data;

        private Limit() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Limit(LimitFeature data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Limit of(LimitFeature data) {
            return new Limit(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "limit";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LimitFeature data() {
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
            Limit that = (Limit) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Limit{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitLimit(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends FeatureType {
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
