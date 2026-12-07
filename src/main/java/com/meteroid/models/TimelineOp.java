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
 * One edit of a batch, applied in order; the first refused refuses the batch.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = TimelineOp.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = TimelineOp.SetPhases.class, name = "set_phases"),
    @JsonSubTypes.Type(value = TimelineOp.AddAddOn.class, name = "add_add_on"),
    @JsonSubTypes.Type(value = TimelineOp.AddDiscount.class, name = "add_discount"),
    @JsonSubTypes.Type(value = TimelineOp.Remove.class, name = "remove"),
    @JsonSubTypes.Type(value = TimelineOp.SetTerm.class, name = "set_term")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class TimelineOp {

    private TimelineOp() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code set_phases} variant.
     *
     * @return whether it is
     */
    public final boolean isSetPhases() {
        return this instanceof SetPhases;
    }

    /**
     * This value as the {@code set_phases} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SetPhases asSetPhases() {
        if (this instanceof SetPhases) {
            return (SetPhases) this;
        }
        throw new IllegalStateException("not the set_phases variant: " + type());
    }

    /**
     * Whether this is the {@code add_add_on} variant.
     *
     * @return whether it is
     */
    public final boolean isAddAddOn() {
        return this instanceof AddAddOn;
    }

    /**
     * This value as the {@code add_add_on} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AddAddOn asAddAddOn() {
        if (this instanceof AddAddOn) {
            return (AddAddOn) this;
        }
        throw new IllegalStateException("not the add_add_on variant: " + type());
    }

    /**
     * Whether this is the {@code add_discount} variant.
     *
     * @return whether it is
     */
    public final boolean isAddDiscount() {
        return this instanceof AddDiscount;
    }

    /**
     * This value as the {@code add_discount} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AddDiscount asAddDiscount() {
        if (this instanceof AddDiscount) {
            return (AddDiscount) this;
        }
        throw new IllegalStateException("not the add_discount variant: " + type());
    }

    /**
     * Whether this is the {@code remove} variant.
     *
     * @return whether it is
     */
    public final boolean isRemove() {
        return this instanceof Remove;
    }

    /**
     * This value as the {@code remove} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Remove asRemove() {
        if (this instanceof Remove) {
            return (Remove) this;
        }
        throw new IllegalStateException("not the remove variant: " + type());
    }

    /**
     * Whether this is the {@code set_term} variant.
     *
     * @return whether it is
     */
    public final boolean isSetTerm() {
        return this instanceof SetTerm;
    }

    /**
     * This value as the {@code set_term} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SetTerm asSetTerm() {
        if (this instanceof SetTerm) {
            return (SetTerm) this;
        }
        throw new IllegalStateException("not the set_term variant: " + type());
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
         * Visits the {@code set_phases} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSetPhases(TimelineOpSetPhasesVariant value);

        /**
         * Visits the {@code add_add_on} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAddAddOn(TimelineOpAddAddOnVariant value);

        /**
         * Visits the {@code add_discount} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAddDiscount(TimelineOpAddDiscountVariant value);

        /**
         * Visits the {@code remove} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRemove(TimelineOpRemoveVariant value);

        /**
         * Visits the {@code set_term} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSetTerm(TimelineOpSetTermVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown TimelineOp variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code TimelineOp}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TimelineOp fromJson(String json) {
        return Utils.parse(json, TimelineOp.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code set_phases} variant. */
    @JsonTypeName("set_phases")
    public static final class SetPhases extends TimelineOp {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TimelineOpSetPhasesVariant data;

        private SetPhases() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SetPhases(TimelineOpSetPhasesVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SetPhases of(TimelineOpSetPhasesVariant data) {
            return new SetPhases(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "set_phases";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TimelineOpSetPhasesVariant data() {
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
            SetPhases that = (SetPhases) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SetPhases{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSetPhases(data);
        }
    }

    /** The {@code add_add_on} variant. */
    @JsonTypeName("add_add_on")
    public static final class AddAddOn extends TimelineOp {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TimelineOpAddAddOnVariant data;

        private AddAddOn() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AddAddOn(TimelineOpAddAddOnVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AddAddOn of(TimelineOpAddAddOnVariant data) {
            return new AddAddOn(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "add_add_on";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TimelineOpAddAddOnVariant data() {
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
            AddAddOn that = (AddAddOn) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AddAddOn{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAddAddOn(data);
        }
    }

    /** The {@code add_discount} variant. */
    @JsonTypeName("add_discount")
    public static final class AddDiscount extends TimelineOp {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TimelineOpAddDiscountVariant data;

        private AddDiscount() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AddDiscount(TimelineOpAddDiscountVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AddDiscount of(TimelineOpAddDiscountVariant data) {
            return new AddDiscount(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "add_discount";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TimelineOpAddDiscountVariant data() {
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
            AddDiscount that = (AddDiscount) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AddDiscount{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAddDiscount(data);
        }
    }

    /** The {@code remove} variant. */
    @JsonTypeName("remove")
    public static final class Remove extends TimelineOp {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TimelineOpRemoveVariant data;

        private Remove() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Remove(TimelineOpRemoveVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Remove of(TimelineOpRemoveVariant data) {
            return new Remove(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "remove";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TimelineOpRemoveVariant data() {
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
            Remove that = (Remove) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Remove{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRemove(data);
        }
    }

    /** The {@code set_term} variant. */
    @JsonTypeName("set_term")
    public static final class SetTerm extends TimelineOp {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private TimelineOpSetTermVariant data;

        private SetTerm() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SetTerm(TimelineOpSetTermVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SetTerm of(TimelineOpSetTermVariant data) {
            return new SetTerm(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "set_term";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TimelineOpSetTermVariant data() {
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
            SetTerm that = (SetTerm) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SetTerm{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSetTerm(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends TimelineOp {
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
