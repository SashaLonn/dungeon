package src;

public class Door {
    private boolean locked; //true om dörren är låst
    private char    position; // Väderstreck där dörren sitter: n, s, ö eller v
    private Room    nextRoom; // rummet som dörren leder till


    //Skapar en ny dörr och sparar värdena i fälten
    public Door(boolean locked, char position, Room nextRoom) {
        this.locked = locked; 
        this.position = position; 
        this.nextRoom = nextRoom; 
    }
    //Returnerar true om dörren är låst
    public boolean isLocked() {
        return locked;
    }
    //Returnerar dörrens värderstreck
    public char getPosition() {
        return position;
    }
    //Returnerar rummet spelaren flyttas till 
    public Room getNextRoom() {
        return nextRoom;
    }
    // Låser eller låser upp dörren
    public void setLocked(boolean locked) {
        this.locked = locked;
    }
   

}
