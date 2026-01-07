package zoo.foods.fleshes;

import zoo.foods.Food;

public abstract class Flesh extends Food {

    public Flesh(String productName, String volumeUnit, double volume, int expirationDate) {
        super(productName, volumeUnit, volume, expirationDate);
    }

}