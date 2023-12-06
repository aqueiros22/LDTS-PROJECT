import Elements.Player;

public class Bank {
    private int totalMoney;

    public Bank(int initialMoney) {
        this.totalMoney = initialMoney;
    }

    public int getTotalMoney() {
        return totalMoney;
    }

    public void pay(Player player, int amount) {
        if (amount > 0 && totalMoney >= amount) {
            totalMoney -= amount;
            player.receivePayment(amount);
            System.out.println(player.getName() + " received $" + amount + " from the bank.");
        } else {
            System.out.println("Bank cannot pay $" + amount + " to " + player.getName());
        }
    }

    public void receive(Player player, int amount) {
        if (amount > 0) {
            totalMoney += amount;
            player.pay(amount);
            System.out.println(player.getName() + " paid $" + amount + " to the bank.");
        }
    }
}
