package zoo.foods.plants;

import zoo.foods.Food;

public abstract class Plant extends Food {

    public Plant(String productName, String volumeUnit, double volume, int expirationDate) {
        super(productName, volumeUnit, volume, expirationDate);
    }
    
}