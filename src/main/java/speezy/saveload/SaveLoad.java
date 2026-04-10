package speezy.saveload;

import speezy.model.Song;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SaveLoad {

    public static boolean save(List<Song> songs, String username) {
        String filePath = "library_" + username + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Song song : songs) {
                writer.write(song.toFileString());
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static List<Song> load(String username) {
        String filePath = "library_" + username + ".txt";
        List<Song> songs = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                songs.add(Song.fromFileString(line));
            }
        } catch (IOException e) {
            // first run = empty library
        }

        return songs;
    }
}