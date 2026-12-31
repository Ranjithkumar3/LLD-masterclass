# PROGRESS.md

# LLD Masterclass/Lab Progress

## Goal

Build a public, long-term Low-Level Design knowledge base.

The repo starts with a 3-hour focused sprint and later expands into a complete LLD masterclass.

Target outcome:

```text
I should be able to approach LLD problems with a clear structure, correct object modeling, useful design patterns, and practical design tradeoffs.
```

## Current Level

Initial diagnostic rating: `3/10`

Current strengths:

- understands basic idea of classes/entities
- knows repository communicates with DB
- understands SRP at a basic level
- can identify some obvious entities in Parking Lot
- knows concurrency issues may require locking

Current gaps:

- entity vs value object
- interface vs abstract class
- association vs aggregation vs composition
- Open/Closed Principle
- Strategy, Factory, State, Observer
- how to start an LLD problem
- how to design class relationships
- how to explain concurrency beyond “use locks”

## Phase 1: 3-Hour Sprint

| Time | Topic | Status |
|---|---|---|
| 00:00 - 00:15 | LLD approach framework | Completed |
| 00:15 - 00:30 | Entity, value object, DTO, repository | Completed |
| 00:30 - 00:45 | Interface vs abstract class, composition | Completed |
| 00:45 - 01:00 | Association, aggregation, composition | Completed |
| 01:00 - 01:15 | SRP, OCP, DIP | Completed |
| 01:15 - 01:30 | Strategy pattern | Completed |
| 01:30 - 01:45 | Factory and Builder patterns | Completed |
| 01:45 - 02:00 | State and Observer patterns | Completed |
| 02:00 - 02:20 | Parking Lot mini design | Completed |
| 02:20 - 02:40 | BookMyShow mini design | Completed |
| 02:40 - 03:00 | Splitwise mini design and final checklist | Completed |

## Phase 2: Core Masterclass Expansion

| Module | Topic | Status |
|---|---|---|
| 1 | LLD fundamentals | Completed — requirements, scope, entities, relationships, responsibilities, flows, and Car Rental consolidation exercise |
| 2 | OOP modeling | Not Started |
| 3 | SOLID principles | Not Started |
| 4 | Class relationships | Not Started |
| 5 | UML basics | Not Started |
| 6 | Design patterns | Not Started |
| 7 | Concurrency in LLD | Not Started |
| 8 | API and service design | Not Started |
| 9 | Common design mistakes | Not Started |
| 10 | Full cheat sheet | Not Started |

### Module 1 Summary: LLD Fundamentals

- Start with scope, not classes. Ask clarifying questions and state assumptions when requirements are missing.
  - **Library:** physical copies or e-books? Single or multiple branches? Are fines included?
  - **Parking Lot:** vehicle types? Pricing model? Reservations?
  - **BookMyShow:** seat-hold duration? Cancellation policy? Payment methods?
- Separate requirements:
  - **Functional:** what the system does—Library borrows/returns/reserves copies; Parking Lot parks, tickets, pays, and exits; Splitwise adds expenses, calculates splits, and settles balances.
  - **Non-functional:** constraints or quality attributes—a library copy must not be borrowed twice; a BookMyShow seat must not be confirmed for two users; final compatible parking-slot allocation must be consistent.
  - **Out of scope:** deliberately excluded features, such as multi-branch libraries, parking reservations, or Splitwise friend management.
- Identify entities by identity and lifecycle:
  - **Library:** `Book`, `BookCopy`, `Member`, `Loan`, `Reservation`.
  - **Parking Lot:** `ParkingLot`, `ParkingFloor`, `ParkingSlot`, `Vehicle`, `ParkingTicket`.
  - **Splitwise:** `User`, `Group`, `Expense`, `Split`, `Settlement`.
  - Value objects hold descriptive values, such as `Money` or `LoanDueDate`; states belong to entities, such as `BookCopy` availability or `ParkingSlot` occupancy.
- Model relationships with direction: `Book -> BookCopy`, `ParkingFloor -> ParkingSlot`, and `Expense -> Split` are one-to-many; `Member -> Loan` is one-to-many over time.
- Keep responsibilities focused: `LoanService` coordinates borrowing while `BookCopy` controls availability; `SlotAllocationService` reserves a parking slot; `ExpenseService` records an expense while `SplitStrategy` calculates allocations.
- Walk through a main flow and at least one failure path:
  - **Library:** validate, check availability, create loan, mark borrowed.
  - **Parking Lot:** find compatible slot, reserve it, issue ticket; reject when no slot is available.
  - **BookMyShow:** hold seats, take payment, confirm booking; release seats after payment failure or hold expiry.

