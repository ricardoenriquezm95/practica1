package com.dss.practica1.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.dss.practica1.api.OrderDto;
import com.dss.practica1.api.OrderItemRequest;
import com.dss.practica1.api.OrderRequest;
import com.dss.practica1.model.Product;
import com.dss.practica1.repository.ProductRepo;

@Service
public class OrderService {

    private final ProductRepo productRepo;

    public OrderService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public OrderDto processOrder(OrderRequest request, String username) {
        if (request == null || request.getItems() == null || request.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El carrito está vacío");
        }

        double total = 0;
        int itemCount = 0;

        for (OrderItemRequest item : request.getItems()) {
            if (item.getProductId() == null || item.getQuantity() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Línea de pedido no válida");
            }
            Product product = productRepo.findById(item.getProductId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "No existe el producto " + item.getProductId()));
            total += product.getPrice() * item.getQuantity();
            itemCount += item.getQuantity();
        }

        return new OrderDto(username, itemCount, Math.round(total * 100.0) / 100.0);
    }
}
