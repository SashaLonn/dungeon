package sasha_test;
// Representerar personern som spelar
public class Player {
    private String name;
    // Skapar en ny spelare
    public Player(String name) {
        this.name = name;
    }
    // Returnerar spelarens namn
    public String getName() {
        return name;
    }
}
