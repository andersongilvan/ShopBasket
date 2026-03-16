package bsketservice.business.services;


import bsketservice.infra.clients.PlatziStoreClient;
import bsketservice.infra.clients.responses.PlatziProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductService {

    private final PlatziStoreClient platziStoreClient;

    @Cacheable(value = "products")
    public List<PlatziProductResponse> findAllProducts() {
        return platziStoreClient.getAllProducts();
    }

   // @Cacheable(value = "products", key = "#productId")
    public PlatziProductResponse findById(Long productId) {
        return platziStoreClient.getProductById(productId);
    }

}
