import java.util.ArrayList;
import java.util.Arrays;

public class PrimeSieve {
	public static void main(String[] args) {
		int limit = 10000000;
		boolean[] isPrime = new boolean[limit + 1];
		Arrays.fill(isPrime, true);
		isPrime[0] = isPrime[1] = false;

		for (int i = 2; i * i <= limit; i++) {
		    if (isPrime[i]) {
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
		System.out.println("There are " + primes.size() + " primes below " + limit + ".");
		System.out.println(primes);
	}
}
