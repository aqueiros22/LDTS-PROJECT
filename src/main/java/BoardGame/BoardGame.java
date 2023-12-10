package BoardGame;

import Elements.*;
import Elements.Board;
import Elements.Chance;
import Elements.Dice;
import Elements.Player;
import GUI.LanternaGUI;
import Positions.Position;
import Property.IndividualProperty;
import com.googlecode.lanterna.input.KeyStroke;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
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
        Player p1 = new Player("1", new Position(99,62));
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

    public void playTurn() throws IOException {
        Player currentPlayer = players.get(turn%2);
        graphics.drawText(new Position(16,21), "It's Player "+currentPlayer.getName()+"'s turn!", "#FFFFFF");
        graphics.refresh();
        try{
            Thread.sleep(2000);
        } catch (InterruptedException e) {}
        dice.roll();
        int firstRoll = dice.getRoll1();
        int secondRoll = dice.getRoll2();
        if(currentPlayer.isInJail()){ handleInJail(currentPlayer, firstRoll, secondRoll); }
        if(!currentPlayer.isInJail()){
            graphics.drawText(new Position(16,24), "You rolled a "+(firstRoll+secondRoll)+" ("+firstRoll+"+"+secondRoll+")!", "#FFFFFF");
            graphics.refresh();
            try{
                Thread.sleep(2500);
            } catch (InterruptedException e) {}
            Position oldPlayerPosition = currentPlayer.getPosition();
            this.movePlayer(currentPlayer, firstRoll+secondRoll);
            graphics.redrawPlayer(oldPlayerPosition, currentPlayer);
            graphics.refresh();
            graphics.drawText(new Position(16,26), "You landed on "+getLandingName(currentPlayer)+"!", "#FFFFFF");
            this.handleBoardPosition(currentPlayer);
            graphics.drawText(new Position(16,31), "Turn ended.", "#FFFFFF");
            graphics.refresh();
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {}
        }
        turn++;
        totalturns++;
    }

    public String getLandingName(Player player){
        int index= player.getIndex();
        List<Integer> specialIndexes = new ArrayList<>(Arrays.asList(0,4,7,11,14,18,21,25));
        List<Integer> houseIndexes = new ArrayList<>(Arrays.asList(1,2,3,5,6,8,9,10,12,13,15,16,17,19,20,22,23,24,26,27));
        if (specialIndexes.contains(index)) return board.getSpecials().get(specialIndexes.indexOf(index)).getName();
        else return board.getProperties().get(houseIndexes.indexOf(index)).getName();
    }

    public void movePlayer(Player player, int steps) throws IOException {
        int index = player.getIndex()+steps;
        if(index>27){
            graphics.drawText(new Position(16,25), "You receive 200€!", "#FFFFFF");
            graphics.refresh();
            player.receivePayment(200);
            index=index%28;
        }
        player.setIndex(index);
        List<Integer> specialIndexes = new ArrayList<>(Arrays.asList(0,4,7,11,14,18,21,25));
        List<Integer> houseIndexes = new ArrayList<>(Arrays.asList(1,2,3,5,6,8,9,10,12,13,15,16,17,19,20,22,23,24,26,27));
        if(specialIndexes.contains(index)) {
            player.setIndex(index);
            player.setPosition(board.getSpecials().get(specialIndexes.indexOf(index)).getPosition());
        }
        else {
            player.setIndex(index);
            player.setPosition(this.board.getProperties().get(houseIndexes.indexOf(index)).getPosition());
        }
    }
    public void handleBoardPosition(Player player) throws IOException {
        int index = player.getIndex();
        switch (index) {
            case 0:
                break;
            case 7:
                graphics.drawText(new Position(16, 27), "Just visiting jail!", "#FFFFFF");
                graphics.refresh();
                break;
            case 4:
            case 11:
            case 18:
                graphics.drawText(new Position(16, 27), "You draw a card!", "#FFFFFF");
                graphics.refresh();
                Chance chance = (Chance) this.board.getSpecials().get(1);
                Card drawn = chance.drawCard();
                if (drawn.getType().equals("Money")) {
                    if (drawn.getValue() > 0)
                        graphics.drawText(new Position(16, 28), "Lucky you! Receive " + drawn.getValue() + "€ from the bank!", "#FFFFFF");
                    if (drawn.getValue() < 0)
                        graphics.drawText(new Position(16, 28), "You got unlucky. Pay " + Math.abs(drawn.getValue()) + "€ to the bank.", "#FFFFFF");
                    player.receivePayment(drawn.getValue());
                } else if (drawn.getType().equals("Free")) {
                    graphics.drawText(new Position(16, 28), "You got very lucky! Receive a Get Out of Jail Card!", "#FFFFFF");
                    graphics.refresh();
                    player.incrementOutOfJailCards(1);
                } else {
                    graphics.drawText(new Position(16, 28), "The police caught you doing something very bad. Go To Jail!", "#FFFFFF");
                    graphics.refresh();
                    Jail jail = (Jail) this.board.getSpecials().get(2);
                    player.setInJail(true);
                    player.setIndex(jail.getIndex());
                    player.setPosition(jail.getPosition());
                }
                break;
            case 14:
                Parking parking = (Parking) this.board.getSpecials().get(4);
                graphics.drawText(new Position(16, 28), "You get " + parking.getParkingMoney() + "€ from parking!", "#FFFFFF");
                graphics.refresh();
                parking.activate(player);
                break;
            case 21:
                graphics.drawText(new Position(16, 28), "The police caught you doing something very bad. Go To Jail!", "#FFFFFF");
                graphics.refresh();
                Jail jail = (Jail) this.board.getSpecials().get(2);
                player.setInJail(true);
                player.setIndex(jail.getIndex());
                player.setPosition(jail.getPosition());
                break;
            case 25:
                Tax tax = (Tax) this.board.getSpecials().get(7);
                graphics.drawText(new Position(16, 28), "The taxes caught up to you! Pay " + tax.getPrice() + "€.", "#FFFFFF");
                graphics.refresh();
                Parking park = (Parking) this.board.getSpecials().get(4);
                player.pay(tax.getPrice());
                park.addMoney(tax.getPrice());
                break;
            default:
                List<Integer> houseIndexes = new ArrayList<>(Arrays.asList(1, 2, 3, 5, 6, 8, 9, 10, 12, 13, 15, 16, 17, 19, 20, 22, 23, 24, 26, 27));
                IndividualProperty house = this.board.getProperties().get(houseIndexes.indexOf(index));
                if (house.getOwner() == null) {
                    if (player.getMoney() >= house.calculatePrice()) {
                        graphics.drawText(new Position(16, 27), "Would you like to buy " + house.getName() + " for " + house.calculatePrice() + "€? (Y/N)", "#FFFFFF");
                        graphics.refresh();
                        KeyStroke key;
                        char choice;
                        do {
                            key = graphics.getScreen().pollInput();
                            choice = (key != null) ? Character.toLowerCase(key.getCharacter()) : ' ';
                        } while (choice != 'y' && choice != 'n');
                        switch (choice) {
                            case 'y':
                                graphics.drawText(new Position(16, 28), "You bought " + house.getName() + " !", "#FFFFFF");
                                graphics.refresh();
                                player.pay(house.calculatePrice());
                                house.setOwner(player);
                                break;
                            case 'n':
                                graphics.drawText(new Position(16, 28), "You don't buy " + house.getName() + ".", "#FFFFFF");
                                graphics.refresh();
                                break;
                        }
                    }
                } else {
                    if (house.getOwner() != player) {
                        if (player.getMoney() >= house.calculateRent()) {
                            graphics.drawText(new Position(16, 27), "You have to pay " + house.calculateRent() + " to " + house.getOwner().getName(), "#FFFFFF");
                            graphics.refresh();
                            player.pay(house.calculateRent());
                            house.getOwner().receivePayment(house.calculateRent());
                            graphics.drawText(new Position(16, 28), "Rent paid to " + house.getOwner().getName() + ".", "#FFFFFF");
                            graphics.refresh();
                        } else {
                            graphics.drawText(new Position(16, 27), "You don't have enough money to pay rent to " + house.getOwner().getName(), "#FFFFFF");
                            graphics.refresh();
                            if (player.isBankrupt(house.calculateRent())) {
                                graphics.drawText(new Position(16, 28), "Game over - Player is bankrupt!", "#FFFFFF");
                                graphics.refresh();
                            } else {
                                graphics.drawText(new Position(16, 28), "You sold properties and can now pay rent.", "#FFFFFF");
                                graphics.refresh();
                            }
                        }
                    }
                }
        }
    }

    public void handleInJail(Player player, int roll1, int roll2) throws IOException {
        int jailTurns = player.getJailCount();
        if (jailTurns == 3) {
            graphics.drawText(new Position(16, 22), "You have spent 3 turns in jail. You are now free!", "#FFFFFF");
            graphics.refresh();
            player.setInJail(false);
            player.resetJailCount();
        } else if (player.getOutOfJailCards() > 0) {
            graphics.drawText(new Position(16, 22), "You use a card to leave jail!", "#FFFFFF");
            graphics.refresh();
            player.incrementOutOfJailCards(-1);
            player.setInJail(false);
            player.resetJailCount();
        } else if (roll1 == roll2) {
            graphics.drawText(new Position(16, 22), "You rolled a double, you are free from jail!", "#FFFFFF");
            graphics.refresh();
            player.setInJail(false);
            player.resetJailCount();
        } else if (player.getMoney() > 100) {
            graphics.drawText(new Position(16, 22), "Pay 100€ to leave jail? (Y/N)", "#FFFFFF");
            graphics.refresh();
            KeyStroke key;
            char choice;
            do {
                key = graphics.getScreen().pollInput();
                choice = (key != null) ? Character.toLowerCase(key.getCharacter()) : ' ';
            } while (choice != 'y' && choice != 'n');
            switch (choice) {
                default:
                    graphics.drawText(new Position(16, 23), "Invalid choice. Please enter 'Y' or 'N'.", "#FFFFFF");
                    graphics.refresh();
                    break;
                case 'y':
                    graphics.drawText(new Position(16, 23), "You paid 100€ to leave jail!", "#FFFFFF");
                    graphics.refresh();
                    player.pay(100);
                    player.setInJail(false);
                    player.resetJailCount();
                    break;
                case 'n':
                    graphics.drawText(new Position(16, 23), "You stay in jail.", "#FFFFFF");
                    graphics.drawText(new Position(16, 31), "Turn ended.", "#FFFFFF");
                    graphics.refresh();
                    player.incrementJailCount();
                    break;
            }
        }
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

