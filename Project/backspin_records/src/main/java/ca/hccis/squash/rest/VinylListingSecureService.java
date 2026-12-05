package ca.hccis.squash.rest;

import ca.hccis.squash.jpa.entity.VinylListing;
import ca.hccis.squash.repositories.VinylListingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * Secured REST service for vinyl listings. Requires a valid Google JWT
 * (Authorization: Bearer <id_token>). Paths under /apisecure/ are locked
 * down in SecurityConfig.
 *
 * @author Misha
 * @since 20261205
 */
@RestController
@RequestMapping("/apisecure/VinylListingService/v1/listings")
public class VinylListingSecureService {

    private final VinylListingRepository _vinylListingRepository;

    public VinylListingSecureService(VinylListingRepository vinylListingRepository) {
        _vinylListingRepository = vinylListingRepository;
    }

    /**
     * Get all listings (secured).
     * @return 200 with the list, 204 if none, 401 without a valid token,
     *         403 if the token's email isn't allowed
     */
    @GetMapping
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public ResponseEntity<List<VinylListing>> getAll() {
        List<VinylListing> listings = new ArrayList<>();
        _vinylListingRepository.findAll().forEach(listings::add);
        if (listings.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(listings);
    }
}