Core habit: clarify scope -> identify requirements -> model entities and relationships -> assign responsibilities -> explain flows, edge cases, and extensibility.

#### Consolidation Exercise: Car Rental System

Scope: single branch; customers search available cars by category/date range, reserve, pick up, and return cars; staff add cars and mark maintenance. Payments, authentication, delivery, discounts, and multi-branch support are excluded.

Learner answer and review:

- **Functional requirements:** search by category/date range; reserve, pick up, and return a car; staff add/update cars. Correct.
- **Constraints:** prevent overlapping reservations for the same car; keep the assigned car linked to pickup/return. Refined constraint: availability must be checked and reserved atomically for overlapping date ranges.
- **Core entities:** Customer, Car, Staff, Reservation. Added `Rental` to model the pickup-to-return lifecycle. `RentalSystem` is a system boundary, not a core entity; car identity is a fleet ID/VIN, while category and availability are attributes/state.
- **Relationships:** Customer -> Reservation is one-to-many; Car -> Reservation and Car -> Rental are one-to-many over time; Reservation -> Rental is one-to-zero-or-one because a reservation may expire or cancel.
- **Services:** CarSearchService, ReservationService, RentalService, and FleetManagementService. Correct focused responsibility split.
- **Reservation flow:** search by category/date range -> select car -> recheck availability -> atomically create reservation -> confirm or reject. Pickup creates a Rental; return completes it and leaves the car available or under maintenance.
- **Concurrency concern:** two customers attempting overlapping reservations concurrently. Correct.
- **Edge case:** a reserved car becomes under maintenance before pickup; reject pickup and offer a replacement/notification.
- **Extension:** payments. Add a PaymentService that depends on a PaymentMethod interface so payment types vary without changing reservation/rental logic.

## Phase 3: Pattern Deep Dives

| Pattern | Status |
|---|---|
| Strategy | Not Started |
| Factory | Completed — receipt factory selects implementations; service depends on factory interface. Receipt content formatting remains a separate exercise refinement. |
| Abstract Factory | In Progress — breakfast product families are defined; meal assembly does not yet use their products. |
| Builder | Not Started |
| State | Not Started |
| Observer | Not Started |
| Chain of Responsibility | Not Started |
| Decorator | Not Started |
| Adapter | Not Started |
| Singleton | Not Started |

## Phase 4: Problem Catalog

| Problem | Status |
|---|---|
| Parking Lot | Not Started |
| BookMyShow | Not Started |
| Splitwise | Not Started |
| Vending Machine | Not Started |
| Rate Limiter | Not Started |
| Logger | Not Started |
| Elevator System | Not Started |
| Cache | Not Started |

## Sprint Topic Checklist

### 1. LLD Approach Framework

Status: Completed

Exercise:

```text
For Parking Lot, write:
1. 5 clarifying questions
2. 5 core entities
3. 3 main use cases
4. 2 future extensions
```

My Answer:

```text
Clarifying questions:
1. What are the types of vehicles allowed?
2. Does each vehicle type require a dedicated slot, or can any vehicle park in any slot?
3. What is the pricing strategy?
4. How many floors and slots per floor exist by vehicle type?
5. Should customer details, parked vehicles, and parking history be stored?

Core entities:
ParkingLot, ParkingFloor, ParkingSlot, Ticket, Pricing, Vehicle

Main use cases:
1. Park a vehicle and provide a ticket ID.
2. Unpark a vehicle, calculate charges using the ticket, and close the ticket.

Future extensions:
Offers and discounts.
```

Review:

```text
Strong requirement questions and core domain entities. Pricing is usually a strategy or service, not an entity. Add availability as a third use case and describe unparking as closing a paid/completed ticket rather than expiring it.
```

Improved Design Answer:

```text
Core entities: ParkingLot, ParkingFloor, ParkingSlot, Vehicle, ParkingTicket.
Variable behavior: PricingStrategy/FeeCalculator.
Main use cases: park and issue ticket; calculate, pay, and close ticket at exit; view availability.
Future extensions: reservations; multiple payment providers or membership discounts.
```

