package Elements;

import Elements.Player;
import Positions.Position;
import Positions.Cell;

public class Parking extends Cell {
    private int parkingMoney = 0;

    public Parking(String name, int index, Position position) {
        super(name, index, position);
    }

    public void activate(Player player){
        player.receivePayment(parkingMoney);
        parkingMoney = 0;
    }

    public void addMoney(int amount){
        parkingMoney += amount;
    }

    public int getParkingMoney() {
        return parkingMoney;
    }
}
