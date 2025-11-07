public class Movie {
    private String title;
    private String imdbRating;
    private String duration;
    private double price;

    public Movie(String title, String imdbRating, String duration, double price) {
        this.title = title;
        this.imdbRating = imdbRating;
        this.duration = duration;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getImdbRating() {
        return imdbRating;
    }

    public String getDuration() {
        return duration;
    }

    public double getPrice() {
        return price;
    }
}


