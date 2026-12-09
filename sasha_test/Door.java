package sasha_test;

public class Door {
    private boolean locked;
    private char    position;
    private Room    nextRoom;



    public Door(boolean locked, char position, Room nextRoom) {
        this.locked = locked;
        this.position = position;
        this.nextRoom = nextRoom;
    }

    public boolean isLocked() {
        return locked;
    }

    public char getPosition() {
        return position;
    }

    public Room getNextRoom() {
        return nextRoom;
    }

   

}
