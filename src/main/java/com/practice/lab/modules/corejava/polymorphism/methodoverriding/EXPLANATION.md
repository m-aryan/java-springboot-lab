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

---

# 2. Access Modifiers in Java

Java provides **four access modifiers** to control where classes, methods, constructors, and variables can be accessed
from.

### Access Modifier Comparison

| Access Modifier        | Same Class | Same Package | Subclass (Different Package) | Everywhere (Outside Package) |
|------------------------|:----------:|:------------:|:----------------------------:|:----------------------------:|
| `private`              |    Yes     |      No      |              No              |              No              |
| `default` (no keyword) |    Yes     |     Yes      |              No              |              No              |
| `protected`            |    Yes     |     Yes      |             Yes              |              No              |
| `public`               |    Yes     |     Yes      |             Yes              |             Yes              |

### Types of Access Modifiers

#### 1. `private` (Most Restrictive)

- Members declared `private` are accessible only within the same class.
- Top-level classes cannot be declared `private`.
- Abstract methods cannot be `private` because subclasses must be able to implement them.

#### 2. `default` (Package-Private)

- Applied automatically when no access modifier is specified.
- Classes and members are accessible only within the same package.
- No keyword is required.

#### 3. `protected`

- Accessible within the same package.
- Also accessible by subclasses in different packages through inheritance.
- Commonly used in abstract classes so child classes can access inherited fields and methods.

#### 4. `public` (Least Restrictive)

- Accessible from anywhere in the application.
- Can be accessed across different classes and packages.
