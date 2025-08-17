/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dpd.collection.tracking.resources.DTO;

/**
 *
 * @author sreen
 */
import java.time.LocalDate;

public class CollectionDTO {

    private String collectionId;
    private String addressLine1;
    private String eircode;
    private LocalDate dateOfCollection;
    private Integer numberOfItems;

    // Constructors
    public CollectionDTO() {}
    public CollectionDTO(String collectionId, String addressLine1, String eircode, LocalDate dateOfCollection, Integer numberOfItems) {
        this.collectionId = collectionId;
        this.addressLine1 = addressLine1;
        this.eircode = eircode;
        this.dateOfCollection = dateOfCollection;
        this.numberOfItems = numberOfItems;
    }

    // Getters & Setters
    public String getCollectionId() { return collectionId; }
    public void setCollectionId(String collectionId) { this.collectionId = collectionId; }

    public String getAddressLine1() { return addressLine1; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }

    public String getEircode() { return eircode; }
    public void setEircode(String eircode) { this.eircode = eircode; }

    public LocalDate getDateOfCollection() { return dateOfCollection; }
    public void setDateOfCollection(LocalDate dateOfCollection) { this.dateOfCollection = dateOfCollection; }

    public Integer getNumberOfItems() { return numberOfItems; }
    public void setNumberOfItems(Integer numberOfItems) { this.numberOfItems = numberOfItems; }
}

