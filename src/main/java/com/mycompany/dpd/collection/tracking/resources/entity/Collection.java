/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dpd.collection.tracking.resources.entity;

/**
 *
 * @author sreen
 */
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "collection")
public class Collection {

    @Id
    @Column(name = "collection_id", nullable = false, unique = true, length = 50)
    private String collectionId; // Randomly generated string ID

    @Column(name = "address_line_1", nullable = false, length = 255)
    private String addressLine1;

    @Column(name = "eircode", nullable = false, length = 20)
    private String eircode;

    @Column(name = "date_of_collection", nullable = false)
    private LocalDate dateOfCollection;

    @Column(name = "number_of_items")
    private Integer numberOfItems;
    
        // PUBLIC no-arg constructor required by JPA
    public Collection() {
    }


  

    public Collection(String collectionId, String addressLine1, String eircode, LocalDate dateOfCollection, Integer numberOfItems) {
        this.collectionId = collectionId;
        this.addressLine1 = addressLine1;
        this.eircode = eircode;
        this.dateOfCollection = dateOfCollection;
        this.numberOfItems = numberOfItems;
    }

    // Getters & Setters
    public String getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(String collectionId) {
        this.collectionId = collectionId;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getEircode() {
        return eircode;
    }

    public void setEircode(String eircode) {
        this.eircode = eircode;
    }

    public LocalDate getDateOfCollection() {
        return dateOfCollection;
    }

    public void setDateOfCollection(LocalDate dateOfCollection) {
        this.dateOfCollection = dateOfCollection;
    }

    public Integer getNumberOfItems() {
        return numberOfItems;
    }

    public void setNumberOfItems(Integer numberOfItems) {
        this.numberOfItems = numberOfItems;
    }
}
