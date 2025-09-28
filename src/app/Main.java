package app;
import adapter.*;

public class Main {

    public static void main(String[] args) {
        TraditionalDish kazakhCook = new KazakhCook();
        ModernCuisine modernMenu = new BeshbarmakAdapter(kazakhCook);

        // The modern restaurant asks to "makeDish",
        // but under the hood Beshbarmak is cooked traditionally.
        modernMenu.makeDish();
    }
}
