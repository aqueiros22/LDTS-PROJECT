package Positions;

public abstract class Cell {
    private String name;
    private int index;
    private Position position;
    public Cell(String name, int index, Position position) {
        this.name = name;
        this.index = index;
        this.position = position;
    }
    public String getName() {
        return name;
    }

    public int getIndex() {
        return index;
    }

    public Position getPosition() {
        return position;
    }
}
