package Options;

import Elements.Player;

public class GetOutOfTheJailOption extends GameOption {
    private Player player;

    public GetOutOfTheJailOption(Player player) {
        this.player = player;
    }

    @Override
    public String activate() {
        if (player.getOutOfJail()) {
            return player.getName() + " paid $100 to leave the jail";
        } else {
            return "Not enough money";
        }
    }
}
