package bsketservice.http.requests;

import lombok.Builder;

@Builder
public record ProductRequest(Long id, Integer quantity) {
}
