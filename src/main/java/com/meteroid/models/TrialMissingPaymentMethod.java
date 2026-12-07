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
 * What a converting trial's end does if the subscription is charged automatically and has no
 * payment method then: <code>await_payment</code>, <code>cancel</code>, <code>switch</code> or
 * <code>convert</code>. A subscription paid by invoice converts and is invoiced on its terms.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = TrialMissingPaymentMethod.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(
            value = TrialMissingPaymentMethod.AwaitPayment.class,
            name = "await_payment"),
    @JsonSubTypes.Type(value = TrialMissingPaymentMethod.Cancel.class, name = "cancel"),
    @JsonSubTypes.Type(value = TrialMissingPaymentMethod.Switch.class, name = "switch"),
    @JsonSubTypes.Type(value = TrialMissingPaymentMethod.Convert.class, name = "convert")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class TrialMissingPaymentMethod {

    private TrialMissingPaymentMethod() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code await_payment} variant.
     *
     * @return whether it is
     */
    public final boolean isAwaitPayment() {
        return this instanceof AwaitPayment;
    }

    /**
     * This value as the {@code await_payment} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AwaitPayment asAwaitPayment() {
        if (this instanceof AwaitPayment) {
            return (AwaitPayment) this;
        }
        throw new IllegalStateException("not the await_payment variant: " + type());
    }

    /**
     * Whether this is the {@code cancel} variant.
     *
     * @return whether it is
     */
    public final boolean isCancel() {
        return this instanceof Cancel;
    }

    /**
     * This value as the {@code cancel} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Cancel asCancel() {
        if (this instanceof Cancel) {
            return (Cancel) this;
        }
        throw new IllegalStateException("not the cancel variant: " + type());
    }

    /**
     * Whether this is the {@code switch} variant.
     *
     * @return whether it is
     */
    public final boolean isSwitch() {
        return this instanceof Switch;
    }

    /**
     * This value as the {@code switch} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Switch asSwitch() {
        if (this instanceof Switch) {
            return (Switch) this;
        }
        throw new IllegalStateException("not the switch variant: " + type());
    }

    /**
     * Whether this is the {@code convert} variant.
     *
     * @return whether it is
     */
    public final boolean isConvert() {
        return this instanceof Convert;
    }

    /**
     * This value as the {@code convert} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Convert asConvert() {
        if (this instanceof Convert) {
            return (Convert) this;
        }
        throw new IllegalStateException("not the convert variant: " + type());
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
         * Visits the {@code await_payment} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAwaitPayment(com.meteroid.models.AwaitPayment value);

        /**
         * Visits the {@code cancel} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCancel(CancelWithoutPaymentMethod value);

        /**
         * Visits the {@code switch} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSwitch(SwitchWithoutPaymentMethod value);

        /**
         * Visits the {@code convert} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitConvert(ConvertWithoutPaymentMethod value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown TrialMissingPaymentMethod variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code TrialMissingPaymentMethod}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TrialMissingPaymentMethod fromJson(String json) {
        return Utils.parse(json, TrialMissingPaymentMethod.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code await_payment} variant. */
    @JsonTypeName("await_payment")
    public static final class AwaitPayment extends TrialMissingPaymentMethod {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private com.meteroid.models.AwaitPayment data;

        private AwaitPayment() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AwaitPayment(com.meteroid.models.AwaitPayment data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AwaitPayment of(com.meteroid.models.AwaitPayment data) {
            return new AwaitPayment(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "await_payment";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public com.meteroid.models.AwaitPayment data() {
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
            AwaitPayment that = (AwaitPayment) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AwaitPayment{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAwaitPayment(data);
        }
    }

    /** The {@code cancel} variant. */
    @JsonTypeName("cancel")
    public static final class Cancel extends TrialMissingPaymentMethod {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CancelWithoutPaymentMethod data;

        private Cancel() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Cancel(CancelWithoutPaymentMethod data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Cancel of(CancelWithoutPaymentMethod data) {
            return new Cancel(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "cancel";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CancelWithoutPaymentMethod data() {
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
            Cancel that = (Cancel) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Cancel{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCancel(data);
        }
    }

    /** The {@code switch} variant. */
    @JsonTypeName("switch")
    public static final class Switch extends TrialMissingPaymentMethod {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SwitchWithoutPaymentMethod data;

        private Switch() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Switch(SwitchWithoutPaymentMethod data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Switch of(SwitchWithoutPaymentMethod data) {
            return new Switch(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "switch";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SwitchWithoutPaymentMethod data() {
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
            Switch that = (Switch) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Switch{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSwitch(data);
        }
    }

    /** The {@code convert} variant. */
    @JsonTypeName("convert")
    public static final class Convert extends TrialMissingPaymentMethod {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ConvertWithoutPaymentMethod data;

        private Convert() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Convert(ConvertWithoutPaymentMethod data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Convert of(ConvertWithoutPaymentMethod data) {
            return new Convert(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "convert";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ConvertWithoutPaymentMethod data() {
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
            Convert that = (Convert) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Convert{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitConvert(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends TrialMissingPaymentMethod {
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
