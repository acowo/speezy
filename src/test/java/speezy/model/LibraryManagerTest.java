package speezy.model;

import org.junit.jupiter.api.*;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryManagerTest {

    private LibraryManager library;

    @BeforeEach
    void setup() {
        library = new LibraryManager();
        library.setUser("testuser");
        library.getSongs().clear(); // clean state
    }

    @AfterEach
    void cleanup() {
        File file = new File("library_testuser.txt");
        if (file.exists()) {
            file.delete();
        }
    }

    // Add song
    @Test
    void testAddSong() {
        Song song = new Song("Test Song", 1000, "Artist");

        library.addSong(song);

        assertTrue(library.contains(song));
        assertEquals(1, library.getSongs().size());
    }

    // Prevent duplicates
    @Test
    void testNoDuplicateSongs() {
        Song song = new Song("Test Song", 1000, "Artist");

        library.addSong(song);
        library.addSong(song);

        assertEquals(1, library.getSongs().size());
    }

    // Remove song
    @Test
    void testRemoveSong() {
        Song song = new Song("Test Song", 1000, "Artist");

        library.addSong(song);
        library.removeSong(song);

        assertFalse(library.contains(song));
        assertEquals(0, library.getSongs().size());
    }

    // Sort by title
    @Test
    void testSortByTitle() {
        Song b = new Song("B Song", 1000, "Artist");
        Song a = new Song("A Song", 1000, "Artist");

        library.addSong(b);
        library.addSong(a);

        library.sortByTitle();

        List<Song> songs = library.getSongs();
        assertEquals("A Song", songs.get(0).getTitle());
        assertEquals("B Song", songs.get(1).getTitle());
    }

    // Total duration calculation
    @Test
    void testTotalDuration() {
        library.addSong(new Song("Song1", 60000, "Artist"));
        library.addSong(new Song("Song2", 120000, "Artist"));

        long total = library.totalLibraryDuration();

        assertEquals(180000, total);
    }

    // SAVE + LOAD
    @Test
    void testSaveAndLoad() {
        Song song = new Song("Saved Song", 5000, "Artist");

        library.addSong(song);

        boolean saved = library.save();
        assertTrue(saved);

        // Create new manager to simulate restart
        LibraryManager newLibrary = new LibraryManager();
        newLibrary.setUser("testuser");

        assertTrue(newLibrary.contains(song));
        assertEquals(1, newLibrary.getSongs().size());
    }
}