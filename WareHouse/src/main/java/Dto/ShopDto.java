package Dto;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ShopDto {

    private String name;
    private List<Integer> warehouseIds;

}
