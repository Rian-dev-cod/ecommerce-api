package br.com.rian.ecommerce.service.checkout;

import br.com.rian.ecommerce.dto.checkout.CheckoutResponseDTO;
import br.com.rian.ecommerce.model.cart.Cart;
import br.com.rian.ecommerce.model.cart.CartItem;
import br.com.rian.ecommerce.model.customer.Customer;
import br.com.rian.ecommerce.model.delivery.DeliveryCity;
import br.com.rian.ecommerce.model.delivery.DeliveryConfig;
import br.com.rian.ecommerce.repository.CartRepository;
import br.com.rian.ecommerce.repository.CustomerRepository;
import br.com.rian.ecommerce.repository.DeliveryCityRepository;
import br.com.rian.ecommerce.repository.DeliveryConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CheckoutService {

    private final CartRepository cartRepository;
    private final CustomerRepository customerRepository;
    private final DeliveryConfigRepository deliveryConfigRepository;
    private final DeliveryCityRepository deliveryCityRepository;

    private Customer getAuthenticatedCustomer() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return customerRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public CheckoutResponseDTO startCheckout() {

        Customer customer = getAuthenticatedCustomer();

        Cart cart = cartRepository
                .findByCustomerAndActiveTrue(customer)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));

        BigDecimal productsTotal = cart.getItems()
                .stream()
                .map(this::calculateItemTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        DeliveryConfig config = deliveryConfigRepository
                .findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Configuração de entrega não encontrada"));

        String[] addressParts = customer.getAddress().split(",");

        String cityName = addressParts[4];
        String stateName = addressParts[5];

        DeliveryCity city = deliveryCityRepository
                .findByCityAndStateAndActiveTrue(cityName, stateName)
                .orElse(null);

        boolean deliveryAvailable =
                config.getDeliveryEnabled() && city != null;

        return CheckoutResponseDTO
                .builder()
                .cartId(cart.getId())
                .productsTotal(productsTotal)
                .deliveryEnabled(deliveryAvailable)
                .pickupEnabled(config.getPickupEnabled())
                .deliveryPrice(config.getFixedDeliveryPrice())
                .build();
    }

    private BigDecimal calculateItemTotal(CartItem item) {

        return item.getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()));
    }
}