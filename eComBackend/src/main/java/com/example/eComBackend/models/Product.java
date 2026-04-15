package com.example.eComBackend.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Scope("prototype")
public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String name;
  private String description;
  private String brand;
  private double price;
  private String category;
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yy")
  private Date releaseDate;
  private boolean productAvailable;
  private int stockQuantity;
  private String imageName;
  private String imageType;
  @Lob
  private byte[] imageData;

}
