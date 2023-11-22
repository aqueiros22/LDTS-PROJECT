public class Player implements Observer{
    private String name;
    private int money;

    public Player(String name) {
        this.name = name;
        this.money = 1000; // Initial balance for each player
    }

    public String getName() {
        return name;
    }

    public int getMoney() {
        return money;
    }

    public void pay(int value) {
        money -= value;
    }

    public void receivePayment(int value) {
        money += value;
    }

    @Override
    public void update(Property property, Player player) {

        int rent = property.getRent();
        pay(rent);
        player.receivePayment(rent);
        System.out.println(getName() + " pay $" + rent + " to " + player.getName());
    }
}
