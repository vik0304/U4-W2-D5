package Viktor_Vasileski.entities;

public class TabletopGame extends Game{
    int players;
    int duration;

    public TabletopGame(String title, int year, double price, int players, int duration) {
        super(title, year, price);
        this.players=players;
        this.duration=duration;
    }

}
