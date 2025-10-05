package com.example.cart.model

import jakarta.persistence.Entity
import jakarta.persistence.Id

import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
@Entity
data class Image(
    @Id val id: Long? = null,
    val src: String? = null,
    val position: Int? = null,

    @ManyToOne @JoinColumn(name = "product_id")
    var product: Product? = null
) {
    // Hibernate no-arg constructor
    constructor() : this(0, null, null, null)







}
