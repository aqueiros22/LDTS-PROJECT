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
    private List<GroupProperty> groupProperties = new ArrayList<GroupProperty>();

    public Board() {
        this.specials = createSpecial();
        this.properties = createHouses();
        this.groupProperties = createGroups();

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
        specialhouses.add(new Go("GO", 0, new Position(99,62)));
        specialhouses.add(new Chance("CHANCE", 4, new Position(47,62)));
        specialhouses.add(new Jail("JAIL", 7,new Position(8,59)));
        specialhouses.add(new Chance("CHANCE", 11, new Position(8,30)));
        specialhouses.add(new Parking("PARKING", 14, new Position(8,6)));
        specialhouses.add(new Chance("CHANCE", 18, new Position(60,6)));
        specialhouses.add(new GoToJail("GO TO JAIL", 21, new Position(99,6)));
        specialhouses.add(new Tax("GRILL", 25, new Position(99,38)));

        return specialhouses;
    }

    public List<IndividualProperty> createHouses() {
        List<IndividualProperty> houses = new ArrayList<IndividualProperty>();
        houses.add(new IndividualProperty("CANTINA", 1, new Position(86,62), 60, 10));
        houses.add(new IndividualProperty("BIBLIOTECA", 2, new Position(73,62), 60, 15));
        houses.add(new IndividualProperty("TRINDADE", 3, new Position(60, 62), 200, 25));
        houses.add(new IndividualProperty("ICBAS", 5, new Position(34,62), 100, 20));
        houses.add(new IndividualProperty("FLUP", 6, new Position(21,62), 120, 30));
        houses.add(new IndividualProperty("FPCEUP", 8, new Position(8,54), 140, 30));
        houses.add(new IndividualProperty("FBAUP", 9, new Position(8,46), 160, 40));
        houses.add(new IndividualProperty("POLO", 10, new Position(8,38), 200, 25));
        houses.add(new IndividualProperty("FAUP", 12, new Position(8,22), 180, 40));
        houses.add(new IndividualProperty("FCNAUP", 13, new Position(8,14), 200, 45));
        houses.add(new IndividualProperty("FMDUP", 15, new Position(21,6), 220, 45));
        houses.add(new IndividualProperty("FDUP", 16, new Position(34,6), 240, 45));
        houses.add(new IndividualProperty("IPO", 17, new Position(47,6), 200, 25));
        houses.add(new IndividualProperty("FFUP", 19, new Position(73,6), 260, 50));
        houses.add(new IndividualProperty("FMUP", 20, new Position(86,6), 260, 50));
        houses.add(new IndividualProperty("FADEUP", 22, new Position(99,14), 280, 55));
        houses.add(new IndividualProperty("FEP", 23, new Position(99,22), 290, 60));
        houses.add(new IndividualProperty("HOSPITAL", 24, new Position(99,30), 200, 25));
        houses.add(new IndividualProperty("FCUP", 26, new Position(99,46), 300, 60));
        houses.add(new IndividualProperty("FEUP", 27, new Position(99,54), 400, 75));

        return houses;
    }

    public List<Cell> getSpecials() {
        return specials;
    }

    public List<IndividualProperty> getProperties() {
        return properties;
    }

    public List<GroupProperty> getGroupProperties() {
        return groupProperties;
    }
}
