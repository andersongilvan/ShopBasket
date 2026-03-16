package bsketservice.infra.repository;

import bsketservice.infra.entity.Basket;
import bsketservice.infra.enums.Status;
import org.apache.commons.text.translate.NumericEntityUnescaper;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface BasketRepository extends MongoRepository<Basket, String> {
    Optional<Basket>findByClientAndStatus(Long client, Status status);
}
