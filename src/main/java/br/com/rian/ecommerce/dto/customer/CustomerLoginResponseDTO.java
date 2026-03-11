package br.com.rian.ecommerce.dto.customer;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerLoginResponseDTO {

    private Long customerId;

    private String username;

    private String email;

    private String token;

    private String type = "Bearer";

}