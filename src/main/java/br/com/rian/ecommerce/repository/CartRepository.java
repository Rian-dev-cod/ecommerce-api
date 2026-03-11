package br.com.rian.ecommerce.repository;

import br.com.rian.ecommerce.model.cart.Cart;
import br.com.rian.ecommerce.model.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByCustomerAndActiveTrue(Customer customer);

    Optional<Cart> findByCustomer(Customer customer);

    List<Cart> findAllByCustomer(Customer customer);

    boolean existsByCustomerAndActiveTrue(Customer customer);

}