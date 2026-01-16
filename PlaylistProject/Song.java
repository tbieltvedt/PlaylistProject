/**
 * File for a Song class to be used in the Playlist Project
 * @author
 * @version
 */
public class Song
    //Fields-- what information do we want each Song to store?
{
private String artist;
private String title;
private int duration;
private boolean liked;


    /**
     * Constructor-- what information needs to be given to make a Song?
     * How will you handle 'liked' songs? It makes sense for a Song not be 'liked' by default
     */
public Song(String a, String t, int d, boolean like)
{
    artist = a;
    title = t;
    duration = d;
    liked = like;
}




     /**
      * Methods-- what will you want each Song to do?
      * Consider all the getter methods (getName, getArtist, etc.)
      * You should probably have a toString method to be able to get the information for the full
      * song easily as well!
      * What kind of mutator (setter) methods will you need?
      */
     public String getArtist()
     {
        return artist;
     }
     public String getTitle()
     {
        return title;
     }
     public int getDuration()
     {
        return duration;
     }
     public boolean getLiked()
     {
        return liked;
     }
     public String toString()
     {
         return " '' " + title + " '' by " + artist + "(" + duration + " seconds." ;
     }
     public void setLiked(boolean like)
     {
         liked = like;
     }


}
