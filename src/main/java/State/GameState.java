package State;

import BoardGame.BoardGame;
import Elements.*;

import java.util.List;

public class GameState extends State<BoardGame> {
    private Board board;
    private List<Player> players;
    private int turn;
    private int totalturns;
    private Dice dice;
    public GameState(BoardGame b) {
        super(b);
        board = new Board();
        players.add(new Player("Player 1"));
        players.add(new Player("Player 2"));
        turn = 0;
        totalturns = 0;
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
        // Implement logic based on the player's position on the board
        // You might want to handle property transactions, chance cards, etc.
    }

    private boolean isGameOver(){
        if (totalturns > 40) return true;
        //if (players.get(turn).isBankrupt()) return true;
        return false;
    }
}
