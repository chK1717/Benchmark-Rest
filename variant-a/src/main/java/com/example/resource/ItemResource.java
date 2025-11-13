package com.example.resource;

import com.example.model.Item;
import com.example.service.ItemService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Path("/items")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ItemResource {
    
    private final ItemService itemService;
    
    public ItemResource() {
        this.itemService = new ItemService();
    }
    
    @GET
    public Response getAllItems(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size,
            @QueryParam("categoryId") Long categoryId) {
        
        List<Item> items;
        long total;

        if (categoryId != null) {
            items = itemService.getItemsByCategoryId(categoryId, page, size);
            total = itemService.countItemsByCategoryId(categoryId);
        } else {
            items = itemService.getAllItems(page, size);
            total = itemService.countItems();
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("content", items);
        response.put("totalElements", total);
        response.put("totalPages", (int) Math.ceil((double) total / size));
        response.put("number", page);
        response.put("size", size);
        
        return Response.ok(response).build();
    }
    
    @GET
    @Path("/{id}")
    public Response getItemById(@PathParam("id") Long id) {
        Optional<Item> item = itemService.getItemById(id);
        
        if (item.isPresent()) {
            return Response.ok(item.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
    
    @POST
    public Response createItem(Item item) {
        Item created = itemService.createItem(item);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }
    
    @PUT
    @Path("/{id}")
    public Response updateItem(@PathParam("id") Long id, Item item) {
        try {
            Item updated = itemService.updateItem(id, item);
            return Response.ok(updated).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
    
    @DELETE
    @Path("/{id}")
    public Response deleteItem(@PathParam("id") Long id) {
        try {
            itemService.deleteItem(id);
            return Response.noContent().build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}
