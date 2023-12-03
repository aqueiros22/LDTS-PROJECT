import Positions.Position;
import Positions.Special;

public class Jail extends Special {

    public Jail(String name, int index, Position position) {
        super(name, index, position);
    }

    public GameOption activate(Player player){
        if (player.isInJail())
            return new GetOutOfTheJailOption(player);
        return null;
    }
}
