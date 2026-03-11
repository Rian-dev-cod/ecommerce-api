package br.com.rian.ecommerce.repository;

import br.com.rian.ecommerce.model.delivery.DeliveryConfig;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryConfigRepository extends JpaRepository<DeliveryConfig, Long> {
}