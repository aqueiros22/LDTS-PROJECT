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
        createHouses().get(0).setGroup("Brown");
        createHouses().get(1).setGroup("Brown");
        groups.add(Brown);
        GroupProperty Sky = new GroupProperty("Sky");
        Sky.addProperty(createHouses().get(3));
        Sky.addProperty(createHouses().get(4));
        createHouses().get(3).setGroup("Sky");
        createHouses().get(4).setGroup("Sky");
        groups.add(Sky);
        GroupProperty Pink = new GroupProperty("Pink");
        Pink.addProperty(createHouses().get(5));
        Pink.addProperty(createHouses().get(6));
        createHouses().get(5).setGroup("Pink");
        createHouses().get(6).setGroup("Pink");
        groups.add(Pink);
        GroupProperty Orange = new GroupProperty("Orange");
        Orange.addProperty(createHouses().get(8));
        Orange.addProperty(createHouses().get(9));
        createHouses().get(8).setGroup("Orange");
        createHouses().get(9).setGroup("Orange");
        groups.add(Orange);
        GroupProperty Red = new GroupProperty("Red");
        Red.addProperty(createHouses().get(10));
        Red.addProperty(createHouses().get(11));
        createHouses().get(10).setGroup("Red");
        createHouses().get(11).setGroup("Red");
        groups.add(Red);
        GroupProperty Yellow = new GroupProperty("Yellow");
        Yellow.addProperty(createHouses().get(13));
        Yellow.addProperty(createHouses().get(14));
        createHouses().get(13).setGroup("Yellow");
        createHouses().get(14).setGroup("Yellow");
        groups.add(Yellow);
        GroupProperty Green = new GroupProperty("Green");
        Green.addProperty(createHouses().get(15));
        Green.addProperty(createHouses().get(16));
        createHouses().get(15).setGroup("Green");
        createHouses().get(16).setGroup("Green");
        groups.add(Green);
        GroupProperty Blue = new GroupProperty("Blue");
        Blue.addProperty(createHouses().get(18));
        Blue.addProperty(createHouses().get(19));
        createHouses().get(18).setGroup("Blue");
        createHouses().get(19).setGroup("Blue");
        groups.add(Blue);
        GroupProperty Train = new GroupProperty("Train Stations");
        Train.addProperty(createHouses().get(2));
        Train.addProperty(createHouses().get(7));
        Train.addProperty(createHouses().get(12));
        Train.addProperty(createHouses().get(17));
        createHouses().get(2).setGroup("Train");
        createHouses().get(7).setGroup("Train");
        createHouses().get(12).setGroup("Train");
        createHouses().get(17).setGroup("Train");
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
        houses.add(new IndividualProperty("CANTINA", 1, new Position(86,61), 60, 10, "Brown"));
        houses.add(new IndividualProperty("BIBLIOTECA", 2, new Position(73,61), 60, 15, "Brown"));
        houses.add(new IndividualProperty("TRINDADE", 3, new Position(60, 61), 200, 25, "Train"));
        houses.add(new IndividualProperty("ICBAS", 5, new Position(34,61), 100, 20, "Sky"));
        houses.add(new IndividualProperty("FLUP", 6, new Position(21,61), 120, 30, "Sky"));
        houses.add(new IndividualProperty("FPCEUP", 8, new Position(8,53), 140, 30, "Pink"));
        houses.add(new IndividualProperty("FBAUP", 9, new Position(8,45), 160, 40, "Pink"));
        houses.add(new IndividualProperty("POLO", 10, new Position(8,37), 200, 25, "Train"));
        houses.add(new IndividualProperty("FAUP", 12, new Position(8,21), 180, 40, "Orange"));
        houses.add(new IndividualProperty("FCNAUP", 13, new Position(8,13), 200, 45, "Orange"));
        houses.add(new IndividualProperty("FMDUP", 15, new Position(21,5), 220, 45, "Red"));
        houses.add(new IndividualProperty("FDUP", 16, new Position(34,5), 240, 45, "Red"));
        houses.add(new IndividualProperty("IPO", 17, new Position(47,5), 200, 25, "Train"));
        houses.add(new IndividualProperty("FFUP", 19, new Position(73,5), 260, 50, "Yellow"));
        houses.add(new IndividualProperty("FMUP", 20, new Position(86,5), 260, 50, "Yellow"));
        houses.add(new IndividualProperty("FADEUP", 22, new Position(99,13), 280, 55, "Green"));
        houses.add(new IndividualProperty("FEP", 23, new Position(99,21), 290, 60, "Green"));
        houses.add(new IndividualProperty("HOSPITAL", 24, new Position(99,29), 200, 25, "Train"));
        houses.add(new IndividualProperty("FCUP", 26, new Position(99,45), 300, 60, "Blue"));
        houses.add(new IndividualProperty("FEUP", 27, new Position(99,53), 400, 75, "Blue"));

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
