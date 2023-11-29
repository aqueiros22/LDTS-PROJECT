public class Jail extends Special{

    public Jail(String name) {
        super(name);
    }

    public GameOption activate(Player player){
        if (player.isInJail())
            return new GetOutOfTheJailOption(player);
        return null;
    }
}
