package code.wars.valid_teams_and_names;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ValidTeamsAndNamesTest {

    @Test
    void should_return_one_valid_team_when_second_team_has_a_single_name() {
        // given
        String teams = "A:Stefan,Milica,Zvonimir,AndrewH:Richard";

        // when
        String result = ValidTeamsAndNames.validate(teams);

        // then
        assertThat(result).isEqualTo("1:Stefan,Milica,Zvonimir,Andrew");
    }

    @Test
    void should_return_two_valid_teams_when_names_repeat_within_a_team() {
        // given
        String teams = "W:John,John,John,JohnC:Danger,Man";

        // when
        String result = ValidTeamsAndNames.validate(teams);

        // then
        assertThat(result).isEqualTo("2:John,John,John,John,Danger,Man");
    }
}
