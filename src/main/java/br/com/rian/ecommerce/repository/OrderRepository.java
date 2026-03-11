package br.com.rian.ecommerce.repository;

import br.com.rian.ecommerce.model.customer.Customer;
import br.com.rian.ecommerce.model.order.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomer(Customer customer);

}