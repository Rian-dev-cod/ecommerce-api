package br.com.rian.ecommerce.controller.checkout;

import br.com.rian.ecommerce.dto.checkout.CheckoutResponseDTO;
import br.com.rian.ecommerce.service.checkout.CheckoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkout")
@RequiredArgsConstructor
public class CheckoutController {

    private final CheckoutService checkoutService;

    @PostMapping
    public CheckoutResponseDTO startCheckout() {
        return checkoutService.startCheckout();
    }
}