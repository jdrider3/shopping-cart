package com.example.shoppingcart.service;

import com.example.shoppingcart.model.AmountDTO;
import com.example.shoppingcart.model.CategoryDTO;
import com.example.shoppingcart.model.ItemDTO;
import com.example.shoppingcart.model.ShoppingCartDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ShoppingCartServiceTest {

    static final String TAX = "0.09";
    public static final String ITEM_NAME = "item-1";

    ShoppingCartService shoppingCartService;

    @Mock
    ItemService itemServiceMock;

    @BeforeEach
    void setup() {
        shoppingCartService = new ShoppingCartService(TAX, itemServiceMock);
    }

    @Test
    void givenEmptyShoppingCard_whenAddingItem_thenUpdateAmount() {
        ShoppingCartDTO emptyShoppingCartDTO = ShoppingCartDTO.builder().build();
        ItemDTO item = createBaseItem();
        when(itemServiceMock.getItemByName(ITEM_NAME)).thenReturn(item);

        ShoppingCartDTO result = shoppingCartService.addItemToShoppingCart(emptyShoppingCartDTO, ITEM_NAME);

        assertThat(result.getItems()).hasSize(1);
        assertThat(result.getItems().entrySet())
                .filteredOn(itemsMap -> itemsMap.getKey().equals(item) && itemsMap.getValue() == 1)
                .hasSize(1);

        assertThat(result.getAmountDTO().getSubtotal()).isEqualTo(new BigDecimal("484.99"));
        assertThat(result.getAmountDTO().getTaxAmount()).isEqualTo(new BigDecimal("43.65"));
        assertThat(result.getAmountDTO().getTotalCost()).isEqualTo(new BigDecimal("528.64"));
    }

    @Test
    void givenShoppingCardWithItems_whenAddingSameItem_thenUpdateAmount() {
        ItemDTO baseItem = createBaseItem();
        ShoppingCartDTO shoppingCartDTO = createShoppingCartWithItem(baseItem);

        when(itemServiceMock.getItemByName(ITEM_NAME)).thenReturn(baseItem);

        ShoppingCartDTO result = shoppingCartService.addItemToShoppingCart(shoppingCartDTO, ITEM_NAME);

        assertThat(result.getItems()).hasSize(1);
        assertThat(result.getItems().entrySet())
                .filteredOn(items -> items.getKey().equals(baseItem) && items.getValue() == 2)
                .hasSize(1);

        assertThat(result.getAmountDTO().getSubtotal()).isEqualTo(new BigDecimal("969.98"));
        assertThat(result.getAmountDTO().getTaxAmount()).isEqualTo(new BigDecimal("87.30"));
        assertThat(result.getAmountDTO().getTotalCost()).isEqualTo(new BigDecimal("1057.28"));
    }

    @Test
    void givenShoppingWithItems_whenAddingNewItem_thenUpdateAmountAndItems() {
        String newItemName = "item2";
        ItemDTO baseItem = createBaseItem();
        ShoppingCartDTO shoppingCartDTO = createShoppingCartWithItem(baseItem);

        ItemDTO newItem = ItemDTO.builder().name(newItemName).price(Float.parseFloat("20.00"))
               .category(CategoryDTO.builder().discount(Float.parseFloat("0.10")).build())
               .build();

        when(itemServiceMock.getItemByName(newItemName)).thenReturn(newItem);

        ShoppingCartDTO result = shoppingCartService.addItemToShoppingCart(shoppingCartDTO, newItemName);

        assertThat(result.getItems().keySet()).hasSize(2);
        assertThat(result.getItems().keySet()).containsOnly(baseItem, newItem);
        assertThat(result.getItems().get(baseItem)).isEqualTo(1);
        assertThat(result.getItems().get(newItem)).isEqualTo(1);

        assertThat(result.getAmountDTO().getSubtotal()).isEqualTo(new BigDecimal("502.99"));
        assertThat(result.getAmountDTO().getTaxAmount()).isEqualTo(new BigDecimal("45.27"));
        assertThat(result.getAmountDTO().getTotalCost()).isEqualTo(new BigDecimal("548.26"));
    }

    private ItemDTO createBaseItem() {
        return ItemDTO.builder().name(ITEM_NAME).price(Float.parseFloat("499.99"))
                .category(CategoryDTO.builder().discount(Float.parseFloat("0.03")).build())
                .build();
    }

    private ShoppingCartDTO createShoppingCartWithItem(ItemDTO itemDTO) {
        ItemDTO item = createBaseItem();
        Map<ItemDTO, Integer> itemsMap = new HashMap<>();
        itemsMap.put(item, 1);

        return ShoppingCartDTO.builder()
                .items(itemsMap)
                .amountDTO(AmountDTO.builder()
                        .subtotal(new BigDecimal("484.99"))
                        .taxAmount(new BigDecimal("43.65"))
                        .build()).build();
    }



}