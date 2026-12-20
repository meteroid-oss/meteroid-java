// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CreateCustomer;
import com.meteroid.models.CreatePortalToken;
import com.meteroid.models.Customer;
import com.meteroid.models.CustomerList;
import com.meteroid.models.Order;
import com.meteroid.models.PaymentMethodOptionList;
import com.meteroid.models.PaymentMethodSetup;
import com.meteroid.models.PaymentMethodSetupInput;
import com.meteroid.models.PortalToken;
import com.meteroid.models.UpdateCustomer;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

/**
 * The {@code customers} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Customers {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final CustomersPaymentMethods paymentMethods;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Customers(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.paymentMethods = new CustomersPaymentMethods(client);
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * The {@code payment_methods} operations.
     *
     * @return the operations
     */
    public CustomersPaymentMethods paymentMethods() {
        return paymentMethods;
    }

    /**
     * List customers
     *
     * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by cursor;
     * the archived ones too with <code>include_archived=true</code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomersListPage list() {
        return list(CustomersListOptions.none(), RequestOptions.none());
    }

    /**
     * List customers
     *
     * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by cursor;
     * the archived ones too with <code>include_archived=true</code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomersListPage list(final CustomersListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List customers
     *
     * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by cursor;
     * the archived ones too with <code>include_archived=true</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomersListPage list(final RequestOptions requestOptions) {
        return list(CustomersListOptions.none(), requestOptions);
    }

    /**
     * List customers
     *
     * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by cursor;
     * the archived ones too with <code>include_archived=true</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CustomersListPage list(
            final CustomersListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<CustomerList> exchangeList(
            final CustomersListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/customers");
        String value1 = options.search().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("search", value1);
        }
        Boolean value2 = options.includeArchived().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.updatedAfter().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("updated_after", Utils.serializeQueryParam(value3));
        }
        OffsetDateTime value4 = options.createdAfter().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("created_after", Utils.serializeQueryParam(value4));
        }
        OffsetDateTime value5 = options.createdBefore().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("created_before", Utils.serializeQueryParam(value5));
        }
        Integer value6 = options.limit().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value6));
        }
        String value7 = options.after().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("after", value7);
        }
        Order value8 = options.order().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value8));
        }
        return client.call("GET", url.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(CustomerList.class);
    }

    private CustomersListPage pageOfList(
            CustomerList response,
            final CustomersListOptions options,
            final RequestOptions requestOptions) {
        List<Customer> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new CustomersListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Customer> itemsOfList(CustomerList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(CustomerList response, List<Customer> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a customer
     *
     * <p>Answers the customer created. A company needs a <code>name</code>; an individual a <code>
     * first_name</code>, a <code>last_name</code> and a billing country, its <code>name</code> made
     * of them. <code>currency</code> is one of the tenant's, else set by the customer's first
     * subscription, invoice or wallet credit, and fixed once it has one of them; the invoicing
     * entity is the tenant's default unless <code>invoicing.entity</code> names another. An <code>
     * external_id</code> another customer has is refused (<code>409 code_taken</code> at <code>
     * /external_id</code>). With <code>signup</code>, the customer is subscribed to a product
     * family's sign-up plan in the same transaction: a plan that cannot sign it up refuses the
     * customer too (<code>422</code> under <code>/signup</code>).
     *
     * @param createCustomer the request body
     * @return the response body
     */
    public Customer create(final CreateCustomer createCustomer) {
        return create(createCustomer, CustomersCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a customer
     *
     * <p>Answers the customer created. A company needs a <code>name</code>; an individual a <code>
     * first_name</code>, a <code>last_name</code> and a billing country, its <code>name</code> made
     * of them. <code>currency</code> is one of the tenant's, else set by the customer's first
     * subscription, invoice or wallet credit, and fixed once it has one of them; the invoicing
     * entity is the tenant's default unless <code>invoicing.entity</code> names another. An <code>
     * external_id</code> another customer has is refused (<code>409 code_taken</code> at <code>
     * /external_id</code>). With <code>signup</code>, the customer is subscribed to a product
     * family's sign-up plan in the same transaction: a plan that cannot sign it up refuses the
     * customer too (<code>422</code> under <code>/signup</code>).
     *
     * @param createCustomer the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Customer create(
            final CreateCustomer createCustomer, final CustomersCreateOptions options) {
        return create(createCustomer, options, RequestOptions.none());
    }

    /**
     * Create a customer
     *
     * <p>Answers the customer created. A company needs a <code>name</code>; an individual a <code>
     * first_name</code>, a <code>last_name</code> and a billing country, its <code>name</code> made
     * of them. <code>currency</code> is one of the tenant's, else set by the customer's first
     * subscription, invoice or wallet credit, and fixed once it has one of them; the invoicing
     * entity is the tenant's default unless <code>invoicing.entity</code> names another. An <code>
     * external_id</code> another customer has is refused (<code>409 code_taken</code> at <code>
     * /external_id</code>). With <code>signup</code>, the customer is subscribed to a product
     * family's sign-up plan in the same transaction: a plan that cannot sign it up refuses the
     * customer too (<code>422</code> under <code>/signup</code>).
     *
     * @param createCustomer the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Customer create(
            final CreateCustomer createCustomer, final RequestOptions requestOptions) {
        return create(createCustomer, CustomersCreateOptions.none(), requestOptions);
    }

    /**
     * Create a customer
     *
     * <p>Answers the customer created. A company needs a <code>name</code>; an individual a <code>
     * first_name</code>, a <code>last_name</code> and a billing country, its <code>name</code> made
     * of them. <code>currency</code> is one of the tenant's, else set by the customer's first
     * subscription, invoice or wallet credit, and fixed once it has one of them; the invoicing
     * entity is the tenant's default unless <code>invoicing.entity</code> names another. An <code>
     * external_id</code> another customer has is refused (<code>409 code_taken</code> at <code>
     * /external_id</code>). With <code>signup</code>, the customer is subscribed to a product
     * family's sign-up plan in the same transaction: a plan that cannot sign it up refuses the
     * customer too (<code>422</code> under <code>/signup</code>).
     *
     * @param createCustomer the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Customer create(
            final CreateCustomer createCustomer,
            final CustomersCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createCustomer, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Customer> exchangeCreate(
            final CreateCustomer createCustomer,
            final CustomersCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createCustomer, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/customers").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createCustomer)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Customer.class);
    }

    /**
     * Get a customer
     *
     * <p>By id or external id; an archived one too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public Customer retrieve(final String idOrExternalId) {
        return retrieve(idOrExternalId, RequestOptions.none());
    }

    /**
     * Get a customer
     *
     * <p>By id or external id; an archived one too.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Customer retrieve(final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Customer> exchangeRetrieve(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .build();
        return client.call("GET", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Customer.class);
    }

    /**
     * Update a customer
     *
     * <p>A JSON merge patch of the customer as written (<code>POST /customers</code>): a field left
     * out is unchanged, <code>null</code> clears it, an object (an address, <code>tax</code>,
     * <code>invoicing</code>, <code>custom_properties</code>) is merged field by field and a list
     * is replaced.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param updateCustomer the request body
     * @return the response body
     */
    public Customer update(final String idOrExternalId, final UpdateCustomer updateCustomer) {
        return update(idOrExternalId, updateCustomer, RequestOptions.none());
    }

    /**
     * Update a customer
     *
     * <p>A JSON merge patch of the customer as written (<code>POST /customers</code>): a field left
     * out is unchanged, <code>null</code> clears it, an object (an address, <code>tax</code>,
     * <code>invoicing</code>, <code>custom_properties</code>) is merged field by field and a list
     * is replaced.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param updateCustomer the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Customer update(
            final String idOrExternalId,
            final UpdateCustomer updateCustomer,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrExternalId, updateCustomer, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Customer> exchangeUpdate(
            final String idOrExternalId,
            final UpdateCustomer updateCustomer,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(updateCustomer, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .build();
        return client.call("PATCH", url)
                .json(updateCustomer)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Customer.class);
    }

    /**
     * Archive a customer
     *
     * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in trial
     * or waiting for its activation is refused: cancel them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public Customer archive(final String idOrExternalId) {
        return archive(idOrExternalId, CustomersArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a customer
     *
     * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in trial
     * or waiting for its activation is refused: cancel them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Customer archive(final String idOrExternalId, final CustomersArchiveOptions options) {
        return archive(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Archive a customer
     *
     * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in trial
     * or waiting for its activation is refused: cancel them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Customer archive(final String idOrExternalId, final RequestOptions requestOptions) {
        return archive(idOrExternalId, CustomersArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a customer
     *
     * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in trial
     * or waiting for its activation is refused: cancel them first.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Customer archive(
            final String idOrExternalId,
            final CustomersArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrExternalId, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Customer> exchangeArchive(
            final String idOrExternalId,
            final CustomersArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("archive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Customer.class);
    }

    /**
     * List a customer's payment method options
     *
     * <p>The payment methods the customer may set up with <code>POST …/payment-method-setups</code>
     * , per the providers of their invoicing entity.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public PaymentMethodOptionList listPaymentMethodOptions(final String idOrExternalId) {
        return listPaymentMethodOptions(idOrExternalId, RequestOptions.none());
    }

    /**
     * List a customer's payment method options
     *
     * <p>The payment methods the customer may set up with <code>POST …/payment-method-setups</code>
     * , per the providers of their invoicing entity.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PaymentMethodOptionList listPaymentMethodOptions(
            final String idOrExternalId, final RequestOptions requestOptions) {
        return exchangeListPaymentMethodOptions(idOrExternalId, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<PaymentMethodOptionList> exchangeListPaymentMethodOptions(
            final String idOrExternalId, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("payment-method-options")
                        .build();
        return client.call("GET", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(PaymentMethodOptionList.class);
    }

    /**
     * Start a payment method set-up
     *
     * <p>The page to send the customer's browser to, to add a card or a direct debit mandate from
     * your own UI. They come back to <code>return_url</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param paymentMethodSetupInput the request body
     * @return the response body
     */
    public PaymentMethodSetup createPaymentMethodSetup(
            final String idOrExternalId, final PaymentMethodSetupInput paymentMethodSetupInput) {
        return createPaymentMethodSetup(
                idOrExternalId,
                paymentMethodSetupInput,
                CustomersCreatePaymentMethodSetupOptions.none(),
                RequestOptions.none());
    }

    /**
     * Start a payment method set-up
     *
     * <p>The page to send the customer's browser to, to add a card or a direct debit mandate from
     * your own UI. They come back to <code>return_url</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param paymentMethodSetupInput the request body
     * @param options the optional parameters
     * @return the response body
     */
    public PaymentMethodSetup createPaymentMethodSetup(
            final String idOrExternalId,
            final PaymentMethodSetupInput paymentMethodSetupInput,
            final CustomersCreatePaymentMethodSetupOptions options) {
        return createPaymentMethodSetup(
                idOrExternalId, paymentMethodSetupInput, options, RequestOptions.none());
    }

    /**
     * Start a payment method set-up
     *
     * <p>The page to send the customer's browser to, to add a card or a direct debit mandate from
     * your own UI. They come back to <code>return_url</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param paymentMethodSetupInput the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PaymentMethodSetup createPaymentMethodSetup(
            final String idOrExternalId,
            final PaymentMethodSetupInput paymentMethodSetupInput,
            final RequestOptions requestOptions) {
        return createPaymentMethodSetup(
                idOrExternalId,
                paymentMethodSetupInput,
                CustomersCreatePaymentMethodSetupOptions.none(),
                requestOptions);
    }

    /**
     * Start a payment method set-up
     *
     * <p>The page to send the customer's browser to, to add a card or a direct debit mandate from
     * your own UI. They come back to <code>return_url</code>.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param paymentMethodSetupInput the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PaymentMethodSetup createPaymentMethodSetup(
            final String idOrExternalId,
            final PaymentMethodSetupInput paymentMethodSetupInput,
            final CustomersCreatePaymentMethodSetupOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreatePaymentMethodSetup(
                        idOrExternalId, paymentMethodSetupInput, options, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<PaymentMethodSetup> exchangeCreatePaymentMethodSetup(
            final String idOrExternalId,
            final PaymentMethodSetupInput paymentMethodSetupInput,
            final CustomersCreatePaymentMethodSetupOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(paymentMethodSetupInput, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("payment-method-setups")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(paymentMethodSetupInput)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(PaymentMethodSetup.class);
    }

    /**
     * Issue a portal token
     *
     * <p>A token opening the customer portal, or reading the customer's billing state from a
     * browser with the read scope. The body may be left out: a day, every scope.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createPortalToken the request body
     * @return the response body
     */
    public PortalToken createPortalToken(
            final String idOrExternalId, final CreatePortalToken createPortalToken) {
        return createPortalToken(
                idOrExternalId,
                createPortalToken,
                CustomersCreatePortalTokenOptions.none(),
                RequestOptions.none());
    }

    /**
     * Issue a portal token
     *
     * <p>A token opening the customer portal, or reading the customer's billing state from a
     * browser with the read scope. The body may be left out: a day, every scope.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createPortalToken the request body
     * @param options the optional parameters
     * @return the response body
     */
    public PortalToken createPortalToken(
            final String idOrExternalId,
            final CreatePortalToken createPortalToken,
            final CustomersCreatePortalTokenOptions options) {
        return createPortalToken(idOrExternalId, createPortalToken, options, RequestOptions.none());
    }

    /**
     * Issue a portal token
     *
     * <p>A token opening the customer portal, or reading the customer's billing state from a
     * browser with the read scope. The body may be left out: a day, every scope.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createPortalToken the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PortalToken createPortalToken(
            final String idOrExternalId,
            final CreatePortalToken createPortalToken,
            final RequestOptions requestOptions) {
        return createPortalToken(
                idOrExternalId,
                createPortalToken,
                CustomersCreatePortalTokenOptions.none(),
                requestOptions);
    }

    /**
     * Issue a portal token
     *
     * <p>A token opening the customer portal, or reading the customer's billing state from a
     * browser with the read scope. The body may be left out: a day, every scope.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param createPortalToken the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PortalToken createPortalToken(
            final String idOrExternalId,
            final CreatePortalToken createPortalToken,
            final CustomersCreatePortalTokenOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreatePortalToken(idOrExternalId, createPortalToken, options, requestOptions)
                .send();
    }

    MeteroidHttpClient.Exchange<PortalToken> exchangeCreatePortalToken(
            final String idOrExternalId,
            final CreatePortalToken createPortalToken,
            final CustomersCreatePortalTokenOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createPortalToken, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("portal-token")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createPortalToken)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(PortalToken.class);
    }

    /**
     * Restore an archived customer
     *
     * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
     * customer changes nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @return the response body
     */
    public Customer unarchive(final String idOrExternalId) {
        return unarchive(idOrExternalId, CustomersUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Restore an archived customer
     *
     * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
     * customer changes nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Customer unarchive(
            final String idOrExternalId, final CustomersUnarchiveOptions options) {
        return unarchive(idOrExternalId, options, RequestOptions.none());
    }

    /**
     * Restore an archived customer
     *
     * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
     * customer changes nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Customer unarchive(final String idOrExternalId, final RequestOptions requestOptions) {
        return unarchive(idOrExternalId, CustomersUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Restore an archived customer
     *
     * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
     * customer changes nothing.
     *
     * @param idOrExternalId the {@code id_or_external_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Customer unarchive(
            final String idOrExternalId,
            final CustomersUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrExternalId, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Customer> exchangeUnarchive(
            final String idOrExternalId,
            final CustomersUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrExternalId, "id_or_external_id");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/customers")
                        .addPathSegment(Utils.pathSegment("id_or_external_id", idOrExternalId))
                        .addPathSegments("unarchive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Customer.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code payment_methods} operations.
         *
         * @return the operations
         */
        public CustomersPaymentMethods.WithRawResponse paymentMethods() {
            return Customers.this.paymentMethods.withRawResponse();
        }

        /**
         * List customers
         *
         * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by
         * cursor; the archived ones too with <code>include_archived=true</code>.
         *
         * @return the status, headers and page
         */
        public ApiResponse<CustomersListPage> list() {
            return list(CustomersListOptions.none(), RequestOptions.none());
        }

        /**
         * List customers
         *
         * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by
         * cursor; the archived ones too with <code>include_archived=true</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<CustomersListPage> list(final CustomersListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List customers
         *
         * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by
         * cursor; the archived ones too with <code>include_archived=true</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CustomersListPage> list(final RequestOptions requestOptions) {
            return list(CustomersListOptions.none(), requestOptions);
        }

        /**
         * List customers
         *
         * <p>The tenant's live customers, newest first unless <code>order=asc</code>, paged by
         * cursor; the archived ones too with <code>include_archived=true</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CustomersListPage> list(
                final CustomersListOptions options, final RequestOptions requestOptions) {
            ApiResponse<CustomerList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a customer
         *
         * <p>Answers the customer created. A company needs a <code>name</code>; an individual a
         * <code>first_name</code>, a <code>last_name</code> and a billing country, its <code>name
         * </code> made of them. <code>currency</code> is one of the tenant's, else set by the
         * customer's first subscription, invoice or wallet credit, and fixed once it has one of
         * them; the invoicing entity is the tenant's default unless <code>invoicing.entity</code>
         * names another. An <code>external_id</code> another customer has is refused (<code>
         * 409 code_taken</code> at <code>/external_id</code>). With <code>signup</code>, the
         * customer is subscribed to a product family's sign-up plan in the same transaction: a plan
         * that cannot sign it up refuses the customer too (<code>422</code> under <code>/signup
         * </code>).
         *
         * @param createCustomer the request body
         * @return the status, headers and body
         */
        public ApiResponse<Customer> create(final CreateCustomer createCustomer) {
            return create(createCustomer, CustomersCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a customer
         *
         * <p>Answers the customer created. A company needs a <code>name</code>; an individual a
         * <code>first_name</code>, a <code>last_name</code> and a billing country, its <code>name
         * </code> made of them. <code>currency</code> is one of the tenant's, else set by the
         * customer's first subscription, invoice or wallet credit, and fixed once it has one of
         * them; the invoicing entity is the tenant's default unless <code>invoicing.entity</code>
         * names another. An <code>external_id</code> another customer has is refused (<code>
         * 409 code_taken</code> at <code>/external_id</code>). With <code>signup</code>, the
         * customer is subscribed to a product family's sign-up plan in the same transaction: a plan
         * that cannot sign it up refuses the customer too (<code>422</code> under <code>/signup
         * </code>).
         *
         * @param createCustomer the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Customer> create(
                final CreateCustomer createCustomer, final CustomersCreateOptions options) {
            return create(createCustomer, options, RequestOptions.none());
        }

        /**
         * Create a customer
         *
         * <p>Answers the customer created. A company needs a <code>name</code>; an individual a
         * <code>first_name</code>, a <code>last_name</code> and a billing country, its <code>name
         * </code> made of them. <code>currency</code> is one of the tenant's, else set by the
         * customer's first subscription, invoice or wallet credit, and fixed once it has one of
         * them; the invoicing entity is the tenant's default unless <code>invoicing.entity</code>
         * names another. An <code>external_id</code> another customer has is refused (<code>
         * 409 code_taken</code> at <code>/external_id</code>). With <code>signup</code>, the
         * customer is subscribed to a product family's sign-up plan in the same transaction: a plan
         * that cannot sign it up refuses the customer too (<code>422</code> under <code>/signup
         * </code>).
         *
         * @param createCustomer the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Customer> create(
                final CreateCustomer createCustomer, final RequestOptions requestOptions) {
            return create(createCustomer, CustomersCreateOptions.none(), requestOptions);
        }

        /**
         * Create a customer
         *
         * <p>Answers the customer created. A company needs a <code>name</code>; an individual a
         * <code>first_name</code>, a <code>last_name</code> and a billing country, its <code>name
         * </code> made of them. <code>currency</code> is one of the tenant's, else set by the
         * customer's first subscription, invoice or wallet credit, and fixed once it has one of
         * them; the invoicing entity is the tenant's default unless <code>invoicing.entity</code>
         * names another. An <code>external_id</code> another customer has is refused (<code>
         * 409 code_taken</code> at <code>/external_id</code>). With <code>signup</code>, the
         * customer is subscribed to a product family's sign-up plan in the same transaction: a plan
         * that cannot sign it up refuses the customer too (<code>422</code> under <code>/signup
         * </code>).
         *
         * @param createCustomer the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Customer> create(
                final CreateCustomer createCustomer,
                final CustomersCreateOptions options,
                final RequestOptions requestOptions) {
            return Customers.this.exchangeCreate(createCustomer, options, requestOptions).sendRaw();
        }

        /**
         * Get a customer
         *
         * <p>By id or external id; an archived one too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Customer> retrieve(final String idOrExternalId) {
            return retrieve(idOrExternalId, RequestOptions.none());
        }

        /**
         * Get a customer
         *
         * <p>By id or external id; an archived one too.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Customer> retrieve(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return Customers.this.exchangeRetrieve(idOrExternalId, requestOptions).sendRaw();
        }

        /**
         * Update a customer
         *
         * <p>A JSON merge patch of the customer as written (<code>POST /customers</code>): a field
         * left out is unchanged, <code>null</code> clears it, an object (an address, <code>tax
         * </code>, <code>invoicing</code>, <code>custom_properties</code>) is merged field by field
         * and a list is replaced.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param updateCustomer the request body
         * @return the status, headers and body
         */
        public ApiResponse<Customer> update(
                final String idOrExternalId, final UpdateCustomer updateCustomer) {
            return update(idOrExternalId, updateCustomer, RequestOptions.none());
        }

        /**
         * Update a customer
         *
         * <p>A JSON merge patch of the customer as written (<code>POST /customers</code>): a field
         * left out is unchanged, <code>null</code> clears it, an object (an address, <code>tax
         * </code>, <code>invoicing</code>, <code>custom_properties</code>) is merged field by field
         * and a list is replaced.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param updateCustomer the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Customer> update(
                final String idOrExternalId,
                final UpdateCustomer updateCustomer,
                final RequestOptions requestOptions) {
            return Customers.this
                    .exchangeUpdate(idOrExternalId, updateCustomer, requestOptions)
                    .sendRaw();
        }

        /**
         * Archive a customer
         *
         * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in
         * trial or waiting for its activation is refused: cancel them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Customer> archive(final String idOrExternalId) {
            return archive(idOrExternalId, CustomersArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a customer
         *
         * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in
         * trial or waiting for its activation is refused: cancel them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Customer> archive(
                final String idOrExternalId, final CustomersArchiveOptions options) {
            return archive(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Archive a customer
         *
         * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in
         * trial or waiting for its activation is refused: cancel them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Customer> archive(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return archive(idOrExternalId, CustomersArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a customer
         *
         * <p>Nothing linked to it is deleted. A customer with a subscription that is active, in
         * trial or waiting for its activation is refused: cancel them first.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Customer> archive(
                final String idOrExternalId,
                final CustomersArchiveOptions options,
                final RequestOptions requestOptions) {
            return Customers.this
                    .exchangeArchive(idOrExternalId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * List a customer's payment method options
         *
         * <p>The payment methods the customer may set up with <code>POST …/payment-method-setups
         * </code>, per the providers of their invoicing entity.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PaymentMethodOptionList> listPaymentMethodOptions(
                final String idOrExternalId) {
            return listPaymentMethodOptions(idOrExternalId, RequestOptions.none());
        }

        /**
         * List a customer's payment method options
         *
         * <p>The payment methods the customer may set up with <code>POST …/payment-method-setups
         * </code>, per the providers of their invoicing entity.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PaymentMethodOptionList> listPaymentMethodOptions(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return Customers.this
                    .exchangeListPaymentMethodOptions(idOrExternalId, requestOptions)
                    .sendRaw();
        }

        /**
         * Start a payment method set-up
         *
         * <p>The page to send the customer's browser to, to add a card or a direct debit mandate
         * from your own UI. They come back to <code>return_url</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param paymentMethodSetupInput the request body
         * @return the status, headers and body
         */
        public ApiResponse<PaymentMethodSetup> createPaymentMethodSetup(
                final String idOrExternalId,
                final PaymentMethodSetupInput paymentMethodSetupInput) {
            return createPaymentMethodSetup(
                    idOrExternalId,
                    paymentMethodSetupInput,
                    CustomersCreatePaymentMethodSetupOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Start a payment method set-up
         *
         * <p>The page to send the customer's browser to, to add a card or a direct debit mandate
         * from your own UI. They come back to <code>return_url</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param paymentMethodSetupInput the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PaymentMethodSetup> createPaymentMethodSetup(
                final String idOrExternalId,
                final PaymentMethodSetupInput paymentMethodSetupInput,
                final CustomersCreatePaymentMethodSetupOptions options) {
            return createPaymentMethodSetup(
                    idOrExternalId, paymentMethodSetupInput, options, RequestOptions.none());
        }

        /**
         * Start a payment method set-up
         *
         * <p>The page to send the customer's browser to, to add a card or a direct debit mandate
         * from your own UI. They come back to <code>return_url</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param paymentMethodSetupInput the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PaymentMethodSetup> createPaymentMethodSetup(
                final String idOrExternalId,
                final PaymentMethodSetupInput paymentMethodSetupInput,
                final RequestOptions requestOptions) {
            return createPaymentMethodSetup(
                    idOrExternalId,
                    paymentMethodSetupInput,
                    CustomersCreatePaymentMethodSetupOptions.none(),
                    requestOptions);
        }

        /**
         * Start a payment method set-up
         *
         * <p>The page to send the customer's browser to, to add a card or a direct debit mandate
         * from your own UI. They come back to <code>return_url</code>.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param paymentMethodSetupInput the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PaymentMethodSetup> createPaymentMethodSetup(
                final String idOrExternalId,
                final PaymentMethodSetupInput paymentMethodSetupInput,
                final CustomersCreatePaymentMethodSetupOptions options,
                final RequestOptions requestOptions) {
            return Customers.this
                    .exchangeCreatePaymentMethodSetup(
                            idOrExternalId, paymentMethodSetupInput, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Issue a portal token
         *
         * <p>A token opening the customer portal, or reading the customer's billing state from a
         * browser with the read scope. The body may be left out: a day, every scope.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createPortalToken the request body
         * @return the status, headers and body
         */
        public ApiResponse<PortalToken> createPortalToken(
                final String idOrExternalId, final CreatePortalToken createPortalToken) {
            return createPortalToken(
                    idOrExternalId,
                    createPortalToken,
                    CustomersCreatePortalTokenOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Issue a portal token
         *
         * <p>A token opening the customer portal, or reading the customer's billing state from a
         * browser with the read scope. The body may be left out: a day, every scope.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createPortalToken the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PortalToken> createPortalToken(
                final String idOrExternalId,
                final CreatePortalToken createPortalToken,
                final CustomersCreatePortalTokenOptions options) {
            return createPortalToken(
                    idOrExternalId, createPortalToken, options, RequestOptions.none());
        }

        /**
         * Issue a portal token
         *
         * <p>A token opening the customer portal, or reading the customer's billing state from a
         * browser with the read scope. The body may be left out: a day, every scope.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createPortalToken the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PortalToken> createPortalToken(
                final String idOrExternalId,
                final CreatePortalToken createPortalToken,
                final RequestOptions requestOptions) {
            return createPortalToken(
                    idOrExternalId,
                    createPortalToken,
                    CustomersCreatePortalTokenOptions.none(),
                    requestOptions);
        }

        /**
         * Issue a portal token
         *
         * <p>A token opening the customer portal, or reading the customer's billing state from a
         * browser with the read scope. The body may be left out: a day, every scope.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param createPortalToken the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PortalToken> createPortalToken(
                final String idOrExternalId,
                final CreatePortalToken createPortalToken,
                final CustomersCreatePortalTokenOptions options,
                final RequestOptions requestOptions) {
            return Customers.this
                    .exchangeCreatePortalToken(
                            idOrExternalId, createPortalToken, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Restore an archived customer
         *
         * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
         * customer changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Customer> unarchive(final String idOrExternalId) {
            return unarchive(
                    idOrExternalId, CustomersUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Restore an archived customer
         *
         * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
         * customer changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Customer> unarchive(
                final String idOrExternalId, final CustomersUnarchiveOptions options) {
            return unarchive(idOrExternalId, options, RequestOptions.none());
        }

        /**
         * Restore an archived customer
         *
         * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
         * customer changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Customer> unarchive(
                final String idOrExternalId, final RequestOptions requestOptions) {
            return unarchive(idOrExternalId, CustomersUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Restore an archived customer
         *
         * <p>Brings the customer back into lists and new uses, and answers it. Restoring a live
         * customer changes nothing.
         *
         * @param idOrExternalId the {@code id_or_external_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Customer> unarchive(
                final String idOrExternalId,
                final CustomersUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return Customers.this
                    .exchangeUnarchive(idOrExternalId, options, requestOptions)
                    .sendRaw();
        }
    }
}
