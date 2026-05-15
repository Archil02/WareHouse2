package entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "wareHouse")
@Getter
@Setter
public class WarehouseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @ManyToMany(mappedBy = "warehouses")
    private List<ShopEntity> shops;

    @OneToMany(mappedBy = "warehouse")
    private List<ProductEntity> products;

}
