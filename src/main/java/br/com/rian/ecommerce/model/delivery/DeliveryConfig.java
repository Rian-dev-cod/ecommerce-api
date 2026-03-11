package br.com.rian.ecommerce.model.delivery;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "delivery_config")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Boolean deliveryEnabled;

    private Boolean pickupEnabled;

    private BigDecimal fixedDeliveryPrice;

}