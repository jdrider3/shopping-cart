package com.example.shoppingcart.persistence;

import com.example.shoppingcart.persistence.entity.Item;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ItemRepository extends CrudRepository<Item, Long> {

    Optional<Item> findByName(String name);
}
