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
 * When the usage counted against a limit starts again from zero.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = Reset.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Reset.BillingCycle.class, name = "billing_cycle"),
    @JsonSubTypes.Type(value = Reset.Never.class, name = "never"),
    @JsonSubTypes.Type(value = Reset.Calendar.class, name = "calendar"),
    @JsonSubTypes.Type(value = Reset.FixedWindow.class, name = "fixed_window"),
    @JsonSubTypes.Type(value = Reset.SlidingWindow.class, name = "sliding_window")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class Reset {

    private Reset() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code billing_cycle} variant.
     *
     * @return whether it is
     */
    public final boolean isBillingCycle() {
        return this instanceof BillingCycle;
    }

    /**
     * This value as the {@code billing_cycle} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final BillingCycle asBillingCycle() {
        if (this instanceof BillingCycle) {
            return (BillingCycle) this;
        }
        throw new IllegalStateException("not the billing_cycle variant: " + type());
    }

    /**
     * Whether this is the {@code never} variant.
     *
     * @return whether it is
     */
    public final boolean isNever() {
        return this instanceof Never;
    }

    /**
     * This value as the {@code never} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Never asNever() {
        if (this instanceof Never) {
            return (Never) this;
        }
        throw new IllegalStateException("not the never variant: " + type());
    }

    /**
     * Whether this is the {@code calendar} variant.
     *
     * @return whether it is
     */
    public final boolean isCalendar() {
        return this instanceof Calendar;
    }

    /**
     * This value as the {@code calendar} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Calendar asCalendar() {
        if (this instanceof Calendar) {
            return (Calendar) this;
        }
        throw new IllegalStateException("not the calendar variant: " + type());
    }

    /**
     * Whether this is the {@code fixed_window} variant.
     *
     * @return whether it is
     */
    public final boolean isFixedWindow() {
        return this instanceof FixedWindow;
    }

    /**
     * This value as the {@code fixed_window} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final FixedWindow asFixedWindow() {
        if (this instanceof FixedWindow) {
            return (FixedWindow) this;
        }
        throw new IllegalStateException("not the fixed_window variant: " + type());
    }

    /**
     * Whether this is the {@code sliding_window} variant.
     *
     * @return whether it is
     */
    public final boolean isSlidingWindow() {
        return this instanceof SlidingWindow;
    }

    /**
     * This value as the {@code sliding_window} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SlidingWindow asSlidingWindow() {
        if (this instanceof SlidingWindow) {
            return (SlidingWindow) this;
        }
        throw new IllegalStateException("not the sliding_window variant: " + type());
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
         * Visits the {@code billing_cycle} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitBillingCycle(BillingCycleReset value);

        /**
         * Visits the {@code never} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNever(NeverReset value);

        /**
         * Visits the {@code calendar} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCalendar(CalendarReset value);

        /**
         * Visits the {@code fixed_window} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFixedWindow(FixedWindowReset value);

        /**
         * Visits the {@code sliding_window} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSlidingWindow(SlidingWindowReset value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown Reset variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code Reset}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Reset fromJson(String json) {
        return Utils.parse(json, Reset.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code billing_cycle} variant. */
    @JsonTypeName("billing_cycle")
    public static final class BillingCycle extends Reset {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private BillingCycleReset data;

        private BillingCycle() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public BillingCycle(BillingCycleReset data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static BillingCycle of(BillingCycleReset data) {
            return new BillingCycle(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "billing_cycle";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public BillingCycleReset data() {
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
            BillingCycle that = (BillingCycle) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "BillingCycle{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitBillingCycle(data);
        }
    }

    /** The {@code never} variant. */
    @JsonTypeName("never")
    public static final class Never extends Reset {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private NeverReset data;

        private Never() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Never(NeverReset data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Never of(NeverReset data) {
            return new Never(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "never";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public NeverReset data() {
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
            Never that = (Never) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Never{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitNever(data);
        }
    }

    /** The {@code calendar} variant. */
    @JsonTypeName("calendar")
    public static final class Calendar extends Reset {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CalendarReset data;

        private Calendar() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Calendar(CalendarReset data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Calendar of(CalendarReset data) {
            return new Calendar(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "calendar";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CalendarReset data() {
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
            Calendar that = (Calendar) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Calendar{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCalendar(data);
        }
    }

    /** The {@code fixed_window} variant. */
    @JsonTypeName("fixed_window")
    public static final class FixedWindow extends Reset {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private FixedWindowReset data;

        private FixedWindow() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public FixedWindow(FixedWindowReset data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static FixedWindow of(FixedWindowReset data) {
            return new FixedWindow(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "fixed_window";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public FixedWindowReset data() {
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
            FixedWindow that = (FixedWindow) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "FixedWindow{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFixedWindow(data);
        }
    }

    /** The {@code sliding_window} variant. */
    @JsonTypeName("sliding_window")
    public static final class SlidingWindow extends Reset {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SlidingWindowReset data;

        private SlidingWindow() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SlidingWindow(SlidingWindowReset data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SlidingWindow of(SlidingWindowReset data) {
            return new SlidingWindow(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "sliding_window";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SlidingWindowReset data() {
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
            SlidingWindow that = (SlidingWindow) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SlidingWindow{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSlidingWindow(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends Reset {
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
