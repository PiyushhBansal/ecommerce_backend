package org.example.dto;

import lombok.Data;

@Data // Instruction: "Lombok, please handle the getters/setters"
public class AddToCartRequest {
    private String userId;
    private String productId;
    private Integer quantity;
}