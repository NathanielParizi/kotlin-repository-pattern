# Repository in Kotlin

**Pattern type:** Enterprise application architecture (persistence).

A domain-facing repository stores and finds immutable orders. The example uses an in-memory implementation.

## Design tradeoff

Callers can switch persistence implementations, but the contract must define missing and replaced orders.

## Big O complexity

For integer IDs, save takes O(1) expected amortized time and find takes O(1) expected time. Storage is O(n) for n orders.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc RepositoryExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar RepositoryExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
book
```
