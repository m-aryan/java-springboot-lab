# Problem Statement: Payment System Using Abstract Classes and Interfaces

## 1. Understand the Requirement

Imagine we are building a payment application.

Our application supports three payment methods:

1. Credit Card
2. UPI
3. Net Banking

All three payment methods share some common properties and operations.

**Common properties and operations:**

- Every payment must have a transaction ID.
- Every payment must have an amount.
- Every payment must support payment processing.
- Every payment should be able to display its details.

**Additional capabilities:**

- Some payment methods support refunds.
- Payment methods can send notifications.

**Payment-specific behaviour:**

- Credit Card has card-specific payment processing.
- UPI has UPI-specific payment processing.
- Net Banking has bank-specific payment processing.

Our goal is to design the classes so that:

- We avoid code duplication.
- We maintain a common structure for all payment methods.
- Each payment method can implement its own payment processing logic.
- We can add optional capabilities without forcing every payment class to implement them.

---

## 2. Identify What Should Be an Abstract Class and What Should Be an Interface

Before writing code, analyse the requirements and decide which Java concept fits each requirement.

| Requirement             | Design Choice  | Reason                                                       |
|-------------------------|----------------|--------------------------------------------------------------|
| Transaction ID          | Abstract Class | Shared data                                                  |
| Payment Amount          | Abstract Class | Shared data                                                  |
| Payment Processing      | Abstract Class | Common parent behaviour with payment-specific implementation |
| Display Payment Details | Abstract Class | Shared operation                                             |
| Refund Capability       | Interface      | Separate capability                                          |
| Notification Capability | Interface      | Separate capability                                          |

---

### Why This Design?

**Abstract Class: `Payment`**

The `Payment` abstract class represents the common structure of all payment methods.

It contains:

- `transactionId`
- `amount`
- `showDetails()`
- `processPayment()` (abstract method)

Every payment method inherits this common structure.

**Interfaces: `Refundable` and `Notifiable`**

These interfaces represent additional capabilities.

- `Refundable` defines `processRefund()`.
- `Notifiable` defines `sendNotification()`.

A payment class can implement either interface or both interfaces, depending on its requirements.

## 3. Class Diagram

The proposed design looks like this:

```mermaid
classDiagram
    direction TB

    class Payment {
        <<abstract>>
        -String transactionId
        -double amount
        +showDetails()
        +processPayment()*
    }

    class CreditCardPayment
    class UPIPayment
    class NetBankingPayment

    class Refundable {
        <<interface>>
        +processRefund()
    }

    class Notifiable {
        <<interface>>
        +sendNotification()
    }

    Payment <|-- CreditCardPayment
    Payment <|-- UPIPayment
    Payment <|-- NetBankingPayment
    Refundable <|.. CreditCardPayment
    Refundable <|.. UPIPayment
    Notifiable <|.. CreditCardPayment
    Notifiable <|.. NetBankingPayment
```

**Important:**

- `CreditCardPayment`, `UPIPayment`, and `NetBankingPayment` extend the `Payment` abstract class.
- The payment classes can implement `Refundable`, `Notifiable`, or both.
- The abstract `processPayment()` method must be implemented by each concrete payment class.

```
