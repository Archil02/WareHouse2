package service;

import Dto.ProductDto;
import entity.ProductEntity;
import entity.ShopEntity;
import entity.WarehouseEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import repository.ProductRepository;
import repository.ShopRepository;
import repository.WarehouseRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ShopRepository shopRepository;
    private final WarehouseRepository wareHouseRepository;

    public ProductEntity createProduct(ProductDto dto){
        ShopEntity shop = shopRepository.findById(dto.getShopId()).orElseThrow(()->
                new RuntimeException("Shop not found with id: " + dto.getShopId()));

        WarehouseEntity warehouse = wareHouseRepository.findById(dto.getWarehouseId()).orElseThrow(()->
                new RuntimeException("Warehouse not found with id: " + dto.getWarehouseId()));

        ProductEntity productEntity = new ProductEntity();
        productEntity.setName(dto.getName());
        productEntity.setPrice(dto.getPrice());
        productEntity.setPrice(dto.getPrice());
        productEntity.setShop(shop);
        productEntity.setWarehouse(warehouse);

        return productRepository.save(productEntity);
    }

    public List<ProductEntity> getAllProducts(){
        return productRepository.findAll();
    }

    public ProductEntity getProductById(Integer id){
        return productRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Product not found with id: " + id));
    }

    public void deleteProduct(Integer id) {

        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }

        productRepository.deleteById(id);
    }

}
