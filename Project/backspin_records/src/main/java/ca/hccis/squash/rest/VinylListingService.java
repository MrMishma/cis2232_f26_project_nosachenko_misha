package ca.hccis.squash.rest;

import ca.hccis.squash.bo.VinylListingBO;
import ca.hccis.squash.bo.VinylListingValidationBO;
import ca.hccis.squash.jpa.entity.VinylListing;
import ca.hccis.squash.repositories.VinylListingRepository;
import ca.hccis.squash.util.CisUtility;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * REST service for vinyl listings.
 *
 * @author Misha
 * @since 20261204
 */
@RestController
@RequestMapping("/api/VinylListingService/v1/listings")
public class VinylListingService {

    private final VinylListingRepository _vinylListingRepository;

    public VinylListingService(VinylListingRepository vinylListingRepository) {
        _vinylListingRepository = vinylListingRepository;
    }

    /**
     * Get all listings.
     * @return 200 with the list, or 204 if there are no listings
     */
    @GetMapping
    public ResponseEntity<List<VinylListing>> getAll() {
        List<VinylListing> listings = new ArrayList<>();
        _vinylListingRepository.findAll().forEach(listings::add);
        if (listings.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(listings);
    }

    /**
     * Get one listing by id.
     * @return 200 with the listing, or 404 if the id doesn't exist
     */
    @GetMapping("/{id}")
    public ResponseEntity<VinylListing> getById(@PathVariable Integer id) {
        return _vinylListingRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Delete a listing by id.
     * @return 204 if deleted, or 404 if the id doesn't exist
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!_vinylListingRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        _vinylListingRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Add a new listing.
     * @return 201 with the saved listing, or 400 with the validation errors
     */
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody VinylListing vinylListing,
                                    BindingResult bindingResult) {
        //Business rules that Spring validation can't check
        for (String error : VinylListingValidationBO.validate(vinylListing)) {
            bindingResult.rejectValue("releaseYear", "business.releaseYear", error);
        }

        if (bindingResult.hasErrors()) {
            List<String> errors = new ArrayList<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.add(error.getField() + ": " + error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }

        vinylListing.setId(null); //always insert, never overwrite an existing listing
        vinylListing.setCreatedDateTime(CisUtility.getCurrentDate("yyyy-MM-dd HH:mm:ss"));
        VinylListingBO.calculateVinylPrice(vinylListing);

        VinylListing saved = _vinylListingRepository.save(vinylListing);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}