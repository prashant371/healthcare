# HomeCure Platform - Architecture

## Architecture decision
Use a modular monolith for the first production release. This keeps deployment and operations manageable while preserving clear domain boundaries. Split services only when scale or team ownership justifies it.

## Applications
1. Android: Kotlin, Jetpack Compose, MVVM, repository pattern, coroutines/Flow, Retrofit/OkHttp, Navigation Compose, secure token storage.
2. Backend: Java LTS, Spring Boot, Spring Security, Spring Data JPA, Bean Validation, Flyway, PostgreSQL, OpenAPI.
3. Admin Console: responsive web application using the same backend APIs and role/permission model.
4. Realtime: WebSocket/STOMP or a documented equivalent for chat and booking status events; REST remains the source of truth.

## Backend domain modules
- identity: users, roles, authentication, OTP challenges, refresh-token lifecycle
- customer: profile, patient/beneficiary details, addresses, consent
- provider: provider profile, qualifications, documents, verification, service capabilities, availability and coverage
- catalogue: services, categories, service options, equipment inventory and rental products
- booking: requirements, booking lifecycle, assignments and status history
- matching: eligibility filtering, ranked recommendations, admin override, assignment locking
- communication: booking-scoped conversations, messages, reports, masked-call integration
- payment: gateway orders, webhook verification, refunds, cash collection records
- finance: immutable ledger entries, commissions, provider payable, settlement and reconciliation
- subscription: provider plans, subscriptions, renewals and entitlements
- notification: push notification registration and delivery records
- support: tickets, disputes and incidents
- admin/audit: role-scoped operations and append-only audit events

## Key design constraints
- PostgreSQL is the system of record. Do not use client-side state as authoritative booking/payment state.
- Use UUID primary keys, UTC timestamps, explicit status enums and database constraints.
- Store money as integer minor units (paise) with currency code; never use floating-point arithmetic for money.
- Use Flyway migrations. Do not rely on Hibernate auto-DDL in production.
- Use DTOs at API boundaries; never serialize JPA entities directly.
- Validate every state transition server-side.
- Apply object-level authorization: customers can access only their own records; providers only the jobs and minimum patient details assigned to them; admins only the operations granted by their permissions.
- Use idempotency keys for booking creation, payment order creation, webhook processing and cash collection posting.
- Verify payment gateway signatures server-side. A mobile success callback alone is not proof of payment.
- Store secrets in environment/secret management, never in Git.
- Keep uploaded identity/medical documents private; issue short-lived authorized download links.
- Log security and financial events without logging OTPs, access tokens, full payment credentials or unnecessary medical details.

## Booking lifecycle
REQUESTED -> MATCHING -> ASSIGNED -> ACCEPTED -> CONFIRMED -> IN_PROGRESS -> COMPLETED -> SETTLED

Alternative terminal/exception states include CANCELLED, REJECTED, EXPIRED and DISPUTED. Transitions are validated by the backend and written to booking_status_history.

Equipment rental uses a separate lifecycle, including requested, reserved, payment/deposit status, dispatched, delivered, active rental, pickup requested, returned, inspected and closed.

## Assignment
Eligibility gates (verified provider, required qualification/capability, service area, availability and no conflicting assignment) are hard filters. Only eligible providers are scored for distance, experience, rating and reliability. The scoring weights are configurable. Admin can override with a recorded reason. Assignment must be concurrency-safe so only one provider can hold a confirmed assignment.

## Payment and finance
- Online: create gateway order on server, verify callback/webhook signature, process webhooks idempotently, reconcile gateway settlement.
- Cash: only an authorized HomeCure representative/admin records collection against a booking and issues a receipt. Capture collector identity, amount, time, method and receipt reference.
- Commission, subscription fees, tax, gateway charges, refunds and provider payable are separate ledger components.
- Never silently edit posted financial entries; use reversals/adjustments.
- Provider payouts/marketplace split settlement depend on gateway approval and the legal/business arrangement. Do not assume a normal merchant account can hold and distribute third-party funds.

## Contact mediation
Use booking-scoped in-app chat and an approved masked telephony provider if enabled. Keep personal phone/email fields private by default. Anti-abuse detection must be proportionate and reviewed; do not block legitimate clinical communication or emergency escalation.

## Environments
- local: Docker Compose PostgreSQL and backend; Android emulator points to host gateway.
- staging: isolated database, test payment credentials, test OTP provider and non-production notifications.
- production: managed PostgreSQL with backups, TLS, monitoring, secret manager, restricted admin access and operational runbooks.

## Repository layout (target)
- android-app/
- backend/
- admin-panel/
- docs/
- infra/

The existing root static website remains intact during initial app development. Reuse its brand identity and service catalogue, but do not mistake its static HTML/JavaScript for a backend.
