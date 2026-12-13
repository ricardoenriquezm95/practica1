package com.dss.practica1.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.dss.practica1.api.OrderDto;
import com.dss.practica1.api.OrderItemRequest;
import com.dss.practica1.api.OrderRequest;
import com.dss.practica1.model.Product;
import com.dss.practica1.repository.ProductRepo;

@Service
public class OrderService {

    private final ProductRepo productRepo;
    private final ProductService productService;

    public OrderService(ProductRepo productRepo, ProductService productService) {
        this.productRepo = productRepo;
        this.productService = productService;
    }


    @Transactional
    public OrderDto processOrder(OrderRequest request, String username) {
        if (request == null || request.getItems() == null || request.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El carrito está vacío");
        }

        // Agrupa cantidades por producto 
        Map<Long, Integer> cantidades = new LinkedHashMap<>();
        for (OrderItemRequest item : request.getItems()) {
            if (item.getProductId() == null || item.getQuantity() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Línea de pedido no válida");
            }
            cantidades.merge(item.getProductId(), item.getQuantity(), Integer::sum);
        }

        // Validar existencia y stock de TODOS los productos
        Map<Product, Integer> lineas = new LinkedHashMap<>();
        for (Map.Entry<Long, Integer> e : cantidades.entrySet()) {
            Product product = productRepo.findById(e.getKey())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "No existe el producto " + e.getKey()));
            if (product.getStock() < e.getValue()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Stock insuficiente de " + product.getName()
                                + " (quedan " + product.getStock() + ")");
            }
            lineas.put(product, e.getValue());
        }

        //Descontar stock y recalcular stock
        double total = 0;
        int itemCount = 0;
        for (Map.Entry<Product, Integer> linea : lineas.entrySet()) {
            Product product = linea.getKey();
            int cantidad = linea.getValue();
            productService.descontarStock(product, cantidad);
            total += product.getPrice() * cantidad;
            itemCount += cantidad;
        }

        return new OrderDto(username, itemCount, Math.round(total * 100.0) / 100.0);
    }
}
