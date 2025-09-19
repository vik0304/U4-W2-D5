package Viktor_Vasileski.entities;

public class Game {
    private int id;
    private String title;
    private int year;
    private double price;

    public Game (int id, String title, int year, double price){
        this.id=id;
        this.title=title;
        this.year=year;
        this.price=price;
    }

    public int getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Game{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", price=" + price +
                '}';
    }


    public void setTitle(String title) {
        if (!title.isEmpty()) {
        this.title = title;
        }
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
