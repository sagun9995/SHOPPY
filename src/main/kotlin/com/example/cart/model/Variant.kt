package com.example.cart.model

import com.example.cart.model.Product
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne

@Entity
data class Variant(
    @Id val id: Long = 0,
    val title: String? = null,
    val option1: String? = null,
    val option2: String? = null,
    val sku: String? = null,
    val price: Double? = null,
    val available: Boolean? = null,
    val imageUrl: String? = null,

    @ManyToOne @JoinColumn(name = "product_id")
    var product: Product? = null
) {
    // No-arg constructor for Hibernate
    constructor() : this(0, null, null, null, null, null, null, null, null)
    {
        fun toString(): String {
            return "Variant(id=$id, title=$title, price=$price, sku=$sku)"
        }
}





}