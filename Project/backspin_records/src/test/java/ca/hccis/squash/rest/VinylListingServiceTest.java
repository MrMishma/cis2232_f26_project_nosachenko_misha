package ca.hccis.squash.rest;

import ca.hccis.squash.jpa.entity.VinylListing;
import ca.hccis.squash.repositories.VinylListingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for the VinylListing REST service. The repository is mocked
 * so no database is needed.
 *
 * @author Misha
 * @since 20261204
 */
@ExtendWith(MockitoExtension.class)
class VinylListingServiceTest {

    @Mock
    private VinylListingRepository vinylListingRepository;

    @InjectMocks
    private VinylListingService vinylListingService;

    //Helper: a listing that passes all validation rules
    private VinylListing createValidListing() {
        VinylListing listing = new VinylListing();
        listing.setRecordName("Kind of Blue");
        listing.setSellerName("Crate Diggers PEI");
        listing.setReleaseYear(1959);
        listing.setVinylGenre("Jazz");
        listing.setVinylColour("Black");
        listing.setRecordSize("Twelve-inch");
        listing.setVinylIsSealed(true);
        return listing;
    }

    @Test
    void create_validListing_returnsCreatedWithPrice() {
        VinylListing listing = createValidListing();
        BindingResult bindingResult = new BeanPropertyBindingResult(listing, "vinylListing");

        //Fake save: give the listing an id and hand it back, like the database would
        when(vinylListingRepository.save(any(VinylListing.class))).thenAnswer(invocation -> {
            VinylListing saved = invocation.getArgument(0);
            saved.setId(11);
            return saved;
        });

        ResponseEntity<?> response = vinylListingService.create(listing, bindingResult);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        VinylListing body = (VinylListing) response.getBody();
        assertNotNull(body);
        assertEquals(11, body.getId());
        assertEquals(92.00, body.getVinylPrice()); //sealed, black, twelve-inch
        assertNotNull(body.getCreatedDateTime());
        verify(vinylListingRepository).save(listing);
    }

    @Test
    void create_invalidListing_returnsBadRequestAndDoesNotSave() {
        VinylListing listing = createValidListing();
        listing.setRecordName("");
        BindingResult bindingResult = new BeanPropertyBindingResult(listing, "vinylListing");
        //Add the error @NotBlank would have added when the app is running
        bindingResult.rejectValue("recordName", "NotBlank", "Record name is required");

        ResponseEntity<?> response = vinylListingService.create(listing, bindingResult);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(List.of("recordName: Record name is required"), response.getBody());
        verify(vinylListingRepository, never()).save(any(VinylListing.class));
    }

    @Test
    void getById_missingId_returnsNotFound() {
        when(vinylListingRepository.findById(999)).thenReturn(Optional.empty());

        ResponseEntity<VinylListing> response = vinylListingService.getById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void delete_existingId_returnsNoContentAndDeletes() {
        when(vinylListingRepository.existsById(1)).thenReturn(true);

        ResponseEntity<Void> response = vinylListingService.delete(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(vinylListingRepository).deleteById(1);
    }
}