import BoardGame.BoardGame;
import Elements.Board;
import Elements.Dice;
import Elements.Player;
import End.End;
import GUI.GUI;
import GUI.LanternaGUI;
import Menu.MainMenu;
import Positions.Position;
import State.MainMenuState;
import State.GameState;
import State.EndState;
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
        int f =0;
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
                    if(menu.isSelected(0)) this.state= new GameState(new BoardGame(gui));
                }
                gui.clear();
                gui.drawText(new Position(8,10), "MONOPOLY", "#FF0000");
                gui.drawText(new Position(10,13), "Main Menu", "#FFFFFF");

                for(int i = 0; i<2; i++){
                    gui.drawText(new Position(11, 16+2*i), menu.getOption(i), menu.isSelected(i) ? "#FF0000":"#FFFFFF" );
                }
                gui.refresh();
                try{
                    Thread.sleep(100);
                } catch (InterruptedException e){}
            }

            if(this.state instanceof GameState){
                GameState gs = (GameState) state;
                BoardGame game = gs.getMod();
                if(f==0){
                    game.getUserInputForMaxTurns();
                    f=1;
                }
                game.drawBoard();
                game.playTurn();
                if(game.getWinners().size()>0){
                    this.state=new EndState(new End(game.getWinners()));
                }
                try{
                    Thread.sleep(2000);
                } catch(InterruptedException e){}
            }

            if(this.state instanceof EndState){
                String winText;
                EndState es = (EndState) state;
                End end = es.getMod();
                if(end.getWinners().size()==2) winText="Both Players Won!";
                else winText="Player "+end.getWinners().get(0).getName().charAt(0)+" Won!";
                GUI.ACTION action = gui.getNextAction();
                switch (action) {
                    case UP:
                        end.previousOption();
                        break;
                    case DOWN:
                        end.nextOption();
                        break;
                    case CHOOSE:
                        if(end.isSelected(1)) this.state=null;
                        if(end.isSelected(0)) this.state= new GameState(new BoardGame(gui));
                }
                gui.clear();
                gui.drawText(new Position(8,10), winText, "#FFFFFF");
                gui.drawText(new Position(10,13), "Congratulations", "#FFFFFF");
                for(int i = 0; i<2; i++){
                    gui.drawText(new Position(11, 16+2*i), end.getOption(i), end.isSelected(i) ? "#FF0000":"#FFFFFF" );
                }
                gui.refresh();
                try{
                    Thread.sleep(100);
                } catch (InterruptedException e){}
            }
        }
        gui.close();
        System.exit(0);
    }

}
