package src;
import java.util.ArrayList;
import java.util.Scanner;
//  Dangeon klass som låter spelaren gå mellan rummen
public class Dungeon {

    private final String welcomeMessage; // Välkomsttext som visas när spelet startar
    private Room currentRoom; // Rummet spelaren befinner sig i just nu
    private final Player player; // Spelaren
    private ArrayList<Room> rooms; // Alla rummen i slottet
    // Dungeon konstruktor, skapar spelet med välkomsttext, startrum, spelare och rum
    public Dungeon(String welcomeMessage, Room currentRoom, Player player, ArrayList<Room> rooms) {
        this.welcomeMessage = welcomeMessage;
        this.currentRoom = currentRoom;
        this.player = player;
        this.rooms = rooms;

    }
    // Kör spelet tills spelaren går ut från slotet, som betyder avsluta
    public void playGame() {

        Scanner scanner = new Scanner(System.in,"UTF-8");
        boolean running = true;
        System.out.printf(welcomeMessage + "\n\n", player.getName());
        // Loopen fortsätter tills running blir false
        while (running) {
            // Visar beskrivning av rummet spelaren är i
            currentRoom.doNarrative();
            // Läser in spelarens val och gör om till små bokstäver
            String user_input = scanner.nextLine();
          
            String input = user_input.strip().toLowerCase().replace('o', 'ö');
            // Kollar att spelaren skrev en av bokstäverna n, s, ö eller v
            if (input.isEmpty() ||input.length()!=1 || !"nsöv".contains(input)) {
                DragonTreasure.clearScreen();
                System.out.printf("Felaktigt kommando [%s], prova igen!%n%n",input);

            } else { // Kollar i tur och ordning: finns dörren, är den låst, leder den ut?
                char direction = input.charAt(0);
                Door d = currentRoom.getDoor(direction);
                if (d == null) {
                    System.out.println("Det finns ingen dörr åt det hållet.");
                } else if (d.isLocked()) {
                    System.out.println("Dörren är låst. Du kikar genom nyckelhålet och ser glittrande guld.");
                } else if (d.getNextRoom() == null) {
                    System.out.println("Du lämnade spelet.");
                    running = false;
                    scanner.close();
                } else {
                    currentRoom = d.getNextRoom();
                }

            }
        }
    }
    // Returnerar rummet spelaren är i just nu
    public Room getCurrentRoom() {
        return currentRoom; 
    }

    // Flyttar spelaren till ett annat rum
    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }
}
