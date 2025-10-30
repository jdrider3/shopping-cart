package com.example.shoppingcart;

import com.example.shoppingcart.model.ShoppingCartDTO;
import com.example.shoppingcart.service.ShoppingCartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class ShoppingCartApplication implements CommandLineRunner {

    @Autowired
    ShoppingCartService shoppingCartService;

	public static void main(String[] args) {
		SpringApplication.run(ShoppingCartApplication.class, args);
	}

    @Override
    public void run(String... args) {
        ShoppingCartDTO shoppingCartDTO = ShoppingCartDTO.builder().build();

        var shoppingCartWith1Item = addItem("Iphone14", shoppingCartDTO);
        var shoppingCartWith2Item = addItem("Pant", shoppingCartWith1Item);
        var shoppingCartWith3Item = addItem("Jacket", shoppingCartWith2Item);
        var shoppingCartWith4Item = addItem("Mechanic Keyboard", shoppingCartWith3Item);
        var shoppingCartWithInvalidItem = addItem("invalid", shoppingCartWith4Item);
        var shoppingCartWith5Item = addItem("Iphone14", shoppingCartWithInvalidItem);

        log.info("Final list of items: {}", shoppingCartWith5Item.printItems());

        System.exit(0);
    }

    private ShoppingCartDTO addItem(String name, ShoppingCartDTO shoppingCart) {
        ShoppingCartDTO updatedShoppingCart = shoppingCartService.addItemToShoppingCart(shoppingCart, name);
        log.info(updatedShoppingCart.printTotalAmount());
        return updatedShoppingCart;
    }

}
