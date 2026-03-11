package br.com.rian.ecommerce.service.cart;

import br.com.rian.ecommerce.dto.cart.AddCartItemDTO;
import br.com.rian.ecommerce.dto.cart.CartItemDTO;
import br.com.rian.ecommerce.dto.cart.CartResponseDTO;
import br.com.rian.ecommerce.model.cart.Cart;
import br.com.rian.ecommerce.model.cart.CartItem;
import br.com.rian.ecommerce.model.customer.Customer;
import br.com.rian.ecommerce.model.product.Product;
import br.com.rian.ecommerce.repository.CartItemRepository;
import br.com.rian.ecommerce.repository.CartRepository;
import br.com.rian.ecommerce.repository.CustomerRepository;
import br.com.rian.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public CartResponseDTO addItem(Long customerId, AddCartItemDTO request){

        Customer customer = getCustomer(customerId);

        Cart cart = getOrCreateCart(customer);

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        if(product.getStock() < request.getQuantity()){
            throw new RuntimeException("Estoque insuficiente");
        }

        Optional<CartItem> existingItem =
                cartItemRepository.findByCartAndProduct(cart, product);

        if(existingItem.isPresent()){

            CartItem item = existingItem.get();

            item.setQuantity(item.getQuantity() + request.getQuantity());

            cartItemRepository.save(item);

        } else {

            CartItem item = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(request.getQuantity())
                    .price(product.getPrice())
                    .build();

            cartItemRepository.save(item);
        }

        return buildCartResponse(cart);
    }

    public CartResponseDTO getCart(Long customerId){

        Customer customer = getCustomer(customerId);

        Cart cart = cartRepository
                .findByCustomerAndActiveTrue(customer)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));

        return buildCartResponse(cart);
    }

    public void removeItem(Long customerId, Long itemId){

        Customer customer = getCustomer(customerId);

        Cart cart = cartRepository
                .findByCustomerAndActiveTrue(customer)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));

        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item não encontrado"));

        if(!item.getCart().getId().equals(cart.getId())){
            throw new RuntimeException("Item não pertence ao seu carrinho");
        }

        cartItemRepository.delete(item);
    }

    private Customer getCustomer(Long customerId){

        return customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    private Cart getOrCreateCart(Customer customer){

        return cartRepository
                .findByCustomerAndActiveTrue(customer)
                .orElseGet(() -> createCart(customer));
    }

    private Cart createCart(Customer customer){

        Cart cart = Cart.builder()
                .customer(customer)
                .active(true)
                .build();

        return cartRepository.save(cart);
    }

    private CartResponseDTO buildCartResponse(Cart cart){

        List<CartItem> items = cartItemRepository.findByCart(cart);

        List<CartItemDTO> dtoItems = items.stream().map(item -> {

            BigDecimal subtotal = item.getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            return CartItemDTO.builder()
                    .productId(item.getProduct().getId())
                    .productName(item.getProduct().getName())
                    .quantity(item.getQuantity())
                    .price(item.getPrice())
                    .subtotal(subtotal)
                    .build();

        }).toList();

        BigDecimal total = dtoItems.stream()
                .map(CartItemDTO::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CartResponseDTO.builder()
                .cartId(cart.getId())
                .items(dtoItems)
                .total(total)
                .build();
    }
}