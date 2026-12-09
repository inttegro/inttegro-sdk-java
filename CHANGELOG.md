# Changelog

## Unreleased

## 13.0.1 - 2026-12-09

- Fixed javadoc `{@link}` targets broken by the v13.0.0 type renames so the release publish job can generate docs.

## 13.0.0 - 2026-12-09

- Breaking: dropped redundant package type prefixes across generated models and params.
- Breaking: aligned balance-transaction models to the public contract, including payment amount partitions.

## 12.2.0 - 2026-12-04

- Added typed coupon, discount, and promotion resources covering their complete
  public operation sets.

## 12.1.0 - 2026-12-02

- Added strongly typed payout settings operations for configuring GHS amount
  limits and selecting the balance-transaction aging specification.

## 12.0.0 - 2026-11-23

- Breaking: removed provider-specific Chime delivery-event fields and the
  internal email-event ingestion model from the public SDK.
- Breaking: removed private document-delivery failure details.
- Replaced the application capability map with a typed projection.
- Added typed lookup of effective, non-secret Chime delivery settings.

## 11.1.0 - 2026-11-07

- Added typed response-projection metadata with resource-level `pick` and
  `omit` selections.
- Restricted idempotency keys to request metadata and the `Idempotency-Key`
  header.

## 11.0.0 - 2026-11-06

- Breaking: renamed the children-policy and operating-policy balance-transaction
  aging identifier from `public_id` to `id` to match the public API contract.
- Added active children-policy projections to typed application create, lookup,
  and update responses.
- Added immutable version lookup and page history for children and operating
  policies.
- Added typed payout balance-transaction allocation statuses.

## 10.1.0 - 2026-11-05

- Added typed private-beta children-policy lookup and operating-policy create,
  lookup, and versioned update endpoints.
- Added typed operating-policy selection to application create and update,
  together with gated operating-policy projections on application responses.

## 10.0.0 - 2026-10-14

- Breaking: replaced the legacy flat payout minimum with typed
  `limits.amount.min` and `limits.amount.max` values.
- Breaking: reshaped application placement relationships around a typed parent
  identity.
- Added typed payment and payout capability lookup for the authenticated app.
- Added payment receipt data separately from invoice data.

## 9.0.0 - 2026-10-05

- Breaking: replaced the payout status `invalid` with `failed`.
- Added typed payout failure details with a stable reason, caller-safe detail,
  retry guidance, and a separate lifecycle timestamp.
- Added the application-scoped financial-account fingerprint to typed
  responses.

## 8.3.0 - 2026-10-03

- Added typed hosted Buy-page text overrides to Purchase Intent create,
  update, and response models, including explicit default restoration through
  the wire-shaped update overload.

## 8.2.0 - 2026-10-01

- Added typed fixed and customer-selected catalog price definitions, suggested
  contribution amounts, and order line items that couple a catalog price with
  the amount selected by the customer.

## 8.1.0 - 2026-09-27

- Added the required application-scoped customer fingerprint to typed customer
  responses for possible duplicate-record detection.

## 8.0.0 - 2026-09-23

- Breaking: replaced payout `balanceTransactions` ID strings with typed
  contribution objects containing the source transaction's original amount and
  the exact amount allocated to the payout.
- Added complete payment balance-transaction allocation history together with
  available, pending, and spent amount partitions.

## 7.1.0 - 2026-09-21

- Added typed search across customers, financial accounts, orders, payouts, and
  products, including filters, facets, sorting, cursor pagination, totals, and
  freshness metadata.
- Added typed verification purposes for OTP initiation requests.

## 7.0.0 - 2026-09-14

- Breaking: replaced payout maps and generic payloads with named request,
  response, settings, page, error, and destination models.
- Made `ghs` the explicit supported payout-destination field and exposed payout
  timestamps as `OffsetDateTime` values.
- Removed server-internal purchase-intent activity response models and exposed
  refund order and cancellation context.

## 6.1.0 - 2026-09-12

- Added opt-in response envelopes that expose status, headers, request IDs,
  retry hints, and response metadata without changing existing resource return
  values.
- Added fluent domain helpers for common resource state and actionability checks.

## 6.0.0 - 2026-09-10

- Breaking: replaced generic maps with named models for balances, purchase intents, products, payment methods, payments, and orders.
- Breaking: exposed API timestamps as `OffsetDateTime` values and accepted them in timestamp request builders.

## 5.2.0 - 2026-09-06

- Added opt-in, typed error reporting to application-owned collectors with privacy-safe payloads, stable fingerprints, isolated reporter failures, and no reporting work when unconfigured.

## 5.1.0 - 2026-09-04

- Added vendor-neutral OpenTelemetry spans for logical SDK operations, HTTP attempts, response receipt, decoding, and safe failure categories.
- Added W3C trace-context propagation plus global or per-client OpenTelemetry configuration.
- Kept request bodies, credentials, resource identifiers, dynamic URLs, and exception details out of telemetry.

## 5.0.0 - 2026-09-03

- Breaking: moved wallet types into `com.inttegro.wallets`.
- Breaking: moved financial-account bank types into `com.inttegro.bankaccounts`.
- Kept payment-method bank snapshots in `com.inttegro.paymentmethods` as a separate domain concept.

## 4.1.0 - 2026-09-03

- Added the referenced product ID to returned catalog prices.

## 4.0.0 - 2026-09-03

- Breaking: replaced the catch-all `ApiEnums` constants with native enums in their domain packages.
- Breaking: consolidated Chime, broadcast, and schedule types in `com.inttegro.chimes`.
- Breaking: moved payment lifecycle types from `com.inttegro.orders` to `com.inttegro.payments` and payment-method constants to `com.inttegro.paymentmethods`.
- Breaking: replaced the catch-all `com.inttegro.common` package with the focused `com.inttegro.money` package.
- Typed enum-backed request and response fields instead of exposing raw strings.
- Added typed OTP request builders and nested verification and transmission objects.
- Separated request `AmountParams` and `PriceParams` from returned `Amount` and `Price` values.

## 3.0.1 - 2026-09-03

- Corrected the transport user agent and installation examples to match the released package.

## 3.0.0 - 2026-09-03

- Breaking: resource methods now return concrete domain objects and pages instead of response wrapper classes.
- Breaking: removed public response classes and renamed payment result status constants to `PaymentResultStatus`.

## 2.0.0 - 2026-09-02

- Breaking: renamed the primary client to `com.inttegro.Client`.
- Breaking: replaced public `*Models` container classes with domain packages such as `com.inttegro.customers`, `com.inttegro.orders`, and `com.inttegro.refunds`.

## 1.0.0 - 2026-09-01

- Breaking: renamed the Maven coordinates, Java packages, and client type to `com.inttegro:inttegro-sdk-java`, `com.inttegro.inttegro`, and `InttegroClient`.
- Aligned documentation, examples, and the transport user agent with the public Inttegro service name.
