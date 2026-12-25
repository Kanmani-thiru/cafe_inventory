# Campus Cafe Inventory Manager

## Overview
A console-based Java application to manage cafe products, track inventory, calculate stock value and average price, restock products, and duplicate existing products.

## Features
- Add and display products.
- Validate product price and quantity.
- Calculate total stock value and average price.
- Restock existing products.
- Duplicate products using a copy constructor.
- Track created objects using a static variable.
- Interactive menu-driven application.

## Java Concepts Covered
- Classes, objects and constructors.
- Static and instance variables.
- Copy constructors and object references.
- Arrays, loops and conditional statements.
- Type casting and switch-case statements.
- Scanner for user input.

## Warmup – Predicted vs Actual Output

Both predicted and actual outputs matched:

7 5.0 -126
Two
Three

- Type casting from double to int truncates the decimal portion.
- Converting 130 to byte results in -126 due to 8-bit signed representation.
- Switch-case executes subsequent cases when break statements are omitted.

## Key Learnings
- Static variables are shared across all objects, while instance variables belong to individual objects.
- A copy constructor creates an independent object with copied field values.
- Narrowing conversion requires explicit casting and may result in data loss.

## Project Structure

cafe_inventory/
├── Product.java
├── Main.java
├── Warmup.java
├── output.txt
└── README.md

## How to Run

javac Product.java Main.java
java Main


JDK 21 or compatible version required.