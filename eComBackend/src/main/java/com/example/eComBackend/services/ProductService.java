package com.example.eComBackend.services;

import com.example.eComBackend.models.Product;
import com.example.eComBackend.reposetory.productRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    productRepo repo;

    public ResponseEntity<?> addProduct(Product product, MultipartFile image) throws IOException {
       product.setImageName(image.getOriginalFilename());
       product.setImageType(image.getContentType());
       product.setImageData(image.getBytes());
       return new ResponseEntity<>(repo.save(product), HttpStatus.ACCEPTED);
    }

    public ResponseEntity<List<Product>> getAll() {
        List<Product> p = repo.findAll();
        if(p.size()!=0){
            return new ResponseEntity<>(p, HttpStatus.OK);
        }else {
            return new ResponseEntity<>(p,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<?> getProductById(int id) {
        Optional<Product> pr = repo.findById(id);
        System.out.println(pr.isEmpty());
        try{
            return new ResponseEntity<>(pr.get(),HttpStatus.FOUND);
        }
        catch(Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.ACCEPTED);
        }
    }

    public ResponseEntity<Product> edit(Product product) {
        return new ResponseEntity<>(repo.save(product), HttpStatus.ACCEPTED);
    }

    public ResponseEntity<?> delById(int id) {
        Optional<Product> pr = repo.findById(id);
        try{
            repo.deleteById(id);
            return new ResponseEntity<>(pr.get(),HttpStatus.FOUND);
        }
        catch(Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }

        }


    public ResponseEntity<?> getImage(int id) {
        Optional<Product> pr = repo.findById(id);
        try{
            return ResponseEntity.ok()
                    .contentType(MediaType.valueOf(pr.get().getImageType())) // e.g., image/jpeg
                    .body(pr.get().getImageData());
        }catch(Exception e){
            return new ResponseEntity<>("image not found",HttpStatus.NOT_FOUND);
        }
    }
}
