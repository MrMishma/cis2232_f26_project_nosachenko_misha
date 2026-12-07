package ca.hccis.backspin.client.model;

/**
 * Client-side copy of a vinyl listing. Field names match the JSON.
 *
 * @author Misha
 * @since 20261207
 */
public class VinylListing {

    private Integer id;
    private String recordName;
    private String sellerName;
    private Integer releaseYear;
    private String vinylGenre;
    private String vinylColour;
    private String recordSize;
    private Boolean vinylIsSealed;
    private Double vinylPrice;
    private String createdDateTime;

    //getters and setters


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRecordName() {
        return recordName;
    }

    public void setRecordName(String recordName) {
        this.recordName = recordName;
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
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

    public Double getVinylPrice() {
        return vinylPrice;
    }

    public void setVinylPrice(Double vinylPrice) {
        this.vinylPrice = vinylPrice;
    }

    public String getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(String createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    @Override
    public String toString() {
        return id + " | " + recordName + " | " + sellerName + " | " + releaseYear + " | "
                + vinylGenre + " | " + vinylColour + " | " + recordSize + " | "
                + (Boolean.TRUE.equals(vinylIsSealed) ? "Sealed" : "Used")
                + " | $" + String.format("%.2f", vinylPrice);
    }
}