package com.api.springAtelier.SpringBootAtelierAPI.Controllers;


import com.api.springAtelier.SpringBootAtelierAPI.Exceptions.ResourceNotFoundException;
import com.api.springAtelier.SpringBootAtelierAPI.Models.Product;
import com.api.springAtelier.SpringBootAtelierAPI.Repositories.IProductRepo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/v1")
public class ProductController {

    private final IProductRepo productRepo;

    public ProductController(IProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable(value = "id") Long prodId) throws ResourceNotFoundException {
        return productRepo.findById(prodId)
                .orElseThrow(() -> new ResourceNotFoundException("produit avc ID : " + prodId + " est inexistant"));
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable(value = "id") Long prodId) throws ResourceNotFoundException {
        Product prod = productRepo.findById(prodId)
                .orElseThrow(() -> new ResourceNotFoundException("produit avc ID : " + prodId + " est inexistant"));

        productRepo.delete(prod);
    }

    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable(value = "id") Long prodId,
                                 @Validated @RequestBody Product product) throws ResourceNotFoundException{

        Product prod = productRepo.findById(prodId)
                .orElseThrow(() -> new ResourceNotFoundException("produit avc ID : " + prodId + " est inexistant"));

        prod.setNameProduct(product.getNameProduct());
        prod.setPriceProduct(product.getPriceProduct());

        return productRepo.save(prod);
    }

    @PostMapping("/products")
    public Product createProduct(@Validated @RequestBody Product product) {
        return productRepo.save(product);
    }
}
