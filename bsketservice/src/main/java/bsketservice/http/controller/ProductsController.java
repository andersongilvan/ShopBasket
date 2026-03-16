package bsketservice.http.controller;


import bsketservice.business.services.ProductService;
import bsketservice.infra.clients.responses.PlatziProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductsController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<PlatziProductResponse>> getAllProducts() {

        var products = productService.findAllProducts();

        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatziProductResponse> getAllProductById(@PathVariable Long id) {

        var product = productService.findById(id);

        return ResponseEntity.ok(product);
    }

}
