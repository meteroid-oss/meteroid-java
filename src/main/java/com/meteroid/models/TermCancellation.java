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
 * When the subscription may be cancelled before its term ends: <code>anytime</code>; <code>
 * at_term_end</code> only (a lock-in); <code>with_fee</code>, earlier with an early-termination
 * fee. A lock-in or a fee is Enterprise's full contract terms.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = TermCancellation.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = TermCancellation.Anytime.class, name = "anytime"),
    @JsonSubTypes.Type(value = TermCancellation.AtTermEnd.class, name = "at_term_end"),
    @JsonSubTypes.Type(value = TermCancellation.WithFee.class, name = "with_fee")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class TermCancellation {

    private TermCancellation() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code anytime} variant.
     *
     * @return whether it is
     */
    public final boolean isAnytime() {
        return this instanceof Anytime;
    }

    /**
     * This value as the {@code anytime} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Anytime asAnytime() {
        if (this instanceof Anytime) {
            return (Anytime) this;
        }
        throw new IllegalStateException("not the anytime variant: " + type());
    }

    /**
     * Whether this is the {@code at_term_end} variant.
     *
     * @return whether it is
     */
    public final boolean isAtTermEnd() {
        return this instanceof AtTermEnd;
    }

    /**
     * This value as the {@code at_term_end} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AtTermEnd asAtTermEnd() {
        if (this instanceof AtTermEnd) {
            return (AtTermEnd) this;
        }
        throw new IllegalStateException("not the at_term_end variant: " + type());
    }

    /**
     * Whether this is the {@code with_fee} variant.
     *
     * @return whether it is
     */
    public final boolean isWithFee() {
        return this instanceof WithFee;
    }

    /**
     * This value as the {@code with_fee} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WithFee asWithFee() {
        if (this instanceof WithFee) {
            return (WithFee) this;
        }
        throw new IllegalStateException("not the with_fee variant: " + type());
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
         * Visits the {@code anytime} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAnytime(CancellableAnytime value);

        /**
         * Visits the {@code at_term_end} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAtTermEnd(CancellableAtTermEnd value);

        /**
         * Visits the {@code with_fee} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWithFee(CancellableWithFee value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown TermCancellation variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code TermCancellation}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TermCancellation fromJson(String json) {
        return Utils.parse(json, TermCancellation.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code anytime} variant. */
    @JsonTypeName("anytime")
    public static final class Anytime extends TermCancellation {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CancellableAnytime data;

        private Anytime() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Anytime(CancellableAnytime data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Anytime of(CancellableAnytime data) {
            return new Anytime(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "anytime";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CancellableAnytime data() {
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
            Anytime that = (Anytime) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Anytime{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAnytime(data);
        }
    }

    /** The {@code at_term_end} variant. */
    @JsonTypeName("at_term_end")
    public static final class AtTermEnd extends TermCancellation {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CancellableAtTermEnd data;

        private AtTermEnd() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AtTermEnd(CancellableAtTermEnd data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AtTermEnd of(CancellableAtTermEnd data) {
            return new AtTermEnd(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "at_term_end";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CancellableAtTermEnd data() {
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
            AtTermEnd that = (AtTermEnd) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AtTermEnd{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAtTermEnd(data);
        }
    }

    /** The {@code with_fee} variant. */
    @JsonTypeName("with_fee")
    public static final class WithFee extends TermCancellation {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CancellableWithFee data;

        private WithFee() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WithFee(CancellableWithFee data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WithFee of(CancellableWithFee data) {
            return new WithFee(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "with_fee";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CancellableWithFee data() {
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
            WithFee that = (WithFee) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WithFee{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWithFee(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends TermCancellation {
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
