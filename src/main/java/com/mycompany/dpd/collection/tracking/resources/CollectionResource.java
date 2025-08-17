/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dpd.collection.tracking.resources;



/**
 *
 * @author sreen
 */
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;
import com.mycompany.dpd.collection.tracking.resources.service.CollectionService;
import com.mycompany.dpd.collection.tracking.resources.DTO.CollectionDTO;
import com.mycompany.dpd.collection.tracking.resources.entity.Collection;



@Path("/collections")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CollectionResource {

    @Inject
    private CollectionService collectionService;

    // POST: create new collection
    @POST
    public CollectionDTO createCollection(CollectionDTO dto) {
        Collection entity = convertToEntity(dto);
        collectionService.addCollection(entity);
        return dto;
    }

    // GET: retrieve all collections
    @GET
    public List<CollectionDTO> getAllCollections() {
        List<Collection> entities = collectionService.getAllCollections();
        return entities.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // GET: retrieve collection by collectionId
    @GET
    @Path("/{collectionId}")
    public Response getCollectionById(@PathParam("collectionId") String collectionId) {
        Collection entity = collectionService.getCollectionById(collectionId);
        if (entity == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(convertToDTO(entity)).build();
    }
    
    @PUT
    @Path("/{collectionId}")
    public Response updateCollection(@PathParam("collectionId") String collectionId, CollectionDTO dto) {
        Collection existing = collectionService.getCollectionById(collectionId);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Collection with ID " + collectionId + " not found")
                    .build();
        }

        // Update fields
        existing.setAddressLine1(dto.getAddressLine1());
        existing.setEircode(dto.getEircode());
        existing.setDateOfCollection(dto.getDateOfCollection());
        existing.setNumberOfItems(dto.getNumberOfItems());

        // Persist changes
        collectionService.updateCollection(existing);

        return Response.ok(convertToDTO(existing)).build();
    }


    // ===== Helper methods for DTO ↔ Entity conversion =====
    private Collection convertToEntity(CollectionDTO dto) {
        return new Collection(
                dto.getCollectionId(),
                dto.getAddressLine1(),
                dto.getEircode(),
                dto.getDateOfCollection(),
                dto.getNumberOfItems()
        );
    }

    private CollectionDTO convertToDTO(Collection entity) {
        return new CollectionDTO(
                entity.getCollectionId(),
                entity.getAddressLine1(),
                entity.getEircode(),
                entity.getDateOfCollection(),
                entity.getNumberOfItems()
        );
    }
}

