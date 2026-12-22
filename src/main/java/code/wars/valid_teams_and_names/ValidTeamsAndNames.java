package code.wars.valid_teams_and_names;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ValidTeamsAndNames {

    public static String validate(String s) {

        String[] teams = s.split("\\D:");

        int validTeams = 0;
        List<String> membersList = new ArrayList<>();
        for (String team : teams) {
            String[] members = team.split(",");
            if (members.length >= 2) {
                validTeams++;
                membersList.addAll(Arrays.asList(members));
            }

        }

        return "%s:%s".formatted(validTeams, String.join(",", membersList));
    }
}
