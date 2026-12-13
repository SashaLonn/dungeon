package sasha_test;

import java.util.ArrayList;
// Representerar ett rum som spelaren kan befinna sig i
public class Room {
    
    private String roomDesc; // texten som beskriver rummet
    private ArrayList<Door> doors = new ArrayList<>(); // alla dörrar som finns i rummet
    // Skapar ett rum med en beskrivning
    public Room(String roomDesc) {
        this.roomDesc = roomDesc;
    }
    // Returnerar rummets beskrivning
    public String getRoomDesc() {
        return roomDesc;
    }
    // Visar rummet och dess utgångar
    public void doNarrative() {
        System.out.println(roomDesc);
        // Går igenom alla dörrar i rummet
        for (Door d : doors) {
            char pos = d.getPosition();
            boolean locked = d.isLocked();
            String name = "";
            // Översätter bokstaven till ett ord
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
            // Låst dörr visas på ett annat sätt än en öppen dörr
            if (locked) {
                System.out.printf("Du ser en låst dörr %s [%c]%n", name, pos);
            } else {
                System.out.printf("Du kan gå %s [%c]%n", name, pos);
            }

        }

    }
    // Används i setupGame() för att koppla ihop rummen
    public void addDoor(Door door) {
        doors.add(door);
    }
    // Returnerar dörren med rätt väderstreck, eller null om den inte finns
    public Door getDoor(char direction) {
        // Om dörrens väderstreck matchar spelarens val returneras dörren
        for (Door d : doors) {
            char pos = d.getPosition();
            if (direction == pos) {
                return d;
            }
        }
        return null;
    }

}
