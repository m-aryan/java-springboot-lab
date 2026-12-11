# 1. Abstract Class in Java

An **abstract class** is used to achieve abstraction by hiding implementation details and providing a common base
structure for related subclasses.

### Key Characteristics

- **Cannot be instantiated:** You cannot create an object directly using `new AbstractClass()`. Instead, a subclass must
  inherit it using the `extends` keyword.
- **Mixed methods:** It can contain both:
    - Abstract methods (declared without a body and ending with a semicolon).
    - Concrete methods (regular methods with a complete implementation).
- **Subclass responsibility:** Any concrete class that extends an abstract class must provide implementations for all
  inherited abstract methods.
- **Supports constructors and fields:** Unlike interfaces, abstract classes can have constructors (called when a
  subclass object is created), instance variables, and static or final methods.

### Example

```java
abstract class Animal {

    // Abstract method (no body)
    abstract void makeSound();

    // Concrete method
    void sleep() {
        System.out.println("Sleeping...");
    }
}

class Dog extends Animal {

    // Providing implementation for the abstract method
    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}
```