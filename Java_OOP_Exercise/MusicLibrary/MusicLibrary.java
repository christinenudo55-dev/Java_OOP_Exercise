package MusicLibrary;
import java.util.ArrayList;
import java.util.Random;

public class MusicLibrary {
    // Attribute: collection of songs
    private ArrayList<String> songs;

    // Constructor
    public MusicLibrary() {
        songs = new ArrayList<>();
    }

    // Method to add a song
    public void addSong(String songTitle) {
        songs.add(songTitle);
        System.out.println("\"" + songTitle + "\" has been added to the music library.");
    }

    // Method to remove a song
    public void removeSong(String songTitle) {
        if (songs.remove(songTitle)) {
            System.out.println("\"" + songTitle + "\" has been removed from the library.");
        } else {
            System.out.println("\"" + songTitle + "\" was not found in the library.");
        }
    }

    // Method to play a random song
    public void playRandomSong() {
        if (songs.isEmpty()) {
            System.out.println("No songs available to play.");
        } else {
            Random random = new Random();
            int index = random.nextInt(songs.size());
            String song = songs.get(index);
            System.out.println("🎶 Now playing: \"" + song + "\" 🎶");
        }
    }

    // Method to display all songs
    public void displaySongs() {
        System.out.println("\n--- Music Library ---");
        if (songs.isEmpty()) {
            System.out.println("The music library is empty.");
        } else {
            for (String song : songs) {
                System.out.println("- " + song);
            }
        }
        System.out.println("----------------------");
    }
}

