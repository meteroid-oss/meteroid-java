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
 * A merge patch of a retention offer: a field left out is unchanged, <code>null</code> clears it (
 * <code>description</code>, <code>option</code>). Its kind is fixed: a field of another kind is
 * refused.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateRetentionOffer {
    @JsonProperty("coupon")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> coupon = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> offer = JsonField.missing();

    @JsonProperty("option")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> option = JsonField.missing();

    @JsonProperty("plan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> plan = JsonField.missing();

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateRetentionOffer() {}

    private UpdateRetentionOffer(Builder builder) {
        this.coupon = builder.coupon;
        this.description = builder.description;
        this.offer = builder.offer;
        this.option = builder.option;
        this.plan = builder.plan;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateRetentionOffer}.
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
        builder.coupon = coupon;
        builder.description = description;
        builder.offer = offer;
        builder.option = option;
        builder.plan = plan;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code coupon} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> coupon() {
        return coupon.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code offer} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> offer() {
        return offer.asOptional();
    }

    /**
     * The {@code option} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> option() {
        return option.asOptional();
    }

    /**
     * The {@code plan} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> plan() {
        return plan.asOptional();
    }

    /**
     * The {@code title} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> title() {
        return title.asOptional();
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
        UpdateRetentionOffer that = (UpdateRetentionOffer) o;
        return Objects.equals(coupon, that.coupon)
                && Objects.equals(description, that.description)
                && Objects.equals(offer, that.offer)
                && Objects.equals(option, that.option)
                && Objects.equals(plan, that.plan)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coupon, description, offer, option, plan, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateRetentionOffer{"
                + "coupon="
                + coupon
                + ", description="
                + description
                + ", offer="
                + offer
                + ", option="
                + option
                + ", plan="
                + plan
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateRetentionOffer}. */
    public static final class Builder {
        private JsonField<String> coupon = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> offer = JsonField.missing();
        private JsonField<String> option = JsonField.missing();
        private JsonField<String> plan = JsonField.missing();
        private JsonField<String> title = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code coupon} property.
         *
         * @param coupon the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder coupon(String coupon) {
            this.coupon = JsonField.ofNullable(coupon);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code offer} property.
         *
         * @param offer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offer(String offer) {
            this.offer = JsonField.ofNullable(offer);
            return this;
        }

        /**
         * The {@code option} property.
         *
         * @param option the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder option(String option) {
            this.option = JsonField.ofNullable(option);
            return this;
        }

        /**
         * The {@code plan} property.
         *
         * @param plan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plan(String plan) {
            this.plan = JsonField.ofNullable(plan);
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder title(String title) {
            this.title = JsonField.ofNullable(title);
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
         * The {@code UpdateRetentionOffer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateRetentionOffer build() {
            return new UpdateRetentionOffer(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateRetentionOffer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateRetentionOffer fromJson(String json) {
        return Utils.parse(json, UpdateRetentionOffer.class);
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
