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

    @Override
    public String toString() {
        return super.toString() +
                "Videogame{" +
                "console='" + console + '\'' +
                ", duration=" + duration +
                ", genre=" + genre +
                "} ";
    }

    public void setConsole(String console) {
        if (!console.isEmpty()) {
        this.console = console;
        }
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
}
