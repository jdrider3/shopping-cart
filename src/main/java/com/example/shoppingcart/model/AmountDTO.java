package com.example.shoppingcart.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class AmountDTO {

    private BigDecimal subtotal;
    private BigDecimal taxAmount;
    private BigDecimal totalCost;

    public BigDecimal getTotalCost() {
        return subtotal.add(taxAmount);
    }
}
