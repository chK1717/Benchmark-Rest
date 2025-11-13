package com.example.repository;

import com.example.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
// @RepositoryRestResource(collectionResourceRel = "items", path = "items")
public interface ItemRepository extends JpaRepository<Item, Long> {

    // Méthode pour filtrer les items par categoryId avec pagination
    Page<Item> findByCategoryId(Long categoryId, Pageable pageable);

    // Variante anti-N+1 pour le filtre par categoryId avec fetch join
    @Query("select i from Item i join fetch i.category where i.category.id = :categoryId")
    Page<Item> findByCategoryIdWithCategory(Long categoryId, Pageable pageable);
}
