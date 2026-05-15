package entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "product")
@Getter
@Setter
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private Double price;
    private Integer quantity;


    @ManyToOne
    @JoinColumn(name = "warehouseEntity_id")
    private WarehouseEntity warehouse;


    @ManyToOne
    @JoinColumn(name = "shopEntity_id")
    private ShopEntity shop;



}
