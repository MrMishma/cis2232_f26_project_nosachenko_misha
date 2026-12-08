package ca.hccis.squash.controllers;

import ca.hccis.squash.entity.Album;
import ca.hccis.squash.util.CisUtilityNetwork;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Looks up albums using the iTunes Search API (external api call).
 *
 * @author Misha
 * @since 20261207
 */
@Controller
@RequestMapping("/album")
public class AlbumController {

    private static final String API_URL = "https://itunes.apple.com/search?entity=album&country=CA&limit=10&term=";

    /**
     * Show the empty search page.
     */
    @RequestMapping("")
    public String home() {
        return "album/search";
    }

    /**
     * Call the api with the user's search text and show the albums found.
     */
    @RequestMapping("/submit")
    public String submit(Model model, @RequestParam(defaultValue = "") String searchText) {
        model.addAttribute("searchText", searchText);

        if (searchText.isBlank()) {
            model.addAttribute("messageError", "Please enter an album or artist");
            return "album/search";
        }

        //Encode the text so spaces and symbols are safe in a url
        String encodedText = URLEncoder.encode(searchText.trim(), StandardCharsets.UTF_8);
        String json = CisUtilityNetwork.connectToApi(API_URL + encodedText);

        //connectToApi returns null when the call fails
        if (json == null) {
            model.addAttribute("messageError", "The album service is not available. Please try again later.");
            return "album/search";
        }

        model.addAttribute("albums", getAlbums(json));
        return "album/search";
    }

    /**
     * Convert the json from the api into a list of albums.
     */
    private List<Album> getAlbums(String json) {
        List<Album> albums = new ArrayList<>();
        JSONArray results = new JSONObject(json).getJSONArray("results");

        for (int i = 0; i < results.length(); i++) {
            JSONObject current = results.getJSONObject(i);

            Album album = new Album();
            album.setAlbumName(current.optString("collectionName"));
            album.setArtistName(current.optString("artistName"));
            album.setGenre(current.optString("primaryGenreName"));
            album.setTrackCount(current.optInt("trackCount"));
            album.setArtworkUrl(current.optString("artworkUrl100"));

            //releaseDate looks like 1959-08-17T07:00:00Z, only the year is needed
            String releaseDate = current.optString("releaseDate");
            if (releaseDate.length() >= 4) {
                album.setReleaseYear(releaseDate.substring(0, 4));
            }
            albums.add(album);

            //Show the attributes from the web service in the console
            System.out.println(album);
        }
        return albums;
    }
}