package br.com.rian.ecommerce.model.delivery;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "delivery_cities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryCity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;

    private String state;

    private Boolean active;

}