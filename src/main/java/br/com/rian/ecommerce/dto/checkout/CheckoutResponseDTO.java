package br.com.rian.ecommerce.dto.checkout;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckoutResponseDTO {

    private Long cartId;

    private BigDecimal productsTotal;

    private Boolean deliveryEnabled;

    private Boolean pickupEnabled;

    private BigDecimal deliveryPrice;

}