# Advent of Code 2015 - Clojure Solutions

This directory contains Clojure implementations for Advent of Code 2015 challenges.

## Prerequisites

- [Clojure CLI tools](https://clojure.org/guides/install_clojure) installed

## Running the Solutions

### Day 1: Not Quite Lisp

Run the Day 1 solution with tests:

```bash
clojure -M:run
```

### Using the REPL

Start a REPL:

```bash
clojure
```

Then load and use the namespace:

```clojure
(require '[advent-of-code-2015.day1 :as day1])

;; Run all tests
(day1/run-tests)

;; Part 1: Calculate final floor
(day1/final-floor "(())")  ;; => 0
(day1/final-floor "(((")   ;; => 3

;; Part 2: Find basement position
(day1/basement-position ")")      ;; => 1
(day1/basement-position "()())")  ;; => 5

;; Solve both parts
(day1/solve "(()(()( ")  ;; => {:part1 3, :part2 nil}
```

## Problem Description

### Day 1: Not Quite Lisp

Santa is trying to deliver presents in a large apartment building, but he can't find the right floor.

- Part 1: Find the final floor Santa ends up on
  - `(` means go up one floor
  - `)` means go down one floor
  - Start at floor 0

- Part 2: Find the position of the first character that causes Santa to enter the basement (floor -1)

## Project Structure

```
Clojure/
├── deps.edn                           # Project dependencies
├── README.md                          # This file
└── src/
    └── advent_of_code_2015/
        └── day1.clj                   # Day 1 solution
```
