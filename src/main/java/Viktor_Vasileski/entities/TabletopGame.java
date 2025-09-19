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
}
