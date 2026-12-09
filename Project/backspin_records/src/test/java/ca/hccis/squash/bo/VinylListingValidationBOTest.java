package ca.hccis.squash.bo;

import ca.hccis.squash.jpa.entity.VinylListing;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.Year;

class VinylListingValidationBOTest {

    @Test
    void validate_futureYear_returnsError() {
        VinylListing vinylListing = new VinylListing();
        vinylListing.setReleaseYear(Year.now().getValue() + 1);
        vinylListing.setRecordSize("Twelve-inch");
        Assertions.assertEquals(1, VinylListingValidationBO.validate(vinylListing).size());
    }

    @Test
    void validate_sevenInchBefore1949_returnsError() {
        VinylListing vinylListing = new VinylListing();
        vinylListing.setReleaseYear(1948);
        vinylListing.setRecordSize("Seven-inch");
        Assertions.assertEquals(1, VinylListingValidationBO.validate(vinylListing).size());
    }

    @Test
    void validate_validListing_returnsNoErrors() {
        VinylListing vinylListing = new VinylListing();
        vinylListing.setReleaseYear(1973);
        vinylListing.setRecordSize("Seven-inch");
        Assertions.assertTrue(VinylListingValidationBO.validate(vinylListing).isEmpty());
    }
}