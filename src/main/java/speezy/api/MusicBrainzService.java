package speezy.api;

import speezy.model.Song;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

import com.google.gson.Gson;

public class MusicBrainzService {

    private static final String BASE_URL =
        "https://musicbrainz.org/ws/2/recording/?query=";

    private final Gson gson = new Gson();

    public List<Song> searchRecordings(String query) {
        try {
            String urlString = BASE_URL + URLEncoder.encode(query, StandardCharsets.UTF_8) + "&fmt=json";
            URL url = URI.create(urlString).toURL();

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("User-Agent", "SpeezyApp/1.0 ( student project )");

            InputStreamReader reader = new InputStreamReader(conn.getInputStream());

            MusicBrainzResponse response =
                    gson.fromJson(reader, MusicBrainzResponse.class);

            return mapToSongs(response);

        } catch (Exception e) {
            return null;
        }
    }

    private List<Song> mapToSongs(MusicBrainzResponse response) {
        if (response == null || response.recordings == null) {
            return Collections.emptyList();
        }

        Map<String, Song> uniqueSongs = new LinkedHashMap<>();

        for (Recording rec : response.recordings) {
            if (rec.title == null) continue;

            String titleKey = rec.title.toLowerCase();

            if (!uniqueSongs.containsKey(titleKey)) {
                String artist = extractArtist(rec);

                Song song = new Song(
                        rec.title,
                        Long.valueOf(rec.length != null ? rec.length : 0),
                        artist
                );

                uniqueSongs.put(titleKey, song);
            }
        }

        return new ArrayList<>(uniqueSongs.values());
    }

    private String extractArtist(Recording rec) {
        if (rec.artistCredit != null && !rec.artistCredit.isEmpty()) {
            return rec.artistCredit.get(0).name;
        }
        return "Unknown";
    }
}