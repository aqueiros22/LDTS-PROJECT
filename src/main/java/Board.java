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
        List<IndividualProperty> houses = new ArrayList<IndividualProperty>();
        List<GroupProperty> groups = new ArrayList<GroupProperty>();
        List<Special> specialhouses = new ArrayList<Special>();
        specialhouses.add(new Go("GO", 0, new Position(62, 99)));
        houses.add(new IndividualProperty("CANTINA", 1, new Position(62, 86), 25, 5));
        houses.add(new IndividualProperty("BIBLIOTECA", 2, new Position(62, 73), 25, 5));
        houses.add(new IndividualProperty("TRINDADE", 3, new Position(62, 60), 25, 5));
        specialhouses.add(new Chance("CHANCE", 4, new Position(62, 47)));
        houses.add(new IndividualProperty("ICBAS", 5, new Position(62, 34), 25, 5));
        houses.add(new IndividualProperty("FLUP", 6, new Position(62, 21), 25, 5));
        specialhouses.add(new Jail("JAIL", 7,new Position(59,8)));
        houses.add(new IndividualProperty("FPCEUP", 8, new Position(54, 8), 25, 5));
        houses.add(new IndividualProperty("FBAUP", 9, new Position(46, 8), 25, 5));
        houses.add(new IndividualProperty("POLO", 10, new Position(38, 8), 25, 5));
        specialhouses.add(new Chance("CHANCE", 11, new Position(30, 8)));
        houses.add(new IndividualProperty("FAUP", 12, new Position(22, 8), 25, 5));
        houses.add(new IndividualProperty("FCNAUP", 13, new Position(14, 8), 25, 5));
        specialhouses.add(new Parking("PARKING", 14, new Position(6,8)));
        houses.add(new IndividualProperty("FMDUP", 15, new Position(6, 21), 25, 5));
        houses.add(new IndividualProperty("FDUP", 16, new Position(6, 34), 25, 5));
        houses.add(new IndividualProperty("IPO", 17, new Position(6, 47), 25, 5));
        specialhouses.add(new Chance("CHANCE", 18, new Position(6, 60)));
        houses.add(new IndividualProperty("FFUP", 19, new Position(6, 73), 25, 5));
        houses.add(new IndividualProperty("FCUP", 20, new Position(6, 86), 25, 5));
        specialhouses.add(new GoToJail("GO TO JAIL", 21, new Position(6, 99)));
        houses.add(new IndividualProperty("FADEUP", 22, new Position(14, 99), 25, 5));
        houses.add(new IndividualProperty("FEP", 23, new Position(22, 99), 25, 5));
        houses.add(new IndividualProperty("HOSPITAL", 24, new Position(30, 99), 25, 5));
        specialhouses.add(new Tax("TAX", 25, new Position(38, 99)));
        houses.add(new IndividualProperty("FMUP", 26, new Position(46, 99), 25, 5));
        houses.add(new IndividualProperty("FEUP", 27, new Position(54, 99), 25, 5));

        GroupProperty Blue = new GroupProperty("Blue");
        Blue.addProperty(houses.get(1));
        Blue.addProperty(houses.get(2));
        groups.add(Blue);
        GroupProperty Red = new GroupProperty("Red");
        Red.addProperty(houses.get(5));
        Red.addProperty(houses.get(6));
        groups.add(Red);
        GroupProperty Green = new GroupProperty("Green");
        Green.addProperty(houses.get(8));
        Green.addProperty(houses.get(9));
        groups.add(Green);
        GroupProperty Yellow = new GroupProperty("Yellow");
        Yellow.addProperty(houses.get(12));
        Yellow.addProperty(houses.get(13));
        groups.add(Yellow);
        GroupProperty Brown = new GroupProperty("Brown");
        Brown.addProperty(houses.get(15));
        Brown.addProperty(houses.get(16));
        groups.add(Brown);
        GroupProperty Grey = new GroupProperty("Grey");
        Grey.addProperty(houses.get(19));
        Grey.addProperty(houses.get(20));
        groups.add(Blue);
        GroupProperty Orange = new GroupProperty("Orange");
        Orange.addProperty(houses.get(22));
        Orange.addProperty(houses.get(23));
        groups.add(Orange);
        GroupProperty Pink = new GroupProperty("Pink");
        Pink.addProperty(houses.get(26));
        Pink.addProperty(houses.get(27));
        groups.add(Pink);
        GroupProperty Train = new GroupProperty("Train Stations");
        Train.addProperty(houses.get(3));
        Train.addProperty(houses.get(10));
        Train.addProperty(houses.get(17));
        Train.addProperty(houses.get(24));
        groups.add(Train);
        return specialhouses;
    }
}
