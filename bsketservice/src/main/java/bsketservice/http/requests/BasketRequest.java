package bsketservice.http.requests;

import java.util.List;

public record BasketRequest(Long clientId, List<ProductRequest> products) {
}
