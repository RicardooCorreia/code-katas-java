package code.wars.a_letter_best_friend;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class KataTest {

    static Stream<Arguments> everyAFollowedByB() {
        return Stream.of(
                Arguments.arguments("he headed to the store", 'h', 'e'),
                Arguments.arguments("i found an ounce with my hound", 'o', 'u'),
                Arguments.arguments("those were their thorns they said", 't', 'h'),
                Arguments.arguments("xaeaex", 'a', 'e')
        );
    }

    static Stream<Arguments> someANotFollowedByB() {
        return Stream.of(
                Arguments.arguments("we found your dynamite", 'd', 'y'),
                Arguments.arguments("look they took the cookies", 'o', 'o'),
                Arguments.arguments("a test", 't', 'e'),
                Arguments.arguments("abcdee", 'e', 'e'),
                Arguments.arguments("abcde", 'e', 'e')
        );
    }

    @ParameterizedTest
    @MethodSource("everyAFollowedByB")
    void should_return_true_when_every_a_is_followed_by_b(
            // given
            String text,
            char a,
            char b) {

        // when
        boolean result = Kata.bestFriend(text, a, b);

        // then
        assertThat(result).isTrue();
    }

    @ParameterizedTest
    @MethodSource("someANotFollowedByB")
    void should_return_false_when_some_a_is_not_followed_by_b(
            // given
            String text,
            char a,
            char b) {

        // when
        boolean result = Kata.bestFriend(text, a, b);

        // then
        assertThat(result).isFalse();
    }

    @Test
    void should_return_true_when_text_is_empty() {
        // given
        String text = "";

        // when
        boolean result = Kata.bestFriend(text, 'x', 'y');

        // then
        assertThat(result).isTrue();
    }

    @Test
    void should_return_true_when_a_does_not_appear_in_text() {
        // given
        String text = "hello world";

        // when
        boolean result = Kata.bestFriend(text, 'z', 'y');

        // then
        assertThat(result).isTrue();
    }

    @Test
    void should_return_false_when_text_is_only_a() {
        // given
        String text = "a";

        // when
        boolean result = Kata.bestFriend(text, 'a', 'b');

        // then
        assertThat(result).isFalse();
    }
}
