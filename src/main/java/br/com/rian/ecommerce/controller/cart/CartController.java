package br.com.rian.ecommerce.controller.cart;

import br.com.rian.ecommerce.dto.cart.AddCartItemDTO;
import br.com.rian.ecommerce.dto.cart.CartResponseDTO;
import br.com.rian.ecommerce.model.customer.Customer;
import br.com.rian.ecommerce.service.cart.CartService;
import br.com.rian.ecommerce.service.customer.AuthenticatedCustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final AuthenticatedCustomerService authenticatedCustomerService;

    @PostMapping("/items")
    public CartResponseDTO addItem(@RequestBody AddCartItemDTO request) {

        Customer customer = authenticatedCustomerService.getCustomer();

        return cartService.addItem(customer.getId(), request);
    }

    @GetMapping
    public CartResponseDTO getCart() {

        Customer customer = authenticatedCustomerService.getCustomer();

        return cartService.getCart(customer.getId());
    }

    @DeleteMapping("/items/{itemId}")
    public void removeItem(@PathVariable Long itemId) {

        Customer customer = authenticatedCustomerService.getCustomer();

        cartService.removeItem(customer.getId(), itemId);
    }
}