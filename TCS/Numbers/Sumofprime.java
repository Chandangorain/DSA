/*
Given an integer n, determine whether it can be expressed as the sum of two prime numbers.

You must return true if such a pair exists, otherwise return false.

Example 1:
Input: n = 74

Output: True

Explanation: 74 = 71 + 3, and both 71 and 3 are prime numbers.

*/
package Numbers;

public class Sumofprime {
    public boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public boolean isSumOfTwoPrimes(int n) {
        for (int i = 2; i <= n / 2; i++) {
            if (isPrime(i) && isPrime(n - i)) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Sumofprime solution = new Sumofprime();
        int n = 74; // Example input
        boolean result = solution.isSumOfTwoPrimes(n);
        System.out.println(result); // Output: true
    }
}
    

