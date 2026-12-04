package ca.hccis.squash.graphql;

import ca.hccis.squash.jpa.entity.VinylListing;

/**
 * Data sent by a GraphQL client to add a vinyl listing.
 *
 * @author Misha
 * @since 20261204
 */
public class VinylListingInput {

    private String recordName;
    private String sellerName;
    private Integer releaseYear;
    private String vinylGenre;
    private String vinylColour;
    private String recordSize;
    private Boolean vinylIsSealed;

    /**
     * Copy the input values into a new VinylListing entity.
     */
    public VinylListing toEntity() {
        VinylListing vinylListing = new VinylListing();
        vinylListing.setRecordName(recordName);
        vinylListing.setSellerName(sellerName);
        vinylListing.setReleaseYear(releaseYear);
        vinylListing.setVinylGenre(vinylGenre);
        vinylListing.setVinylColour(vinylColour);
        vinylListing.setRecordSize(recordSize);
        vinylListing.setVinylIsSealed(vinylIsSealed);
        return vinylListing;
    }

    //getters and setters

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
    }

    public String getRecordName() {
        return recordName;
    }

    public void setRecordName(String recordName) {
        this.recordName = recordName;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getVinylGenre() {
        return vinylGenre;
    }

    public void setVinylGenre(String vinylGenre) {
        this.vinylGenre = vinylGenre;
    }

    public String getVinylColour() {
        return vinylColour;
    }

    public void setVinylColour(String vinylColour) {
        this.vinylColour = vinylColour;
    }

    public String getRecordSize() {
        return recordSize;
    }

    public void setRecordSize(String recordSize) {
        this.recordSize = recordSize;
    }

    public Boolean getVinylIsSealed() {
        return vinylIsSealed;
    }

    public void setVinylIsSealed(Boolean vinylIsSealed) {
        this.vinylIsSealed = vinylIsSealed;
    }
}