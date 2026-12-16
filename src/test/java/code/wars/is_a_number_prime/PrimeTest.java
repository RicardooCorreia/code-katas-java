package code.wars.is_a_number_prime;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

public class PrimeTest {

    static IntStream primes() {
        return IntStream.of(2, 3, 5, 7, 41, 73, 5099, Integer.MAX_VALUE);
    }

    static IntStream composites() {
        return IntStream.of(4, 6, 8, 9, 45, 75);
    }

    static IntStream numbersBelowTwo() {
        return IntStream.of(1, 0, -1, -5, -8, -41, Integer.MIN_VALUE);
    }

    @ParameterizedTest
    @MethodSource("primes")
    void should_return_true_when_number_is_prime(
            // given
            int number) {

        // when
        boolean result = Prime.isPrime(number);

        // then
        assertThat(result).isTrue();
    }

    @ParameterizedTest
    @MethodSource("composites")
    void should_return_false_when_number_is_composite(
            // given
            int number) {

        // when
        boolean result = Prime.isPrime(number);

        // then
        assertThat(result).isFalse();
    }

    @ParameterizedTest
    @MethodSource("numbersBelowTwo")
    void should_return_false_when_number_is_below_two(
            // given
            int number) {

        // when
        boolean result = Prime.isPrime(number);

        // then
        assertThat(result).isFalse();
    }
}
