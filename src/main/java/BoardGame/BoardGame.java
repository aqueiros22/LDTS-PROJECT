package BoardGame;

import Elements.Board;
import Elements.Dice;
import Elements.Player;
import GUI.LanternaGUI;
import Positions.Position;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class BoardGame {
    private final LanternaGUI graphics;
    private Board board;
    private List<Player> players = new ArrayList<>();
    private int turn;
    private int totalturns;
    private Dice dice = new Dice();
    public BoardGame(LanternaGUI graphics) {
        this.graphics=graphics;
        this.board = new Board();
        Player p1 = new Player("1", new Position(97,62));
        Player p2 = new Player("2", new Position(99,62));
        this.players.add(p1);
        this.players.add(p2);
        this.turn = 0;
        this.totalturns = 0;
    }
    public Board getBoard() {
        return board;
    }
    public List<Player> getPlayers() {
        return players;
    }

    public LanternaGUI getGraphics(){ return graphics; }

    public void playTurn() {

        Player currentPlayer = players.get(turn);

    }
    public void movePlayer(Player player, int steps) {
        player.setIndex(player.getIndex() + steps);
    }
    public void handleBoardPosition(Player player) {

    }

    public boolean isGameOver(){
        if (totalturns > 40) return true;
        //if (players.get(turn).isBankrupt()) return true;
        return false;
    }

    public void drawBoard() throws IOException {
        this.graphics.clear();
        URL resource = LanternaGUI.class.getResource("/board/monopolyBoard.txt");
        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));
        List<String> lines = new ArrayList<>();
        for(String line; (line = br.readLine())!=null;) lines.add(line);
        for(int y = 0; y < lines.size(); y++){
            String l = lines.get(y);
            for(int x = 0; x < l.length(); x++){
                char c = l.charAt(x);
                switch(c){
                    case ' ':
                        break;
                    case '@':
                        this.graphics.drawChar(new Positions.Position(x,y),'█', "#8C573C");
                        break;
                    case '!':
                        this.graphics.drawChar(new Positions.Position(x,y),'█', "#B5DFF9");
                        break;
                    case '.':
                        this.graphics.drawChar(new Positions.Position(x,y),'█', "#C94893");
                        break;
                    case ',':
                        this.graphics.drawChar(new Positions.Position(x,y),'█', "#DF993E");
                        break;
                    case '-':
                        this.graphics.drawChar(new Positions.Position(x,y),'█', "#D93831");
                        break;
                    case ';':
                        this.graphics.drawChar(new Positions.Position(x,y),'█', "#FCF150");
                        break;
                    case '/':
                        this.graphics.drawChar(new Positions.Position(x,y),'█', "#55AE63");
                        break;
                    case '+':
                        this.graphics.drawChar(new Positions.Position(x,y),'█', "#300BB5");
                        break;
                    case ':':
                        this.graphics.drawChar(new Positions.Position(x,y),'█', "#BEAAAA");
                        break;
                    case '<':
                        this.graphics.drawChar(new Positions.Position(x,y),'^', "#FFFF00");
                        break;
                    default:
                        this.graphics.drawChar(new Positions.Position(x,y),c, "#FFFFFF");
                        break;
                }
            }
        }
        Position p1 = this.players.get(0).getPosition();
        Position p2 = this.players.get(1).getPosition();
        this.graphics.drawChar(p1, '1', "#FF8FF4");
        this.graphics.drawChar(p2, '2', "#FF8FF4");
        this.graphics.refresh();
    }
}

