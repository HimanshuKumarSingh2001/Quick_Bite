package com.example.demo.repositories;


import org.springframework.data.repository.CrudRepository;

import com.example.demo.entities.Product;

import java.util.List;

public interface ProductRepository extends CrudRepository<Product,Integer>
{
	public Product findByPname(String name);

    static List<Product> findByCategory(String category) {
        return null;
    }


}