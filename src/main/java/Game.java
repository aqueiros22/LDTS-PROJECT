import BoardGame.BoardGame;
import Elements.Board;
import Elements.Dice;
import Elements.Player;
import GUI.GUI;
import GUI.LanternaGUI;
import Menu.MainMenu;
import Positions.Position;
import State.MainMenuState;
import State.GameState;
import State.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

public class Game {
    private final LanternaGUI gui;

    private State<?> state;

    public Game() throws IOException, URISyntaxException, FontFormatException {
        this.gui = new LanternaGUI(115,70);
        this.state = new MainMenuState(new MainMenu());
    }
    public void run() throws IOException{
        while (this.state!=null){

            if(this.state instanceof MainMenuState){
                GUI.ACTION act = gui.getNextAction();
                MainMenuState mms = (MainMenuState) state;
                MainMenu menu = mms.getMod();
                switch (act) {
                    case UP:
                        menu.previousOption();
                        break;
                    case DOWN:
                        menu.nextOption();
                        break;
                    case CHOOSE:
                    if(menu.isSelected(1)) this.state=null;
                    if(menu.isSelected(0)) this.state= new GameState(new BoardGame());
                }
                gui.clear();
                gui.drawText(new Position(8,10), "MONOPOLY", "#FF0000");
                gui.drawText(new Position(10,12), "Main Menu", "#FFFFFF");

                for(int i = 0; i<2; i++){
                    gui.drawText(new Position(11, 13+i), menu.getOption(i), menu.isSelected(i) ? "#FF0000":"#FFFFFF" );
                }
                gui.refresh();
                try{
                    Thread.sleep(100);
                } catch (InterruptedException e){}

            }
            if(this.state instanceof GameState){
                Board board = new Board();
                Dice dice = new Dice();
                List<Player> players = new ArrayList<Player>();
                int turn = 0;
                players.add(new Player("Elements.Player 1"));
                players.add(new Player("Elements.Player 2"));



            }
            //if(this.state is instanceof FinalScoreState (if implemented)) ...
        }
        gui.close();
        System.exit(0);
    }

}
