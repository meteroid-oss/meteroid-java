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
 * A retention offer. Its kind names what it gives: <code>coupon</code> takes <code>coupon</code>,
 * <code>plan_change</code> takes <code>plan</code> and optionally <code>option</code>, <code>
 * catalog_offer</code> takes <code>offer</code>, <code>contact</code> none of them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateRetentionOffer {
    @JsonProperty("coupon")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> coupon = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("kind")
    private RetentionOfferKindInput kind;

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
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateRetentionOffer() {}

    private CreateRetentionOffer(Builder builder) {
        this.coupon = builder.coupon;
        this.description = builder.description;
        this.kind = builder.kind;
        this.offer = builder.offer;
        this.option = builder.option;
        this.plan = builder.plan;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateRetentionOffer}.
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
        builder.kind = kind;
        builder.offer = offer;
        builder.option = option;
        builder.plan = plan;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A discount coupon, live, by its id or its code.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> coupon() {
        return coupon.asOptional();
    }

    /**
     * 1,000 characters at most; empty when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public RetentionOfferKindInput kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * An offer of the catalog, live, by its id or its code.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> offer() {
        return offer.asOptional();
    }

    /**
     * An option of the plan shown and sold, by alias.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> option() {
        return option.asOptional();
    }

    /**
     * A plan with a published version, by its id or its code.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> plan() {
        return plan.asOptional();
    }

    /**
     * 1 to 120 characters.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        CreateRetentionOffer that = (CreateRetentionOffer) o;
        return Objects.equals(coupon, that.coupon)
                && Objects.equals(description, that.description)
                && Objects.equals(kind, that.kind)
                && Objects.equals(offer, that.offer)
                && Objects.equals(option, that.option)
                && Objects.equals(plan, that.plan)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                coupon, description, kind, offer, option, plan, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateRetentionOffer{"
                + "coupon="
                + coupon
                + ", description="
                + description
                + ", kind="
                + kind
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

    /** Builds {@link CreateRetentionOffer}. */
    public static final class Builder {
        private JsonField<String> coupon = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private RetentionOfferKindInput kind;
        private JsonField<String> offer = JsonField.missing();
        private JsonField<String> option = JsonField.missing();
        private JsonField<String> plan = JsonField.missing();
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A discount coupon, live, by its id or its code.
         *
         * @param coupon the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder coupon(String coupon) {
            this.coupon = JsonField.ofNullable(coupon);
            return this;
        }

        /**
         * 1,000 characters at most; empty when left out.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(RetentionOfferKindInput kind) {
            this.kind = kind;
            return this;
        }

        /**
         * An offer of the catalog, live, by its id or its code.
         *
         * @param offer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offer(String offer) {
            this.offer = JsonField.ofNullable(offer);
            return this;
        }

        /**
         * An option of the plan shown and sold, by alias.
         *
         * @param option the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder option(String option) {
            this.option = JsonField.ofNullable(option);
            return this;
        }

        /**
         * A plan with a published version, by its id or its code.
         *
         * @param plan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plan(String plan) {
            this.plan = JsonField.ofNullable(plan);
            return this;
        }

        /**
         * 1 to 120 characters.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code CreateRetentionOffer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateRetentionOffer build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(title, "title");
            return new CreateRetentionOffer(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateRetentionOffer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateRetentionOffer fromJson(String json) {
        return Utils.parse(json, CreateRetentionOffer.class);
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
