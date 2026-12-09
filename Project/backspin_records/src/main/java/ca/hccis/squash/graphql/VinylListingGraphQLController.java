package ca.hccis.squash.graphql;

import ca.hccis.squash.bo.VinylListingBO;
import ca.hccis.squash.bo.VinylListingValidationBO;
import ca.hccis.squash.jpa.entity.VinylListing;
import ca.hccis.squash.repositories.VinylListingRepository;
import ca.hccis.squash.util.CisUtility;
import graphql.GraphQLError;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * GraphQL queries (view) and mutation (add) for vinyl listings.
 *
 * @author Misha
 * @since 20261204
 */
@Controller
public class VinylListingGraphQLController {

    private final VinylListingRepository _vinylListingRepository;
    private final Validator _validator;

    public VinylListingGraphQLController(VinylListingRepository vinylListingRepository, Validator validator) {
        _vinylListingRepository = vinylListingRepository;
        _validator = validator;
    }

    //query: listings
    @QueryMapping
    public List<VinylListing> listings() {
        List<VinylListing> listings = new ArrayList<>();
        _vinylListingRepository.findAll().forEach(listings::add);
        return listings;
    }

    //query: listingById(id) - returns null if the id doesn't exist
    @QueryMapping
    public VinylListing listingById(@Argument Integer id) {
        return _vinylListingRepository.findById(id).orElse(null);
    }

    //query: listingsBySeller(sellerName) - reuses the Sprint 3 repository method
    @QueryMapping
    public List<VinylListing> listingsBySeller(@Argument String sellerName) {
        return _vinylListingRepository.findBySellerNameContaining(sellerName);
    }

    //mutation: createListing(input) - validate, set date, calculate price, save
    @MutationMapping
    public VinylListing createListing(@Argument VinylListingInput input) {
        VinylListing vinylListing = input.toEntity();

        //Run the same validation annotations used by the form and the REST service
        List<String> errors = new ArrayList<>();
        Set<ConstraintViolation<VinylListing>> violations = _validator.validate(vinylListing);
        for (ConstraintViolation<VinylListing> violation : violations) {
            errors.add(violation.getPropertyPath() + ": " + violation.getMessage());
        }

        //Business rules that Spring validation can't check
        for (String error : VinylListingValidationBO.validate(vinylListing)) {
            errors.add("releaseYear: " + error);
        }

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", errors));
        }

        vinylListing.setCreatedDateTime(CisUtility.getCurrentDate("yyyy-MM-dd HH:mm:ss"));
        VinylListingBO.calculateVinylPrice(vinylListing);
        return _vinylListingRepository.save(vinylListing);
    }

    //Send validation messages back to the client as a BAD_REQUEST error
    @GraphQlExceptionHandler
    public GraphQLError handleInvalidInput(IllegalArgumentException exception) {
        return GraphQLError.newError()
                .errorType(ErrorType.BAD_REQUEST)
                .message(exception.getMessage())
                .build();
    }
}