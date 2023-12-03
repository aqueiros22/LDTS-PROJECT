import Positions.Position;
import Positions.Special;

public class Go extends Special {
    final static int goPass = 200;

    public Go(String name, int index, Position position) {
        super(name, index, position);
    }

    public void activate (Player player){
        player.receivePayment(goPass);
    }
}
