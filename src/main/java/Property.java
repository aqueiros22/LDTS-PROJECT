public class Property {
    private String name;
    private int price;
    private int rent;
    private Player owner;
    private boolean mortgaged;

    public Property(String name, int price, int rent) {
        this.name = name;
        this.price = price;
        this.rent = rent;
        this.owner = null;
        this.mortgaged = false;

    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getRent() {
        return rent;
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player newOwner) {
        this.owner = newOwner;
    }
    public boolean isMortgaged() {
        return mortgaged;
    }
    public void mortage(){
        if(owner != null && !mortgaged){
            // adicionar saldo ao dono
            mortgaged = true;
        }
        else{
            System.out.println("The property can't be mortgaged");
        }
    }
}
