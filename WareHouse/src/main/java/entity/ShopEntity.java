package entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "shop")
@Getter
@Setter
public class ShopEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;


    @OneToMany(mappedBy = "shopEntity")
    private List<ProductEntity> products;

    @ManyToMany
    @JoinTable(
            name = "shop_warehouses",
            joinColumns = @JoinColumn(name = "shopEntity_id"),
            inverseJoinColumns = @JoinColumn(name = "warehouseEntity_id")
    )
    private List<WarehouseEntity> warehouses;

}
