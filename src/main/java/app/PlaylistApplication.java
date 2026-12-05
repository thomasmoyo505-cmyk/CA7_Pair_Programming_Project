package app;

import business.Song;
import utils.SongFileUtils;
import utils.SongUtils;
import java.util.Scanner;

/**
 * Playlist management console application.
 * Complete the menu actions to meet the requirements in the CA7 brief.
 */
public class PlaylistApplication {
    /**
     * Reads the supplied song file and runs the playlist menu.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Song[] songs = SongFileUtils.readSongFile("sampleSongInput.txt");
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();
            String choice = input.nextLine();
            switch (choice) {
                case "1":
                    for (Song song : songs)
                    {
                        System.out.println(song.format());
                        System.out.println();
                    }
                    break;

                case "2":


                    SongUtils.sortSongsBySongTitle(songs);

                    System.out.println("Songs sorted by title:");

                    for (Song song : songs) {

                        System.out.println(song.format());
                        System.out.println();
                    }
                    break;

                    case "3":
                    SongUtils.sortSongsByNumTags(songs);

                    System.out.println("Songs sorted by number of tags:");

                    for (Song song : songs)
                    {
                        System.out.println(song.format());
                        System.out.println();
                    }
                    break;

                case "4":
                    System.out.print("Enter tag: ");
                    String tag = input.nextLine();

                    Song[] matches = SongUtils.searchByTag(songs, tag);

                    if (matches.length == 0)
                    {
                        System.out.println("No matching songs found.");
                    }
                    else
                    {
                        for (Song song : matches)
                        {
                            System.out.println(song.format());
                            System.out.println();
                        }
                    }
                    break;

                case "5":
                    SongUtils.sortSongsBySongTitle(songs);

                    System.out.print("Enter song title: ");
                    String searchTitle = input.nextLine();

                    Song foundSong =
                            SongUtils.searchBySongTitle(songs, searchTitle);

                    if (foundSong == null)
                    {
                        System.out.println("Song not found.");
                    }
                    else
                    {
                        System.out.println(foundSong.format());
                    }
                    break;

                case "6":
                    for (int i = 0; i < songs.length; i++)
                    {
                        System.out.println((i + 1) + ". " + songs[i].getTitle());
                    }

                    System.out.print("Select a song: ");
                    int songChoice = Integer.parseInt(input.nextLine());

                    System.out.print("Enter tag to add: ");
                    String newTag = input.nextLine();

                    if (songs[songChoice - 1].addTag(newTag))
                    {
                        System.out.println("Tag added successfully.");
                    }
                    else
                    {
                        System.out.println("Tag already exists.");
                    }
                    break;

                case "7":
                    for (int i = 0; i < songs.length; i++)
                    {
                        System.out.println((i + 1) + ". " + songs[i].getTitle());
                    }

                    System.out.print("Select a song: ");
                    int removeChoice =
                            Integer.parseInt(input.nextLine());

                    System.out.print("Enter tag to remove: ");
                    String tagToRemove = input.nextLine();

                    if (songs[removeChoice - 1].removeTag(tagToRemove))
                    {
                        System.out.println("Tag removed successfully.");
                    }
                    else
                    {
                        System.out.println("Tag not found.");
                    }


                    break;

                case "8":
                    Song mostPopular = SongUtils.findMostPopular(songs);

                    System.out.println("Most Popular Song:");
                    System.out.println(mostPopular.format());

                    break;

                case "9":

                    String[] candidateTags = new String[100];
                    int candidateCount = 0;

                    for (Song song : songs)
                    {
                        String[] tags = song.getTags();

                        for (int i = 0; i < song.getTagCount(); i++)
                        {
                            boolean found = false;

                            for (int j = 0; j < candidateCount; j++)
                            {
                                if (candidateTags[j].equalsIgnoreCase(tags[i]))
                                {
                                    found = true;
                                    break;
                                }
                            }

                            if (!found)
                            {
                                candidateTags[candidateCount] = tags[i];
                                candidateCount++;
                            }
                        }
                    }

                    String[] finalCandidates = new String[candidateCount];

                    for (int i = 0; i < candidateCount; i++)
                    {
                        finalCandidates[i] = candidateTags[i];
                    }

                    String commonTag =
                            SongUtils.findMostCommonTag(songs, finalCandidates);

                    if (commonTag == null)
                    {
                        System.out.println("No common tag found.");
                    }
                    else
                    {
                        System.out.println("Most common tag: " + commonTag);
                    }

                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Please enter a valid option.");
            }
        }
        input.close();
    }

    /** Displays the playlist menu. */
    private static void displayMenu() {
        System.out.println("\nPlaylist Management");
        System.out.println("1) Display all songs");
        System.out.println("2) Sort songs by title");
        System.out.println("3) Sort songs by number of tags");
        System.out.println("4) Search for songs by tag");
        System.out.println("5) Search for a song by title");
        System.out.println("6) Add a tag to a song");
        System.out.println("7) Remove a tag from a song");
        System.out.println("8) Find the most popular song");
        System.out.println("9) Find the most common candidate tag");
        System.out.println("0) Exit");
        System.out.print("Select an option: ");
    }
}
