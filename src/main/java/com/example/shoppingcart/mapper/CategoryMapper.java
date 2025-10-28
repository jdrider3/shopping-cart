package com.example.shoppingcart.mapper;

import com.example.shoppingcart.model.CategoryDTO;
import com.example.shoppingcart.model.ItemDTO;
import com.example.shoppingcart.persistence.entity.Category;
import com.example.shoppingcart.persistence.entity.Item;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryDTO toDTO(Category item);

    Category toEntity(CategoryDTO itemDTO);
}
