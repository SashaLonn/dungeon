package src;
import java.util.ArrayList;
import java.util.Scanner;
//  Dangeon klass som låter spelaren gå mellan rummen
public class Dungeon {

    private String welcomeMessage; // Välkomsttext som visas när spelet startar
    private Room currentRoom; // Rummet spelaren befinner sig i just nu
    private Player player; // Spelaren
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
            System.out.println(user_input);
            String input = user_input.strip().toLowerCase();
            // Kollar att spelaren skrev en av bokstäverna n, s, o eller v
            if (input.isEmpty() ||input.length()!=1 || "nsov".indexOf(input) < 0) {
                System.out.println("Felaktigt kommando...");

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
    // Rensar konsol 
    public void clearScreen() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush(); // Skickar specialkoder som rensar terminalfönster

    }

}
