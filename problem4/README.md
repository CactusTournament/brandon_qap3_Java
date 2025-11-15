# Problem 4: Shape Inheritance Demo — README

## Description

This project demonstrates **inheritance, polymorphism, abstract classes, and interfaces** in Java using a comprehensive shape hierarchy. The program defines an abstract base class `Shape` that implements the `Scalable` interface, along with multiple concrete subclasses (`Ellipse`, `Circle`, `Triangle`, `EquilateralTriangle`). `Demo.java` showcases object creation, scaling, and polymorphic behavior.

## Files Included

* Shape.java — Abstract base class with area and perimeter methods; implements `Scalable`.
* Scalable.java — Interface defining the `scale(double factor)` method.
* Ellipse.java — Subclass representing ellipses; supports scaling.
* Circle.java — Subclass representing circles (special case of Ellipse); supports scaling.
* Triangle.java — Subclass representing general triangles; supports scaling.
* EquilateralTriangle.java — Subclass representing equilateral triangles; supports scaling.
* Demo.java — Demonstrates creation, scaling, and polymorphic behavior for all shapes.

## Features

* Abstract class enforcing implementation of `getArea()` and `getPerimeter()`.
* Interface-based scalability with `scale(double factor)` implemented in all subclasses.
* Inheritance hierarchy with specialized subclasses.
* Polymorphic behavior demonstrated via arrays of `Scalable` objects.
* Edge-case handling: triangle inequality, positive axes/sides, positive scaling factors.
* Overridden `toString()` in all classes for clear, formatted output.

## How to Run

```bash
javac Shape.java Scalable.java Ellipse.java Circle.java Triangle.java EquilateralTriangle.java Demo.java
java Demo
```

## Author

Brendan Tarry
