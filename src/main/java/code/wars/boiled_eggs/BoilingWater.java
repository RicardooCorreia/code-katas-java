package code.wars.boiled_eggs;

public class BoilingWater {

    private static final int POT_SIZE = 8;
    private static final int COOK_TIME = 5;

    public static int cookingTime(int eggs){

        if (eggs == 0) {
            return 0;
        }
        return (((eggs - 1) / POT_SIZE) + 1) * COOK_TIME;
    }
}
