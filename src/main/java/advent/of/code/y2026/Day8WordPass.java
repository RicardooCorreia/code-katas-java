package advent.of.code.y2026;

public class Day8WordPass {

    public String password(String seed, int passwordStart, int passwordLength) {

        StringBuilder stringBuilder = new StringBuilder(seed);

        int startFrom = 0;
        int lettersToTake = 1;
        while (stringBuilder.length() < passwordStart + passwordLength) {
            StringBuilder toAdd = new StringBuilder();
            for (int i = startFrom; i < startFrom + lettersToTake; i++) {
                toAdd.append(stringBuilder.charAt(i));
            }
            stringBuilder.append(toAdd.reverse());
            startFrom++;
            lettersToTake++;
        }

        return stringBuilder.substring(passwordStart - 1, passwordStart + passwordLength - 1);
    }
}
