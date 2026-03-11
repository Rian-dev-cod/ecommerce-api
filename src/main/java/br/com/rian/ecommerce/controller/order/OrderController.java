package br.com.rian.ecommerce.controller.order;

import br.com.rian.ecommerce.dto.order.OrderResponseDTO;
import br.com.rian.ecommerce.model.order.OrderStatus;
import br.com.rian.ecommerce.model.order.ShippingMethod;
import br.com.rian.ecommerce.service.order.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderResponseDTO createOrder(
            @RequestParam ShippingMethod shippingMethod
    ){
        return orderService.createOrder(shippingMethod);
    }

    @GetMapping("/my-orders")
    public List<OrderResponseDTO> myOrders(){
        return orderService.myOrders();
    }

    @PreAuthorize("hasAuthority('VIEW_ORDERS')")
    @GetMapping
    public List<OrderResponseDTO> findAll(){
        return orderService.findAll();
    }

    @PreAuthorize("hasAuthority('UPDATE_ORDER')")
    @PatchMapping("/{id}/status")
    public OrderResponseDTO updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status
    ){
        return orderService.updateStatus(id, status);
    }

    @PatchMapping("/{id}/cancel")
    public void cancel(@PathVariable Long id){
        orderService.cancelOrder(id);
    }

}