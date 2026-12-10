public class Prime {
	public static void main(String[] args) {
		System.out.println(isPrime(2));
	}
	
	public static Boolean isPrime(int n) {
		if (n < 2) {
			return false;
		}
		int a = 2;
		double sqrt = Math.sqrt(n);
		while (a <= sqrt) {
			if (n%a == 0) {
			return false;
			}
			else {
			a++;
			}
		}
		return true;
	}
}
