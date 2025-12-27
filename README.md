# Scala Variance and Traits

A Scala 3 project demonstrating covariance and contravariance through trait-based design,
focusing on type safety, generics, and polymorphism.

## Overview

This repository showcases how Scala’s type system models *producers* and *consumers*
using variance annotations, combined with traits and generic abstractions.

## Covered Concepts

### Variance
- Covariance (`+A`) for producer types
- Contravariance (`-A`) for consumer types
- Safe subtype relationships
- Variance rules enforced by the compiler

### Scala Design
- Generic traits with variance annotations
- Trait-based capability modeling
- Type-safe transformations using higher-order functions
- Polymorphism via base traits
- Final case classes for immutable data modeling

## Key Examples

- **Covariant containers** that safely produce values
- **Contravariant services** that consume values
- Mapping over covariant types without breaking type safety
- Substitution principles demonstrated via real usage

## Purpose

This repository is intended to:
- Demonstrate a strong understanding of Scala’s type system
- Serve as an interview-ready reference for variance concepts
- Showcase idiomatic and safe generic design in Scala 3

## Tech Stack
- Scala 3
- sbt

## Run

```bash
sbt run
```