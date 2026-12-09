package ca.hccis.squash.bo;

import ca.hccis.squash.jpa.entity.VinylListing;

import java.time.Year;
import java.util.ArrayList;

/**
 * Business rules for vinyl listings that Spring validation can't check.
 *
 * @author Misha
 * @since 20261209
 */
public class VinylListingValidationBO {

    //Seven-inch records were first sold in 1949
    public static final int FIRST_SEVEN_INCH_YEAR = 1949;

    /**
     * Check a listing against the business rules.
     *
     * @param vinylListing the listing to check
     * @return list of error messages (empty if the listing is valid)
     * @author Misha
     * @since 20261209
     */
    public static ArrayList<String> validate(VinylListing vinylListing) {
        ArrayList<String> errors = new ArrayList<>();

        //A missing year is already reported by @NotNull
        Integer releaseYear = vinylListing.getReleaseYear();
        if (releaseYear == null) {
            return errors;
        }

        //Rule 1: the release year can't be after the current year
        int currentYear = Year.now().getValue();
        if (releaseYear > currentYear) {
            errors.add("Release year cannot be after " + currentYear);
        }

        //Rule 2: seven-inch records weren't made before 1949
        if ("Seven-inch".equals(vinylListing.getRecordSize()) && releaseYear < FIRST_SEVEN_INCH_YEAR) {
            errors.add("Seven-inch records were not made before " + FIRST_SEVEN_INCH_YEAR);
        }

        return errors;
    }
}