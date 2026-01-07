package zoo.employees;

public enum EmployeeType {
    KEEPER("Смотритель"),
    CLEANER_WORKER("Уборщик"),
    VET("Ветеринар");

    private final String showType;

    EmployeeType(String showType) {
        this.showType = showType;
    }

    @Override
    public String toString() {
        return showType;
    }
}