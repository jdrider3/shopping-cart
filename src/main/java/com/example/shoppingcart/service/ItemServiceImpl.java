package com.example.shoppingcart.service;

import com.example.shoppingcart.exception.ItemNotFoundException;
import com.example.shoppingcart.mapper.ItemMapper;
import com.example.shoppingcart.model.ItemDTO;
import com.example.shoppingcart.persistence.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Override
    public ItemDTO getItemByName(String name) {
        return itemRepository.findByName(name)
                .map(itemMapper::toDTO)
                .orElseThrow(() -> new ItemNotFoundException(String.format("Item '%s' not found", name)));
    }
}
