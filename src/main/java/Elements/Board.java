package Elements;

import Positions.Cell;
import Positions.Position;
import Property.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Board {
    private List<Cell> specials = new ArrayList<Cell>();
    private List<IndividualProperty> properties = new ArrayList<IndividualProperty>();
    private List<GroupProperty> groupporperties = new ArrayList<GroupProperty>();


    public Board() {
        this.specials = createSpecial();
        this.properties = createHouses();
        this.groupporperties = createGroups();

    }
    public List<GroupProperty> createGroups(){
        List<GroupProperty> groups = new ArrayList<GroupProperty>();
        GroupProperty Brown = new GroupProperty("Brown");
        Brown.addProperty(createHouses().get(0));
        Brown.addProperty(createHouses().get(1));
        groups.add(Brown);
        GroupProperty Sky = new GroupProperty("Sky");
        Sky.addProperty(createHouses().get(3));
        Sky.addProperty(createHouses().get(4));
        groups.add(Sky);
        GroupProperty Pink = new GroupProperty("Pink");
        Pink.addProperty(createHouses().get(5));
        Pink.addProperty(createHouses().get(6));
        groups.add(Pink);
        GroupProperty Orange = new GroupProperty("Orange");
        Orange.addProperty(createHouses().get(8));
        Orange.addProperty(createHouses().get(9));
        groups.add(Orange);
        GroupProperty Red = new GroupProperty("Red");
        Red.addProperty(createHouses().get(10));
        Red.addProperty(createHouses().get(11));
        groups.add(Red);
        GroupProperty Yellow = new GroupProperty("Yellow");
        Yellow.addProperty(createHouses().get(13));
        Yellow.addProperty(createHouses().get(14));
        groups.add(Yellow);
        GroupProperty Green = new GroupProperty("Green");
        Green.addProperty(createHouses().get(15));
        Green.addProperty(createHouses().get(16));
        groups.add(Green);
        GroupProperty Blue = new GroupProperty("Blue");
        Blue.addProperty(createHouses().get(18));
        Blue.addProperty(createHouses().get(19));
        groups.add(Blue);
        GroupProperty Train = new GroupProperty("Train Stations");
        Train.addProperty(createHouses().get(2));
        Train.addProperty(createHouses().get(7));
        Train.addProperty(createHouses().get(12));
        Train.addProperty(createHouses().get(17));
        groups.add(Train);
        return groups;
    }
    public List<Cell> createSpecial(){
        List<Cell> specialhouses = new ArrayList<Cell>();
        specialhouses.add(new Go("GO", 0, new Position(62, 99)));
        specialhouses.add(new Chance("CHANCE", 4, new Position(62, 47)));
        specialhouses.add(new Jail("JAIL", 7,new Position(59,8)));
        specialhouses.add(new Chance("CHANCE", 11, new Position(30, 8)));
        specialhouses.add(new Parking("PARKING", 14, new Position(6,8)));
        specialhouses.add(new Chance("CHANCE", 18, new Position(6, 60)));
        specialhouses.add(new GoToJail("GO TO JAIL", 21, new Position(6, 99)));
        specialhouses.add(new Tax("TAX", 25, new Position(38, 99)));

        return specialhouses;
    }
    public List<IndividualProperty> createHouses() {
        List<IndividualProperty> houses = new ArrayList<IndividualProperty>();
        houses.add(new IndividualProperty("CANTINA", 1, new Position(62, 86), 60, 10));
        houses.add(new IndividualProperty("BIBLIOTECA", 2, new Position(62, 73), 60, 15));
        houses.add(new IndividualProperty("TRINDADE", 3, new Position(62, 60), 200, 25));
        houses.add(new IndividualProperty("ICBAS", 5, new Position(62, 34), 100, 20));
        houses.add(new IndividualProperty("FLUP", 6, new Position(62, 21), 120, 30));
        houses.add(new IndividualProperty("FPCEUP", 8, new Position(54, 8), 140, 30));
        houses.add(new IndividualProperty("FBAUP", 9, new Position(46, 8), 160, 40));
        houses.add(new IndividualProperty("POLO", 10, new Position(38, 8), 200, 25));
        houses.add(new IndividualProperty("FAUP", 12, new Position(22, 8), 180, 40));
        houses.add(new IndividualProperty("FCNAUP", 13, new Position(14, 8), 200, 45));
        houses.add(new IndividualProperty("FMDUP", 15, new Position(6, 21), 220, 45));
        houses.add(new IndividualProperty("FDUP", 16, new Position(6, 34), 240, 45));
        houses.add(new IndividualProperty("IPO", 17, new Position(6, 47), 200, 25));
        houses.add(new IndividualProperty("FFUP", 19, new Position(6, 73), 260, 50));
        houses.add(new IndividualProperty("FCUP", 20, new Position(6, 86), 260, 50));
        houses.add(new IndividualProperty("FADEUP", 22, new Position(14, 99), 280, 55));
        houses.add(new IndividualProperty("FEP", 23, new Position(22, 99), 290, 60));
        houses.add(new IndividualProperty("HOSPITAL", 24, new Position(30, 99), 200, 25));
        houses.add(new IndividualProperty("FMUP", 26, new Position(46, 99), 300, 60));
        houses.add(new IndividualProperty("FEUP", 27, new Position(54, 99), 400, 75));

        return houses;
    }
}
