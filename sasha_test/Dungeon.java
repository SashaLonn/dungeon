package sasha_test;

import java.util.ArrayList;
import java.util.Scanner;

public class Dungeon {

    private String welcomeMessage;
    private Room currentRoom;
    private Player player;
    private ArrayList<Room> rooms;

    public Dungeon(String welcomeMessage, Room currentRoom, Player player, ArrayList<Room> rooms) {
        this.welcomeMessage = welcomeMessage;
        this.currentRoom = currentRoom;
        this.player = player;
        this.rooms = rooms;

    }

    public void playGame() {

        Scanner scanner = new Scanner(System.in,"UTF-8");
        boolean running = true;
        System.out.printf(welcomeMessage + "\n\n", player.getName());

        while (running) {

            currentRoom.doNarrative();
            String user_input = scanner.nextLine();
           // System.out.println(input1);
            String input = user_input.strip().toLowerCase();

            if (input.isEmpty() ||input.length()!=1 || "nsov".indexOf(input) < 0) {
                System.out.println("Felaktigt kommando...");
        
            } else {
                char direction = input.charAt(0);
                Door d = currentRoom.getDoor(direction);
                if (d == null) {
                    System.out.println("Det finns ingen dörr åt det hållet.");
                } else if (d.isLocked()) {
                    System.out.println("Dörren är låst. Du kikar genom nyckelhålet och ser glittrande guld.");
                } else if (d.getNextRoom() == null) {
                    System.out.println("Du lämnade spelet.");
                    running = false;
                } else {
                    currentRoom = d.getNextRoom();
                }

            }
        }
    }

    public void clearScreen() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();

    }

}
