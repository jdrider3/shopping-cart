package com.example.shoppingcart.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class AmountDTO {

    private Float subtotal;
    private Float taxAmount;
    private Float totalCost;

    Float getTotalCost() {
        return subtotal + taxAmount;
    }
}
