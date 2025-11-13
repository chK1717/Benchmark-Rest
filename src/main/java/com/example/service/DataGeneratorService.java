package com.example.service;

import com.example.Category;
import com.example.Item;
import com.example.repository.CategoryRepository;
import com.example.repository.ItemRepository;
import com.github.javafaker.Faker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class DataGeneratorService {

    private static final Logger logger = LoggerFactory.getLogger(DataGeneratorService.class);

    private final CategoryRepository categoryRepository;
    private final ItemRepository itemRepository;
    private final Faker faker = new Faker(new Locale("fr"));

    public DataGeneratorService(CategoryRepository categoryRepository, ItemRepository itemRepository) {
        this.categoryRepository = categoryRepository;
        this.itemRepository = itemRepository;
    }

    @Transactional
    public void generateData() {
        if (categoryRepository.count() > 0 || itemRepository.count() > 0) {
            logger.info("La base de données contient déjà des données. La génération de données est annulée.");
            return;
        }

        logger.info("Début de la génération des données...");

        // 1. Générer les catégories
        logger.info("Génération de 2000 catégories...");
        List<Category> categories = new ArrayList<>();
        for (int i = 0; i < 2000; i++) {
            Category category = new Category();
            String department = faker.commerce().department().replaceAll("[^a-zA-Z0-9.-]", "").toLowerCase();
            if (department.length() > 25) {
                department = department.substring(0, 25);
            }
            category.setCode(department + "_" + i);
            category.setName(faker.commerce().department());
            categories.add(category);
        }
        categoryRepository.saveAll(categories);
        logger.info("2000 catégories générées avec succès.");

        // 2. Générer les items
        logger.info("Génération de 100 000 items...");
        List<Item> items = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            Item item = new Item();
            item.setSku(faker.code().ean13());
            item.setName(faker.commerce().productName());
            item.setPrice(BigDecimal.valueOf(faker.number().randomDouble(2, 1, 1000)));
            item.setStock(faker.number().numberBetween(0, 1000));
            // Associer à une catégorie aléatoire
            item.setCategory(categories.get(ThreadLocalRandom.current().nextInt(0, categories.size())));
            items.add(item);

            // Sauvegarder par lots pour éviter une consommation de mémoire excessive
            if (items.size() % 1000 == 0) {
                itemRepository.saveAll(items);
                items.clear();
                logger.info("{} items générés...", i + 1);
            }
        }
        // Sauvegarder les items restants
        if (!items.isEmpty()) {
            itemRepository.saveAll(items);
        }
        logger.info("100 000 items générés avec succès.");
        logger.info("Génération de données terminée.");
    }
}