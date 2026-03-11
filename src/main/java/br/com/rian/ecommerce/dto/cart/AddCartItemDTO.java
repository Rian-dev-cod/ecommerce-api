package br.com.rian.ecommerce.dto.cart;

import lombok.Data;

@Data
public class AddCartItemDTO {

    private Long productId;

    private Integer quantity;

}