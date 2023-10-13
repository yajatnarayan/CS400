/**
 * Provides an interface for a class that defines a single movie and exposes movie properties required by the frontend
 */
public interface MovieInterface {
    /**
     *Returns the Movie's title
     */
    public String getTitle();

    /**
     * Returns the Movie's genre
     */
    public String getGenre();

    /**
     * Returns the Movie's year
     */
    public int getYear();

    /**
     * Returns the Movie's country
     */
    public String getCountry();

    /**
     * Returns the Movie's duration
     */
    public int getDuration();
}
