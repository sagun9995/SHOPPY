package com.example.cart.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "review")
data class Review(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    var product: Product? = null,

    var rating: Int = 0,

    var comment: String = "",

    var createdAt: LocalDateTime = LocalDateTime.now()
) {
    constructor() : this(null, null, 0, "", LocalDateTime.now())
}
