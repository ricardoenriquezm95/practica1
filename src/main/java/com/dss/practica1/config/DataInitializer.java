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
            	productRepo.save(new Product(null, "Aceite de oliva 1L", 9.95,
            	        "https://upload.wikimedia.org/wikipedia/commons/thumb/1/13/Bottle_of_olive_oil.jpg/500px-Bottle_of_olive_oil.jpg",
            	        "Aceite de oliva virgen extra.", 20));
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

