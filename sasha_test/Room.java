package sasha_test;

import java.util.ArrayList;

public class Room {

    private String roomDesc;
    private ArrayList<Door> doors = new ArrayList<>();

    public Room(String roomDesc) {
        this.roomDesc = roomDesc;
    }

    public String getRoomDesc() {
        return roomDesc;
    }

    public void doNarrative() {
        System.out.println(roomDesc);

        for (Door d : doors) {
            char pos = d.getPosition();
            boolean locked = d.isLocked();
            String name = "";

            switch (pos) {
                case 'o':
                    name = "österut";
                    break;
                case 'v':
                    name = "västerut";
                    break;
                case 's':
                    name = "söderut";
                    break;
                case 'n':
                    name = "norrut";
                    break;
            }

            if (locked) {
                System.out.printf("Du ser en låst dörr %s [%c]%n", name, pos);
            } else {
                System.out.printf("Du kan gå %s [%c]%n", name, pos);
            }

        }

    }

    public void addDoor(Door door) {
        doors.add(door);
    }

    public Door getDoor(char direction) {

        for (Door d : doors) {
            char pos = d.getPosition();
            if (direction == pos) {
                return d;
            }
        }
        return null;
    }

}
