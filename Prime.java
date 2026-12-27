/** Check if a number is prime. */
public class Prime {
	public static void main(String[] args) {
		int n = 9999991;
		System.out.println("Is " + n + " prime? " + isPrime(n));
	}

	/**
	 * Checks whether or not a given number (n) is prime - testing all numbers
	 * from 2 to the square root of n to determine this.
	 */
	public static boolean isPrime(int n) {
		if (n < 2) {
			return false;
		}
		double sqrt = Math.sqrt(n);
		for (int divisor = 2; divisor <= sqrt; divisor++) {
			if (n % divisor == 0) {
				return false;
			}
		}
		return true;
	}
}
