# Prime Sieve (Java)

Finds all primes below 10,000,000 using the Sieve of Eratosthenes.

## Files
- `PrimeSieve.java`: marks composites in a `boolean[]` by crossing out multiples
  of each prime p starting at p², stopping once p² exceeds the limit, then
  collects the primes into an `ArrayList<Integer>`.
- `Prime.java`: tests a single number by trial division up to √n, for comparison.

## Why a sieve
Trial division tests each number separately, costing about O(√n) per number.
The sieve shares work across all numbers and runs in O(n log log n) time,
so it handles every number below 10 million at once.

## Run
```
javac PrimeSieve.java
java PrimeSieve
```

Output: `There are 664579 primes below 10000000.`, followed by the list of primes.

Written independently, December 2025.
