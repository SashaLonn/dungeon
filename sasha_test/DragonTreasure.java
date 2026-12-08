package sasha_test;

import java.util.ArrayList;
import java.util.Scanner;

public class DragonTreasure {
    public static void main(String[] args) {
        DragonTreasure game = new DragonTreasure();
        game.setupGame();
     
    }

   public void setupGame() {
        // Setup game logic here
        Scanner scanner = new Scanner(System.in);
        System.out.println(GameTexts.ASK_NAME);
        String name = scanner.nextLine();

      
        Player player = new Player(name);
        Room outside = new Room(GameTexts.OUTSIDE_CASTLE);
        Room trapphallen = new Room(GameTexts.STAIR_HALL);
        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(outside);
        rooms.add(trapphallen);
        

        Dungeon dungeon = new Dungeon(GameTexts.GAME_TITLE, outside,player,rooms);
        dungeon.playGame();

      

        /*  
     1. Skriv ut välkomsttext och ...
        2. Skapa spelaren med ...
        3. Skapa alla ...
        4. Lägg dem i ...
        5. Skapa dörrarna och ...
        6. Skapa ... och ge den ...
        7. Starta ...
        */
        
    }

    public void endGame() {
        // End game logic here
        System.out.println("endGame() method called");
    }
    
}
