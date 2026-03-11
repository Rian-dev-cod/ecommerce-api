package br.com.rian.ecommerce.dto.customer;

import lombok.Data;

@Data
public class AddressDTO {

    private String street;

    private String number;

    private String complement;

    private String district;

    private String city;

    private String state;

    private String zipCode;

    private String country;

}