package com.example.cart.model

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import java.time.LocalDateTime

@Entity
data class Product(
    @Id var id: Long?=null,
    var title: String = "",
    var handle: String = "",
    @Column(columnDefinition = "TEXT")
    val bodyHtml: String? = null,
    val vendor: String? = null,
    val productType: String? = null,

    @ElementCollection
        var tags: MutableList<String> = mutableListOf(),
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null,

    @OneToMany(mappedBy = "product", cascade = [CascadeType.ALL], orphanRemoval = true)
        var variants: MutableList<Variant> = mutableListOf(),

    @OneToMany(mappedBy = "product", cascade = [CascadeType.ALL], orphanRemoval = true)
        var images: MutableList<Image> = mutableListOf()
) {
        constructor() : this(0)

        override fun toString(): String {
                return "Product(id=$id, title=$title, handle=$handle, variants=${variants.size}, images=${images.size})"
        }
}


