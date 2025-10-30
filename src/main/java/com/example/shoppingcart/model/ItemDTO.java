package com.example.shoppingcart.model;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ItemDTO {

    @EqualsAndHashCode.Include
    private String name;
    private Float price;
    private CategoryDTO category;
}
