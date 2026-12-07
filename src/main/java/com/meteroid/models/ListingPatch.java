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
 * A merge patch of the listing: a field left out is unchanged, <code>null</code> clears it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ListingPatch {
    @JsonProperty("contact_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> contactUrl = JsonField.missing();

    @JsonProperty("cta_label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ctaLabel = JsonField.missing();

    @JsonProperty("hide_price")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> hidePrice = JsonField.missing();

    @JsonProperty("popular")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> popular = JsonField.missing();

    @JsonProperty("sales_led")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> salesLed = JsonField.missing();

    @JsonProperty("self_serve_rank")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> selfServeRank = JsonField.missing();

    @JsonProperty("tagline")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tagline = JsonField.missing();

    @JsonProperty("unlisted")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> unlisted = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ListingPatch() {}

    private ListingPatch(Builder builder) {
        this.contactUrl = builder.contactUrl;
        this.ctaLabel = builder.ctaLabel;
        this.hidePrice = builder.hidePrice;
        this.popular = builder.popular;
        this.salesLed = builder.salesLed;
        this.selfServeRank = builder.selfServeRank;
        this.tagline = builder.tagline;
        this.unlisted = builder.unlisted;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ListingPatch}.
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
        builder.contactUrl = contactUrl;
        builder.ctaLabel = ctaLabel;
        builder.hidePrice = hidePrice;
        builder.popular = popular;
        builder.salesLed = salesLed;
        builder.selfServeRank = selfServeRank;
        builder.tagline = tagline;
        builder.unlisted = unlisted;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Where a sales-led plan's button leads.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> contactUrl() {
        return contactUrl.asOptional();
    }

    /**
     * The label of the plan's button on the pricing page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ctaLabel() {
        return ctaLabel.asOptional();
    }

    /**
     * A sales-led plan's price stays off the page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> hidePrice() {
        return hidePrice.asOptional();
    }

    /**
     * Highlighted on the pricing page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> popular() {
        return popular.asOptional();
    }

    /**
     * Sold by contacting sales: on the page, never self-serve.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> salesLed() {
        return salesLed.asOptional();
    }

    /**
     * Its rung on the self-serve ladder, 1 or more; <code>null</code> takes it off the ladder.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> selfServeRank() {
        return selfServeRank.asOptional();
    }

    /**
     * A line under the plan's name on the pricing page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tagline() {
        return tagline.asOptional();
    }

    /**
     * Left off pricing pages; still on the self-serve ladder, so its subscribers change plans as
     * before.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> unlisted() {
        return unlisted.asOptional();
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
        ListingPatch that = (ListingPatch) o;
        return Objects.equals(contactUrl, that.contactUrl)
                && Objects.equals(ctaLabel, that.ctaLabel)
                && Objects.equals(hidePrice, that.hidePrice)
                && Objects.equals(popular, that.popular)
                && Objects.equals(salesLed, that.salesLed)
                && Objects.equals(selfServeRank, that.selfServeRank)
                && Objects.equals(tagline, that.tagline)
                && Objects.equals(unlisted, that.unlisted)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                contactUrl,
                ctaLabel,
                hidePrice,
                popular,
                salesLed,
                selfServeRank,
                tagline,
                unlisted,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ListingPatch{"
                + "contactUrl="
                + contactUrl
                + ", ctaLabel="
                + ctaLabel
                + ", hidePrice="
                + hidePrice
                + ", popular="
                + popular
                + ", salesLed="
                + salesLed
                + ", selfServeRank="
                + selfServeRank
                + ", tagline="
                + tagline
                + ", unlisted="
                + unlisted
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ListingPatch}. */
    public static final class Builder {
        private JsonField<String> contactUrl = JsonField.missing();
        private JsonField<String> ctaLabel = JsonField.missing();
        private JsonField<Boolean> hidePrice = JsonField.missing();
        private JsonField<Boolean> popular = JsonField.missing();
        private JsonField<Boolean> salesLed = JsonField.missing();
        private JsonField<Integer> selfServeRank = JsonField.missing();
        private JsonField<String> tagline = JsonField.missing();
        private JsonField<Boolean> unlisted = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Where a sales-led plan's button leads.
         *
         * @param contactUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contactUrl(String contactUrl) {
            this.contactUrl = JsonField.ofNullable(contactUrl);
            return this;
        }

        /**
         * The label of the plan's button on the pricing page.
         *
         * @param ctaLabel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ctaLabel(String ctaLabel) {
            this.ctaLabel = JsonField.ofNullable(ctaLabel);
            return this;
        }

        /**
         * A sales-led plan's price stays off the page.
         *
         * @param hidePrice the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hidePrice(Boolean hidePrice) {
            this.hidePrice = JsonField.ofNullable(hidePrice);
            return this;
        }

        /**
         * Highlighted on the pricing page.
         *
         * @param popular the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder popular(Boolean popular) {
            this.popular = JsonField.ofNullable(popular);
            return this;
        }

        /**
         * Sold by contacting sales: on the page, never self-serve.
         *
         * @param salesLed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder salesLed(Boolean salesLed) {
            this.salesLed = JsonField.ofNullable(salesLed);
            return this;
        }

        /**
         * Its rung on the self-serve ladder, 1 or more; <code>null</code> takes it off the ladder.
         *
         * @param selfServeRank the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder selfServeRank(Integer selfServeRank) {
            this.selfServeRank = JsonField.ofNullable(selfServeRank);
            return this;
        }

        /**
         * A line under the plan's name on the pricing page.
         *
         * @param tagline the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tagline(String tagline) {
            this.tagline = JsonField.ofNullable(tagline);
            return this;
        }

        /**
         * Left off pricing pages; still on the self-serve ladder, so its subscribers change plans
         * as before.
         *
         * @param unlisted the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unlisted(Boolean unlisted) {
            this.unlisted = JsonField.ofNullable(unlisted);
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
         * The {@code ListingPatch}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ListingPatch build() {
            return new ListingPatch(this);
        }
    }

    /**
     * Parse {@code json} as {@code ListingPatch}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ListingPatch fromJson(String json) {
        return Utils.parse(json, ListingPatch.class);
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
