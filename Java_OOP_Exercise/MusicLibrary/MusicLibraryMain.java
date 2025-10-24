package MusicLibrary;
public class MusicLibraryMain {
    public static void main(String[] args) {
        // Create a MusicLibrary object
        MusicLibrary library = new MusicLibrary();

        // Add songs
        library.addSong("Lucky by Britney Spears");
        library.addSong("Ajora Hills by Doja Cat");
        library.addSong("About You  by The 1975");
        library.addSong("Heaven And Back by Chase Atlantic");

        // Display all songs
        library.displaySongs();

        // Play a random song
        System.out.println("\nPlaying a random song:");
        library.playRandomSong();

        // Remove a song
        System.out.println("\nUpdating music library...");
        library.removeSong("Ajora Hills by Doja Cat");

        // Display updated list
        library.displaySongs();

        // Play another random song
        System.out.println("\nPlaying another random song:");
        library.playRandomSong();
    }
}

