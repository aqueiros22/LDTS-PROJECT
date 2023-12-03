import Positions.Position;
import Positions.Special;

public class GoToJail extends Special {

    public GoToJail(String name, int index, Position position) {
        super(name, index, position);
    }

    public void activate(Player player){
        player.goToJail();
    }
}
