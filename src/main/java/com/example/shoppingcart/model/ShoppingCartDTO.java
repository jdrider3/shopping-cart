package com.example.shoppingcart.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Builder(toBuilder = true)
@Data
@AllArgsConstructor
public class ShoppingCartDTO {

    @Builder.Default
    private Map<ItemDTO, Integer> items = new HashMap<>();
    private AmountDTO amountDTO;

    public String printTotalAmount() {

        return amountDTO != null ? String.format("\nSubtotal = $%.2f\nSales tax amount = $%.2f\nTotal = $%.2f",
                this.amountDTO.getSubtotal(), this.amountDTO.getTaxAmount(), this.amountDTO.getTotalCost()) :
                "No items to calculate";
    }

    public String printItems() {
        return this.items.entrySet().stream()
                .map(entrySet -> String.format("Item=%s - quantity=%d", entrySet.getKey().getName(), entrySet.getValue()))
                .collect(Collectors.joining(","));
    }
}
