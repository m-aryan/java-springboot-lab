# Abstraction

**Abstraction** focuses on exposing only essential details while hiding complex implementation logic. It is achieved
through **abstract classes** and **interfaces**.

---

## Abstract Classes & Abstract Methods

* **Declaration:** Defined using the `abstract` keyword.
* **Method Types:** Can include both:
    * **Abstract methods:** Declared without an implementation (no method body).
    * **Concrete methods:** Defined with a complete implementation (includes a method body).
* **Instantiation:** Cannot be instantiated directly on its own.
* **Inheritance:** Acts as a blueprint for subclasses, which **must implement** all inherited abstract methods.
