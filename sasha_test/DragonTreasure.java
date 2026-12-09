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
        Room korvrum = new Room(GameTexts.KING_ROOM);
        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(outside);
        rooms.add(trapphallen);
        rooms.add(korvrum);

        // lägga till dörrar till rum 
         outside.addDoor(new Door(false,'o',trapphallen));
         outside.addDoor(new Door(false,'v',null));
         trapphallen.addDoor(new Door(false,'v',outside));
         trapphallen.addDoor(new Door(false, 's', korvrum));
         korvrum.addDoor(new Door(false, 'n', trapphallen));


        Dungeon dungeon = new Dungeon(GameTexts.GAME_TITLE, outside,player,rooms);
        dungeon.clearScreen();
        dungeon.playGame();

      

      
        
    }

    public void endGame() {
        // End game logic here
        System.out.println("endGame() method called");
    }
    
}
