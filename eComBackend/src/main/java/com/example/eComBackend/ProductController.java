package com.example.eComBackend;

import com.example.eComBackend.models.Product;
import com.example.eComBackend.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart("product") Product product, @RequestPart("image") MultipartFile image) throws IOException {
        return productService.addProduct(product,image);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<?> addProduct(@PathVariable  int id){
        return productService.getProductById(id);
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return productService.getAll();
    }

    @PostMapping("/edit")
    public ResponseEntity<Product> editProduct(@RequestBody  Product product){
        return productService.edit(product);
    }

    @PostMapping("/delete/{id}")
    public  ResponseEntity<?> deleteProductById(@PathVariable  int id){
        return  productService.delById(id);
    }

    @GetMapping("/product/image/{id}")
    public ResponseEntity<?> getProductImage(@PathVariable int id){
        return productService.getImage(id);
    }


}
