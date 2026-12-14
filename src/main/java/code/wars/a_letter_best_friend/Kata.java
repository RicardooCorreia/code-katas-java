package code.wars.a_letter_best_friend;

public class Kata {

    public static boolean bestFriend(String string, char letter1, char letter2) {

        for (int i = 0; i < string.length(); i++) {
            if (string.charAt(i) == letter1 && (i == string.length() - 1 || string.charAt(i + 1) != letter2)) {
                return false;
            }
        }
        return true;
    }
}