### 2. Entity, Value Object, DTO, Repository

Status: Completed

Exercise:

```text
For Splitwise, classify:
User
Group
Expense
Money
Split
Balance
ExpenseRequest
```

My Answer:

```text
User - Entity - has a unique identity
Group - Entity - has a unique identity
Expense - Value object - can be used to store data values
Money - Value object - kind of an enum
Split - Value object - does not require a unique identity
Balance - DTO - can be calculated from repository and entity
ExpenseRequest - Repository - fetched from DB
```

Review:

```text
User, Group, and Split were correctly classified. Expense is an entity because it has identity and history. Money is a value object but not an enum. Balance is usually a value object/read-model value. ExpenseRequest is a DTO; a repository is a class such as ExpenseRepository that persists expenses.
```

Improved Design Answer:

```text
Entities: User, Group, Expense.
Value objects: Money, Split, Balance.
DTO: ExpenseRequest.
Repository examples (not listed): UserRepository, GroupRepository, ExpenseRepository.
```

### 3. Interface vs Abstract Class And Composition

Status: Completed

Exercise:

```text
For payment methods like UPI, Card, Wallet, Cash:
1. Would you use interface or abstract class?
2. Why?
3. Where would composition help?
```

My Answer:

```text
1. Interface. They all pay differently and share only the behavior.
2. Add an abstract class called OnlinePayment. UpiPayment, CardPayment, and WalletPayment extend it because they share transactionId and createReceipt() logic. CashPayment does not extend it.
3. UpiPayment has a UpiGateway. CardPayment has a CardValidator.
```

Review:

```text
Correct. PaymentMethod is the common interface. OnlinePayment is an optional abstract class for shared online-payment state and behavior. Both composition examples are clear has-a relationships.
```

Improved Design Answer:

```text
PaymentMethod: interface for pay(amount).
OnlinePayment: abstract class only when online payment types share transactionId and receipt logic.
Composition: UpiPayment has UpiGateway; CardPayment has CardValidator.
```

### 4. Class Relationships

Status: Completed

Exercise:

```text
Classify these BookMyShow relationships:
1. Theatre - Screen
2. Screen - Seat
3. Movie - Show
4. User - Booking
5. Booking - Payment
```

My Answer:

```text
1. Theatre - Screen: Aggregation - whole-part relationship but weak.
2. Screen - Seat: Composition - strong whole-part relationship.
3. Movie - Show: Association - both can be independent.
4. User - Booking: Association - both can be independent.
5. Booking - Payment: Composition - every booking should have a payment.
```

Review:

```text
All classifications are correct. For Booking-Payment, use lifecycle as the reason: payment belongs to the booking in this simplified model. A booking may be pending payment, so payment is not necessarily present at creation.
```

Improved Design Answer:

```text
Theatre-Screen: aggregation; Screen-Seat: composition; Movie-Show: association; User-Booking: association; Booking-Payment: composition in the simplified model.
```

### 5. SOLID

Status: Completed

Exercise:

```text
A BookingService selects seats, calculates price, accepts payment, saves booking, and sends notification.

Split responsibilities into better classes and mention which SOLID principles improve.
```

My Answer:

```text
BookingService - saves a booking
PricingService - calculates price
PaymentService - accepts payment
NotificationService - sends notification

SRP - all four classes
OCP - PricingStrategy, NotificationSender
DIP - PaymentMethod, PricingStrategy, SeatSelectionService, BookingRepo, NotificationSender
```

Review:

```text
Good responsibility split. Add seat reservation and repository responsibilities. OCP means adding new implementations without modifying BookingService. DIP requires BookingService to depend on abstractions; services/repositories on the list need contracts/interfaces when their implementation may vary.
```

Improved Design Answer:

```text
BookingService coordinates; SeatSelectionService reserves seats; PricingStrategy calculates price; PaymentMethod processes payment; BookingRepository persists bookings; NotificationSender confirms the booking.

SRP: one focused responsibility each.
OCP: add new pricing/payment/notification implementations without editing the coordinator.
DIP: BookingService depends on PricingStrategy, PaymentMethod, BookingRepository, and NotificationSender abstractions.
```

### 6. Strategy Pattern

