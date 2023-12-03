package Menu;

import java.util.Arrays;
import java.util.List;

public class MainMenu {
    private final List<String> options;
    private int currentOption = 0;

    public MainMenu(){
        this.options = Arrays.asList("Start Game", "Quit Game");
    }
    public void nextOption(){
        currentOption = (currentOption+1)%this.options.size();
    }
    public void previousOption(){
        currentOption = (currentOption-1+this.options.size())%this.options.size();
    }
    public String getOption(int i) { return options.get(i); }
    public boolean isSelected(int i) { return i==currentOption; }
    public boolean startSelected() { return isSelected(0); }
    public boolean quitSelected() { return isSelected(1); }
}
