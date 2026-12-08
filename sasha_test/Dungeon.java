package sasha_test;

import java.util.ArrayList;

public class Dungeon {
    private String welcomeMessage;
    private Room currentRoom;
    private Player player;
    private ArrayList<Room> rooms;


    public Dungeon(String welcomeMessage,Room currentRoom,Player player, ArrayList<Room> rooms){
        this.welcomeMessage = welcomeMessage;
        this.currentRoom = currentRoom;
        this.player = player;
        this.rooms = rooms;

    }

    public void playGame(){

        System.out.printf(welcomeMessage + "\n\n", player.getName());
        currentRoom.doNarrative();

    }

    
}
