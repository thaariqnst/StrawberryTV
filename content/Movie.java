package content;

public class Movie extends Content {
    private double rentPrice;

    public Movie(String title, double rentPrice) {
        super(title, "Movie");
        this.rentPrice = rentPrice;
    }

    public double getRentPrice() {
        return rentPrice;
    }
}
