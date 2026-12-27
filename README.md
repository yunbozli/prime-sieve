# Prime Sieve

Identifies all primes less than 10,000,000 using the Sieve of Eratosthenes algorithm.

## Files

### `PrimeSieve.java`

Uses a boolean array to identify composite numbers. For each prime p, it crosses out all multiples of p from p² onwards, and halts when p² is larger than the upper bound. Primes are then gathered into an `ArrayList`.

### `Prime.java`

Checks whether a given number can be divided by any number from 2 up to its square root, for comparison.

## Why use a sieve

Whilst trial division checks each number individually (taking around O(√n) time for each), a sieve co-ordinates the checking for all numbers and works in O(n log log n) time. As such, it processes all numbers less than 10 million at once.

## Compile and run

### Sieve

```
javac PrimeSieve.java
java PrimeSieve
```

Produces: `There are 664579 primes below 10000000.` Then lists all the primes.

### Single number

```
javac Prime.java
java Prime
```

Prints `Is 9999991 prime? true`.

To test another number, alter the value of `n` in the `main` method.

(December 2025)
