package com.example.shoppingcart.service;

import com.example.shoppingcart.exception.ItemNotFoundException;
import com.example.shoppingcart.model.AmountDTO;
import com.example.shoppingcart.model.ItemDTO;
import com.example.shoppingcart.model.ShoppingCartDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

import static com.example.shoppingcart.util.CalculationUtility.calculateNewSubtotal;
import static com.example.shoppingcart.util.CalculationUtility.calculateTaxesAmount;

@Service
@Slf4j
public class ShoppingCartService {

    private final ItemService itemService;
    private final BigDecimal taxValue;

    public ShoppingCartService(@Value("${shopping-cart.tax}") String taxValue, ItemService itemService) {
        this.itemService = itemService;
        this.taxValue = new BigDecimal(taxValue);
    }

    public ShoppingCartDTO addItemToShoppingCart(ShoppingCartDTO shoppingCart, String itemName) {
        log.info("Adding new item to shopping cart: {}", itemName);
        try {
            ItemDTO itemDTO = itemService.getItemByName(itemName);
            ShoppingCartDTO updatedShoppingCart = shoppingCart.toBuilder().build();
            addItem(updatedShoppingCart, itemDTO);
            updateAmount(updatedShoppingCart, itemDTO);
            return updatedShoppingCart;
        } catch (ItemNotFoundException e) {
            log.warn(e.getMessage());
            log.warn("Ignoring {} item in the shopping cart", itemName);
        }

        return shoppingCart;
    }

    private void addItem(ShoppingCartDTO shoppingCart, ItemDTO newItem) {
        Integer currentCount = Optional.ofNullable(shoppingCart.getItems().get(newItem)).orElse(0);
        shoppingCart.getItems().put(newItem, currentCount + 1);
    }

    private void updateAmount(ShoppingCartDTO shoppingCartDTO, ItemDTO itemDTO) {
        BigDecimal currentSubTotal = Optional.ofNullable(shoppingCartDTO.getAmountDTO())
                .map(AmountDTO::getSubtotal).orElse(BigDecimal.ZERO);
        BigDecimal newSubtotal = calculateNewSubtotal(currentSubTotal, itemDTO);
        shoppingCartDTO.setAmountDTO(AmountDTO.builder()
                        .subtotal(newSubtotal).taxAmount(calculateTaxesAmount(newSubtotal, taxValue)).build());
    }


}
