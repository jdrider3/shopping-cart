package com.example.shoppingcart.mapper;

import com.example.shoppingcart.model.ItemDTO;
import com.example.shoppingcart.persistence.entity.Item;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    ItemDTO toDTO(Item item);

    Item toEntity(ItemDTO itemDTO);
}
