package ProductMart.demo.services;


import ProductMart.demo.dto.ProductDto;
import ProductMart.demo.entity.ProductEntity;
import ProductMart.demo.exceptions.ProductNotFoundException;
import ProductMart.demo.repository.ProductRepository;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServices
{
    @Autowired
    private ProductRepository productRepo;

    public ProductEntity addProduct(ProductDto productDto)
    {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setProductName(productDto.getProductName());
        productEntity.setProductDetails(productDto.getProductDetails());
        productEntity.setProductPrice(productDto.getProductPrice());
        productEntity.setProductQty(productDto.getProductQty());

        productEntity.setActive(true);
        productEntity.setCreatedBy("ADMIN");
        productEntity.setCreatedDate(LocalDateTime.now());

        return productRepo.save(productEntity);

    }


  public List<ProductEntity> allProduct()
  {

      return productRepo.findAll();
  }

public ProductEntity updateProduct(int id , ProductDto productDto)
{

    ProductEntity productEntity=productRepo.findById(id).
            orElseThrow(()->new ProductNotFoundException("Product Not Found By its id"+" "+id));

    productEntity.setProductName(productDto.getProductName());
    productEntity.setProductDetails(productDto.getProductDetails());
    productEntity.setProductPrice(productDto.getProductPrice());
    productEntity.setProductQty(productDto.getProductQty());

    productEntity.setActive(true);
    productEntity.setUpdatedBy("USER");
    productEntity.setUpdatedDateTime(LocalDateTime.now().withNano(0));

    return productRepo.save(productEntity);
}

public void deleteProduct(int id)
{
    if(!productRepo.existsById(id))
    {
        throw new ProductNotFoundException("Product is not found by id"+id);
    }
    else {
      productRepo.deleteById(id);
    }
}


}
