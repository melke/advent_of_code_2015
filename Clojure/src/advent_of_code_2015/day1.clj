(ns advent-of-code-2015.day1
  (:require [clojure.string :as str]))

;; --- Day 1: Not Quite Lisp ---
;;
;; Santa is trying to deliver presents in a large apartment building,
;; but he can't find the right floor - the directions he got are a
;; little confusing. He starts on the ground floor (floor 0) and then
;; follows the instructions one character at a time.
;;
;; An opening parenthesis, (, means he should go up one floor, and a
;; closing parenthesis, ), means he should go down one floor.

(defn char->floor-change
  "Converts a character to a floor change value"
  [c]
  (case c
    \( 1
    \) -1
    0))

(defn final-floor
  "Part 1: Calculate the final floor Santa ends up on"
  [instructions]
  (->> instructions
       (map char->floor-change)
       (reduce +)))

(defn basement-position
  "Part 2: Find the position (1-indexed) when Santa first enters the basement (floor -1)"
  [instructions]
  (loop [floor 0
         position 1
         remaining (seq instructions)]
    (if (empty? remaining)
      nil
      (let [new-floor (+ floor (char->floor-change (first remaining)))]
        (if (= new-floor -1)
          position
          (recur new-floor (inc position) (rest remaining)))))))

(defn solve
  "Solve both parts of Day 1"
  [instructions]
  {:part1 (final-floor instructions)
   :part2 (basement-position instructions)})

;; Test cases from the problem description

(defn run-tests
  "Run all test cases for Day 1"
  []
  (println "Running Day 1 Tests...")
  (println)

  ;; Part 1 tests
  (println "Part 1: Final Floor")
  (assert (= 0 (final-floor "(())")))
  (assert (= 0 (final-floor "()()")))
  (println "  ✓ (()) and ()() => floor 0")

  (assert (= 3 (final-floor "(((")))
  (assert (= 3 (final-floor "(()(()(")))
  (println "  ✓ ((( and (()(()(=> floor 3")

  (assert (= 3 (final-floor "))(((((")))
  (println "  ✓ ))((((( => floor 3")

  (assert (= -1 (final-floor "())")))
  (assert (= -1 (final-floor "))(")))
  (println "  ✓ ()) and ))( => floor -1")

  (assert (= -3 (final-floor ")))")))
  (assert (= -3 (final-floor ")())())")))
  (println "  ✓ ))) and )())()) => floor -3")

  (println)
  (println "Part 2: Basement Position")
  (assert (= 1 (basement-position ")")))
  (println "  ✓ ) => position 1")

  (assert (= 5 (basement-position "()())")))
  (println "  ✓ ()()) => position 5")

  (println)
  (println "All tests passed! ✓"))

(defn -main
  "Main entry point"
  [& args]
  (run-tests)
  (println)

  ;; You can uncomment this when you have an input file
  ;; (let [input (slurp "input.txt")
  ;;       result (solve input)]
  ;;   (println "Part 1 - Final Floor:" (:part1 result))
  ;;   (println "Part 2 - First Basement Position:" (:part2 result)))
  )

(comment
  ;; REPL usage examples
  (run-tests)
  (final-floor "(())")
  (final-floor "(()(()( ")
  (basement-position "()())")
  (solve "(()(()(")
  )
