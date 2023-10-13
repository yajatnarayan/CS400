public class MovieClass implements MovieInterface, Comparable<MovieClass> {
    private String title;
    private String genre;
    private int year;
    private String country;
    private int duration = 0;

    /**
     * Constructor for MovieClass
     * @param title title of the movie
     * @param genre genre of the movie
     * @param year year the movie was released
     * @param country country the movie was made in
     * @param duration how long the movie is
     */

    public MovieClass(String title, String genre, int year, String country, int duration) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.country = country;
        this.duration = duration;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getGenre() {
        return genre;
    }

    @Override
    public int getYear() {
        return year;
    }

    @Override
    public String getCountry() {
        return country;
    }

    @Override
    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return ""+duration;
    }

    @Override
    public int compareTo(MovieClass o) throws IllegalArgumentException {
        if(duration > o.getDuration()) {
                return 1;
        }
        else if(duration < o.getDuration()) {
            return -1;
        }
        else {
            return 0;
        }
    }
}
