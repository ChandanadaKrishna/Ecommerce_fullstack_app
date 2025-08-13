package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.entity.ProductCategory;

@CrossOrigin("http://localhost:3000")
@RepositoryRestResource(path = "category")
public interface ProductCategeoryRepo extends JpaRepository<ProductCategory, Long>{

}
