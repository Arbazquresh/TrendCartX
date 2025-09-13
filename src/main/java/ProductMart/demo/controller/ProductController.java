package ProductMart.demo.controller;


import ProductMart.demo.dto.ProductDto;
import ProductMart.demo.entity.ProductEntity;
import ProductMart.demo.services.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class ProductController
{
    @Autowired
   private ProductServices productservice;

    @PostMapping("/product")
    public ProductEntity saveProduct(@RequestBody ProductDto productDto)
    {
        return productservice.addProduct(productDto);

    }

    @GetMapping("/getProduct")
    public List<ProductEntity> getAllProduct()
{
    return productservice.allProduct();
}

@PutMapping("/updateproduct/{id}")
public ProductEntity updateProduct(@RequestBody ProductDto productDto , @PathVariable int id)
{
  return productservice.updateProduct(id,productDto);
}

@DeleteMapping("/deleteproduct/{id}")
public String deleteProduct (@PathVariable  int id)
{
    productservice.deleteProduct(id);
    return "Deleted SuccessFullyyy!!!!";


}

}
