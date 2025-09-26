package com.api.springAtelier.SpringBootAtelierAPI.Repositories;

import com.api.springAtelier.SpringBootAtelierAPI.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProductRepo extends JpaRepository<Product, Long> {
}
