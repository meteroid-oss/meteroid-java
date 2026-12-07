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
 * A merge patch of the live fields; versions are written through the draft, the status by <code>
 * …/archive</code> and <code>…/unarchive</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdatePlan {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("listing")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ListingPatch> listing = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlanOfferInput> offer = JsonField.missing();

    @JsonProperty("sold_for")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> soldFor = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdatePlan() {}

    private UpdatePlan(Builder builder) {
        this.description = builder.description;
        this.listing = builder.listing;
        this.name = builder.name;
        this.offer = builder.offer;
        this.soldFor = builder.soldFor;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdatePlan}.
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
        builder.description = description;
        builder.listing = listing;
        builder.name = name;
        builder.offer = offer;
        builder.soldFor = soldFor;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 4,096 characters at most; <code>null</code> clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Merged field by field into the plan's listing.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ListingPatch> listing() {
        return listing.asOptional();
    }

    /**
     * 1 to 255 characters; it cannot be cleared.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Its start offer, on every version at once: its own (<code>own</code>, what is left out kept),
     * a catalog offer (<code>catalog</code>); <code>null</code> removes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlanOfferInput> offer() {
        return offer.asOptional();
    }

    /**
     * The resource type its subscriptions are for, by code or id; <code>null</code>: the customer.
     * A plan sold for a type carries no rows across all resources.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> soldFor() {
        return soldFor.asOptional();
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
        UpdatePlan that = (UpdatePlan) o;
        return Objects.equals(description, that.description)
                && Objects.equals(listing, that.listing)
                && Objects.equals(name, that.name)
                && Objects.equals(offer, that.offer)
                && Objects.equals(soldFor, that.soldFor)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, listing, name, offer, soldFor, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdatePlan{"
                + "description="
                + description
                + ", listing="
                + listing
                + ", name="
                + name
                + ", offer="
                + offer
                + ", soldFor="
                + soldFor
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdatePlan}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<ListingPatch> listing = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<PlanOfferInput> offer = JsonField.missing();
        private JsonField<String> soldFor = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 4,096 characters at most; <code>null</code> clears it.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Merged field by field into the plan's listing.
         *
         * @param listing the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder listing(ListingPatch listing) {
            this.listing = JsonField.ofNullable(listing);
            return this;
        }

        /**
         * 1 to 255 characters; it cannot be cleared.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Its start offer, on every version at once: its own (<code>own</code>, what is left out
         * kept), a catalog offer (<code>catalog</code>); <code>null</code> removes it.
         *
         * @param offer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offer(PlanOfferInput offer) {
            this.offer = JsonField.ofNullable(offer);
            return this;
        }

        /**
         * The resource type its subscriptions are for, by code or id; <code>null</code>: the
         * customer. A plan sold for a type carries no rows across all resources.
         *
         * @param soldFor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder soldFor(String soldFor) {
            this.soldFor = JsonField.ofNullable(soldFor);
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
         * The {@code UpdatePlan}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdatePlan build() {
            return new UpdatePlan(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdatePlan}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdatePlan fromJson(String json) {
        return Utils.parse(json, UpdatePlan.class);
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
