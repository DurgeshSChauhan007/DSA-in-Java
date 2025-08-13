import java.util.ArrayList;

public class PlaylistManager {
    public static void main(String[] arr) {
        // Create an Arraylist for songs

        ArrayList<String> playlist = new ArrayList<>();

        // Add songs
        playlist.add("Song A");
        playlist.add("Song B");
        playlist.add("Song A");
        playlist.add("Song C");

        // Display initial playlist
        System.out.println("Initial Playlist:" + playlist);

        // Update a song at index 1
        playlist.set(1, "Song D");
        System.out.println("After replacing Sing B with Song D: " + playlist);

        // Find first occurrence of "Song A"
        int firstIndex = playlist.indexOf("Song A");
        System.out.println("First occurrence of Song A at index: " + firstIndex);

        // Find last occurrence of "Song A"
        int lastIndex = playlist.lastIndexOf("Song A");
        System.out.println("Last occurrence of Song A at index: " + lastIndex);

        // Check if playlist is empty
        System.out.println("Is playlist empty? " + playlist.isEmpty());

        // Clear the playlist
        playlist.clear();
        System.out.println("After clearing: " + playlist);

        // Check i playlist is empty again
        System.out.println("Is playlist empty now? " + playlist.isEmpty());

    }
}
