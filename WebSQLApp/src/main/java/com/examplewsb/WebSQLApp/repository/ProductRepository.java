package com.examplewsb.WebSQLApp.repository;

import com.examplewsb.WebSQLApp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("SELECT p.prodId FROM Product p ORDER BY p.prodId ASC")
    List<Integer> findAllIdsSorted();

    @Query("SELECT p FROM Product p WHERE LOWER(p.prodName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchByName(@Param("keyword") String keyword);

    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> filterByPriceRange(@Param("minPrice") double minPrice, @Param("maxPrice") double maxPrice);


    boolean existsByProdName(String prodName);
}
