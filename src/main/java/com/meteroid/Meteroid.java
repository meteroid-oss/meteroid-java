// this file is @generated
package com.meteroid;

import com.meteroid.api.AddOns;
import com.meteroid.api.Adoption;
import com.meteroid.api.Ai;
import com.meteroid.api.CancellationFlow;
import com.meteroid.api.CheckoutSessions;
import com.meteroid.api.ConnectedAccounts;
import com.meteroid.api.Coupons;
import com.meteroid.api.CreditNotes;
import com.meteroid.api.CreditUnits;
import com.meteroid.api.Credits;
import com.meteroid.api.CustomPropertyDefinitions;
import com.meteroid.api.Customers;
import com.meteroid.api.Entitlements;
import com.meteroid.api.Events;
import com.meteroid.api.FeatureRequests;
import com.meteroid.api.Features;
import com.meteroid.api.Invoices;
import com.meteroid.api.InvoicingEntities;
import com.meteroid.api.Licenses;
import com.meteroid.api.ManagedQuantities;
import com.meteroid.api.Me;
import com.meteroid.api.Metrics;
import com.meteroid.api.OauthApps;
import com.meteroid.api.Offers;
import com.meteroid.api.Plans;
import com.meteroid.api.PricingPages;
import com.meteroid.api.ProductFamilies;
import com.meteroid.api.Products;
import com.meteroid.api.Quotes;
import com.meteroid.api.RateCards;
import com.meteroid.api.ResourceTypes;
import com.meteroid.api.Resources;
import com.meteroid.api.Rollouts;
import com.meteroid.api.SpendLimits;
import com.meteroid.api.Subscriptions;
import com.meteroid.api.TenantApi;
import com.meteroid.api.Usage;
import com.meteroid.api.Webhooks;
import com.meteroid.internal.MeteroidAuth;
import com.meteroid.internal.MeteroidHttpClient;

