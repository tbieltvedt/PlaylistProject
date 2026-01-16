import java.util.ArrayList;

/**
 * The Playlist class, which will keep track of a playlist of Song objects
 * Refer to the project description to make sure you have access to all available methods
 */
public class Playlist {
    /**
     * Fields-- This will likely just need to be the ArrayList of Songs. Reference our previous problems
     * (CarDealership, Zoo) for structure on how this will look
     */

    private ArrayList<Song> playlist;

    /**
     * Constructor-- this doesn't need any parameters. You should just initialize the ArrayList and
     * then use additional methods to add Songs in one-by-one
     */
    public Playlist()
    {
        playlist = new ArrayList<Song>();
    }


    /**
     * Methods-- Remember that you need to be able to complete all of the following:
     * Adding a song - yes
     * 'liking' a song
     * Removing a specific song - yes
     * Examining all Songs (a String return or void print makes sense here) - yes
     * Examining a sublist of all liked songs
     * Determining the total duration of all songs
     * Removing all unliked songs from the playlist (careful with this one!)
     */

    public void addSong(Song add1)
    {
        playlist.add(add1);
    }
    
    public String findSong(int song)
    {
        return playlist.get(song).toString();
        
    }

    public void likeSong(int song, boolean liked)
    {
        for (int i = 0; i < playlist.size(); i++)
        {
            if (i == song)
            {
                playlist.get(i).setLiked(true);
            }
        }
    }

    public void removeSong(int song)
    {
        for (int i = 0; i < playlist.size(); i++)
        {
            if (i == song)

                playlist.remove(i);
        }
    }

    public void getSongs()
    {
        for (int i = 0; i < playlist.size(); i++)
        {
            if (playlist.size() == 0) 
            {
                System.out.println("Playlist is empty.");
            }
            else
            {
                System.out.println(playlist.get(i).toString());
                //result += (i + 1) + ". " + playlist.get(i).toString() + "\n";
            }
            
        }
    }

    public void getLikedSongs()
    {
            for (int i = 0; i < playlist.size(); i++)
            {
                
                if (playlist.get(i).getLiked() == true)
                {
                    System.out.println(playlist.get(i).toString());
                }

            }
    }
    public void removeUnliked()
    {
            for (int i = 0; i < playlist.size(); i++)
            {
                
                if (playlist.get(i).getLiked() == false)
                {
                    playlist.remove(i);
                }

            }
    }

        public int getTotalDuration()
        {
        int total = 0;
        for (int i = 0; i < playlist.size(); i++) 
        {
            total += playlist.get(i).getDuration();
        }
        return total;
        }

    public void unlikeSong(int song, boolean liked)
    {
        for (int i = 0; i < playlist.size(); i++)
        {
            if (i == song)
            {
                playlist.get(i).setLiked(false);
            }
        }
    }
    
}

