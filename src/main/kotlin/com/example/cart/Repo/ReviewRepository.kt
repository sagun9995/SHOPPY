package com.example.cart.Repo

import com.example.cart.model.Product
import com.example.cart.model.Review
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ReviewRepository : JpaRepository<Review, Long> {
    fun findByProductId(product: Long): List<Review>
    fun findByProduct(product: Product): List<Review>
}
