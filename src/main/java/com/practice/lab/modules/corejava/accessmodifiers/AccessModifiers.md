# 1. Access Modifiers in Java

Java provides **four access modifiers** to control where classes, methods, constructors, and variables can be accessed
from.

### Access Modifier Comparison

| Access Modifier        | Same Class | Same Package | Subclass (Different Package) | Everywhere (Outside Package) |
|------------------------|:----------:|:------------:|:----------------------------:|:----------------------------:|
| `public`               |    Yes     |     Yes      |             Yes              |             Yes              |
| `protected`            |    Yes     |     Yes      |             Yes              |              No              |
| `default` (no keyword) |    Yes     |     Yes      |              No              |              No              |
| `private`              |    Yes     |      No      |              No              |              No              |

### Types of Access Modifiers

#### 1. `public` (Least Restrictive)

- Accessible from anywhere in the application.
- Can be accessed across different classes and packages.

#### 2. `protected`

- Accessible within the same package.
- Also accessible by subclasses in different packages through inheritance.
- Commonly used in abstract classes so child classes can access inherited fields and methods.

#### 3. `default` (Package-Private)

- Applied automatically when no access modifier is specified.
- Classes and members are accessible only within the same package.
- No keyword is required.

#### 4. `private` (Most Restrictive)

- Members declared `private` are accessible only within the same class.
- Top-level classes cannot be declared `private`.
- Abstract methods cannot be `private` because subclasses must be able to implement them.
