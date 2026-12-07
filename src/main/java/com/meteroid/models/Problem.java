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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An RFC 9457 problem: every v2 error answers one, as <code>application/problem+json</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Problem {
    @JsonProperty("code")
    private ProblemCode code;

    @JsonProperty("detail")
    private String detail;

    @JsonProperty("errors")
    private List<FieldError> errors;

    @JsonProperty("id")
    private String id;

    @JsonProperty("request_id")
    private String requestId;

    @JsonProperty("status")
    private Integer status;

    @JsonProperty("title")
    private String title;

    @JsonProperty("type")
    private String type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Problem() {}

    private Problem(Builder builder) {
        this.code = builder.code;
        this.detail = builder.detail;
        this.errors = Utils.copyList(builder.errors);
        this.id = builder.id;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.title = builder.title;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Problem}.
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
        builder.code = code;
        builder.detail = detail;
        builder.errors = Utils.mutableList(errors);
        builder.id = id;
        builder.requestId = requestId;
        builder.status = status;
        builder.title = title;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What went wrong; branch on it, not on <code>title</code> or <code>detail</code>.
     *
     * @return the value, never null
     */
    public ProblemCode code() {
        return Utils.required(code, "code");
    }

    /**
     * What went wrong with this request, in English, for a person to read; it may change at any
     * time.
     *
     * @return the value, empty when unset
     */
    public Optional<String> detail() {
        return Optional.ofNullable(detail);
    }

    /**
     * The fields refused, each at its path; absent when the problem is not a field's.
     *
     * @return the value, empty when unset
     */
    public Optional<List<FieldError>> errors() {
        return Optional.ofNullable(errors);
    }

    /**
     * With <code>written_not_read_back</code> or <code>idempotency_response_not_kept</code>: the
     * resource the write made or changed, when it named one.
     *
     * @return the value, empty when unset
     */
    public Optional<String> id() {
        return Optional.ofNullable(id);
    }

    /**
     * The id of the request, as in the <code>Request-Id</code> header: quote it to support.
     *
     * @return the value, empty when unset
     */
    public Optional<String> requestId() {
        return Optional.ofNullable(requestId);
    }

    /**
     * The HTTP status of the response.
     *
     * @return the value, never null
     */
    public Integer status() {
        return Utils.required(status, "status");
    }

    /**
     * A short summary of the kind of problem, the same for every problem of its <code>code</code>.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * A URI naming the kind of problem, documented per `code`:
     * `https://docs.meteroid.com/api/v2/errors/``.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        Problem that = (Problem) o;
        return Objects.equals(code, that.code)
                && Objects.equals(detail, that.detail)
                && Objects.equals(errors, that.errors)
                && Objects.equals(id, that.id)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(status, that.status)
                && Objects.equals(title, that.title)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                code, detail, errors, id, requestId, status, title, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "Problem{"
                + "code="
                + code
                + ", detail="
                + detail
                + ", errors="
                + errors
                + ", id="
                + id
                + ", requestId="
                + requestId
                + ", status="
                + status
                + ", title="
                + title
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Problem}. */
    public static final class Builder {
        private ProblemCode code;
        private String detail;
        private List<FieldError> errors;
        private String id;
        private String requestId;
        private Integer status;
        private String title;
        private String type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What went wrong; branch on it, not on <code>title</code> or <code>detail</code>.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(ProblemCode code) {
            this.code = code;
            return this;
        }

        /**
         * What went wrong; branch on it, not on <code>title</code> or <code>detail</code>.
         *
         * @param code the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder code(String code) {
            return code(ProblemCode.of(code));
        }

        /**
         * What went wrong with this request, in English, for a person to read; it may change at any
         * time.
         *
         * @param detail the value
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = detail;
            return this;
        }

        /**
         * The fields refused, each at its path; absent when the problem is not a field's.
         *
         * @param errors the value
         * @return this builder
         */
        public Builder errors(List<FieldError> errors) {
            this.errors = Utils.mutableList(errors);
            return this;
        }

        /**
         * Adds an item to {@code errors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addErrorsItem(FieldError item) {
            if (this.errors == null) {
                this.errors = new ArrayList<>();
            }
            this.errors.add(item);
            return this;
        }

        /**
         * With <code>written_not_read_back</code> or <code>idempotency_response_not_kept</code>:
         * the resource the write made or changed, when it named one.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The id of the request, as in the <code>Request-Id</code> header: quote it to support.
         *
         * @param requestId the value
         * @return this builder
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * The HTTP status of the response.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(Integer status) {
            this.status = status;
            return this;
        }

        /**
         * A short summary of the kind of problem, the same for every problem of its <code>code
         * </code>.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * A URI naming the kind of problem, documented per `code`:
         * `https://docs.meteroid.com/api/v2/errors/``.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code Problem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Problem build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(type, "type");
            return new Problem(this);
        }
    }

    /**
     * Parse {@code json} as {@code Problem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Problem fromJson(String json) {
        return Utils.parse(json, Problem.class);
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
