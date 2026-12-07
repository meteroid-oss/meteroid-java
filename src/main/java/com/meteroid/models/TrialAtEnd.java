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
 * What a trial's end does: <code>convert</code> billing starts; <code>decide</code> nothing is
 * billed until the trial is ended, extended or cancelled; <code>cancel</code> the subscription
 * ends; <code>switch</code> it moves to a plan.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = TrialAtEnd.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = TrialAtEnd.Convert.class, name = "convert"),
    @JsonSubTypes.Type(value = TrialAtEnd.Decide.class, name = "decide"),
    @JsonSubTypes.Type(value = TrialAtEnd.Cancel.class, name = "cancel"),
    @JsonSubTypes.Type(value = TrialAtEnd.Switch.class, name = "switch")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class TrialAtEnd {

    private TrialAtEnd() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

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
     * Whether this is the {@code decide} variant.
     *
     * @return whether it is
     */
    public final boolean isDecide() {
        return this instanceof Decide;
    }

    /**
     * This value as the {@code decide} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Decide asDecide() {
        if (this instanceof Decide) {
            return (Decide) this;
        }
        throw new IllegalStateException("not the decide variant: " + type());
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
         * Visits the {@code convert} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitConvert(TrialConverts value);

        /**
         * Visits the {@code decide} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDecide(TrialAwaitsDecision value);

        /**
         * Visits the {@code cancel} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCancel(TrialCancels value);

        /**
         * Visits the {@code switch} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSwitch(TrialSwitches value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown TrialAtEnd variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code TrialAtEnd}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TrialAtEnd fromJson(String json) {
        return Utils.parse(json, TrialAtEnd.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code convert} variant. */
    @JsonTypeName("convert")
    public static final class Convert extends TrialAtEnd {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TrialConverts data;

        private Convert() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Convert(TrialConverts data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Convert of(TrialConverts data) {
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
        public TrialConverts data() {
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

    /** The {@code decide} variant. */
    @JsonTypeName("decide")
    public static final class Decide extends TrialAtEnd {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TrialAwaitsDecision data;

        private Decide() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Decide(TrialAwaitsDecision data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Decide of(TrialAwaitsDecision data) {
            return new Decide(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "decide";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TrialAwaitsDecision data() {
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
            Decide that = (Decide) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Decide{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDecide(data);
        }
    }

    /** The {@code cancel} variant. */
    @JsonTypeName("cancel")
    public static final class Cancel extends TrialAtEnd {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TrialCancels data;

        private Cancel() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Cancel(TrialCancels data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Cancel of(TrialCancels data) {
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
        public TrialCancels data() {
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
    public static final class Switch extends TrialAtEnd {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TrialSwitches data;

        private Switch() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Switch(TrialSwitches data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Switch of(TrialSwitches data) {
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
        public TrialSwitches data() {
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

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends TrialAtEnd {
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
