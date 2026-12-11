package com.dss.practica1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dss.practica1.model.Store;

public interface StoreRepo extends JpaRepository<Store, Long> {
}	