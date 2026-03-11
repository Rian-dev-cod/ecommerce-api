package br.com.rian.ecommerce.repository;

import br.com.rian.ecommerce.model.cart.Cart;
import br.com.rian.ecommerce.model.cart.CartItem;
import br.com.rian.ecommerce.model.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByCart(Cart cart);

    Optional<CartItem> findByCartAndProduct(Cart cart, Product product);

}