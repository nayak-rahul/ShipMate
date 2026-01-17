# ShipMate
ShipMate is an in-memory, concurrent, peer-to-peer parcel delivery system designed to connect customers with available drivers for on-demand deliveries.
The system manages the complete lifecycle of an order—from creation and auto-assignment to pickup, delivery, cancellation, and post-delivery feedback—while ensuring correctness under concurrent operations.

The platform supports onboarding of customers and drivers, automatic assignment of orders to drivers based on configurable strategies, and real-time visibility into system state through query APIs and console commands.

Key Features

Customer & Driver Onboarding

Register customers and drivers dynamically.

Drivers are assumed to be available 24×7 unless actively handling an order.

Order Lifecycle Management

Customers can create and cancel orders.

Orders progress through well-defined states: CREATED → ASSIGNED → PICKED_UP → DELIVERED.

Orders cannot be canceled once picked up.

Strategy-Driven Auto-Assignment

Orders are automatically assigned to available drivers using a pluggable assignment strategy.

FIFO is the default strategy, with easy extensibility for future strategies (e.g., rating-based, priority-based).

Concurrency-Safe Design

Fine-grained locking at the order and driver level.

Guarantees:

One driver can handle only one order at a time.

An order is never assigned to multiple drivers.

Safe handling of race conditions between assignment, pickup, cancellation, and timeout.

Configurable Order Timeout

If an order is not picked up within a configurable time window (default 30 minutes), it is automatically canceled.

Timeout value can be modified at runtime via console commands.

Assigned drivers are safely released when a timeout occurs.

Notifications (Mocked)

Customers receive notifications for order events such as assignment, pickup, delivery, and cancellation.

Supports multiple notification vendors (Email, SMS) via a clean abstraction.

Ratings & Driver Performance

Customers can rate drivers after successful delivery.

Driver ratings are aggregated safely and exposed via query APIs.

Dashboards & System Visibility

View all orders with current status and assigned driver.

View all drivers with availability status and active orders.

Dashboard views to list top drivers by:

Average rating

Number of completed deliveries

Console-Driven Demo Interface

Interactive command-line interface for testing and demonstration.

Allows evaluators to simulate real workflows without any UI or REST layer.

Design Principles

Separation of Concerns: Command services handle state changes, query services handle read-only views.

Extensibility: Strategy pattern used for assignment and dashboards.

Thread Safety: Per-entity locking avoids global contention while preserving correctness.

Fail-Fast & Graceful Handling: Invalid operations are rejected with clear errors.

Demo-Friendly: Fully runnable and observable via console commands.

Scope & Assumptions

Entirely in-memory (no external databases).

Travel time and location-based routing are intentionally ignored.

Notification services are mocked for demonstration purposes.

Designed for correctness and clarity over production-scale optimizations.
