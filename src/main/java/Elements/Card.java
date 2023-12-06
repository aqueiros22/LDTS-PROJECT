package Elements;

public class Card {
    private String type;
    private int value;

    public Card(String t, int val){
        this.type=t;
        this.value=val;
    }
    public String getType() {
        return type;
    }
    public int getValue() {
        return value;
    }


}