Status: Completed

Exercise:

```text
For Splitwise split types:
EqualSplit
ExactSplit
PercentageSplit

Design the strategy interface name and implementations.
No full code required.
```

My Answer:

```text
Interface: SplitStrategy
Method: splitExpense()
Implementations: EqualSplitStrategy, ExactSplitStrategy, PercentageSplitStrategy
Used by: Main service that splits an expense based on split type
```

Review:

```text
Correct pattern structure. Name the caller ExpenseService or SplitService. Refine the method to calculate allocations because saving the expense is the service's responsibility, not the strategy's.
```

Improved Design Answer:

```text
Interface: SplitStrategy
Method: calculateSplits(totalAmount, participants)
Implementations: EqualSplitStrategy, ExactSplitStrategy, PercentageSplitStrategy
Used by: ExpenseService/SplitService
```

### 7. Factory And Builder Patterns

Status: Completed

Exercise:

```text
Where would you use Factory and Builder in these systems?
1. Parking Lot
2. Notification System
3. BookMyShow Booking
```

My Answer:

```text
Parking Lot: Factory for various payment methods.
Notification System: Factory for different notification systems.
BookMyShow: Both; Factory for booking information sent by phone/email, Builder for building a user with optional fields.
```

Review:

```text
The Factory choices are valid. For BookMyShow, use the Builder for the complex Booking object rather than User; booking can have required and optional details.
```

Improved Design Answer:

```text
Parking Lot: Factory for vehicle, slot, payment, or pricing implementations by type.
Notification System: Factory for EmailSender, SmsSender, or PushSender by channel.
BookMyShow: NotificationFactory chooses a sender; Booking.Builder constructs a Booking with required user/show/seats and optional coupon, payment, notes, or preferences.
```

### 8. State And Observer Patterns

Status: Completed

Exercise:

```text
For BookMyShow booking:
1. List valid booking states.
2. List valid transitions.
3. Where would Observer help?
```

My Answer:

```text
States: Booking_progress, Booking_completed, Booking_failed
Transitions: not answered
Observer: post booking to trigger notifications, update analytics, etc.
```

Review:

```text
Observer use case is correct. Use business lifecycle states such as PENDING_PAYMENT and CONFIRMED rather than generic progress/completion labels. Explicitly list allowed transitions.
```

Improved Design Answer:

```text
States: PENDING_PAYMENT, CONFIRMED, PAYMENT_FAILED, EXPIRED, CANCELLED.
Transitions: pending payment can become confirmed, payment failed, expired, or cancelled; confirmed can become cancelled under policy.
Observer: publish BookingConfirmedEvent to email/SMS/push notification, ticket generation, and analytics listeners.
```

### 9. Parking Lot Mini Design

Status: Completed

Exercise:

```text
Design Parking Lot in 2-minute format.
Include:
1. assumptions
2. classes
3. relationships
4. services
5. patterns
6. edge case
```

My Answer:

```text
Assumptions: variable number of floors; fixed slots per floor by vehicle type; fixed vehicle-type hourly pricing; park only when a matching slot is free; issue a ticket and present it at exit.
Classes: ParkingLot, ParkingFloor, ParkingSlot, Vehicle, ParkingTicket.
Relationships: ParkingLot has ParkingFloors; ParkingFloor has ParkingSlots; ParkingSlot has a VehicleType.
Services: ParkingLotService, PaymentService, PricingStrategy.
Edge case: not answered.
```

Review:

```text
Strong assumptions and core entities. Add a ticket's links to vehicle, slot, and parking time; add a SlotAllocationService; and cover concurrent requests for the final available compatible slot.
```

Improved Design Answer:

```text
ParkingLot contains floors, floors contain slots, occupied slots hold vehicles, and a ticket links vehicle, slot, entry time, and exit time. ParkingLotService coordinates the flow; SlotAllocationService reserves a compatible slot; PricingStrategy/FeeCalculator calculates fees; PaymentService closes payment. Edge case: atomically reserve the final compatible slot to prevent double allocation.
```

### 10. BookMyShow Mini Design

Status: Completed

Exercise:

```text
Design BookMyShow seat booking in 2-minute format.
Focus especially on preventing double booking.
```

My Answer:

