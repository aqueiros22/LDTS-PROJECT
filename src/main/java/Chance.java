import Positions.Position;
import Positions.Special;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Chance extends Special {
    private List<Card> cards = createCards();
    public Chance(String name, int index, Position position) {
        super(name, index, position);
    }
    private List<Card> createCards(){
        List<Card> cards = new ArrayList<Card>();
        cards.add(new Card("Money", 50));
        cards.add(new Card("Money", 75));
        cards.add(new Card("Money", 100));
        cards.add(new Card("Money", 125));
        cards.add(new Card("Money", 150));
        cards.add(new Card("Money", -25));
        cards.add(new Card("Money", -50));
        cards.add(new Card("Free", 0)); //Out of jail card;
        cards.add(new Card("Jail", 50));  //Go to jail card;

        return cards;
    }
    public Card drawCard(){
        Random random = new Random();
        int index = random.nextInt(cards.size());
        return cards.get(index);
    }

}
