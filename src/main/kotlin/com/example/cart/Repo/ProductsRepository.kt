package com.example.cart.repo

import com.example.cart.model.Product
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ProductsRepository : JpaRepository<Product, Long> {
    fun findByTitleContainingIgnoreCase(title: String): List<Product>
}
