package Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {

    private String name;
    private Double price;
    private Integer quantity;
    private Integer warehouseId;
    private Integer shopId;


}
