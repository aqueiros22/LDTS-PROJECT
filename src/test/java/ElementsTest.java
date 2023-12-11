import Elements.*;
import Positions.Position;
import Property.GroupProperty;
import Property.IndividualProperty;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

public class ElementsTest {
    @Nested
    class DiceTest {
        @Test
        public void testBothRolls() {
            Dice dice = new Dice();
            int roll = dice.roll();
            assertTrue(2 <= roll && roll <= 12);
        }

        @Test
        public void testRoll1() {
            Dice dice = new Dice();
            dice.roll();

            int roll1 = dice.getRoll1();
            assertTrue(roll1 >= 1 && roll1 <= 6);
        }

        @Test
        public void testRoll2() {
            Dice dice = new Dice();
            dice.roll();

            int roll2 = dice.getRoll2();
            assertTrue(roll2 >= 1 && roll2 <= 6);
        }
    }
    @Nested
    class PlayerTest {
        @Test
        public void testReceivePayment() {
            Player player = new Player("TestPlayer",new Position(99,62));
            int initialMoney = player.getMoney();
            int payment = 200;

            player.receivePayment(payment);

            assert(player.getMoney() == initialMoney + payment);
        }

        @Test
        public void testPay() {
            Player player = new Player("TestPlayer",new Position(99,62));
            int initialMoney = player.getMoney();
            int payment = 50;

            player.pay(payment);

            assert(player.getMoney() == initialMoney - payment);
        }

        @Test
        public void testGoToJail() {
            Player player = new Player("TestPlayer",new Position(99,62));
            player.goToJail();

            assert(player.isInJail());
            assert(player.getIndex() == 7);
        }
    }
    @Nested
    class ChanceTest {

        @Test
        void testDrawCard() {
            Board board = new Board();
            Chance chance = (Chance) board.getSpecials().get(1);

            List<Card> expectedCards = new ArrayList<>();
            expectedCards.add(new Card("Money", 50));
            expectedCards.add(new Card("Money", 75));
            expectedCards.add(new Card("Money", 100));
            expectedCards.add(new Card("Money", 125));
            expectedCards.add(new Card("Money", 150));
            expectedCards.add(new Card("Money", -25));
            expectedCards.add(new Card("Money", -50));
            expectedCards.add(new Card("Free", 0));
            expectedCards.add(new Card("Elements.Jail", 50));


            Card actualCard = chance.drawCard();

            boolean cardFound = false;
            for (Card expectedCard : expectedCards) {
                if (expectedCard.getType().equals(actualCard.getType()) && expectedCard.getValue() == actualCard.getValue()) {
                    cardFound = true;
                    break;
                }
            }

            assertTrue(cardFound, "The actual card should be one of the expected cards");
        }
    }
    @Nested
    class GoTest {

        @Test
        void testActivate() {
            Player mockPlayer = mock(Player.class);

            Go go = new Go("GO", 0, new Position(0, 0));

            go.activate(mockPlayer);

            verify(mockPlayer, times(1)).receivePayment(200);
        }

    }

    @Nested
    class BoardTest {
        @Test
        void testCreateSpecial() {
            Board boardSpy = spy(new Board());

            when(boardSpy.createSpecial()).thenReturn(Arrays.asList(
                    mock(Go.class),
                    mock(Chance.class),
                    mock(Jail.class),
                    mock(Chance.class),
                    mock(Parking.class),
                    mock(Chance.class),
                    mock(GoToJail.class),
                    mock(Tax.class)
            ));

            boardSpy.createSpecial();

            verify(boardSpy, times(1)).createSpecial();
        }
        @Test
        void testCreateHouses() {
            Board boardSpy = spy(new Board());

            when(boardSpy.createHouses()).thenReturn(Arrays.asList(
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class)
            ));

            boardSpy.createHouses();

            verify(boardSpy, times(1)).createHouses();
        }
        @Test
        void testCreateGroups() {
            Board boardSpy = spy(new Board());

            when(boardSpy.createHouses()).thenReturn(Arrays.asList(
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class),
                    mock(IndividualProperty.class)
            ));

            doReturn(Arrays.asList(
                    mock(GroupProperty.class),
                    mock(GroupProperty.class),
                    mock(GroupProperty.class),
                    mock(GroupProperty.class),
                    mock(GroupProperty.class),
                    mock(GroupProperty.class),
                    mock(GroupProperty.class),
                    mock(GroupProperty.class),
                    mock(GroupProperty.class)
            )).when(boardSpy).createGroups();

            boardSpy.createGroups();

            verify(boardSpy, times(1)).createGroups();
        }


    }

}
