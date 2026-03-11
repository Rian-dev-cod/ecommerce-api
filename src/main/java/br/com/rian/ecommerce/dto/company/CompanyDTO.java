package br.com.rian.ecommerce.dto.company;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyDTO {

    private Long id;

    private String name;

    private String cnpj;

    private String email;

    private String phone;

    private String address;

    private String city;

    private String state;

    private String zipcode;

    private String logoUrl;

}