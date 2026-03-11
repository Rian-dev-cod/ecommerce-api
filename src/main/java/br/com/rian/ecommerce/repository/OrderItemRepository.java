package br.com.rian.ecommerce.repository;

import br.com.rian.ecommerce.model.order.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}