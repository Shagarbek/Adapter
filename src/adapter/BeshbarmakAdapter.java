package adapter;

public class BeshbarmakAdapter implements ModernCuisine {

    private final TraditionalDish traditionalDish;

    public BeshbarmakAdapter(TraditionalDish traditionalDish) {
        this.traditionalDish = traditionalDish;
    }

    @Override
    public void makeDish() {
        traditionalDish.cookBeshbarmak();
    }
}
