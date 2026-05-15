package service;

import Dto.WareHouseDto;
import entity.WarehouseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import repository.WarehouseRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public WarehouseEntity createWarehouse(WareHouseDto dto) {

        WarehouseEntity warehouse = new WarehouseEntity();
        warehouse.setName(dto.getName());

        return warehouseRepository.save(warehouse);
    }

    public List<WarehouseEntity> getAllWarehouses() {
        return warehouseRepository.findAll();
    }

    public WarehouseEntity getWarehouseById(Integer id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));
    }

    public void deleteWarehouse(Integer id) {

        if (!warehouseRepository.existsById(id)) {
            throw new RuntimeException("Warehouse not found with id: " + id);
        }

        warehouseRepository.deleteById(id);
    }
}
