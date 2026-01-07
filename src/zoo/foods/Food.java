package zoo.foods;

public abstract class Food {
    private final String productName;
    private final String volumeUnit;
    private double volume;
    private int expirationDate;
    private boolean isSpoiled;
    private boolean isConsumed;

    public Food(String productName, String volumeUnit, double volume, int expirationDate) {
        this.productName = productName;
        this.volumeUnit = volumeUnit;
        this.volume = volume;
        this.expirationDate = expirationDate;
        this.isSpoiled = false;
        this.isConsumed = false;
        System.out.println(String.format("Завоз корма: %s (количество - %.1f %s, срок годности - %d дней)",
                           productName, volume, volumeUnit, expirationDate));
    }

    public String getProductName() {
        return productName;
    }

    public String getVolumeUnit() {
        return volumeUnit;
    }

    public double getVolume() {
        return volume;
    }

    public int getExpirationDate() {
        return expirationDate;
    }

    public boolean isSpoiled() {
        return isSpoiled;
    }

    public boolean isConsumed() {
        return isConsumed;
    }

    public void addPortion(double amount) {
        if (amount > 0) {
            volume += amount;
        }
    }

    public void reducePortion(double amount) {
        if (amount > 0) {
            volume = Double.max((volume - amount), 0);
        }
    }

    public void spendShelfDay() {
        expirationDate--;
        if (expirationDate == 0) {
            isSpoiled = true;
            System.out.println(String.format("\t%s: %d %s испортилось!", productName, (int) volume, volumeUnit));
        }
    }

    public void consume() {
        isConsumed = true;
        System.out.println(String.format("\t%s: %d %s съедено!", productName, (int) volume, volumeUnit));
    }
}