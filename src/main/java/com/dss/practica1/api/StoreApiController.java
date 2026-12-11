package com.dss.practica1.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dss.practica1.model.Store;
import com.dss.practica1.repository.StoreRepo;

@RestController
@RequestMapping("/api/stores")
public class StoreApiController {

    private final StoreRepo storeRepo;

    public StoreApiController(StoreRepo storeRepo) {
        this.storeRepo = storeRepo;
    }

    @GetMapping
    public List<Store> getStores() {
        return storeRepo.findAll();
    }
}
