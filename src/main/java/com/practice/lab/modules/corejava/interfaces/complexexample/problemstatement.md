# Payment Processing System

## Objective

Build a Java-based Payment Processing System using **Abstract Classes, Interfaces, Inheritance, and Runtime
Polymorphism**.

## Background

A payment application needs to support multiple payment methods. Initially, the application must support:

1. Credit Card Payment
2. UPI Payment
3. Net Banking Payment

Each payment method has common properties and operations. However, each method must process payments differently.

## Functional Requirements

### 1. Create an Abstract Class: `Payment`

The class must contain:

- `transactionId` – String
- `amount` – double

Implement the following:

- A parameterized constructor to initialize the fields.
- A concrete method `showPaymentDetails()` to display transaction details.
- An abstract method `processPayment()`.

### 2. Create an Interface: `Refundable`

The interface must declare:

- `processRefund()` – Handles payment refunds.

### 3. Create an Interface: `Notifiable`

The interface must declare:

- `sendNotification()` – Sends a payment confirmation notification.

### 4. Implement the Payment Methods

Create the following classes:

**CreditCardPayment**

- Must extend `Payment`.
- Must implement `Refundable`.
- Must implement `Notifiable`.
- Must provide its own implementation of all required methods.

**UPIPayment**

- Must extend `Payment`.
- Must implement `Refundable`.
- Must implement `Notifiable`.
- Must provide its own implementation of all required methods.

**NetBankingPayment**

- Must extend `Payment`.
- Must implement `Notifiable`.
- Must provide its own implementation of all required methods.
- Refund support is not required.

### 5. Main Class: `PaymentMain`

Implement the following:

- Create objects for all three payment methods.
- Display payment details.
- Process each payment.
- Process refunds for Credit Card and UPI payments.
- Send payment notifications.

## Expected Outcome

The application should demonstrate how an abstract class provides common state and behavior, while interfaces define
separate capabilities that different payment methods can implement.