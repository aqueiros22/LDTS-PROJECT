package Positions;

public abstract class Special {
    private String name;
    private int index;
    private Position position;
    public Special(String name, int index, Position position) {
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
