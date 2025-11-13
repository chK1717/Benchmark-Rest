package com.example.repository;

import com.example.Category;
import com.example.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
// @RepositoryRestResource(collectionResourceRel = "categories", path = "categories")
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    // Méthode pour récupérer les items d'une catégorie avec pagination
    @Query("SELECT i FROM Item i WHERE i.category.id = :categoryId")
    Page<Item> findItemsByCategoryId(Long categoryId, Pageable pageable);
}
