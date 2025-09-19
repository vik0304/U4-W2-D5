package Viktor_Vasileski.entities;

public class Game {
    private int id=99;
    private String title;
    private int year;
    private double price;

    public Game (String title, int year, double price){
        this.id=this.id+1;
        this.title=title;
        this.year=year;
        this.price=price;
    }
}
