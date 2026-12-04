package business;

import java.util.Arrays;
import java.util.Objects;

public class Song {
    private String title;
    private String artist;
    private String album;
    private double rating;
    private String genre;
    private String [] tags;
    private int tagCount;

    /**
     * Creates a Song object.
     *
     * @param title Song title.
     * @param artist Song artist.
     * @param album Album name.
     * @param rating Song rating.
     * @param genre Song genre.
     * @param tags Initial tags for the song.
     */


    public Song(String title, String artist, String album, double rating, String genre, String[] tags) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.rating = rating;
        this.genre = genre;
        this.tags = tags;
        this.tagCount = tags.length;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String[] getTags() {
        return tags;
    }

    // You may not add the setTags method

    public int getTagCount() {
        return tagCount;
    }

    public void setTagCount(int tagCount) {
        this.tagCount = tagCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Song song = (Song) o;
        return Objects.equals(title, song.title) && Objects.equals(artist, song.artist) && Objects.equals(album, song.album);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, artist, album);
    }

    @Override
    public String toString() {
        return "Song{" +
                "title='" + title + '\'' +
                ", artist='" + artist + '\'' +
                ", album='" + album + '\'' +
                ", rating=" + rating +
                ", genre='" + genre + '\'' +
                ", tags=" + Arrays.toString(tags) +
                ", tagCount=" + tagCount +
                '}';
    }

    /**
     * Adds a tag to the song.
     * The tag is inserted in alphabetical order.
     * Comparisons are case-insensitive.
     *
     * @param tag The tag to add.
     * @return true if added, false if already present.
     */

    public boolean addTag(String tag)
    {
        if (containsTag(tag))
        {
            return false;
        }
        String[] newTags = new String[tagCount + 1];

        int insertPosition = 0;

        while (insertPosition < tagCount &&
                tags[insertPosition].compareToIgnoreCase(tag) < 0)
        {
            insertPosition++;
        }

        for (int i = 0; i < insertPosition; i++)
        {
            newTags[i] = tags[i];
        }

        newTags[insertPosition] = tag;

        for (int i = insertPosition; i < tagCount; i++)
        {
            newTags[i + 1] = tags[i];
        }

        tags = newTags;
        tagCount++;

        return true;
    }

    /**
     * Removes a tag from the song.
     * Comparisons are case-insensitive.
     * The remaining tags are shifted to fill the gap.
     *
     * @param tag The tag to remove.
     * @return true if the tag was removed, false if the tag was not found.
     */
    public boolean removeTag(String tag)
    {
        int removePosition = -1;

        for (int i = 0; i < tagCount; i++)
        {
            if (tags[i].equalsIgnoreCase(tag))
            {
                removePosition = i;
                break;
            }
        }

        if (removePosition == -1)
        {
            return false;
        }

        String[] newTags = new String[tagCount - 1];

        for (int i = 0; i < removePosition; i++)
        {
            newTags[i] = tags[i];
        }

        for (int i = removePosition + 1; i < tagCount; i++)
        {
            newTags[i - 1] = tags[i];
        }

        tags = newTags;
        tagCount--;

        return true;
    }

    /**
     * Searches the song's tags using binary search.
     * Comparisons are performed ignoring case.
     *
     * @param tag The tag to search for.
     * @return true if the tag exists, false otherwise.
     */
    public boolean containsTag(String tag) {

        int low = 0;
        int high = tagCount - 1;

        while (low <= high) {

            int middle = (low + high) / 2;

            int comparison = tag.compareToIgnoreCase(tags[middle]);

            if (comparison == 0) {
                return true;
            }
            else if (comparison < 0) {
                high = middle - 1;
            }
            else {
                low = middle + 1;
            }
        }

        return false;
    }

    /**
     * Returns a formatted String containing all details of the song,
     * including its tags in a user-readable format.
     *
     * @return A formatted String representation of the song.
     */

    public String format() {

        String output = "";

        output += "Title: " + title + "\n";
        output += "Artist: " + artist + "\n";
        output += "Album: " + album + "\n";
        output += "Rating: " + rating + "\n";
        output += "Genre: " + genre + "\n";
        output += "Tags: ";

        for (int i = 0; i < tagCount; i++) {
            output += tags[i];

            if (i < tagCount - 1) {
                output += ", ";
            }
        }

        return output;
    }
}

public boolean removeTag(String tag)
{
    int removePosition = -1;

    for (int i = 0; i < tagCount; i++)
    {
        if (tags[i].equalsIgnoreCase(tag))
        {
            removePosition = i;
            break;
        }
    }

    if (removePosition == -1)
    {
        return false;
    }

    String[] newTags = new String[tagCount - 1];

    for (int i = 0; i < removePosition; i++)
    {
        newTags[i] = tags[i];
    }

    for (int i = removePosition + 1; i < tagCount; i++)
    {
        newTags[i - 1] = tags[i];
    }

    tags = newTags;
    tagCount--;

    return true;
}
