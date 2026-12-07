// this file is @generated
package com.meteroid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code createOnboardingLink}, immutable: build them with {@link
 * #builder()}.
 */
public final class ConnectedAccountsCreateOnboardingLinkOptions {
    private final String idempotencyKey;

    private ConnectedAccountsCreateOnboardingLinkOptions(Builder builder) {
        this.idempotencyKey = builder.idempotencyKey;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static ConnectedAccountsCreateOnboardingLinkOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.idempotencyKey = idempotencyKey;
        return builder;
    }

    /**
     * Makes a retry safe on operations whose <code>x-idempotency</code> is <code>required</code> (
     * <code>400 idempotency_key_required</code> without it) or <code>optional</code>. Kept 24
     * hours. - Same key and request: the first response is replayed (<code>
     * Idempotent-Replayed: true</code>), or <code>409 idempotency_response_not_kept</code> if it
     * was not kept (it held a secret, or was larger than 512 KB); read the resource by the
     * problem's <code>id</code>. - Same key, other request: <code>422 idempotency_key_reused</code>
     * . - First still running: <code>409 idempotency_request_in_progress</code>. - First applied,
     * response lost: <code>409 idempotency_response_lost</code>; read the resource.
     *
     * @return the value, empty when unset
     */
    public Optional<String> idempotencyKey() {
        return Optional.ofNullable(idempotencyKey);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ConnectedAccountsCreateOnboardingLinkOptions that =
                (ConnectedAccountsCreateOnboardingLinkOptions) o;
        return Objects.equals(idempotencyKey, that.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idempotencyKey);
    }

    @Override
    public String toString() {
        return "ConnectedAccountsCreateOnboardingLinkOptions{"
                + "idempotencyKey="
                + idempotencyKey
                + "}";
    }

    /** Builds {@link ConnectedAccountsCreateOnboardingLinkOptions}. */
    public static final class Builder {
        private String idempotencyKey;

        private Builder() {}

        /**
         * Makes a retry safe on operations whose <code>x-idempotency</code> is <code>required
         * </code> (<code>400 idempotency_key_required</code> without it) or <code>optional</code>.
         * Kept 24 hours. - Same key and request: the first response is replayed (<code>
         * Idempotent-Replayed: true</code>), or <code>409 idempotency_response_not_kept</code> if
         * it was not kept (it held a secret, or was larger than 512 KB); read the resource by the
         * problem's <code>id</code>. - Same key, other request: <code>422 idempotency_key_reused
         * </code>. - First still running: <code>409 idempotency_request_in_progress</code>. - First
         * applied, response lost: <code>409 idempotency_response_lost</code>; read the resource.
         *
         * @param idempotencyKey the value, null to leave it out
         * @return this builder
         */
        public Builder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ConnectedAccountsCreateOnboardingLinkOptions build() {
            return new ConnectedAccountsCreateOnboardingLinkOptions(this);
        }
    }
}
