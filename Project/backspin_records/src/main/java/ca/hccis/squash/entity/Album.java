package ca.hccis.squash.entity;

/**
 * Holds one album returned by the iTunes Search API.
 *
 * @author Misha
 * @since 20261207
 */
public class Album {

    private String albumName;
    private String artistName;
    private String releaseYear;
    private String genre;
    private int trackCount;
    private String artworkUrl;

    //getters and setters

    public String getAlbumName() {
        return albumName;
    }

    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public String getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(String releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getTrackCount() {
        return trackCount;
    }

    public void setTrackCount(int trackCount) {
        this.trackCount = trackCount;
    }

    public String getArtworkUrl() {
        return artworkUrl;
    }

    public void setArtworkUrl(String artworkUrl) {
        this.artworkUrl = artworkUrl;
    }


    @Override
    public String toString() {
        return "Album: " + albumName
                + " | Artist: " + artistName
                + " | Year: " + releaseYear
                + " | Genre: " + genre
                + " | Tracks: " + trackCount
                + " | Cover: " + artworkUrl;
    }
}