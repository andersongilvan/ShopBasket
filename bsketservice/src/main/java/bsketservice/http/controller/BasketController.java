package bsketservice.http.controller;


import bsketservice.business.services.BasketService;
import bsketservice.http.requests.BasketRequest;
import bsketservice.http.requests.PaymentRequest;
import bsketservice.infra.entity.Basket;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;


@RequiredArgsConstructor
@RestController
@RequestMapping("/basket")
public class BasketController {

    private final BasketService basketService;

    @PostMapping
    public ResponseEntity<Basket> createBasket(@RequestBody BasketRequest request) {

        Basket basket = basketService.createBasket(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(basket);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Basket> getBasketById(@PathVariable String id) {

        Basket basketById = basketService.findBasketById(id);

        return ResponseEntity.ok(basketById);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Basket> updateBasket(
            @PathVariable String id, @RequestBody BasketRequest request) {

        Basket basketById = basketService.updateBasket(id, request);

        return ResponseEntity.ok(basketById);
    }

    @PutMapping("/{id}/payment")
    public ResponseEntity<Basket> payBasket(@PathVariable String id, @RequestBody PaymentRequest paymentRequest) {

        Basket basket = basketService.payBasket(id, paymentRequest);

        return ResponseEntity.ok(basket);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBasket(@PathVariable String id) {

        basketService.deleteBasket(id);

        return ResponseEntity.noContent().build();

    }


}