import okhttp3.HttpUrl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The Meteroid client, blocking: {@link #async()} has the same methods returning futures, and
 * {@link #withRawResponse()} the same methods returning the status and headers along with the body.
 * Close it to release its threads and connections.
 *
 * <pre>{@code
 * try (Meteroid client = Meteroid.fromEnv()) {
 *     // client.<resource>().<method>(...)
 * }
 * }</pre>
 *
 * <p>Without an API key, the client reads {@value MeteroidOptions#API_KEY_ENV}, and {@value
 * MeteroidOptions#BASE_URL_ENV} overrides the base URL, {@link #DEFAULT_BASE_URL} otherwise.
 */
public final class Meteroid implements AutoCloseable {
    private static final Map<String, MeteroidAuth.Scheme> SECURITY_SCHEMES =
            Map.ofEntries(Map.entry("bearer_auth", new MeteroidAuth.Scheme("bearer", null, null)));

    /** The base URL of the API when neither the options nor the environment set one. */
    public static final String DEFAULT_BASE_URL = "https://api.meteroid.com";

    private final MeteroidOptions options;
    private final MeteroidHttpClient httpClient;
    private final WithRawResponse withRawResponse;
    private final MeteroidAsync async;
    private final AddOns addOns;
    private final Adoption adoption;
    private final Ai ai;
    private final CancellationFlow cancellationFlow;
    private final CheckoutSessions checkoutSessions;
    private final ConnectedAccounts connectedAccounts;
    private final Coupons coupons;
    private final CreditNotes creditNotes;
    private final CreditUnits creditUnits;
    private final Credits credits;
    private final CustomPropertyDefinitions customPropertyDefinitions;
    private final Customers customers;
    private final Entitlements entitlements;
    private final Events events;
    private final FeatureRequests featureRequests;
    private final Features features;
    private final Invoices invoices;
    private final InvoicingEntities invoicingEntities;
    private final Licenses licenses;
    private final ManagedQuantities managedQuantities;
    private final Me me;
    private final Metrics metrics;
    private final OauthApps oauthApps;
    private final Offers offers;
    private final Plans plans;
    private final PricingPages pricingPages;
    private final ProductFamilies productFamilies;
    private final Products products;
    private final Quotes quotes;
    private final RateCards rateCards;
    private final ResourceTypes resourceTypes;
    private final Resources resources;
    private final Rollouts rollouts;
    private final SpendLimits spendLimits;
    private final Subscriptions subscriptions;
    private final TenantApi tenantApi;
    private final Usage usage;
    private final Webhooks webhooks;

    /**
     * A client with the default options, its API key and base URL read from the environment.
     *
     * @return the client
     */
    public static Meteroid fromEnv() {
        return new Meteroid(MeteroidOptions.builder().build());
    }

    /**
     * A client with the default options.
     *
     * @param apiKey your API key, or null to read {@value MeteroidOptions#API_KEY_ENV}
     */
    public Meteroid(String apiKey) {
        this(apiKey, MeteroidOptions.builder().build());
    }

    /**
     * A client with custom options.
     *
     * @param apiKey your API key, or null for that of the options, else {@value
     *     MeteroidOptions#API_KEY_ENV}
     * @param options the options
     */
    public Meteroid(String apiKey, MeteroidOptions options) {
        this(apiKey == null ? options : options.toBuilder().apiKey(apiKey).build());
    }

    /**
     * A client with custom options.
     *
     * @param options the options; the environment supplies the API key and base URL they leave out
     */
    public Meteroid(MeteroidOptions options) {
        this.options = options;
        String baseUrl =
                options.baseUrl()
                        .orElseGet(() -> env(MeteroidOptions.BASE_URL_ENV, DEFAULT_BASE_URL));
        HttpUrl parsedUrl = HttpUrl.parse(baseUrl);
        if (parsedUrl == null) {
            throw new IllegalArgumentException("Invalid base URL: " + baseUrl);
        }
        String apiKey = options.apiKey().orElseGet(() -> env(MeteroidOptions.API_KEY_ENV, null));
        Map<String, String> defaultHeaders = new LinkedHashMap<>();
        defaultHeaders.put("User-Agent", "meteroid-java/" + Version.VERSION);
        defaultHeaders.putAll(options.headers());
        MeteroidAuth auth =
                new MeteroidAuth(
                        SECURITY_SCHEMES, List.of(List.of("bearer_auth")), apiKey, options);
        this.httpClient = new MeteroidHttpClient(parsedUrl, defaultHeaders, options, auth);
        this.addOns = new AddOns(httpClient);
        this.adoption = new Adoption(httpClient);
        this.ai = new Ai(httpClient);
        this.cancellationFlow = new CancellationFlow(httpClient);
        this.checkoutSessions = new CheckoutSessions(httpClient);
        this.connectedAccounts = new ConnectedAccounts(httpClient);
        this.coupons = new Coupons(httpClient);
        this.creditNotes = new CreditNotes(httpClient);
        this.creditUnits = new CreditUnits(httpClient);
        this.credits = new Credits(httpClient);
        this.customPropertyDefinitions = new CustomPropertyDefinitions(httpClient);
        this.customers = new Customers(httpClient);
        this.entitlements = new Entitlements(httpClient);
        this.events = new Events(httpClient);
        this.featureRequests = new FeatureRequests(httpClient);
        this.features = new Features(httpClient);
        this.invoices = new Invoices(httpClient);
        this.invoicingEntities = new InvoicingEntities(httpClient);
        this.licenses = new Licenses(httpClient);
        this.managedQuantities = new ManagedQuantities(httpClient);
        this.me = new Me(httpClient);
        this.metrics = new Metrics(httpClient);
        this.oauthApps = new OauthApps(httpClient);
        this.offers = new Offers(httpClient);
        this.plans = new Plans(httpClient);
        this.pricingPages = new PricingPages(httpClient);
        this.productFamilies = new ProductFamilies(httpClient);
        this.products = new Products(httpClient);
        this.quotes = new Quotes(httpClient);
        this.rateCards = new RateCards(httpClient);
        this.resourceTypes = new ResourceTypes(httpClient);
        this.resources = new Resources(httpClient);
        this.rollouts = new Rollouts(httpClient);
        this.spendLimits = new SpendLimits(httpClient);
        this.subscriptions = new Subscriptions(httpClient);
        this.tenantApi = new TenantApi(httpClient);
        this.usage = new Usage(httpClient);
        this.webhooks = new Webhooks(httpClient);
        this.withRawResponse = new WithRawResponse();
        this.async = new MeteroidAsync(this);
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? fallback : value;
    }

    /**
     * The options of this client.
     *
     * @return the options
     */
    public MeteroidOptions options() {
        return options;
    }

    /**
     * The same operations without blocking, sharing this client's connections.
     *
     * @return the async client
     */
    public MeteroidAsync async() {
        return async;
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
     * Releases the threads and connections of the client, unless they belong to one given in the
     * options.
     */
    @Override
    public void close() {
        httpClient.close();
    }

    /**
     * The {@code add_ons} operations.
     *
     * @return the operations
     */
    public AddOns addOns() {
        return addOns;
    }

    /**
     * The {@code adoption} operations.
     *
     * @return the operations
     */
    public Adoption adoption() {
        return adoption;
    }

    /**
     * The {@code ai} operations.
     *
     * @return the operations
     */
    public Ai ai() {
        return ai;
    }

    /**
     * The {@code cancellation_flow} operations.
     *
     * @return the operations
     */
    public CancellationFlow cancellationFlow() {
        return cancellationFlow;
    }

    /**
     * The {@code checkout_sessions} operations.
     *
     * @return the operations
     */
    public CheckoutSessions checkoutSessions() {
        return checkoutSessions;
    }

    /**
     * The {@code connected_accounts} operations.
     *
     * @return the operations
     */
    public ConnectedAccounts connectedAccounts() {
        return connectedAccounts;
    }

    /**
     * The {@code coupons} operations.
     *
     * @return the operations
     */
    public Coupons coupons() {
        return coupons;
    }

    /**
     * The {@code credit_notes} operations.
     *
     * @return the operations
     */
    public CreditNotes creditNotes() {
        return creditNotes;
    }

    /**
     * The {@code credit_units} operations.
     *
     * @return the operations
     */
    public CreditUnits creditUnits() {
        return creditUnits;
    }

    /**
     * The {@code credits} operations.
     *
     * @return the operations
     */
    public Credits credits() {
        return credits;
    }

    /**
     * The {@code custom_property_definitions} operations.
     *
     * @return the operations
     */
    public CustomPropertyDefinitions customPropertyDefinitions() {
        return customPropertyDefinitions;
    }

    /**
     * The {@code customers} operations.
     *
     * @return the operations
     */
    public Customers customers() {
        return customers;
    }

    /**
     * The {@code entitlements} operations.
     *
     * @return the operations
     */
    public Entitlements entitlements() {
        return entitlements;
    }

    /**
     * The {@code events} operations.
     *
     * @return the operations
     */
    public Events events() {
        return events;
    }

    /**
     * The {@code feature_requests} operations.
     *
     * @return the operations
     */
    public FeatureRequests featureRequests() {
        return featureRequests;
    }

    /**
     * The {@code features} operations.
     *
     * @return the operations
     */
    public Features features() {
        return features;
    }

    /**
     * The {@code invoices} operations.
     *
     * @return the operations
     */
    public Invoices invoices() {
        return invoices;
    }

    /**
     * The {@code invoicing_entities} operations.
     *
     * @return the operations
     */
    public InvoicingEntities invoicingEntities() {
        return invoicingEntities;
    }

    /**
     * The {@code licenses} operations.
     *
     * @return the operations
     */
    public Licenses licenses() {
        return licenses;
    }

    /**
     * The {@code managed_quantities} operations.
     *
     * @return the operations
     */
    public ManagedQuantities managedQuantities() {
        return managedQuantities;
    }

    /**
     * The {@code me} operations.
     *
     * @return the operations
     */
    public Me me() {
        return me;
    }

    /**
     * The {@code metrics} operations.
     *
     * @return the operations
     */
    public Metrics metrics() {
        return metrics;
    }

    /**
     * The {@code oauth_apps} operations.
     *
     * @return the operations
     */
    public OauthApps oauthApps() {
        return oauthApps;
    }

    /**
     * The {@code offers} operations.
     *
     * @return the operations
     */
    public Offers offers() {
        return offers;
    }

    /**
     * The {@code plans} operations.
     *
     * @return the operations
     */
    public Plans plans() {
        return plans;
    }

    /**
     * The {@code pricing_pages} operations.
     *
     * @return the operations
     */
    public PricingPages pricingPages() {
        return pricingPages;
    }

    /**
     * The {@code product_families} operations.
     *
     * @return the operations
     */
    public ProductFamilies productFamilies() {
        return productFamilies;
    }

    /**
     * The {@code products} operations.
     *
     * @return the operations
     */
    public Products products() {
        return products;
    }

    /**
     * The {@code quotes} operations.
     *
     * @return the operations
     */
    public Quotes quotes() {
        return quotes;
    }

    /**
     * The {@code rate_cards} operations.
     *
     * @return the operations
     */
    public RateCards rateCards() {
        return rateCards;
    }

    /**
     * The {@code resource_types} operations.
     *
     * @return the operations
     */
    public ResourceTypes resourceTypes() {
        return resourceTypes;
    }

    /**
     * The {@code resources} operations.
     *
     * @return the operations
     */
    public Resources resources() {
        return resources;
    }

    /**
     * The {@code rollouts} operations.
     *
     * @return the operations
     */
    public Rollouts rollouts() {
        return rollouts;
    }

    /**
     * The {@code spend_limits} operations.
     *
     * @return the operations
     */
    public SpendLimits spendLimits() {
        return spendLimits;
    }

    /**
     * The {@code subscriptions} operations.
     *
     * @return the operations
     */
    public Subscriptions subscriptions() {
        return subscriptions;
    }

    /**
     * The {@code tenant_api} operations.
     *
     * @return the operations
     */
    public TenantApi tenantApi() {
        return tenantApi;
    }

    /**
     * The {@code usage} operations.
     *
     * @return the operations
     */
    public Usage usage() {
        return usage;
    }

    /**
     * The {@code webhooks} operations.
     *
     * @return the operations
     */
    public Webhooks webhooks() {
        return webhooks;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code add_ons} operations.
         *
         * @return the operations
         */
        public AddOns.WithRawResponse addOns() {
            return addOns.withRawResponse();
        }

        /**
         * The {@code adoption} operations.
         *
         * @return the operations
         */
        public Adoption.WithRawResponse adoption() {
            return adoption.withRawResponse();
        }

        /**
         * The {@code ai} operations.
         *
         * @return the operations
         */
        public Ai.WithRawResponse ai() {
            return ai.withRawResponse();
        }

        /**
         * The {@code cancellation_flow} operations.
         *
         * @return the operations
         */
        public CancellationFlow.WithRawResponse cancellationFlow() {
            return cancellationFlow.withRawResponse();
        }

        /**
         * The {@code checkout_sessions} operations.
         *
         * @return the operations
         */
        public CheckoutSessions.WithRawResponse checkoutSessions() {
            return checkoutSessions.withRawResponse();
        }

        /**
         * The {@code connected_accounts} operations.
         *
         * @return the operations
         */
        public ConnectedAccounts.WithRawResponse connectedAccounts() {
            return connectedAccounts.withRawResponse();
        }

        /**
         * The {@code coupons} operations.
         *
         * @return the operations
         */
        public Coupons.WithRawResponse coupons() {
            return coupons.withRawResponse();
        }

        /**
         * The {@code credit_notes} operations.
         *
         * @return the operations
         */
        public CreditNotes.WithRawResponse creditNotes() {
            return creditNotes.withRawResponse();
        }

        /**
         * The {@code credit_units} operations.
         *
         * @return the operations
         */
        public CreditUnits.WithRawResponse creditUnits() {
            return creditUnits.withRawResponse();
        }

        /**
         * The {@code credits} operations.
         *
         * @return the operations
         */
        public Credits.WithRawResponse credits() {
            return credits.withRawResponse();
        }

        /**
         * The {@code custom_property_definitions} operations.
         *
         * @return the operations
         */
        public CustomPropertyDefinitions.WithRawResponse customPropertyDefinitions() {
            return customPropertyDefinitions.withRawResponse();
        }

        /**
         * The {@code customers} operations.
         *
         * @return the operations
         */
        public Customers.WithRawResponse customers() {
            return customers.withRawResponse();
        }

        /**
         * The {@code entitlements} operations.
         *
         * @return the operations
         */
        public Entitlements.WithRawResponse entitlements() {
            return entitlements.withRawResponse();
        }

        /**
         * The {@code events} operations.
         *
         * @return the operations
         */
        public Events.WithRawResponse events() {
            return events.withRawResponse();
        }

        /**
         * The {@code feature_requests} operations.
         *
         * @return the operations
         */
        public FeatureRequests.WithRawResponse featureRequests() {
            return featureRequests.withRawResponse();
        }

        /**
         * The {@code features} operations.
         *
         * @return the operations
         */
        public Features.WithRawResponse features() {
            return features.withRawResponse();
        }

        /**
         * The {@code invoices} operations.
         *
         * @return the operations
         */
        public Invoices.WithRawResponse invoices() {
            return invoices.withRawResponse();
        }

        /**
         * The {@code invoicing_entities} operations.
         *
         * @return the operations
         */
        public InvoicingEntities.WithRawResponse invoicingEntities() {
            return invoicingEntities.withRawResponse();
        }

        /**
         * The {@code licenses} operations.
         *
         * @return the operations
         */
        public Licenses.WithRawResponse licenses() {
            return licenses.withRawResponse();
        }

        /**
         * The {@code managed_quantities} operations.
         *
         * @return the operations
         */
        public ManagedQuantities.WithRawResponse managedQuantities() {
            return managedQuantities.withRawResponse();
        }

        /**
         * The {@code me} operations.
         *
         * @return the operations
         */
        public Me.WithRawResponse me() {
            return me.withRawResponse();
        }

        /**
         * The {@code metrics} operations.
         *
         * @return the operations
         */
        public Metrics.WithRawResponse metrics() {
            return metrics.withRawResponse();
        }

        /**
         * The {@code oauth_apps} operations.
         *
         * @return the operations
         */
        public OauthApps.WithRawResponse oauthApps() {
            return oauthApps.withRawResponse();
        }

        /**
         * The {@code offers} operations.
         *
         * @return the operations
         */
        public Offers.WithRawResponse offers() {
            return offers.withRawResponse();
        }

        /**
         * The {@code plans} operations.
         *
         * @return the operations
         */
        public Plans.WithRawResponse plans() {
            return plans.withRawResponse();
        }

        /**
         * The {@code pricing_pages} operations.
         *
         * @return the operations
         */
        public PricingPages.WithRawResponse pricingPages() {
            return pricingPages.withRawResponse();
        }

        /**
         * The {@code product_families} operations.
         *
         * @return the operations
         */
        public ProductFamilies.WithRawResponse productFamilies() {
            return productFamilies.withRawResponse();
        }

        /**
         * The {@code products} operations.
         *
         * @return the operations
         */
        public Products.WithRawResponse products() {
            return products.withRawResponse();
        }

        /**
         * The {@code quotes} operations.
         *
         * @return the operations
         */
        public Quotes.WithRawResponse quotes() {
            return quotes.withRawResponse();
        }

        /**
         * The {@code rate_cards} operations.
         *
         * @return the operations
         */
        public RateCards.WithRawResponse rateCards() {
            return rateCards.withRawResponse();
        }

        /**
         * The {@code resource_types} operations.
         *
         * @return the operations
         */
        public ResourceTypes.WithRawResponse resourceTypes() {
            return resourceTypes.withRawResponse();
        }

        /**
         * The {@code resources} operations.
         *
         * @return the operations
         */
        public Resources.WithRawResponse resources() {
            return resources.withRawResponse();
        }

        /**
         * The {@code rollouts} operations.
         *
         * @return the operations
         */
        public Rollouts.WithRawResponse rollouts() {
            return rollouts.withRawResponse();
        }

        /**
         * The {@code spend_limits} operations.
         *
         * @return the operations
         */
        public SpendLimits.WithRawResponse spendLimits() {
            return spendLimits.withRawResponse();
        }

        /**
         * The {@code subscriptions} operations.
         *
         * @return the operations
         */
        public Subscriptions.WithRawResponse subscriptions() {
            return subscriptions.withRawResponse();
        }

        /**
         * The {@code tenant_api} operations.
         *
         * @return the operations
         */
        public TenantApi.WithRawResponse tenantApi() {
            return tenantApi.withRawResponse();
        }

        /**
         * The {@code usage} operations.
         *
         * @return the operations
         */
        public Usage.WithRawResponse usage() {
            return usage.withRawResponse();
        }

        /**
         * The {@code webhooks} operations.
         *
         * @return the operations
         */
        public Webhooks.WithRawResponse webhooks() {
            return webhooks.withRawResponse();
        }
    }
}
