# Java Threading Apps

A couple of Java Swing GUI apps I made to practice multi-threading concepts.

## CounterSimulator

A concurrent counter app. Multiple threads increment/decrement a shared counter at the same time. Uses `synchronized` methods to keep things thread-safe so the count doesn't go haywire.

## CtuTimerApp

A simple timer with start/stop controls. Uses a `volatile` flag to safely signal the timer thread to stop without race conditions.

## How to run

Compile and run either app:

```
javac CounterSimulator.java
java CounterSimulator

javac CtuTimerApp.java
java CtuTimerApp
```

You just need a JDK installed (I used JDK 17 but anything recent should work).
