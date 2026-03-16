package bsketservice.business.services;

import bsketservice.http.requests.BasketRequest;
import bsketservice.http.requests.PaymentRequest;
import bsketservice.infra.clients.responses.PlatziProductResponse;
import bsketservice.infra.entity.Basket;
import bsketservice.infra.entity.Product;
import bsketservice.infra.enums.Status;
import bsketservice.infra.exceptions.BusinessException;
import bsketservice.infra.repository.BasketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class BasketService {

    private final BasketRepository basketRepository;

    private final ProductService productService;

    public Basket createBasket(BasketRequest basketRequest) {

        basketRepository.findByClientAndStatus(basketRequest.clientId(), Status.OPEN)
                .ifPresent(basket -> {
                    throw new BusinessException("There is already open basket for this client", 409);
                });


        List<Product> productsList = this.getProducts(basketRequest);

        Basket basket = Basket
                .builder()
                .client(basketRequest.clientId())
                .status(Status.OPEN)
                .products(productsList)
                .build();

        basket.calculateTotalPrice();

        return basketRepository.save(basket);

    }

    public Basket findBasketById(String id) {
        return basketRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Basket not found.", 404));
    }

    public Basket updateBasket(String id, BasketRequest request) {

        Basket basketById = this.findBasketById(id);

        List<Product> productsList = this.getProducts(request);

        basketById.setProducts(productsList);

        return basketRepository.save(basketById);

    }

    public Basket payBasket(String id, PaymentRequest paymentRequest) {

        Basket basket = this.findBasketById(id);

        basket.setStatus(Status.SOLD);
        basket.setPayment(paymentRequest.paymentMethod());

        return basketRepository.save(basket);

    }

    public void deleteBasket(String id) {

        this.findBasketById(id);

        basketRepository.deleteById(id);

    }

    private List<Product> getProducts(BasketRequest request) {
        return request.products()
                .stream().map((productRequest) -> {
                    PlatziProductResponse platziProductResponse = productService.findById(productRequest.id());

                    return Product
                            .builder()
                            .id(platziProductResponse.id())
                            .title(platziProductResponse.title())
                            .price(platziProductResponse.price())
                            .quantity(productRequest.quantity())
                            .build();
                }).toList();

    }
}
