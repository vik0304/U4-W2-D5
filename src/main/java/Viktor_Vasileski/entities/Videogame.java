package Viktor_Vasileski.entities;

public class Videogame extends Game {
    private String console;
    private int duration;
    private Genre genre;

    public Videogame(int id, String title, int year, double price, String console, int duration, Genre genre) {
        super(id, title, year, price);
        this.console = console;
        this.duration = duration;
        this.genre = genre;
    }
}
