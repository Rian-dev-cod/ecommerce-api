package br.com.rian.ecommerce.dto.customer;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CustomerRequestDTO {

    private String username;

    private String fullName;

    private String cpf;

    private String email;

    private String password;

    private LocalDate birthDate;

    private PhoneDTO phone;

    private AddressDTO address;

}