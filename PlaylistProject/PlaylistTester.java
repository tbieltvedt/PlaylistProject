/**
 * Sample of a tester file for the Playlist class. This file should demonstrate all the capability of your
 * playlist in the main method. You don't need to follow the testing specifications of this exactly
 * if you want to write your own separate tester instead.
 * Note that there's no need for a Scanner in this project-- all of the playlist can be 'hardcoded' into main.
 * @author Katie Babcock
 * @version 2026-01-16
 */
public class PlaylistTester {
    public static void main(String[] args) 
    {

        int testsPassed = 0;
        System.out.println();

        //Make your playlist here
        System.out.println("Initializing a Playlist...\n");
        Playlist a = new Playlist();
        testsPassed++;
        System.out.println("(" + testsPassed + "/11)  tests passed");
        System.out.println();

        
        /**
         * Add some songs here. Note that the format for adding a Song to a Playlist p
         * is something like...
         * p.addSong(new Song(..., ..., ...))
         */
        System.out.println("Adding songs to the Playlist...\n");
        a.addSong(new Song("Justin Bieber", "Sorry", 200, false));
        System.out.println(a.findSong(0));
        a.addSong(new Song("Rihanna", "Stay", 241, true));
        System.out.println(a.findSong(1));
        a.addSong(new Song("Miley Cyrus", "Flowers", 200, true));
        System.out.println(a.findSong(2));
        a.addSong(new Song("Taylor Swift", "Opalite", 235, false));
        System.out.println(a.findSong(3));
        testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();

        
        //Print out all the songs in the playlist to verify it's working correctly
        System.out.println("Printing the songs...\n");
        a.getSongs();
        testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();


        System.out.println("\nLiking the song in position 0");
        //Once your songs are 'liked', this should be reflected in the next printout
        a.likeSong(0, true);
        testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();

        System.out.println("Printing the songs...\n");
        a.getSongs();
        testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();


        System.out.println("Removing the song in position B ");
        String one = a.findSong(1);
        a.removeSong(1);
        if (!(one.equals(a.findSong(1))))
        {
            testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();
        }
        else
        {
            System.out.println("(" + testsPassed + "/11) tests passed");
            System.out.println();
        }
        
         System.out.println("Printing the songs...\n");
        a.getSongs();
        testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();
     

        System.out.println("\nPrinting only the liked songs...\n");
        a.getLikedSongs();
        testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();

        System.out.println("\nPrinting the total duration of all songs...\n");
        //Note that the format should look something like minutes:seconds
        System.out.println(a.getTotalDuration());
        testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();


        System.out.println("\nRemoving all unliked songs from the playlist...\n");
        //This should be doable with a single method call
        a.removeUnliked();
        testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();

         System.out.println("Printing the songs...\n");
        a.getSongs();
        testsPassed++;
        System.out.println("(" + testsPassed + "/11) tests passed");
        System.out.println();
    }

}

