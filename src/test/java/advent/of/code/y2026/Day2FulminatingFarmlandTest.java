package advent.of.code.y2026;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class Day2FulminatingFarmlandTest {

    private final Day2FulminatingFarmland subject = new Day2FulminatingFarmland();

    @ParameterizedTest
    @CsvSource({
            "obbvb, 16",
            "roygbv, 11",
            "vbgyor, 30",
            "vvvvvv, 35",

    })
    void should_travel_distance_to_program_waypoints(
            // given
            String program, int expectedDistance) {

        // when
        long distance = subject.distance(program);

        // then
        assertThat(distance)
                .isEqualTo(expectedDistance);
    }

    @Test
    void part_1_answer() {

        // given
        String program = "bgoorobbooorrborgovoroggvvgvrrorbgrrrrrbgbbgovbgrrgrrrrovgbrrorrgbrrbvbogvrorggbbbvbogrggvrog" +
                "bbgrrvrgbggrbbvrbggbbrbgrvrvbbrbrrvvrbbbrvbrvgrgrrvgbgggrvgorrvorgrorgobgrrbrvbgvvobgorrrbrggbgogvrrbg" +
                "rogvgvbbrorggrbogbvvrrrvvrbbrgrbrgobvgroggoorvororvbgbgbbobgvbrgbrrvovrrogvvrgrgrborvbrvbgrbggvobrbggv" +
                "gvvrvgrrrvgvrrrgvgvrggrobvbrororvvbgbbbrrgrrrbgrrrborobrvbrrovrbrgrrborbggvvrrbvrorgobggorgrrvrgvvgogg" +
                "bggbgobbvrrrbvggvrboborbgoooovbobrrrorgbovogogvvrrvvvrbbgvvvgvrvvgogbggrvrrooovoogvggrvorrbvrvgrrrgbrg" +
                "grrrrbgovbgvrvvgbbrorbbrbgrggvgrvbvvbrbvrbbrgrgbrbrvvgovvbvvgbgrbrggvrrvrborvgrgggrbgvgvbboborgrogvrvr" +
                "gooovbovrgvggvrrbbborbrvgbbvbrrbbrbgrbrvbgorgbbovggoggbrovgvbrvvvggrrbbrbrgvgvvobrbgrgrrgbvboorbbobbrv" +
                "vvrrgrrrrogvvrvvvrvobbogrvboorbrbggvovbbbobbbrrgvvrvbobgorrrorrvrovbggroorrgbrbggggvrbrgvorrogvrbrrrvr" +
                "vgbvvovgvgrgvrgvrrboobrggvgvroovrobvgbbgrgggrrrbrvrovvbgrgvogvvggvvrrvorvvgrgbvogrgrrvgbrvrrgorgorobrr" +
                "gbvrgvvvrgvrvvrrrvoobo";

        // when
        long result = subject.distance(program);

        // then
        assertThat(result)
                .isEqualTo(3457L);
    }

    @ParameterizedTest
    @CsvSource({
            "rybryb, 32",
            "vrvbvg, 33",
            "groovyyoyo, 55",
            "roygbvroygbvroygbv, 103",

    })
    void should_rearrange_to_get_max_distance(
            // given
            String program, int expectedDistance) {

        // when
        long distance = subject.maxDistance(program);

        // then
        assertThat(distance)
                .isEqualTo(expectedDistance);
    }



    @Test
    void part_2_answer() {

        // given
        String program = "bgoorobbooorrborgovoroggvvgvrrorbgrrrrrbgbbgovbgrrgrrrrovgbrrorrgbrrbvbogvrorggbbbvbogrggvrog" +
                "bbgrrvrgbggrbbvrbggbbrbgrvrvbbrbrrvvrbbbrvbrvgrgrrvgbgggrvgorrvorgrorgobgrrbrvbgvvobgorrrbrggbgogvrrbg" +
                "rogvgvbbrorggrbogbvvrrrvvrbbrgrbrgobvgroggoorvororvbgbgbbobgvbrgbrrvovrrogvvrgrgrborvbrvbgrbggvobrbggv" +
                "gvvrvgrrrvgvrrrgvgvrggrobvbrororvvbgbbbrrgrrrbgrrrborobrvbrrovrbrgrrborbggvvrrbvrorgobggorgrrvrgvvgogg" +
                "bggbgobbvrrrbvggvrboborbgoooovbobrrrorgbovogogvvrrvvvrbbgvvvgvrvvgogbggrvrrooovoogvggrvorrbvrvgrrrgbrg" +
                "grrrrbgovbgvrvvgbbrorbbrbgrggvgrvbvvbrbvrbbrgrgbrbrvvgovvbvvgbgrbrggvrrvrborvgrgggrbgvgvbboborgrogvrvr" +
                "gooovbovrgvggvrrbbborbrvgbbvbrrbbrbgrbrvbgorgbbovggoggbrovgvbrvvvggrrbbrbrgvgvvobrbgrgrrgbvboorbbobbrv" +
                "vvrrgrrrrogvvrvvvrvobbogrvboorbrbggvovbbbobbbrrgvvrvbobgorrrorrvrovbggroorrgbrbggggvrbrgvorrogvrbrrrvr" +
                "vgbvvovgvgrgvrgvrrboobrggvgvroovrobvgbbgrgggrrrbrvrovvbgrgvogvvggvvrrvorvvgrgbvogrgrrvgbrvrrgorgorobrr" +
                "gbvrgvvvrgvrvvrrrvoobo";

        // when
        long result = subject.maxDistance(program);

        // then
        assertThat(result)
                .isEqualTo(5581L);
    }
}