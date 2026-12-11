# Interfaces

## 1. What is an Interface?

Think of an interface as a set of rules that a class agrees to follow.

For example, imagine we have a mobile phone. Every mobile phone should be able to make calls.

We can define this rule using an interface:

```java
interface Mobile {
    void makeCall();
}
```

Now, any class that implements `Mobile` must define how `makeCall()` works.

```java
class Samsung implements Mobile {

    @Override
    public void makeCall() {
        System.out.println("Calling from Samsung...");
    }
}
```

Here:

- `Mobile` tells us what a mobile should do.
- `Samsung` tells us how it will do it.

**But why do we need interfaces when abstract classes can also do this?**

The main difference is that a class can extend only one class, but it can implement multiple interfaces.

For example, a smartphone can make calls and play music.

```java
interface Mobile {
    void makeCall();
}

interface MusicPlayer {
    void playMusic();
}

class SmartPhone implements Mobile, MusicPlayer {

    @Override
    public void makeCall() {
        System.out.println("Ring Ring...");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music...");
    }
}
```

See what happened?

`SmartPhone` implements two interfaces. It gets two different contracts and provides implementations for both.

This is one of the main reasons we use interfaces.

**Remember:**

- Class → Blueprint for creating objects.
- Interface → Contract that a class must follow.
- `extends` → Used for class inheritance.
- `implements` → Used for interfaces.

---

## 2. What can an Interface contain?

An interface is not limited to abstract methods.

It can contain:

1. Abstract methods
2. Static methods
3. Default methods
4. Private methods (Java 9 onwards)

Let's understand the interesting ones with examples.

## 3. Static Methods in Interfaces

First, understand the problem.

Suppose we are building a payment system. We have different payment providers, such as PayPal and Stripe.

Both may need some common validation logic.

For example:

- Is the payment amount valid?
- Does the credit card number have the expected length?

Instead of writing the same helper methods in every payment provider, we can keep common utility methods inside an
interface.

This is where **static methods** are useful.

```java
interface PaymentValidator {

    boolean validatePayment(Payment payment);

    // Static utility method
    static boolean isValidCreditCard(String cardNumber) {

        return cardNumber != null && cardNumber.length() == 16;
    }

    static boolean isValidAmount(double amount) {

        return amount > 0 && amount < 1000000;
    }
}
```

Now let's implement this interface.

```java
class PayPalValidator implements PaymentValidator {

    @Override
    public boolean validatePayment(Payment payment) {

        // Calling static method using interface name
        if (!PaymentValidator.isValidAmount(payment.getAmount())) {
            return false;
        }

        // PayPal-specific validation
        return true;
    }
}
```

### But why are we using `PaymentValidator.isValidAmount()`?

Because a static method belongs to the interface itself, not to the object created from the implementing class.

For example:

```java
public class InterfaceMain {

    public static void main(String[] args) {

        boolean result =
                PaymentValidator.isValidAmount(5000);

        System.out.println(result);
    }
}
```

Notice that we did not create a `PayPalValidator` object.

We directly called the method using the interface name.

**Important things to remember:**

- Static methods belong to the interface.
- We call them using `InterfaceName.methodName()`.
- Implementing classes cannot override static interface methods.
- They are useful for common utility operations.

Think of it this way:

**Static method = A helper function that belongs to the interface itself.**

---

## 4. Default Methods in Interfaces

Now let's understand a different problem.

Suppose we have a payment system with multiple payment providers.

Every provider needs to process payments.

We can define an abstract method:

```java
interface PaymentProcessor {

    void processPayment(Payment payment);
}
```

Now imagine we also want every payment provider to support a common operation called `validateAndProcess()`.

One way is to make it an abstract method.

But then every implementing class must write its own implementation, even if the logic is exactly the same.

That creates unnecessary code duplication.

Instead, we can provide a common implementation directly inside the interface.

This is what a **default method** does.

```java
interface PaymentProcessor {

    // Abstract method
    void processPayment(Payment payment);

    // Default method
    default void validateAndProcess(Payment payment) {

        if (payment.getAmount() <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        processPayment(payment);
    }
}
```

Now let's implement it.

```java
class StripeProcessor implements PaymentProcessor {

    @Override
    public void processPayment(Payment payment) {

        System.out.println("Processing payment through Stripe...");
    }
}
```

Notice something?

We implemented only `processPayment()`.

We did not implement `validateAndProcess()`.

Why?

Because the interface already provides its implementation through the `default` keyword.

We can directly use it:

```java
public class InterfaceMain {

    public static void main(String[] args) {

        StripeProcessor stripe = new StripeProcessor();

        Payment payment = new Payment(5000);

        stripe.validateAndProcess(payment);
    }
}
```

Output:

```text
Processing payment through Stripe...
```

### Can we override a default method?

Yes!

Suppose PayPal needs some additional validation before processing a payment.

It can override the default method.

```java
class PayPalProcessor implements PaymentProcessor {

    @Override
    public void processPayment(Payment payment) {

        System.out.println("Processing payment through PayPal...");
    }

    @Override
    public void validateAndProcess(Payment payment) {

        System.out.println("Performing PayPal-specific validation...");

        if (payment.getAmount() <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        processPayment(payment);
    }
}
```

Now:

- `StripeProcessor` uses the default implementation.
- `PayPalProcessor` provides its own implementation.

Both classes follow the same interface, but they can have different behaviour when needed.

**Important things to remember:**

- Default methods have an implementation inside the interface.
- They are called through an object.
- Implementing classes do not have to override them.
- Implementing classes can override them when required.

Think of it this way:

**Default method = A ready-made implementation that implementing classes can use or customize.**

---

## 5. Static Method vs Default Method

Let's keep this simple.

Imagine we have the following interface:

```java
interface PaymentHelper {

    static void showPaymentInfo() {
        System.out.println("Payment system");
    }

    default void processPayment() {
        System.out.println("Processing payment...");
    }
}
```

How do we call them?

```java
// Static method
PaymentHelper.showPaymentInfo();

// Default method
PaymentHelper helper = new PaymentHelperImpl();
helper.

processPayment();
```

Here, `PaymentHelperImpl` is a class that implements `PaymentHelper`.

The main difference:

- Static → Call using the interface name.
- Default → Call using the implementing class object.

---

## 6. Interface vs Abstract Class

One common question is: When should we use an interface and when should we use an abstract class?

Think about this example.

Suppose we are building a payment application.

We have:

- `CreditCardPayment`
- `UPIPayment`
- `NetBankingPayment`

All three are types of payment methods.

An abstract class can make sense if they share common fields, such as transaction ID, amount, or creation time.

But suppose we also have different classes that need to support payment processing, refunds, or notifications.

These are separate capabilities. Interfaces are a good fit for defining those contracts.

### Abstract Class

- Can have instance variables.
- Can have constructors.
- Can have abstract and concrete methods.
- A class can extend only one class.

### Interface

- Cannot have constructors.
- Fields are implicitly `public static final`.
- Can have abstract, static, default and private methods.
- A class can implement multiple interfaces.

**My simple way of remembering this:**

Use an abstract class when you want related classes to share state and behaviour.

Use an interface when you want different classes to follow a common contract.