```text
Assumptions: users register/login, select movie/theatre/show/seats, pay, and receive ticket; fixed pricing and schedules.
Classes: Movie, Theatre, Screen, Seat, Customer, Ticket, Booking.
Relationships: Theatre has screens; screens have seats; movie is associated with screen/theatre; customer has booking; seat is booked or vacant.
Services: BookingService, PricingService, NotificationService, CancellationService, RegistrationService.
Double-booking: lock the seat until payment succeeds; otherwise release it.
```

Review:

```text
Strong user flow and temporary-lock idea. Add Show, ShowSeat, and Payment. ShowSeat availability is per show, not the physical seat globally. Use an atomic, expiring seat hold rather than holding a database lock while payment occurs.
```

Improved Design Answer:

```text
Show links movie, screen, and time. ShowSeat links a physical seat to a show and has AVAILABLE, HELD, and BOOKED states. Atomically change available seats to an expiring held state; confirm to booked after valid payment; release on failure/expiry. Use State for lifecycle and Observer for booking-confirmed reactions.
```

### 11. Splitwise Mini Design

Status: Completed

Exercise:

```text
Design Splitwise in 2-minute format.
Include equal, exact, and percentage split handling.
```

My Answer:

```text
Assumptions: users register/login, create groups, post expenses, choose exact/equal/percentage splits, join groups, and settle an expense.
Classes: User, Group, Expense.
Relationships: Group has users; Group has expense; User has expense balance.
Patterns: Strategy for split.
Edge case: User-friends association.
```

Review:

```text
Correct core domain and Strategy choice. Add Split, Money, Balance, and Settlement; add services for expenses, split calculation, balances, and settlements. User-friends is a future relationship, not an edge case; use invalid exact/percentage totals or rounding as an edge case.
```

Improved Design Answer:

```text
Expense has a payer and many Splits; each Split belongs to a user. Balance records what one user owes another; Settlement reduces it. Use SplitStrategy with equal/exact/percentage implementations. Validate exact amounts sum to the total, percentage values total 100, and define a rounding rule.
```

## Final LLD Checklist

Status: Completed

Before approaching any LLD problem:

```text
1. Do not jump directly to classes.
2. Clarify scope first.
3. Mention assumptions.
4. Identify actors and use cases.
5. Identify core entities.
6. Define relationships.
7. Add services for business logic.
8. Use interfaces where behavior varies.
9. Mention useful patterns naturally.
10. Discuss state transitions.
11. Discuss edge cases.
12. Discuss concurrency if shared resources exist.
13. Explain one end-to-end flow.
14. Mention extensibility.
```

Exercise:

```text
Apply the checklist to a snack-and-drink vending machine that supports slot-code selection, cash/coins, dispensing products and change, and operator restocking.
```

My Answer:

```text
Clarifying questions: How does the customer select a product? How does the customer provide cash/coins?
Entities: Product, Operator, Stock, Slot.
State transitions: a slot can be loaded or unloaded.
Edge case: only one product can be bought per transaction; no automatic stock refill.
Concurrency concern: two products being loaded into the same slot.
Flow: customer selects a slot; the price is shown; they insert cash/coins and submit; request the remaining balance or return change; unload the product into the basket.
```

Review:

```text
The customer flow is clear and covers underpayment and change. Product, Slot, and Operator are useful domain concepts; model Stock as a quantity on Slot or as Inventory rather than a standalone item. Loaded/unloaded is slot availability, but transaction states better describe the purchase lifecycle. “One item per transaction” is a scope decision and automatic refilling is a future extension, not an edge case. The important concurrency risk is two customers buying the final item in a slot at the same time.
```

Improved Design Answer:

```text
Core entities: Product, Slot (product, price, quantity), VendingMachine, Payment/Transaction, and Operator. A purchase can move from SELECTING to PAYMENT_PENDING, PAID, DISPENSED, or CANCELLED/REFUNDED. An edge case is insufficient stock after selection or insufficient change. Atomically reserve/decrement the final unit so two simultaneous purchases cannot both dispense it. Flow: select a slot, validate stock, accept payment, validate amount, reserve inventory, dispense product and change, then complete the transaction.
```

## Final Self-Rating

Before sprint: `3/10`

After sprint: `Ready to begin Phase 2`

Notes:

```text
Completed the 3-hour sprint exercises. Continue with Phase 2, Module 1: LLD fundamentals.
```
