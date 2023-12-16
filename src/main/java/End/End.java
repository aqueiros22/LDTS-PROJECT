package End;

import Elements.Player;

import java.util.Arrays;
import java.util.List;

public class End {
    private final List<String> options;
    private int currentOption = 0;
    private List<Player> winners;

    public End(List<Player> gameWinners){
        this.options = Arrays.asList("Play New Game", "Quit Game");
        this.winners=gameWinners;
    }
    public void nextOption(){
        currentOption = (currentOption+1)%this.options.size();
    }
    public void previousOption(){
        currentOption = (currentOption-1+this.options.size())%this.options.size();
    }
    public String getOption(int i) { return options.get(i); }
    public boolean isSelected(int i) { return i==currentOption; }

    public List<Player> getWinners() {
        return winners;
    }
}

