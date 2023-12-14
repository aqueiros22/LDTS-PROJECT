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
import com.googlecode.lanterna.input.KeyType;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BoardGame {
    private final LanternaGUI graphics;
    private Board board;
    private List<Player> players = new ArrayList<>();
    private int turn;
    private int totalTurns;
    private List<Player> winners = new ArrayList<>();
    private final Dice dice = new Dice();
    private int maxTurns;

    public BoardGame(LanternaGUI graphics) {
        this.graphics = graphics;
        this.board = new Board();
        Player p1 = new Player("1", new Position(98, 61));
        Player p2 = new Player("2", new Position(96, 61));
        this.players.add(p1);
        this.players.add(p2);
        this.turn = 0;
        this.maxTurns = getUserInputForMaxTurns();
    }
    private int getUserInputForMaxTurns() {
        int maxTurns = 0;
        try {
            graphics.drawText(new Position(16, 21), "Enter the number of turns you want to play:", "#FFFFFF");
            graphics.refresh();

            StringBuilder inputStringBuilder = new StringBuilder();
            KeyStroke key;
            char keyChar;

            do {
                key = graphics.getScreen().pollInput();
                keyChar = (key != null) ? key.getCharacter() : 0;

                if (Character.isDigit(keyChar)) {
                    inputStringBuilder.append(keyChar);
                    graphics.drawText(new Position(16, 23), inputStringBuilder.toString(), "#FFFFFF");
                    graphics.refresh();
                }
            } while (keyChar != '\n');

            maxTurns = Integer.parseInt(inputStringBuilder.toString().trim());
        } catch (IOException e) {
            e.printStackTrace(); // Handle the exception as needed
        }

        return maxTurns;
    }

    public int getPlayerHousesInGroup(Player player, String groupName) {
        int count = 0;
        for (IndividualProperty property : board.getProperties()) {
            if (property.getOwner() == player && property.getGroup().equals(groupName)) {
                count++;
            }
        }
        return count;
    }

    public Board getBoard() {
        return board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public LanternaGUI getGraphics() {
        return graphics;
    }

    public List<Player> getWinners() {
        return winners;
    }

    public void wait(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    public void playTurn() throws IOException {
        Player currentPlayer = players.get(turn % 2);
        Player otherPlayer = players.get((turn + 1) % 2);
        Parking parking = (Parking) this.board.getSpecials().get(4);
        graphics.drawText(new Position(16, 21), "It's Player " + currentPlayer.getName() + "'s turn!", "#FFFFFF");
        graphics.drawText(new Position(7, 5), "" + parking.getParkingMoney() + "", "#FFFFFF");
        graphics.drawText(new Position(72, 10), "Player" + currentPlayer.getName() + " money:" + currentPlayer.getMoney(), "#FFFFFF");
        graphics.refresh();


        graphics.drawText(new Position(16, 24), "Do you want to (R)oll the dice, (M)ortgage properties,", "#FFFFFF");
        graphics.drawText(new Position(16, 25), " (U)nmortage properties or (C)hange properties?", "#FFFFFF");
        graphics.refresh();

        KeyStroke key;
        char choice;
        do {
            key = graphics.getScreen().pollInput();
            choice = (key != null) ? Character.toLowerCase(key.getCharacter()) : ' ';
        } while (choice != 'r' && choice != 'm' && choice != 'u' && choice != 'c');

        if (choice == 'r') {
            dice.roll();
            int firstRoll = dice.getRoll1();
            int secondRoll = dice.getRoll2();
            wait(2000);

            if (currentPlayer.isInJail()) {
                handleInJail(currentPlayer, firstRoll, secondRoll);
            }

            if (!currentPlayer.isInJail()) {
                graphics.drawText(new Position(16, 27), "You rolled a " + (firstRoll + secondRoll) + " (" + firstRoll + "+" + secondRoll + ")!", "#FFFFFF");
                graphics.refresh();
                wait(2500);
                Position oldPlayerPosition = currentPlayer.getPosition();
                this.movePlayer(currentPlayer, firstRoll + secondRoll);
                graphics.redrawPlayer(oldPlayerPosition, currentPlayer);
                graphics.refresh();
                graphics.drawText(new Position(16, 29), "You landed on " + getLandingName(currentPlayer) + "!", "#FFFFFF");
                this.handleBoardPosition(currentPlayer);
                graphics.drawText(new Position(72, 10), "Player" + currentPlayer.getName() + " money:" + currentPlayer.getMoney(), "#FFFFFF");
                graphics.drawText(new Position(16, 32), "Press Enter to end your turn.", "#FFFFFF");
                graphics.refresh();

                KeyStroke enterKey;
                do {
                    enterKey = graphics.getScreen().pollInput();
                } while (enterKey == null || enterKey.getKeyType() != KeyType.Enter);
            }

            if (currentPlayer.getMoney() < 0) {
                currentPlayer.clearProperties();
                if (currentPlayer.getMoney() < 0) winners.add(players.get(turn % 2));
            }
            turn++;
            totalTurns++;
        } else if (choice == 'm') {
            graphics.drawText(new Position(16, 27), "You chose to mortgage properties.", "#FFFFFF");
            graphics.refresh();


            List<IndividualProperty> playerProperties = currentPlayer.getOwnedProperties();
            if (!playerProperties.isEmpty()) {
                graphics.drawText(new Position(16, 28), "Select a property to mortgage:", "#FFFFFF");
                graphics.refresh();

                for (int i = 0; i < playerProperties.size(); i++) {
                    graphics.drawText(new Position(16, 29 + i), (i + 1) + ". " + playerProperties.get(i).getName(), "#FFFFFF");
                }
                graphics.refresh();

                int selectedIndex;
                do {
                    KeyStroke key1 = graphics.getScreen().pollInput();
                    selectedIndex = (key1 != null) ? Character.getNumericValue(key1.getCharacter()) - 1 : -1;
                } while (selectedIndex < 0 || selectedIndex >= playerProperties.size());

                IndividualProperty selectedProperty = playerProperties.get(selectedIndex);
                currentPlayer.mortgageProperty(selectedProperty);
                graphics.drawText(new Position(16, 29 + playerProperties.size()), selectedProperty.getName() + " mortgaged.", "#FFFFFF");
                graphics.drawText(new Position(72, 10), "Player" + currentPlayer.getName() + " money:" + currentPlayer.getMoney(), "#FFFFFF");
                graphics.refresh();
                wait(1500);
            } else {
                graphics.drawText(new Position(16, 28), "You don't have any properties to mortgage.", "#FFFFFF");
                graphics.refresh();
                wait(1500);
            }
            graphics.drawText(new Position(16, 30), "Press Enter to continue", "#FFFFFF");
            graphics.refresh();

            while (true) {
                KeyStroke keyStroke = graphics.getScreen().pollInput();
                if (keyStroke != null && keyStroke.getKeyType() == KeyType.Enter) {
                    break;
                }
            }

            graphics.drawText(new Position(16, 27), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 28), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 29), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 30), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 31), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 32), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 33), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 34), "                                                                     ", "#FFFFFF");

            playTurn();
            graphics.refresh();
        } else if (choice == 'u') {
            graphics.drawText(new Position(16, 27), "You chose to unmortgage properties.", "#FFFFFF");
            graphics.refresh();

            List<IndividualProperty> mplayerProperties = currentPlayer.getMortgagedProperties();
            if (!mplayerProperties.isEmpty()) {
                graphics.drawText(new Position(16, 28), "Select a property to unmortgage:", "#FFFFFF");
                graphics.refresh();

                for (int i = 0; i < mplayerProperties.size(); i++) {
                    graphics.drawText(new Position(16, 29 + i), (i + 1) + ". " + mplayerProperties.get(i).getName(), "#FFFFFF");
                }
                graphics.refresh();

                int selectedIndex;
                do {
                    KeyStroke key1 = graphics.getScreen().pollInput();
                    selectedIndex = (key1 != null) ? Character.getNumericValue(key1.getCharacter()) - 1 : -1;
                } while (selectedIndex < 0 || selectedIndex >= mplayerProperties.size());

                IndividualProperty selectedProperty = mplayerProperties.get(selectedIndex);
                currentPlayer.unmortgageProperty(selectedProperty);
                graphics.drawText(new Position(16, 29 + selectedIndex), "                                     ", "#FFFFFF");
                graphics.drawText(new Position(72, 10), "Player" + currentPlayer.getName() + " money:" + currentPlayer.getMoney(), "#FFFFFF");
                graphics.refresh();
                wait(1500);
            } else {
                graphics.drawText(new Position(16, 28), "You don't have any properties to unmortgage.", "#FFFFFF");
                graphics.refresh();
                wait(1500);
            }

            graphics.drawText(new Position(16, 30), "Press Enter to continue", "#FFFFFF");
            graphics.refresh();

            while (true) {
                KeyStroke keyStroke = graphics.getScreen().pollInput();
                if (keyStroke != null && keyStroke.getKeyType() == KeyType.Enter) {
                    break;
                }
            }

            graphics.drawText(new Position(16, 27), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 28), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 29), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 30), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 31), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 32), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 33), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 34), "                                                                     ", "#FFFFFF");

            playTurn();
            graphics.refresh();
        } else if (choice == 'c') {
            graphics.drawText(new Position(16, 27), "You chose to change properties.", "#FFFFFF");
            graphics.refresh();
            IndividualProperty selectedProperty2 = null;
            IndividualProperty selectedProperty = null;

            List<IndividualProperty> playerProperties = currentPlayer.getOwnedProperties();
            List<IndividualProperty> otherplayerProperties = otherPlayer.getOwnedProperties();

            if (!playerProperties.isEmpty() && !otherplayerProperties.isEmpty()) {
                for (int i = 0; i < playerProperties.size(); i++) {
                    graphics.drawText(new Position(16, 29 + i), (i + 1) + ". " + playerProperties.get(i).getName(), "#FFFFFF");
                }
                graphics.refresh();

                int selectedIndex;
                do {
                    KeyStroke key1 = graphics.getScreen().pollInput();
                    selectedIndex = (key1 != null) ? Character.getNumericValue(key1.getCharacter()) - 1 : -1;
                } while (selectedIndex < 0 || selectedIndex >= playerProperties.size());

                selectedProperty = playerProperties.get(selectedIndex);
                for (int i = 0; i < otherplayerProperties.size(); i++) {
                    graphics.drawText(new Position(30, 29 + i), (i + 1) + ". " + otherplayerProperties.get(i).getName(), "#FFFFFF");
                }
                graphics.refresh();

                int selectedIndex1;
                do {
                    KeyStroke key1 = graphics.getScreen().pollInput();
                    selectedIndex1 = (key1 != null) ? Character.getNumericValue(key1.getCharacter()) - 1 : -1;
                } while (selectedIndex1 < 0 || selectedIndex1 >= otherplayerProperties.size());

                selectedProperty2 = otherplayerProperties.get(selectedIndex1);

            }
            graphics.drawText(new Position(16, 40), "Do Player "+ otherPlayer.getName() + " want to accept the trade? (y/n)", "#FFFFFF");
            graphics.refresh();

            KeyStroke acceptKey;
            do {
                acceptKey = graphics.getScreen().pollInput();
            } while (acceptKey == null || (acceptKey.getCharacter() != 'y' && acceptKey.getCharacter() != 'n'));

            if (acceptKey.getCharacter() == 'y') {

                currentPlayer.removeProperty(selectedProperty);
                currentPlayer.addProperty(selectedProperty2);
                selectedProperty2.setOwner(currentPlayer);

                otherPlayer.removeProperty(selectedProperty2);
                otherPlayer.addProperty(selectedProperty);
                selectedProperty.setOwner(otherPlayer);

                graphics.drawText(new Position(16, 42), "Trade successful!", "#FFFFFF");
                graphics.refresh();
            } else {
                graphics.drawText(new Position(16, 42), "Trade declined.", "#FFFFFF");
                graphics.refresh();
            }

            graphics.drawText(new Position(16, 43), "Press Enter to continue", "#FFFFFF");
            graphics.refresh();


            ;

            while (true) {
                KeyStroke keyStroke = graphics.getScreen().pollInput();
                if (keyStroke != null && keyStroke.getKeyType() == KeyType.Enter) {
                    break;
                }
            }
            graphics.drawText(new Position(16, 27), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 28), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 29), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 30), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 31), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 32), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 33), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 34), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 40), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 42), "                                                                     ", "#FFFFFF");
            graphics.drawText(new Position(16, 43), "                                                                     ", "#FFFFFF");

            playTurn();
            graphics.refresh();
        }

            if (totalTurns == maxTurns) {
                calculateWinners();
            }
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
            graphics.drawText(new Position(16,27), "You receive 200!", "#FFFFFF");
            graphics.refresh();
            player.receivePayment(200);
            graphics.drawText(new Position(72,10), "Player" + player.getName() + " money:" + player.getMoney(), "#FFFFFF");
            graphics.refresh();
            index=index%28;
        }
        player.setIndex(index);
        List<Integer> specialIndexes = new ArrayList<>(Arrays.asList(0,4,7,11,14,18,21,25));
        List<Integer> houseIndexes = new ArrayList<>(Arrays.asList(1,2,3,5,6,8,9,10,12,13,15,16,17,19,20,22,23,24,26,27));
        if(specialIndexes.contains(index)) {
            player.setIndex(index);
            Position toMove = this.board.getSpecials().get(specialIndexes.indexOf(index)).getPosition();
            int toMoveX = toMove.getX()-2*Character.getNumericValue(player.getName().charAt(0))+1;
            int toMoveY = toMove.getY();
            player.setPosition(new Position(toMoveX, toMoveY));
        }
        else {
            player.setIndex(index);
            Position toMove = this.board.getProperties().get(houseIndexes.indexOf(index)).getPosition();
            int toMoveX = toMove.getX()-2*Character.getNumericValue(player.getName().charAt(0))+1;
            int toMoveY = toMove.getY();
            player.setPosition(new Position(toMoveX, toMoveY));
        }
    }
    public void handleBoardPosition(Player player) throws IOException {
        int index = player.getIndex();
        switch (index) {
            case 0:
                break;
            case 7:
                graphics.drawText(new Position(16, 28), "Just visiting jail!", "#FFFFFF");
                graphics.refresh();
                wait(1500);
                break;
            case 4:
            case 11:
            case 18:
                graphics.drawText(new Position(16, 28), "You draw a card!", "#FFFFFF");
                graphics.refresh();
                wait(1500);
                Chance chance = (Chance) this.board.getSpecials().get(1);
                Card drawn = chance.drawCard();
                if (drawn.getType().equals("Money")) {
                    if (drawn.getValue() > 0) {
                        graphics.drawText(new Position(16, 29), "Lucky you! Receive " + drawn.getValue() + " from the bank!", "#FFFFFF");
                        player.receivePayment(drawn.getValue());
                        graphics.drawText(new Position(72,10), "Player" +player.getName() + " money:" + player.getMoney(), "#FFFFFF");
                        graphics.refresh();
                    }
                    else if (drawn.getValue() < 0) {
                        graphics.drawText(new Position(16, 29), "You got unlucky. Pay " + Math.abs(drawn.getValue()) + " to the bank.", "#FFFFFF");
                        player.pay(Math.abs(drawn.getValue()));
                        graphics.drawText(new Position(72,10), "Player" +player.getName() + " money:" + player.getMoney(), "#FFFFFF");
                        graphics.refresh();
                    }
                } else if (drawn.getType().equals("Free")) {
                    graphics.drawText(new Position(16, 29), "You got very lucky! Receive a Get Out of Jail Card!", "#FFFFFF");
                    graphics.refresh();
                    player.incrementOutOfJailCards(1);
                } else {
                    graphics.drawText(new Position(16, 29), "The police caught you doing something very bad. Go To Jail!", "#FFFFFF");
                    graphics.refresh();
                    Position oldPosition = player.getPosition();
                    Jail jail = (Jail) this.board.getSpecials().get(2);
                    player.setInJail(true);
                    player.setIndex(jail.getIndex());
                    int x = 8 - 2 * Character.getNumericValue(player.getName().charAt(0)) + 1;
                    player.setPosition(new Position(x, 62));
                    graphics.redrawPlayer(oldPosition, player);
                }
                wait(1500);
                break;
            case 14:
                Parking parking = (Parking) this.board.getSpecials().get(4);
                graphics.drawText(new Position(16, 29), "You get " + parking.getParkingMoney() + " from parking!", "#FFFFFF");
                graphics.refresh();
                parking.activate(player);
                graphics.drawText(new Position(72,10), "Player" +player.getName() + " money:" + player.getMoney(), "#FFFFFF");
                graphics.refresh();
                wait(1500);
                break;
            case 21:
                graphics.drawText(new Position(16, 29), "The police caught you doing something very bad. Go To Jail!", "#FFFFFF");
                graphics.refresh();
                Position oldPosition = player.getPosition();
                Jail jail = (Jail) this.board.getSpecials().get(2);
                player.setInJail(true);
                player.setIndex(jail.getIndex());
                int x = 8 - 2 * Character.getNumericValue(player.getName().charAt(0)) + 1;
                player.setPosition(new Position(x, 62));
                graphics.redrawPlayer(oldPosition, player);
                wait(1500);
                break;
            case 25:
                Tax tax = (Tax) this.board.getSpecials().get(7);
                graphics.drawText(new Position(16, 29), "The meal was too expensive! You spent " + tax.getPrice() + ".", "#FFFFFF");
                graphics.refresh();
                Parking park = (Parking) this.board.getSpecials().get(4);
                player.pay(tax.getPrice());
                park.addMoney(tax.getPrice());
                graphics.drawText(new Position(72,10), "Player" +player.getName() + " money:" + player.getMoney(), "#FFFFFF");
                graphics.refresh();
                wait(1500);
                break;
            default:
                List<Integer> houseIndexes = new ArrayList<>(Arrays.asList(1, 2, 3, 5, 6, 8, 9, 10, 12, 13, 15, 16, 17, 19, 20, 22, 23, 24, 26, 27));
                IndividualProperty house = this.board.getProperties().get(houseIndexes.indexOf(index));
                if (house.getOwner() == null) {
                    if (player.getMoney() >= house.calculatePrice()) {
                        graphics.drawText(new Position(16, 28), "Would you like to buy " + house.getName() + " for " + house.calculatePrice() + "? (Y/N)", "#FFFFFF");
                        graphics.refresh();
                        KeyStroke key;
                        char choice;
                        do {
                            key = graphics.getScreen().pollInput();
                            choice = (key != null) ? Character.toLowerCase(key.getCharacter()) : ' ';
                        } while (choice != 'y' && choice != 'n');
                        switch (choice) {
                            case 'y':
                                graphics.drawText(new Position(16, 30), "You bought " + house.getName() + " !", "#FFFFFF");
                                graphics.refresh();
                                player.pay(house.calculatePrice());
                                house.setOwner(player);
                                player.addPlayerProperty(house);
                                graphics.drawText(new Position(72,10), "Player" +player.getName() + " money:" + player.getMoney(), "#FFFFFF");
                                graphics.refresh();
                                wait(1500);
                                break;
                            case 'n':
                                graphics.drawText(new Position(16, 29), "You don't buy " + house.getName() + ".", "#FFFFFF");
                                graphics.refresh();
                                wait(1500);
                                break;
                        }
                    }
                } else {
                    Player otherPlayer = house.getOwner();
                    int totalRent = 0;
                    if (house.getOwner() != player) {
                        if (!house.isMortgaged()) {
                            String group = house.getGroup();
                            int playerPropertiesInGroup = getPlayerHousesInGroup(otherPlayer, group);
                            totalRent = playerPropertiesInGroup * house.calculateRent();
                        }


                        if (player.getMoney() >= totalRent) {
                            graphics.drawText(new Position(16, 28), "You have to pay " + totalRent + " to Player " + house.getOwner().getName() + ".", "#FFFFFF");
                            graphics.refresh();
                            wait(1500);
                            player.pay(totalRent);
                            house.getOwner().receivePayment(totalRent);
                            graphics.drawText(new Position(72, 10), "Player" + player.getName() + " money:" + player.getMoney(), "#FFFFFF");
                            graphics.drawText(new Position(16, 29), "Rent paid to Player " + house.getOwner().getName() + ".", "#FFFFFF");
                            graphics.refresh();
                            wait(1500);
                            graphics.refresh();
                        } else {
                            graphics.drawText(new Position(16, 28), "You don't have enough money to pay rent to Player " + house.getOwner().getName() + ".", "#FFFFFF");
                            graphics.refresh();
                            wait(1500);

                            boolean successfullyPaidRent = false;

                            if (player.isBankrupt(totalRent)) {
                                graphics.drawText(new Position(16, 29), "Game over - Player is bankrupt!", "#FFFFFF");
                                graphics.refresh();
                                wait(2000);
                                winners.add(players.get((turn + 1) % 2));
                            } else {
                                graphics.drawText(new Position(16, 29), "You can choose to:", "#FFFFFF");
                                graphics.drawText(new Position(16, 30), "(S)ell properties to pay rent", "#FFFFFF");
                                graphics.drawText(new Position(16, 31), "(M)ortgage properties to pay rent", "#FFFFFF");
                                graphics.refresh();

                                KeyStroke key;
                                char choice;
                                do {
                                    key = graphics.getScreen().pollInput();
                                    choice = (key != null) ? Character.toLowerCase(key.getCharacter()) : ' ';
                                } while (choice != 's' && choice != 'm');

                                if (choice == 's') {
                                    successfullyPaidRent = player.sellPropertiesUntilAffordable(totalRent);
                                } else if (choice == 'm') {
                                    successfullyPaidRent = player.mortgagePropertiesUntilAffordable(totalRent);
                                }

                                if (successfullyPaidRent) {
                                    graphics.drawText(new Position(16, 30), "Rent paid by selling/mortgaging properties.", "#FFFFFF");
                                    graphics.drawText(new Position(72, 10), "Player" + player.getName() + " money:" + player.getMoney(), "#FFFFFF");
                                    graphics.refresh();
                                    wait(1500);
                                } else {
                                    graphics.drawText(new Position(16, 30), "Not enough properties to sell/mortgage. Game over - Player is bankrupt!", "#FFFFFF");
                                    graphics.refresh();
                                    wait(2000);
                                    winners.add(players.get((turn + 1) % 2));
                                }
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
            wait(1500);
        } else if (player.getOutOfJailCards() > 0) {
            graphics.drawText(new Position(16, 22), "You use a card to leave jail!", "#FFFFFF");
            graphics.refresh();
            player.incrementOutOfJailCards(-1);
            player.setInJail(false);
            player.resetJailCount();
            wait(1500);
        } else if (roll1 == roll2) {
            graphics.drawText(new Position(16, 22), "You rolled a double, you are free from jail!", "#FFFFFF");
            graphics.refresh();
            player.setInJail(false);
            player.resetJailCount();
            wait(1500);
        } else if (player.getMoney() > 100) {
            graphics.drawText(new Position(16, 22), "Pay 100 to leave jail? (Y/N)", "#FFFFFF");
            graphics.refresh();
            KeyStroke key;
            char choice;
            do {
                key = graphics.getScreen().pollInput();
                choice = (key != null) ? Character.toLowerCase(key.getCharacter()) : ' ';
            } while (choice != 'y' && choice != 'n');
            switch (choice) {
                case 'y':
                    graphics.drawText(new Position(16, 23), "You paid 100 to leave jail!", "#FFFFFF");
                    graphics.refresh();
                    player.pay(100);
                    player.setInJail(false);
                    player.resetJailCount();
                    graphics.drawText(new Position(72,10), "Player" +player.getName() + " money:" + player.getMoney(), "#FFFFFF");
                    graphics.refresh();
                    wait(1500);
                    break;
                case 'n':
                    graphics.drawText(new Position(16, 23), "You stay in jail.", "#FFFFFF");
                    graphics.drawText(new Position(16, 31), "Press Enter to end your turn.", "#FFFFFF");
                    graphics.refresh();

                    KeyStroke enterKey;
                    do {
                        enterKey = graphics.getScreen().pollInput();
                    } while (enterKey == null || enterKey.getKeyType() != KeyType.Enter);
                    player.incrementJailCount();
                    break;
            }
        }
    }

    public void calculateWinners(){
        Player p1 = players.get(0);
        Player p2 = players.get(1);
        p1.clearProperties();
        p2.clearProperties();
        if(p1.getMoney()==p2.getMoney()){
            winners.add(p1);
            winners.add(p2);
        }
        else if(p1.getMoney()>p2.getMoney()) winners.add(p1);
        else winners.add(p2);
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
                        this.graphics.drawChar(new Position(x,y),'█', "#8C573C");
                        break;
                    case '!':
                        this.graphics.drawChar(new Position(x,y),'█', "#B5DFF9");
                        break;
                    case '.':
                        this.graphics.drawChar(new Position(x,y),'█', "#C94893");
                        break;
                    case ',':
                        this.graphics.drawChar(new Position(x,y),'█', "#DF993E");
                        break;
                    case '-':
                        this.graphics.drawChar(new Position(x,y),'█', "#D93831");
                        break;
                    case ';':
                        this.graphics.drawChar(new Position(x,y),'█', "#FCF150");
                        break;
                    case '/':
                        this.graphics.drawChar(new Position(x,y),'█', "#55AE63");
                        break;
                    case '+':
                        this.graphics.drawChar(new Position(x,y),'█', "#300BB5");
                        break;
                    case ':':
                        this.graphics.drawChar(new Position(x,y),'█', "#BEAAAA");
                        break;
                    case '<':
                        this.graphics.drawChar(new Position(x,y),'^', "#FFFF00");
                        break;
                    default:
                        this.graphics.drawChar(new Position(x,y),c, "#FFFFFF");
                        break;
                }
            }
        }
        Position p1 = this.players.get(0).getPosition();
        Position p2 = this.players.get(1).getPosition();
        this.graphics.drawChar(p1, '1', "#FF8FF4");
        this.graphics.drawChar(p2, '2', "#FF8FF4");
        for(IndividualProperty property : board.getProperties()){
            if(property.isMortgaged() || !property.isMortgaged()){
                if (property.getOwner() == null){
                    int x = property.getPosition().getX() + 4;
                    int y = property.getPosition().getY() + 2;
                    this.graphics.drawChar(new Position(x, y), ' ', "#FF8FF4");
                }
                else {
                    Player owner = property.getOwner();
                    int x = property.getPosition().getX() + 4;
                    int y = property.getPosition().getY() + 2;
                    this.graphics.drawChar(new Position(x, y), owner.getName().charAt(0), "#FF8FF4");
                }
            }
            if(property.isMortgaged()){
                int x = property.getPosition().getX()-7;
                int y = property.getPosition().getY()+2;
                this.graphics.drawChar(new Position(x,y), 'M', "#FFFF00");
            }
            if(!property.isMortgaged()){
                int x = property.getPosition().getX()-7;
                int y = property.getPosition().getY()+2;
                this.graphics.drawChar(new Position(x,y), ' ', "#FFFF00");
            }

        }
        this.graphics.refresh();
    }
}

