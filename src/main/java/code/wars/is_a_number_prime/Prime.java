package code.wars.is_a_number_prime;

import java.math.BigInteger;

public class Prime {
    public static boolean isPrime(int num) {

        if (num <= 1) {
            return false;
        }

        if (num != 2 && num % 2 == 0) {
            return false;
        }

        double upperLimit = Math.sqrt(num);
        for (int i = 3; i <= upperLimit; i+=2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}