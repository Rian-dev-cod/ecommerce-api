package br.com.rian.ecommerce.dto.customer;

import lombok.Data;

@Data
public class PhoneDTO {

    private String countryCode;
    private String areaCode;
    private String number;

}