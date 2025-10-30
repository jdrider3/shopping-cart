package com.example.shoppingcart.util;

import com.example.shoppingcart.model.ItemDTO;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.RoundingMode;

@UtilityClass
@Slf4j
public class CalculationUtility {

    public static BigDecimal calculateNewSubtotal(BigDecimal currentSubtotal, ItemDTO item) {
        log.info("Adding item price of ${} with {}% category discount", item.getPrice(),
                item.getCategory().getDiscount() * 100);
        BigDecimal itemPrize = toBigDecimal(item.getPrice());
        BigDecimal discountValue = itemPrize.multiply(toBigDecimal(item.getCategory().getDiscount()));
        return currentSubtotal.add(itemPrize.subtract(discountValue)).setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateTaxesAmount(BigDecimal subtotal, BigDecimal tax) {
        log.info("Applying taxes of {}%", tax.multiply(BigDecimal.valueOf(100)));
        return subtotal.multiply(tax).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal toBigDecimal(Float value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP);
    }

}
