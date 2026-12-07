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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AcceptFeatureRequest {
    @JsonProperty("grants")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<FeatureRequestGrantInput>> grants = JsonField.missing();

    @JsonProperty("note")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> note = JsonField.missing();

    @JsonProperty("notify_customer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NotifyCustomer> notifyCustomer = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AcceptFeatureRequest() {}

    private AcceptFeatureRequest(Builder builder) {
        this.grants = builder.grants.map(Utils::copyList);
        this.note = builder.note;
        this.notifyCustomer = builder.notifyCustomer;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AcceptFeatureRequest}.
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
        builder.grants = grants.map(Utils::mutableList);
        builder.note = note;
        builder.notifyCustomer = notifyCustomer;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The overrides to grant. Left out, every feature as asked (a plan, an add-on or a product
     * asked for is handled outside the request); <code>[]</code> grants none (an upgrade answers
     * it).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<FeatureRequestGrantInput>> grants() {
        return grants.asOptional();
    }

    /**
     * An internal note, never shown to the customer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> note() {
        return note.asOptional();
    }

    /**
     * The {@code notify_customer} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NotifyCustomer> notifyCustomer() {
        return notifyCustomer.asOptional();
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
        AcceptFeatureRequest that = (AcceptFeatureRequest) o;
        return Objects.equals(grants, that.grants)
                && Objects.equals(note, that.note)
                && Objects.equals(notifyCustomer, that.notifyCustomer)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(grants, note, notifyCustomer, additionalProperties);
    }

    @Override
    public String toString() {
        return "AcceptFeatureRequest{"
                + "grants="
                + grants
                + ", note="
                + note
                + ", notifyCustomer="
                + notifyCustomer
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AcceptFeatureRequest}. */
    public static final class Builder {
        private JsonField<List<FeatureRequestGrantInput>> grants = JsonField.missing();
        private JsonField<String> note = JsonField.missing();
        private JsonField<NotifyCustomer> notifyCustomer = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The overrides to grant. Left out, every feature as asked (a plan, an add-on or a product
         * asked for is handled outside the request); <code>[]</code> grants none (an upgrade
         * answers it).
         *
         * @param grants the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grants(List<FeatureRequestGrantInput> grants) {
            this.grants = JsonField.ofNullable(Utils.mutableList(grants));
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(FeatureRequestGrantInput item) {
            List<FeatureRequestGrantInput> items = this.grants.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.grants = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * An internal note, never shown to the customer.
         *
         * @param note the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder note(String note) {
            this.note = JsonField.ofNullable(note);
            return this;
        }

        /**
         * The {@code notify_customer} property.
         *
         * @param notifyCustomer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notifyCustomer(NotifyCustomer notifyCustomer) {
            this.notifyCustomer = JsonField.ofNullable(notifyCustomer);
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
         * The {@code AcceptFeatureRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AcceptFeatureRequest build() {
            return new AcceptFeatureRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AcceptFeatureRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AcceptFeatureRequest fromJson(String json) {
        return Utils.parse(json, AcceptFeatureRequest.class);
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
