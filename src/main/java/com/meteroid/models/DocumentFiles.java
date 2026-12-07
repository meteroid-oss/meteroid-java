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

/**
 * The files of an issued document.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DocumentFiles {
    @JsonProperty("pdf")
    private Boolean pdf;

    @JsonProperty("xml")
    private Boolean xml;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DocumentFiles() {}

    private DocumentFiles(Builder builder) {
        this.pdf = builder.pdf;
        this.xml = builder.xml;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DocumentFiles}.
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
        builder.pdf = pdf;
        builder.xml = xml;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The PDF is ready: <code>GET …/pdf</code>. Generated after the document is issued, so not at
     * once.
     *
     * @return the value, never null
     */
    public Boolean pdf() {
        return Utils.required(pdf, "pdf");
    }

    /**
     * The structured e-invoice (EN 16931 XML) is ready: <code>GET …/xml</code>.
     *
     * @return the value, never null
     */
    public Boolean xml() {
        return Utils.required(xml, "xml");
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
        DocumentFiles that = (DocumentFiles) o;
        return Objects.equals(pdf, that.pdf)
                && Objects.equals(xml, that.xml)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pdf, xml, additionalProperties);
    }

    @Override
    public String toString() {
        return "DocumentFiles{"
                + "pdf="
                + pdf
                + ", xml="
                + xml
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DocumentFiles}. */
    public static final class Builder {
        private Boolean pdf;
        private Boolean xml;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The PDF is ready: <code>GET …/pdf</code>. Generated after the document is issued, so not
         * at once.
         *
         * @param pdf the value
         * @return this builder
         */
        public Builder pdf(Boolean pdf) {
            this.pdf = pdf;
            return this;
        }

        /**
         * The structured e-invoice (EN 16931 XML) is ready: <code>GET …/xml</code>.
         *
         * @param xml the value
         * @return this builder
         */
        public Builder xml(Boolean xml) {
            this.xml = xml;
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
         * The {@code DocumentFiles}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DocumentFiles build() {
            Utils.checkRequired(pdf, "pdf");
            Utils.checkRequired(xml, "xml");
            return new DocumentFiles(this);
        }
    }

    /**
     * Parse {@code json} as {@code DocumentFiles}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DocumentFiles fromJson(String json) {
        return Utils.parse(json, DocumentFiles.class);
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
