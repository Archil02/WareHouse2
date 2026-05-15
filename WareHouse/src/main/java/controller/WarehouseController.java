package controller;

import Dto.WareHouseDto;
import entity.WarehouseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.WarehouseService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/warehouses")
public class WarehouseController {

    private final WarehouseService warehouseService;


    @GetMapping
    public ResponseEntity<List<WarehouseEntity>> getAllWarehouses() {
        return ResponseEntity.ok(warehouseService.getAllWarehouses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseEntity> getWarehouseById(@PathVariable Integer id) {
        return ResponseEntity.ok(warehouseService.getWarehouseById(id));
    }


    @PostMapping
    public ResponseEntity<WarehouseEntity> createWarehouse(@RequestBody WareHouseDto dto) {
        return ResponseEntity.ok(warehouseService.createWarehouse(dto));
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWarehouse(@PathVariable Integer id) {
        warehouseService.deleteWarehouse(id);
        return ResponseEntity.ok().build();
    }
}