package ca.hccis.backspin.client;

import ca.hccis.backspin.client.model.VinylListing;
import ca.hccis.backspin.client.util.UtilityRest;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.Scanner;

/**
 * Console client for the Backspin Records REST service.
 * Start the Backspin Records web app before running this.
 *
 * @author Misha
 * @since 20261207
 */
public class Controller {

    private static final String URL_STRING = "http://localhost:8080/api/VinylListingService/v1/listings";

    private static final String MENU = "\nBackspin Records REST Client\n"
            + "V) View all listings\n"
            + "F) Find a listing by id\n"
            + "A) Add a listing\n"
            + "D) Delete a listing\n"
            + "X) eXit";

    private static final Scanner input = new Scanner(System.in);
    private static final Gson gson = new Gson();

    public static void main(String[] args) {
        boolean endProgram = false;
        do {
            System.out.println(MENU);
            String choice = input.nextLine().trim().toUpperCase();
            try {
                switch (choice) {
                    case "V":
                        viewAll();
                        break;
                    case "F":
                        findById();
                        break;
                    case "A":
                        add();
                        break;
                    case "D":
                        delete();
                        break;
                    case "X":
                        endProgram = true;
                        break;
                    default:
                        System.out.println("INVALID OPTION");
                }
            } catch (IOException | InterruptedException e) {
                System.out.println("Could not reach the service. Is Backspin Records running?");
            }
        } while (!endProgram);
    }

    //GET all: 200 = list, 204 = none
    private static void viewAll() throws IOException, InterruptedException {
        HttpResponse<String> response = UtilityRest.get(URL_STRING);
        System.out.println("HTTP " + response.statusCode());
        if (response.statusCode() == 200) {
            for (VinylListing listing : gson.fromJson(response.body(), VinylListing[].class)) {
                System.out.println(listing);
            }
        } else if (response.statusCode() == 204) {
            System.out.println("No listings found");
        }
    }

    //GET one: 200 = found, 404 = not found
    private static void findById() throws IOException, InterruptedException {
        int id = getInputInt("Enter the id: ");
        HttpResponse<String> response = UtilityRest.get(URL_STRING + "/" + id);
        System.out.println("HTTP " + response.statusCode());
        if (response.statusCode() == 200) {
            System.out.println(gson.fromJson(response.body(), VinylListing.class));
        } else if (response.statusCode() == 404) {
            System.out.println("No listing found with id " + id);
        }
    }

    //POST: 201 = added, 400 = validation errors
    private static void add() throws IOException, InterruptedException {
        VinylListing listing = new VinylListing();
        listing.setRecordName(getInputString("Record name: "));
        listing.setSellerName(getInputString("Seller name: "));
        listing.setReleaseYear(getInputInt("Release year: "));
        listing.setVinylGenre(getInputString("Genre (Country/Pop/Rock/Jazz/Electronic): "));
        listing.setVinylColour(getInputString("Colour (Black/Red/White): "));
        listing.setRecordSize(getInputString("Size (Seven-inch/Ten-inch/Twelve-inch): "));
        listing.setVinylIsSealed(getInputString("Sealed? (Y/N): ").equalsIgnoreCase("Y"));

        HttpResponse<String> response = UtilityRest.post(URL_STRING, gson.toJson(listing));
        System.out.println("HTTP " + response.statusCode());
        if (response.statusCode() == 201) {
            System.out.println("Added: " + gson.fromJson(response.body(), VinylListing.class));
        } else if (response.statusCode() == 400) {
            System.out.println("Not added, invalid data:");
            for (String error : gson.fromJson(response.body(), String[].class)) {
                System.out.println(" - " + error);
            }
        }
    }

    //DELETE: 204 = deleted, 404 = not found
    private static void delete() throws IOException, InterruptedException {
        int id = getInputInt("Enter the id to delete: ");
        HttpResponse<String> response = UtilityRest.delete(URL_STRING + "/" + id);
        System.out.println("HTTP " + response.statusCode());
        if (response.statusCode() == 204) {
            System.out.println("Deleted listing " + id);
        } else if (response.statusCode() == 404) {
            System.out.println("No listing found with id " + id);
        }
    }

    private static String getInputString(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private static int getInputInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(getInputString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}