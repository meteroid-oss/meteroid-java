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
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * How the plan reads on its product family's pricing page and self-serve ladder. Live, never
 * versioned.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Listing {
    @JsonProperty("contact_url")
    private String contactUrl;

    @JsonProperty("cta_label")
    private String ctaLabel;

    @JsonProperty("hide_price")
    private Boolean hidePrice;

    @JsonProperty("popular")
    private Boolean popular;

    @JsonProperty("sales_led")
    private Boolean salesLed;

    @JsonProperty("self_serve_rank")
    private Integer selfServeRank;

    @JsonProperty("tagline")
    private String tagline;

    @JsonProperty("unlisted")
    private Boolean unlisted;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Listing() {}

    private Listing(Builder builder) {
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
     * A builder of {@code Listing}.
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
     * @return the value, empty when unset
     */
    public Optional<String> contactUrl() {
        return Optional.ofNullable(contactUrl);
    }

    /**
     * The label of the plan's button on the pricing page; none: the page's default.
     *
     * @return the value, empty when unset
     */
    public Optional<String> ctaLabel() {
        return Optional.ofNullable(ctaLabel);
    }

    /**
     * A sales-led plan's price stays off the page.
     *
     * @return the value, never null
     */
    public Boolean hidePrice() {
        return Utils.required(hidePrice, "hide_price");
    }

    /**
     * Highlighted on the pricing page.
     *
     * @return the value, never null
     */
    public Boolean popular() {
        return Utils.required(popular, "popular");
    }

    /**
     * Sold by contacting sales: on the page, never self-serve.
     *
     * @return the value, never null
     */
    public Boolean salesLed() {
        return Utils.required(salesLed, "sales_led");
    }

    /**
     * Its rung on the self-serve ladder (1 first), the family's pricing page; none: not offered
     * self-serve, nor on the page.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> selfServeRank() {
        return Optional.ofNullable(selfServeRank);
    }

    /**
     * A line under the plan's name on the pricing page.
     *
     * @return the value, empty when unset
     */
    public Optional<String> tagline() {
        return Optional.ofNullable(tagline);
    }

    /**
     * Left off pricing pages; still on the self-serve ladder, so its subscribers change plans as
     * before.
     *
     * @return the value, never null
     */
    public Boolean unlisted() {
        return Utils.required(unlisted, "unlisted");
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
        Listing that = (Listing) o;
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
        return "Listing{"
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

    /** Builds {@link Listing}. */
    public static final class Builder {
        private String contactUrl;
        private String ctaLabel;
        private Boolean hidePrice;
        private Boolean popular;
        private Boolean salesLed;
        private Integer selfServeRank;
        private String tagline;
        private Boolean unlisted;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Where a sales-led plan's button leads.
         *
         * @param contactUrl the value
         * @return this builder
         */
        public Builder contactUrl(String contactUrl) {
            this.contactUrl = contactUrl;
            return this;
        }

        /**
         * The label of the plan's button on the pricing page; none: the page's default.
         *
         * @param ctaLabel the value
         * @return this builder
         */
        public Builder ctaLabel(String ctaLabel) {
            this.ctaLabel = ctaLabel;
            return this;
        }

        /**
         * A sales-led plan's price stays off the page.
         *
         * @param hidePrice the value
         * @return this builder
         */
        public Builder hidePrice(Boolean hidePrice) {
            this.hidePrice = hidePrice;
            return this;
        }

        /**
         * Highlighted on the pricing page.
         *
         * @param popular the value
         * @return this builder
         */
        public Builder popular(Boolean popular) {
            this.popular = popular;
            return this;
        }

        /**
         * Sold by contacting sales: on the page, never self-serve.
         *
         * @param salesLed the value
         * @return this builder
         */
        public Builder salesLed(Boolean salesLed) {
            this.salesLed = salesLed;
            return this;
        }

        /**
         * Its rung on the self-serve ladder (1 first), the family's pricing page; none: not offered
         * self-serve, nor on the page.
         *
         * @param selfServeRank the value
         * @return this builder
         */
        public Builder selfServeRank(Integer selfServeRank) {
            this.selfServeRank = selfServeRank;
            return this;
        }

        /**
         * A line under the plan's name on the pricing page.
         *
         * @param tagline the value
         * @return this builder
         */
        public Builder tagline(String tagline) {
            this.tagline = tagline;
            return this;
        }

        /**
         * Left off pricing pages; still on the self-serve ladder, so its subscribers change plans
         * as before.
         *
         * @param unlisted the value
         * @return this builder
         */
        public Builder unlisted(Boolean unlisted) {
            this.unlisted = unlisted;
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
         * The {@code Listing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Listing build() {
            Utils.checkRequired(hidePrice, "hide_price");
            Utils.checkRequired(popular, "popular");
            Utils.checkRequired(salesLed, "sales_led");
            Utils.checkRequired(unlisted, "unlisted");
            return new Listing(this);
        }
    }

    /**
     * Parse {@code json} as {@code Listing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Listing fromJson(String json) {
        return Utils.parse(json, Listing.class);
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
