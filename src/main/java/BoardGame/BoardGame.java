package BoardGame;

import Elements.Board;
import Elements.Dice;
import Elements.Player;

import java.util.ArrayList;
import java.util.List;

public class BoardGame {
    private Board board;
    private List<Player> players = new ArrayList<Player>();
    private int turn;
    private int totalturns;
    private Dice dice;
    public BoardGame() {
        board = new Board();
        Player p1 = new Player("1");
        Player p2 = new Player("2");
        players.add(p1);
        players.add(p2);
        turn = 0;
        totalturns = 0;
    }
    public Board getBoard() {
        return board;
    }
    public List<Player> getPlayers() {
        return players;
    }


    private void playTurn(Player player) {
        Player currentPlayer = players.get(turn);
        if (currentPlayer.isInJail()){
            //check if he has getoutofjailfreecard
            //option to buy is way out
        }
        int diceroll = dice.roll();
        int dice1 = dice.getRoll1();
        int dice2 = dice.getRoll2();
        if (currentPlayer.isInJail()){
            if (dice1 == dice2) currentPlayer.getOutOfJail();
            return;
        }
        movePlayer(currentPlayer,diceroll);
        handleBoardPosition(currentPlayer);
        turn = (turn + 1) % players.size();
    }
    private void movePlayer(Player player, int steps) {
        player.setIndex(player.getIndex() + steps);
    }
    private void handleBoardPosition(Player player) {

    }

    private boolean isGameOver(){
        if (totalturns > 40) return true;
        //if (players.get(turn).isBankrupt()) return true;
        return false;
    }
}

