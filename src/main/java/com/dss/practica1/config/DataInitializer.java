package com.dss.practica1.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.dss.practica1.model.Product;
import com.dss.practica1.model.Store;
import com.dss.practica1.repository.ProductRepo;
import com.dss.practica1.repository.StoreRepo;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(ProductRepo productRepo, StoreRepo storeRepo) {
        return args -> {
            if (productRepo.count() == 0) {
                productRepo.save(new Product(null, "Aceite de oliva 1 L", 9.95,
                        "https://placehold.co/300x300/png?text=Aceite"));
                productRepo.save(new Product(null, "Cafe molido 250 g", 3.40,
                        "https://placehold.co/300x300/png?text=Cafe"));
                productRepo.save(new Product(null, "Pan de pueblo 800 g", 2.80,
                        "https://placehold.co/300x300/png?text=Pan"));
                productRepo.save(new Product(null, "Queso Pera 400 g", 8.75,
                        "https://placehold.co/300x300/png?text=Queso"));
                productRepo.save(new Product(null, "Miel 500 g", 6.20,
                        "https://placehold.co/300x300/png?text=Miel"));
            }
            if (storeRepo.count() == 0) {
                storeRepo.save(new Store(null, "DSSShop Centro",
                        "Puerta Real, Granada", 37.1730, -3.5990));
                storeRepo.save(new Store(null, "DSSShop Campus Aynadamar",
                        "ETSIIT, C/ Periodista Daniel Saucedo Aranda, Granada",
                        37.1970, -3.6243));
                storeRepo.save(new Store(null, "DSSShop Almacén Sur",
                        "Armilla, Granada", 37.1440, -3.6130));
            }
        };
    }
}

