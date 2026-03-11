package br.com.rian.ecommerce.repository;

import br.com.rian.ecommerce.model.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByEmail(String email);

    Optional<Customer> findByUsername(String username);


    Optional<Customer> findByEmailOrUsername(String email, String username);

    Optional<Customer> findByCpf(String cpf);

}