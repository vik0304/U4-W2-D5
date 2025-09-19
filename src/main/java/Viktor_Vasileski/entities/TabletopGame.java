package Viktor_Vasileski.entities;

public class TabletopGame extends Game{
    int players;
    int duration;

    public TabletopGame(int id, String title, int year, double price, int players, int duration) {
        super(id, title, year, price);
        this.players=players;
        this.duration=duration;
    }

    public int getPlayers() {
        return players;
    }

    @Override
    public String toString() {
        return super.toString() +
                "TabletopGame{" +
                "players=" + players +
                ", duration=" + duration +
                '}';
    }

    public void setPlayers(int players) {
        this.players = players;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
