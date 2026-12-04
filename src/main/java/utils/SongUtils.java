package utils;

import business.Song;

import java.security.PublicKey;

/**
 * Utility methods for searching and sorting Song objects.
 *
 * @author Mthabisi Moyo and Emmanuel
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
        {
            int low = 0;
            int high = songs.length - 1;

            while (low <= high)
            {
                int middle = (low + high) / 2;

                int comparison =
                        songTitle.compareToIgnoreCase(songs[middle].getTitle());

                if (comparison == 0)
                {
                    return songs[middle];
                }
                else if (comparison < 0)
                {
                    high = middle - 1;
                }
                else
                {
                    low = middle + 1;
                }
            }

            return null;
        }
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

    /**
     * Sorts songs into ascending alphabetical order by title
     * using Bubble Sort. Comparisons are case-insensitive.
     *
     * @param songs The songs to sort.
     */
    public static void sortSongsBySongTitle(Song[] songs)
    {
        for (int pass = 0; pass < songs.length - 1; pass++)
        {
            for (int i = 0; i < songs.length - 1 - pass; i++)
            {
                if (songs[i].getTitle()
                        .compareToIgnoreCase(songs[i + 1].getTitle()) > 0)
                {
                    Song temp = songs[i];
                    songs[i] = songs[i + 1];
                    songs[i + 1] = temp;
                }
            }
        }
    }

    public static void sortSongsByNumTags(Song [] songs)
    {
        for (int i = 0; i < songs.length - 1; i++)
        {
            int largestIndex = i;

            for (int j = i + 1; j < songs.length; j++)
            {
                if (songs[j].getTagCount() >
                        songs[largestIndex].getTagCount())
                {
                    largestIndex = j;
                }
            }

            Song temp = songs[i];
            songs[i] = songs[largestIndex];
            songs[largestIndex] = temp;
        }
    }

    }

    /**
     * Returns the most frequently occurring candidate tag across the songs.
     * Ignore case; break ties in favour of the LAST candidate; return null if none match.
     */
    public static String findMostCommonTag(Song [] songs, String[] candidateTags) {

        public String findMostCommonTag (
                Song[]songs,
                String[]candidateTags)
        {
            int highestCount = 0;
            String mostCommonTag = null;

            for (int i = 0; i < candidateTags.length; i++) {
                int count = 0;

                for (Song song : songs) {
                    if (song.containsTag(candidateTags[i])) {
                        count++;
                    }
                }

                if (count >= highestCount) {
                    if (count > 0) {
                        highestCount = count;
                        mostCommonTag = candidateTags[i];
                    }
                }
            }

            return mostCommonTag;
        }

    }

