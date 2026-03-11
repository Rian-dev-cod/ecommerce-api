package br.com.rian.ecommerce.repository;

import br.com.rian.ecommerce.model.delivery.DeliveryCity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DeliveryCityRepository extends JpaRepository<DeliveryCity, Long> {

    Optional<DeliveryCity> findByCityAndStateAndActiveTrue(String city, String state);

}