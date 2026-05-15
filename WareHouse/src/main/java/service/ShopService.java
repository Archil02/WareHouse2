package service;


import Dto.ShopDto;
import entity.ShopEntity;
import entity.WarehouseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import repository.ShopRepository;
import repository.WarehouseRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShopService {
    private final ShopRepository shopRepository;
    private final WarehouseRepository wareHouseRepository;


    public ShopEntity createShop(ShopDto dto) {

        List<WarehouseEntity> warehouses = new ArrayList<>();

        for (Integer id : dto.getWarehouseIds()) {
            WarehouseEntity warehouse = wareHouseRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));

            warehouses.add(warehouse);
        }

        ShopEntity shop = new ShopEntity();
        shop.setName(dto.getName());
        shop.setWarehouses(warehouses);


        return shopRepository.save(shop);
    }
    public List<ShopEntity> getAllShops() {
        return shopRepository.findAll();
    }

    public ShopEntity getShopById(Integer id) {
        return shopRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shop not found with id: " + id));
    }

    public void deleteShop(Integer id) {

        if (!shopRepository.existsById(id)) {
            throw new RuntimeException("Shop not found with id: " + id);
        }

        shopRepository.deleteById(id);
    }
}
