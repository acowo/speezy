package speezy.model;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Song implements Comparable<Song>{
    private String title;
    private long durationMs;
    private List<String> artists;

    public Song(String title, long durationMs, String artists) {
        this.title = title;
        this.durationMs = durationMs;
        this.artists = Arrays.asList(artists.split(","));
    }

    public String getTitle() {
        return title;
    }

    public long getDurationMs() {
        return durationMs;
    }

    public String getDuration() {
        long totalSeconds = durationMs / 1000;
        return (totalSeconds / 60) + ":" + String.format("%02d", totalSeconds % 60);
    }

    public List<String> getArtists() {
        return artists;
    }

    @Override
    public String toString() {
        return title + " - " + String.join(", ", artists);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Song)) return false;

        Song song = (Song) o;
        return title.equalsIgnoreCase(song.title)
                && artists.equals(song.artists);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title.toLowerCase(), artists);
    }

    public static Song fromFileString(String line) {
        String[] parts = line.split(";");
        return new Song(
                parts[0],
                Long.parseLong(parts[1]),
                parts[2]
        );
    }
    public String toFileString() {
        return title + ";" + durationMs + ";" + String.join(",", artists);
    }

    @Override
    public int compareTo(Song other){
        return this.title.compareToIgnoreCase(other.title);
    }
}