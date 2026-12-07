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
 * Where the customer came from. The first touch (<code>source</code> to <code>touched_at</code>) is
 * kept as first written: a later write leaves a recorded touch unchanged. <code>motion</code> and
 * <code>partner</code> take the latest value.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Acquisition {
    @JsonProperty("campaign")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> campaign = JsonField.missing();

    @JsonProperty("content")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> content = JsonField.missing();

    @JsonProperty("landing_page")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> landingPage = JsonField.missing();

    @JsonProperty("medium")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> medium = JsonField.missing();

    @JsonProperty("motion")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AcquisitionMotion> motion = JsonField.missing();

    @JsonProperty("partner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> partner = JsonField.missing();

    @JsonProperty("referrer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> referrer = JsonField.missing();

    @JsonProperty("source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> source = JsonField.missing();

    @JsonProperty("term")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> term = JsonField.missing();

    @JsonProperty("touched_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> touchedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Acquisition() {}

    private Acquisition(Builder builder) {
        this.campaign = builder.campaign;
        this.content = builder.content;
        this.landingPage = builder.landingPage;
        this.medium = builder.medium;
        this.motion = builder.motion;
        this.partner = builder.partner;
        this.referrer = builder.referrer;
        this.source = builder.source;
        this.term = builder.term;
        this.touchedAt = builder.touchedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Acquisition}.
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
        builder.campaign = campaign;
        builder.content = content;
        builder.landingPage = landingPage;
        builder.medium = medium;
        builder.motion = motion;
        builder.partner = partner;
        builder.referrer = referrer;
        builder.source = source;
        builder.term = term;
        builder.touchedAt = touchedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The campaign, as <code>utm_campaign</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> campaign() {
        return campaign.asOptional();
    }

    /**
     * The ad or link variant, as <code>utm_content</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> content() {
        return content.asOptional();
    }

    /**
     * The first page visited.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> landingPage() {
        return landingPage.asOptional();
    }

    /**
     * The channel, as <code>utm_medium</code> (<code>cpc</code>, <code>email</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> medium() {
        return medium.asOptional();
    }

    /**
     * Self-serve, sales or partner. Left out, the activation infers it: partner when a partner is
     * recorded, sales with a quote or when created in the dashboard, self-serve when created by a
     * checkout, unknown otherwise.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AcquisitionMotion> motion() {
        return motion.asOptional();
    }

    /**
     * The partner or marketplace that brought the customer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> partner() {
        return partner.asOptional();
    }

    /**
     * The referring URL.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> referrer() {
        return referrer.asOptional();
    }

    /**
     * Where the visit came from, as <code>utm_source</code> (<code>google</code>, <code>newsletter
     * </code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> source() {
        return source.asOptional();
    }

    /**
     * The paid keyword, as <code>utm_term</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> term() {
        return term.asOptional();
    }

    /**
     * When the first touch happened (RFC 3339); when it was recorded if left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> touchedAt() {
        return touchedAt.asOptional();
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
        Acquisition that = (Acquisition) o;
        return Objects.equals(campaign, that.campaign)
                && Objects.equals(content, that.content)
                && Objects.equals(landingPage, that.landingPage)
                && Objects.equals(medium, that.medium)
                && Objects.equals(motion, that.motion)
                && Objects.equals(partner, that.partner)
                && Objects.equals(referrer, that.referrer)
                && Objects.equals(source, that.source)
                && Objects.equals(term, that.term)
                && Objects.equals(touchedAt, that.touchedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                campaign,
                content,
                landingPage,
                medium,
                motion,
                partner,
                referrer,
                source,
                term,
                touchedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Acquisition{"
                + "campaign="
                + campaign
                + ", content="
                + content
                + ", landingPage="
                + landingPage
                + ", medium="
                + medium
                + ", motion="
                + motion
                + ", partner="
                + partner
                + ", referrer="
                + referrer
                + ", source="
                + source
                + ", term="
                + term
                + ", touchedAt="
                + touchedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Acquisition}. */
    public static final class Builder {
        private JsonField<String> campaign = JsonField.missing();
        private JsonField<String> content = JsonField.missing();
        private JsonField<String> landingPage = JsonField.missing();
        private JsonField<String> medium = JsonField.missing();
        private JsonField<AcquisitionMotion> motion = JsonField.missing();
        private JsonField<String> partner = JsonField.missing();
        private JsonField<String> referrer = JsonField.missing();
        private JsonField<String> source = JsonField.missing();
        private JsonField<String> term = JsonField.missing();
        private JsonField<String> touchedAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The campaign, as <code>utm_campaign</code>.
         *
         * @param campaign the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder campaign(String campaign) {
            this.campaign = JsonField.ofNullable(campaign);
            return this;
        }

        /**
         * The ad or link variant, as <code>utm_content</code>.
         *
         * @param content the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder content(String content) {
            this.content = JsonField.ofNullable(content);
            return this;
        }

        /**
         * The first page visited.
         *
         * @param landingPage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder landingPage(String landingPage) {
            this.landingPage = JsonField.ofNullable(landingPage);
            return this;
        }

        /**
         * The channel, as <code>utm_medium</code> (<code>cpc</code>, <code>email</code>).
         *
         * @param medium the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder medium(String medium) {
            this.medium = JsonField.ofNullable(medium);
            return this;
        }

        /**
         * Self-serve, sales or partner. Left out, the activation infers it: partner when a partner
         * is recorded, sales with a quote or when created in the dashboard, self-serve when created
         * by a checkout, unknown otherwise.
         *
         * @param motion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder motion(AcquisitionMotion motion) {
            this.motion = JsonField.ofNullable(motion);
            return this;
        }

        /**
         * The partner or marketplace that brought the customer.
         *
         * @param partner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder partner(String partner) {
            this.partner = JsonField.ofNullable(partner);
            return this;
        }

        /**
         * The referring URL.
         *
         * @param referrer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder referrer(String referrer) {
            this.referrer = JsonField.ofNullable(referrer);
            return this;
        }

        /**
         * Where the visit came from, as <code>utm_source</code> (<code>google</code>, <code>
         * newsletter</code>).
         *
         * @param source the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder source(String source) {
            this.source = JsonField.ofNullable(source);
            return this;
        }

        /**
         * The paid keyword, as <code>utm_term</code>.
         *
         * @param term the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder term(String term) {
            this.term = JsonField.ofNullable(term);
            return this;
        }

        /**
         * When the first touch happened (RFC 3339); when it was recorded if left out.
         *
         * @param touchedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder touchedAt(String touchedAt) {
            this.touchedAt = JsonField.ofNullable(touchedAt);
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
         * The {@code Acquisition}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Acquisition build() {
            return new Acquisition(this);
        }
    }

    /**
     * Parse {@code json} as {@code Acquisition}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Acquisition fromJson(String json) {
        return Utils.parse(json, Acquisition.class);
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
