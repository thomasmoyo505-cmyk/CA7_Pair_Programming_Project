package utils;

import business.Song;

/**
 *
 * @author michelle
 */
public class SongUtils {

    /**
     * Returns every song containing the requested tag (case-insensitive).
     * Uses a linear search and Song.containsTag().
     *
     * @param songs The songs to search.
     * @param tag The tag to search for.
     * @return An array containing all matching songs, or an empty array if no matches are found.
     */
    public static Song[] searchByTag(Song[] songs, String tag)
    {
        int count = 0;

        for (Song song : songs)
        {
            if (song.containsTag(tag))
            {
                count++;
            }
        }

        Song[] matches = new Song[count];

        int index = 0;

        for (Song song : songs)
        {
            if (song.containsTag(tag))
            {
                matches[index] = song;
                index++;
            }
        }

        return matches;
    }

    /**
     * Binary-searches a song array already sorted by title (case-insensitive).
     * Returns the matching Song, or null if not found.
     */
    public static Song searchBySongTitle(Song [] songs, String songTitle){
        // todo: ADD searchBySongTitle() LOGIC
        // Should implement binary search
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Finds the song with the highest rating.
     * If multiple songs have the same highest rating,
     * the first song in the array is returned.
     *
     * @param songs The songs to search.
     * @return The most popular song.
     */
    public static Song findMostPopular(Song[] songs)
    {
        Song mostPopular = songs[0];

        for (int i = 1; i < songs.length; i++)
        {
            if (songs[i].getRating() > mostPopular.getRating())
            {
                mostPopular = songs[i];
            }
        }

        return mostPopular;
    }

    public static void sortSongsBySongTitle(Song [] songs){
        // todo: ADD sortSongsBySongTitle() LOGIC
        // Should implement for-loop based bubble sort
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void sortSongsByNumTags(Song [] songs){
        // todo: ADD sortSongsByNumTags() LOGIC
        // Should implement selection sort
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Returns the most frequently occurring candidate tag across the songs.
     * Ignore case; break ties in favour of the LAST candidate; return null if none match.
     */
    public static String findMostCommonTag(Song [] songs, String[] candidateTags){
        // todo: ADD findMostCommonTag() LOGIC
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
