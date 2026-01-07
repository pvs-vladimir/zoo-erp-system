package zoo.animals;

public enum AnimalType {
    LION("Лев"),
    PARROT("Попугай"),
    SNAKE("Змея"),
    SALMON("Лосось");

    private final String showType;

    AnimalType(String showType) {
        this.showType = showType;
    }

    @Override
    public String toString() {
        return showType;
    }
}