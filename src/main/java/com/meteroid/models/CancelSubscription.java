// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.meteroid.internal.JsonField;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A cancellation of the subscription.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CancelSubscription {
    @JsonProperty("end_term_early")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EndTermEarly> endTermEarly = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("when")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<When> when = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CancelSubscription() {}

    private CancelSubscription(Builder builder) {
        this.endTermEarly = builder.endTermEarly;
        this.reason = builder.reason;
        this.when = builder.when;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CancelSubscription}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.endTermEarly = endTermEarly;
        builder.reason = reason;
        builder.when = when;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Ends the contract term early: a cancellation dated before the first day its term lets the
     * subscription end, which a lock-in (<code>at_term_end</code>) refuses without it (<code>409
     * </code>). Recorded with its reason on the subscription's activity. Refused when the term lets
     * the subscription end then (<code>422</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<EndTermEarly> endTermEarly() {
        return endTermEarly.asOptional();
    }

    /**
     * Why it is cancelled, kept with the cancellation; blank reads as none (<code>end_term_early
     * </code>'s reason then).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * Required: <code>immediate</code>, <code>period_end</code> or <code>date</code> (today or
     * later, not after the subscription's own end).
     *
     * @return the value, empty when unset or null
     */
    public Optional<When> when() {
        return when.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CancelSubscription that = (CancelSubscription) o;
        return Objects.equals(endTermEarly, that.endTermEarly)
                && Objects.equals(reason, that.reason)
                && Objects.equals(when, that.when)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endTermEarly, reason, when, additionalProperties);
    }

    @Override
    public String toString() {
        return "CancelSubscription{"
                + "endTermEarly="
                + endTermEarly
                + ", reason="
                + reason
                + ", when="
                + when
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CancelSubscription}. */
    public static final class Builder {
        private JsonField<EndTermEarly> endTermEarly = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<When> when = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Ends the contract term early: a cancellation dated before the first day its term lets the
         * subscription end, which a lock-in (<code>at_term_end</code>) refuses without it (<code>
         * 409</code>). Recorded with its reason on the subscription's activity. Refused when the
         * term lets the subscription end then (<code>422</code>).
         *
         * @param endTermEarly the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endTermEarly(EndTermEarly endTermEarly) {
            this.endTermEarly = JsonField.ofNullable(endTermEarly);
            return this;
        }

        /**
         * Why it is cancelled, kept with the cancellation; blank reads as none (<code>
         * end_term_early</code>'s reason then).
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * Required: <code>immediate</code>, <code>period_end</code> or <code>date</code> (today or
         * later, not after the subscription's own end).
         *
         * @param when the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder when(When when) {
            this.when = JsonField.ofNullable(when);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code CancelSubscription}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CancelSubscription build() {
            return new CancelSubscription(this);
        }
    }

    /**
     * Parse {@code json} as {@code CancelSubscription}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CancelSubscription fromJson(String json) {
        return Utils.parse(json, CancelSubscription.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
