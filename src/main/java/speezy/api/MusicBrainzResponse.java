package speezy.api;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class MusicBrainzResponse {
    List<Recording> recordings;
}

class Recording {
    String title;
    Integer length;

    @SerializedName("artist-credit")
    List<ArtistCredit> artistCredit;
}

class ArtistCredit {
    String name;
}