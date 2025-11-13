package com.example.resource;

import com.example.model.Category;
import com.example.model.Item;
import com.example.service.CategoryService;
import com.example.service.ItemService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Path("/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryResource {

    private final CategoryService categoryService;
    private final ItemService itemService;

    public CategoryResource() {
        this.categoryService = new CategoryService();
        this.itemService = new ItemService();
    }
    
    @GET
    public Response getAllCategories(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size) {
        
        List<Category> categories = categoryService.getAllCategories(page, size);
        long total = categoryService.countCategories();
        
        Map<String, Object> response = new HashMap<>();
        response.put("content", categories);
        response.put("totalElements", total);
        response.put("totalPages", (int) Math.ceil((double) total / size));
        response.put("number", page);
        response.put("size", size);
        
        return Response.ok(response).build();
    }
    
    @GET
    @Path("/{id}")
    public Response getCategoryById(@PathParam("id") Long id) {
        Optional<Category> category = categoryService.getCategoryById(id);

        if (category.isPresent()) {
            return Response.ok(category.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @GET
    @Path("/{id}/items")
    public Response getItemsByCategoryId(
            @PathParam("id") Long id,
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size) {

        Optional<Category> category = categoryService.getCategoryById(id);
        if (!category.isPresent()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        List<Item> items = itemService.getItemsByCategoryId(id, page, size);
        long total = itemService.countItemsByCategoryId(id);

        Map<String, Object> response = new HashMap<>();
        response.put("content", items);
        response.put("totalElements", total);
        response.put("totalPages", (int) Math.ceil((double) total / size));
        response.put("number", page);
        response.put("size", size);

        return Response.ok(response).build();
    }

    @POST
    public Response createCategory(Category category) {
        Category created = categoryService.createCategory(category);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }
    
    @PUT
    @Path("/{id}")
    public Response updateCategory(@PathParam("id") Long id, Category category) {
        try {
            Category updated = categoryService.updateCategory(id, category);
            return Response.ok(updated).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
    
    @DELETE
    @Path("/{id}")
    public Response deleteCategory(@PathParam("id") Long id) {
        try {
            categoryService.deleteCategory(id);
            return Response.noContent().build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}
