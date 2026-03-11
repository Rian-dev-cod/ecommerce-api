package br.com.rian.ecommerce.dto.product;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {

    private Long id;

    private String code;

    private String name;

    private String description;

    private BigDecimal price;

    private BigDecimal promotionalPrice;

    private Boolean promotion;

    private Boolean featured;

    private Integer stock;

    private Long categoryId;

    private String categoryName;

    private List<String> images;

}