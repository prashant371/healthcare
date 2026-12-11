# HomeCure Platform - Product Scope

## Product goal
Build one Android application with role-based Customer and Provider experiences, backed by a centrally managed platform. A separate web Admin Console manages operations, provider verification, assignments, collections, subscriptions and support.

## Existing website service catalogue
The initial catalogue is derived from the current HomeCure website repository. Admins must be able to activate, deactivate and configure each service; prices, coverage and availability are operational data, not hard-coded app constants.

### Care and clinical services
1. Nursing Care at Home
   - Post-surgical care
   - Wound dressing
   - IV administration
   - Patient monitoring
   - Medication management
2. Doctor Consultation at Home
   - General physician
   - Specialist consultation
   - Prescription management
   - Follow-up visits
3. Lab Tests at Home
   - Blood tests
   - Urine analysis
   - ECG
   - HbA1c
   - Thyroid profile
   - Liver function
4. Elderly and Palliative Care
   - Companion care
   - Personal hygiene assistance
   - Mobility assistance
   - Pain-management support (only by appropriately qualified professionals)
   - Emotional support
5. Health Monitoring and Reports
   - Blood pressure monitoring
   - Blood sugar tracking
   - SpO2 monitoring
   - Digital reports
   - Doctor coordination

### Medical equipment rental
- Hospital beds (manual/electric)
- Oxygen concentrators
- Ventilators
- Wheelchairs
- CPAP/BiPAP machines
- Nebulizers

Equipment rental requires its own inventory/availability, rental period, delivery, installation, deposit/fee and return workflow. It must not be modelled as a normal staff appointment.

## User roles
- CUSTOMER: create requirements, manage addresses, book services, pay, track bookings, message support/provider within an active booking, review completed services.
- PROVIDER: apply/register, submit identity and qualification documents, select service capabilities, set availability and service area, receive/accept/reject assignments, update job milestones, view earnings and subscription.
- ADMIN: verify providers, manage catalogue and pricing, match/assign/reassign providers, manage bookings, record authorized cash collections, resolve complaints and manage operational settings.
- SUPPORT: customer/provider support with limited permissions.
- FINANCE_ADMIN: reconcile payments, collections, commissions, subscriptions and settlements.

## Business rules confirmed
- One Android app with separate Customer and Provider login/onboarding and role-specific navigation.
- Hybrid assignment: backend recommends eligible providers; Admin can review, assign and override.
- Hybrid revenue: per-booking commission plus provider subscription plans.
- Cash collection is handled by an authorized HomeCure admin/representative, not the provider.
- Online payment is supported through an approved payment gateway.
- Customer/provider contact should be mediated through in-app messaging and, where configured, masked calling. Do not expose personal phone numbers in ordinary API responses.
- Provider accounts require Admin verification before accepting live bookings.

## Safety and trust requirements
- The app is not an emergency-response service. Show an emergency notice directing users to local emergency services for urgent/life-threatening situations.
- Do not represent the platform as diagnosing or prescribing. Clinical work must be performed by appropriately qualified and verified professionals.
- Restrict patient information to users who need it for an assigned service.
- Record consent, access and important administrative actions.
- Provide cancellation, refund, complaint and incident-reporting workflows.
- Do not promise that technology can prevent all off-platform contact. Use platform value, clear provider terms, auditability and proportionate anti-abuse controls.

## Delivery definition
A feature is complete only when its UI, API, persistence, authorization, error states and relevant automated tests are implemented. External integrations that require merchant credentials, KYC, production approval, paid accounts or real devices must be clearly marked as configuration/acceptance dependencies; never use fake production success responses.
