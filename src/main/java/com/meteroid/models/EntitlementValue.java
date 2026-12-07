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
 * The value a row gives, of the feature's type. A boolean takes <code>on</code> or <code>off</code>
 * . A limit takes <code>limit</code>, <code>unlimited</code> or <code>off</code>: <code>off</code>
 * means not entitled at all, while a limit of 0 is entitled to none. A limit counted from credits
 * takes <code>on</code> or <code>off</code>: its amount is the customer's balance. A value feature
 * takes <code>number</code>, <code>text</code> (also a select's option) or <code>json</code>.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = EntitlementValue.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = EntitlementValue.On.class, name = "on"),
    @JsonSubTypes.Type(value = EntitlementValue.Off.class, name = "off"),
    @JsonSubTypes.Type(value = EntitlementValue.Limit.class, name = "limit"),
    @JsonSubTypes.Type(value = EntitlementValue.Unlimited.class, name = "unlimited"),
    @JsonSubTypes.Type(value = EntitlementValue.Number.class, name = "number"),
    @JsonSubTypes.Type(value = EntitlementValue.Text.class, name = "text"),
    @JsonSubTypes.Type(value = EntitlementValue.Json.class, name = "json")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class EntitlementValue {

    private EntitlementValue() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code on} variant.
     *
     * @return whether it is
     */
    public final boolean isOn() {
        return this instanceof On;
    }

    /**
     * This value as the {@code on} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final On asOn() {
        if (this instanceof On) {
            return (On) this;
        }
        throw new IllegalStateException("not the on variant: " + type());
    }

    /**
     * Whether this is the {@code off} variant.
     *
     * @return whether it is
     */
    public final boolean isOff() {
        return this instanceof Off;
    }

    /**
     * This value as the {@code off} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Off asOff() {
        if (this instanceof Off) {
            return (Off) this;
        }
        throw new IllegalStateException("not the off variant: " + type());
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
     * Whether this is the {@code unlimited} variant.
     *
     * @return whether it is
     */
    public final boolean isUnlimited() {
        return this instanceof Unlimited;
    }

    /**
     * This value as the {@code unlimited} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unlimited asUnlimited() {
        if (this instanceof Unlimited) {
            return (Unlimited) this;
        }
        throw new IllegalStateException("not the unlimited variant: " + type());
    }

    /**
     * Whether this is the {@code number} variant.
     *
     * @return whether it is
     */
    public final boolean isNumber() {
        return this instanceof Number;
    }

    /**
     * This value as the {@code number} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Number asNumber() {
        if (this instanceof Number) {
            return (Number) this;
        }
        throw new IllegalStateException("not the number variant: " + type());
    }

    /**
     * Whether this is the {@code text} variant.
     *
     * @return whether it is
     */
    public final boolean isText() {
        return this instanceof Text;
    }

    /**
     * This value as the {@code text} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Text asText() {
        if (this instanceof Text) {
            return (Text) this;
        }
        throw new IllegalStateException("not the text variant: " + type());
    }

    /**
     * Whether this is the {@code json} variant.
     *
     * @return whether it is
     */
    public final boolean isJson() {
        return this instanceof Json;
    }

    /**
     * This value as the {@code json} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Json asJson() {
        if (this instanceof Json) {
            return (Json) this;
        }
        throw new IllegalStateException("not the json variant: " + type());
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
         * Visits the {@code on} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOn(OnValue value);

        /**
         * Visits the {@code off} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOff(OffValue value);

        /**
         * Visits the {@code limit} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitLimit(LimitValue value);

        /**
         * Visits the {@code unlimited} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitUnlimited(UnlimitedValue value);

        /**
         * Visits the {@code number} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNumber(NumberValue value);

        /**
         * Visits the {@code text} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitText(TextValue value);

        /**
         * Visits the {@code json} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitJson(JsonValueModel value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown EntitlementValue variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code EntitlementValue}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EntitlementValue fromJson(String json) {
        return Utils.parse(json, EntitlementValue.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code on} variant. */
    @JsonTypeName("on")
    public static final class On extends EntitlementValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private OnValue data;

        private On() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public On(OnValue data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static On of(OnValue data) {
            return new On(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "on";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public OnValue data() {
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
            On that = (On) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "On{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOn(data);
        }
    }

    /** The {@code off} variant. */
    @JsonTypeName("off")
    public static final class Off extends EntitlementValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private OffValue data;

        private Off() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Off(OffValue data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Off of(OffValue data) {
            return new Off(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "off";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public OffValue data() {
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
            Off that = (Off) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Off{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOff(data);
        }
    }

    /** The {@code limit} variant. */
    @JsonTypeName("limit")
    public static final class Limit extends EntitlementValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private LimitValue data;

        private Limit() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Limit(LimitValue data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Limit of(LimitValue data) {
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
        public LimitValue data() {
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

    /** The {@code unlimited} variant. */
    @JsonTypeName("unlimited")
    public static final class Unlimited extends EntitlementValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private UnlimitedValue data;

        private Unlimited() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Unlimited(UnlimitedValue data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Unlimited of(UnlimitedValue data) {
            return new Unlimited(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "unlimited";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public UnlimitedValue data() {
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
            Unlimited that = (Unlimited) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Unlimited{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnlimited(data);
        }
    }

    /** The {@code number} variant. */
    @JsonTypeName("number")
    public static final class Number extends EntitlementValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private NumberValue data;

        private Number() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Number(NumberValue data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Number of(NumberValue data) {
            return new Number(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "number";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public NumberValue data() {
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
            Number that = (Number) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Number{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitNumber(data);
        }
    }

    /** The {@code text} variant. */
    @JsonTypeName("text")
    public static final class Text extends EntitlementValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TextValue data;

        private Text() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Text(TextValue data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Text of(TextValue data) {
            return new Text(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "text";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TextValue data() {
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
            Text that = (Text) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Text{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitText(data);
        }
    }

    /** The {@code json} variant. */
    @JsonTypeName("json")
    public static final class Json extends EntitlementValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private JsonValueModel data;

        private Json() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Json(JsonValueModel data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Json of(JsonValueModel data) {
            return new Json(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "json";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public JsonValueModel data() {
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
            Json that = (Json) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Json{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitJson(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends EntitlementValue {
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
