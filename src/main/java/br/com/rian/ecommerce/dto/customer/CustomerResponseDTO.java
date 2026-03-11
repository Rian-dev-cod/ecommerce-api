package br.com.rian.ecommerce.dto.customer;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class CustomerResponseDTO {

    private Long id;

    private String username;

    private String fullName;

    private String cpf;

    private String email;

    private LocalDate birthDate;

    private PhoneDTO phone;

    private AddressDTO address;

    private Boolean active;

    private LocalDateTime createdAt;

}