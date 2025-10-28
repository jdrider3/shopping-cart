package com.example.shoppingcart.util;

import com.example.shoppingcart.model.ItemDTO;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

@UtilityClass
@Slf4j
public class CalculationUtility {

    public static Float calculateNewSubtotal(Float currentSubtotal, ItemDTO item) {
        log.info("Adding item price of ${} with {}% category discount", item.getPrice(),
                item.getCategory().getDiscount() * 100);
        Float discountValue = item.getPrice() * item.getCategory().getDiscount();
        return currentSubtotal + (item.getPrice() - discountValue);
    }

    public static Float calculateTaxesAmount(Float subtotal, Float tax) {
        log.info("Applying taxes of {}%", tax * 100);
        return subtotal * tax;
    }

}
