package speezy.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SongTest {

    @Test
    void testEquality() {
        Song s1 = new Song("Song", 1000, "Artist");
        Song s2 = new Song("song", 1000, "Artist");

        assertEquals(s1, s2);
    }

    @Test
    void testToFileStringAndBack() {
        Song original = new Song("Song", 1234, "Artist");

        String serialized = original.toFileString();
        Song restored = Song.fromFileString(serialized);

        assertEquals(original, restored);
        assertEquals(original.getDurationMs(), restored.getDurationMs());
    }
}