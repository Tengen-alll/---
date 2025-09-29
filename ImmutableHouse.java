final class ImmutableHouse {
    private final int floors;

    public ImmutableHouse(int floors) {
        this.floors = floors;
    }

    public int getFloors() {
        return floors;
    }

    // Нет сеттера - объект неизменяемый

    private String getFloorWord() {
        if (floors % 10 == 1 && floors % 100 != 11) {
            return "этажом";
        } else if ((floors % 10 >= 2 && floors % 10 <= 4) &&
                (floors % 100 < 10 || floors % 100 >= 20)) {
            return "этажами";
        } else {
            return "этажами";
        }
    }

    @Override
    public String toString() {
        return "дом с " + floors + " " + getFloorWord() ;
    }
}