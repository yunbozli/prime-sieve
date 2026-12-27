import java.util.ArrayList;
import java.util.Arrays;

/** Find primes up to a given number. */
public class PrimeSieve {
	public static void main(String[] args) {
		int limit = 10000000;
		ArrayList<Integer> primes = findPrimes(limit);
		System.out.println("There are " + primes.size() + " primes below " + limit + ".");
		System.out.println(primes);
	}

	/**
	 * Generates a list of all the primes between 2 and a given number
	 * (which must be 1 or greater).
	 */
	public static ArrayList<Integer> findPrimes(int limit) {
		boolean[] isPrime = new boolean[limit + 1];
		Arrays.fill(isPrime, true);
		isPrime[0] = isPrime[1] = false;

		for (int i = 2; i * i <= limit; i++) {
			if (isPrime[i]) {
				// Smaller multiples of i have already been eliminated by earlier primes.
				for (int j = i * i; j <= limit; j += i) {
					isPrime[j] = false;
				}
			}
		}

		ArrayList<Integer> primes = new ArrayList<>();
		for (int i = 2; i <= limit; i++) {
			if (isPrime[i]) {
				primes.add(i);
			}
		}
		return primes;
	}
}
