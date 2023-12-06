import Positions.Position;
import Positions.Special;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Board {
    private List<Special> spaces = new ArrayList<Special>();

    public Board() {
        this.spaces = createSpaces();
    }

    public List<Special> createSpaces() {
        List<Special> houses = new ArrayList<Special>();
        houses.add(new Go("GO", 0, new Position(62, 99)));
        houses.add(new IndividualProperty("CANTINA", 1, new Position(62, 86), 60, 10));
        houses.add(new IndividualProperty("BIBLIOTECA", 2, new Position(62, 73), 60, 15));
        houses.add(new IndividualProperty("TRINDADE", 3, new Position(62, 60), 200, 25));
        houses.add(new Chance("CHANCE", 4, new Position(62, 47)));
        houses.add(new IndividualProperty("ICBAS", 5, new Position(62, 34), 100, 20));
        houses.add(new IndividualProperty("FLUP", 6, new Position(62, 21), 120, 30));
        houses.add(new Jail("JAIL", 7,new Position(59,8)));
        houses.add(new IndividualProperty("FPCEUP", 8, new Position(54, 8), 140, 30));
        houses.add(new IndividualProperty("FBAUP", 9, new Position(46, 8), 160, 40));
        houses.add(new IndividualProperty("POLO", 10, new Position(38, 8), 200, 25));
        houses.add(new Chance("CHANCE", 11, new Position(30, 8)));
        houses.add(new IndividualProperty("FAUP", 12, new Position(22, 8), 180, 40));
        houses.add(new IndividualProperty("FCNAUP", 13, new Position(14, 8), 200, 45));
        houses.add(new Parking("PARKING", 14, new Position(6,8)));
        houses.add(new IndividualProperty("FMDUP", 15, new Position(6, 21), 220, 45));
        houses.add(new IndividualProperty("FDUP", 16, new Position(6, 34), 240, 45));
        houses.add(new IndividualProperty("IPO", 17, new Position(6, 47), 200, 25));
        houses.add(new Chance("CHANCE", 18, new Position(6, 60)));
        houses.add(new IndividualProperty("FFUP", 19, new Position(6, 73), 260, 50));
        houses.add(new IndividualProperty("FCUP", 20, new Position(6, 86), 260, 50));
        houses.add(new GoToJail("GO TO JAIL", 21, new Position(6, 99)));
        houses.add(new IndividualProperty("FADEUP", 22, new Position(14, 99), 280, 55));
        houses.add(new IndividualProperty("FEP", 23, new Position(22, 99), 290, 60));
        houses.add(new IndividualProperty("HOSPITAL", 24, new Position(30, 99), 200, 25));
        houses.add(new Tax("TAX", 25, new Position(38, 99)));
        houses.add(new IndividualProperty("FMUP", 26, new Position(46, 99), 300, 60));
        houses.add(new IndividualProperty("FEUP", 27, new Position(54, 99), 400, 75));

        return houses;
    }
}
