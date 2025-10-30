package com.example.shoppingcart.service;

import com.example.shoppingcart.exception.ItemNotFoundException;
import com.example.shoppingcart.mapper.ItemMapper;
import com.example.shoppingcart.model.ItemDTO;
import com.example.shoppingcart.persistence.ItemRepository;
import com.example.shoppingcart.persistence.entity.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ItemServiceImplTest {

    public static final String ITEM_NAME = "name";

    ItemServiceImpl itemService;

    @Mock
    ItemRepository itemRepository;

    ItemMapper mapper = Mappers.getMapper(ItemMapper.class);

    @BeforeEach
    void setup() {
        itemService = new ItemServiceImpl(itemRepository, mapper);
    }

    @Test
    void givenValidName_whenGettingItem_thenReturnValidItem() {
        Item dbItem = Item.builder().name(ITEM_NAME).price(Float.parseFloat("10.99")).build();
        when(itemRepository.findByName(ITEM_NAME)).thenReturn(Optional.of(dbItem));

        ItemDTO result = itemService.getItemByName(ITEM_NAME);

        assertThat(result.getName()).isEqualTo(dbItem.getName());
        assertThat(result.getPrice()).isEqualTo(dbItem.getPrice());
    }

    @Test
    void givenInvalidName_whenGettingItem_thenThrowException() {
        when(itemRepository.findByName(ITEM_NAME)).thenReturn(Optional.empty());

        ItemNotFoundException ex = assertThrows(ItemNotFoundException.class, () -> itemService.getItemByName(ITEM_NAME));

        assertThat(ex).hasMessage("Item 'name' not found");
    }

}