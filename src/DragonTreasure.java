package src;

import java.util.ArrayList;
import java.util.Scanner;

// Startpunkt för spelet: skapar världen och spelaren
public class DragonTreasure {

    // Skapar ett spelobjekt och sätter upp spelet
    public static void main(String[] args) {
        DragonTreasure game = new DragonTreasure();
        game.setupGame();

    }
    // Förbereder spelet: frågar efter namn och bygger kartan

    public void setupGame() {
        // Läser in spelarens namn från tangentbordet
        String name;
        Scanner scanner = new Scanner(System.in);
        do {
            clearScreen();
            System.out.println(GameTexts.ASK_NAME);
            name = scanner.nextLine();
        } while (name.isBlank());

        // Skapar spelaren med namnet som skrivs in
        Player player = new Player(name);
        // Varje rum får sin text från GameText
        Room outside = new Room(GameTexts.OUTSIDE_CASTLE);
        Room trapphallen = new Room(GameTexts.STAIR_HALL);
        Room korvrum = new Room(GameTexts.KING_ROOM);
        Room drakesRum = new Room(GameTexts.DRAKE_ROOM);
        Room korridoren = new Room(GameTexts.CORRIDOR);
        Room livrustkammaren = new Room(GameTexts.ARMOURY);
        // Samlar rummen så att Dungeon kan använda dem
        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(outside);
        rooms.add(trapphallen);
        rooms.add(korvrum);
        rooms.add(drakesRum);
        rooms.add(korridoren);
        rooms.add(livrustkammaren);

        // Kopplar ihop rummen med dörrar enligt kartan i README
        outside.addDoor(new Door(false, 'o', trapphallen));
        // Dörren väster ut från Utanför slottet avslutar spelet
        outside.addDoor(new Door(false, 'v', null));
        trapphallen.addDoor(new Door(false, 'v', outside));
        trapphallen.addDoor(new Door(false, 's', korvrum));
        trapphallen.addDoor(new Door(false, 'n', drakesRum));
        trapphallen.addDoor(new Door(false, 'o', korridoren));
        drakesRum.addDoor(new Door(false, 's', trapphallen));
        drakesRum.addDoor(new Door(false, 'o', korridoren));
        korvrum.addDoor(new Door(false, 'n', trapphallen));
        korridoren.addDoor(new Door(false, 'v', trapphallen));
        korridoren.addDoor(new Door(false, 'n', drakesRum));
        korridoren.addDoor(new Door(false, 'o', livrustkammaren));
        livrustkammaren.addDoor(new Door(false, 'v', korridoren));
        //Skapar spelet med titel, startrum, spelare och alla rum
        Dungeon dungeon = new Dungeon(GameTexts.GAME_TITLE, outside, player, rooms);
        clearScreen(); // Tömmer konsolen innan spelet börjar
        dungeon.playGame();
        scanner.close();


    }

    public void endGame() {
        // Avslutar spelet (används inte ännu)
        System.out.println("endGame() method called");
    }

        // Rensar konsol 
    public static void clearScreen() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush(); // Skickar specialkoder som rensar terminalfönster

    }


}
