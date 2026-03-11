package br.com.rian.ecommerce.service.order;

import br.com.rian.ecommerce.dto.order.OrderItemDTO;
import br.com.rian.ecommerce.dto.order.OrderResponseDTO;
import br.com.rian.ecommerce.model.cart.Cart;
import br.com.rian.ecommerce.model.cart.CartItem;
import br.com.rian.ecommerce.model.customer.Customer;
import br.com.rian.ecommerce.model.delivery.DeliveryConfig;
import br.com.rian.ecommerce.model.order.*;
import br.com.rian.ecommerce.model.product.Product;
import br.com.rian.ecommerce.repository.*;
import br.com.rian.ecommerce.service.customer.AuthenticatedCustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;
    private final DeliveryConfigRepository deliveryConfigRepository;
    private final ProductRepository productRepository;
    private final AuthenticatedCustomerService authenticatedCustomerService;

    public OrderResponseDTO createOrder(ShippingMethod shippingMethod){

        Customer customer = authenticatedCustomerService.getCustomer();

        Cart cart = cartRepository
                .findByCustomerAndActiveTrue(customer)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));

        List<CartItem> cartItems = cartItemRepository.findByCart(cart);

        if(cartItems.isEmpty()){
            throw new RuntimeException("Carrinho está vazio");
        }

        BigDecimal productsTotal = cartItems.stream()
                .map(item -> item.getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        DeliveryConfig config = deliveryConfigRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Configuração de entrega não encontrada"));

        BigDecimal deliveryPrice =
                shippingMethod == ShippingMethod.DELIVERY
                        ? config.getFixedDeliveryPrice()
                        : BigDecimal.ZERO;

        BigDecimal total = productsTotal.add(deliveryPrice);

        Order order = Order.builder()
                .customer(customer)
                .shippingAddress(customer.getAddress())
                .productsTotal(productsTotal)
                .deliveryPrice(deliveryPrice)
                .total(total)
                .shippingMethod(shippingMethod)
                .status(OrderStatus.CREATED)
                .build();

        order = orderRepository.save(order);

        Order finalOrder = order;

        List<OrderItem> orderItems = cartItems.stream().map(item -> {

            Product product = item.getProduct();

            product.setStock(product.getStock() - item.getQuantity());
            productRepository.save(product);

            BigDecimal subtotal = item.getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            return OrderItem.builder()
                    .order(finalOrder)
                    .product(product)
                    .price(item.getPrice())
                    .quantity(item.getQuantity())
                    .subtotal(subtotal)
                    .build();

        }).toList();

        order.setItems(orderItems);

        cartItemRepository.deleteAll(cartItems);

        cart.setActive(false);
        cartRepository.save(cart);

        return buildResponse(order);
    }

    public List<OrderResponseDTO> myOrders(){

        Customer customer = authenticatedCustomerService.getCustomer();

        return orderRepository.findByCustomer(customer)
                .stream()
                .map(this::buildResponse)
                .toList();
    }

    public List<OrderResponseDTO> findAll(){

        return orderRepository.findAll()
                .stream()
                .map(this::buildResponse)
                .toList();
    }

    public OrderResponseDTO updateStatus(Long id, OrderStatus status){

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        order.setStatus(status);

        orderRepository.save(order);

        return buildResponse(order);
    }

    public void cancelOrder(Long id){

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        order.setStatus(OrderStatus.CANCELLED);

        orderRepository.save(order);
    }

    private OrderResponseDTO buildResponse(Order order){

        List<OrderItemDTO> items = order.getItems()
                .stream()
                .map(item -> OrderItemDTO.builder()
                        .productId(item.getProduct().getId())
                        .productName(item.getProduct().getName())
                        .price(item.getPrice())
                        .quantity(item.getQuantity())
                        .subtotal(item.getSubtotal())
                        .build())
                .toList();

        return OrderResponseDTO.builder()
                .orderId(order.getId())
                .productsTotal(order.getProductsTotal())
                .deliveryPrice(order.getDeliveryPrice())
                .total(order.getTotal())
                .status(order.getStatus().name())
                .createdAt(order.getCreatedAt())
                .items(items)
                .build();
    }

}