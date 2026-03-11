package br.com.rian.ecommerce.dto.order;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderResponseDTO {

    private Long orderId;

    private BigDecimal productsTotal;

    private BigDecimal deliveryPrice;

    private BigDecimal total;

    private String status;

    private LocalDateTime createdAt;

    private List<OrderItemDTO> items;

}