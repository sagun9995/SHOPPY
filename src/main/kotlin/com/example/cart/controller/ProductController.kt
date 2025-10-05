package com.example.cart.controller

import com.example.cart.model.Image
import com.example.cart.model.Product
import com.example.cart.model.Variant
import com.example.cart.repo.ProductsRepository
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*


@Controller
class ProductController(
    private val productRepository: ProductsRepository
) {

    // Serve main page
    @GetMapping("/")
    fun home(): String = "index"  // your main Thymeleaf file (the one with Load button)

    // ✅ When "Load Products" button clicked (hx-get="/products")
    @GetMapping("/products")
    fun getProducts(model: Model): String {
        val products = productRepository.findAll()
        model.addAttribute("products", products)
        println("Fetched ${products.size} products") // Optional: check how many products

        return "fragments/product-table :: table"
    }


    // Add product with optional variant and image
    @PostMapping("/add")
    fun addProduct(
        @RequestParam title: String,
        @RequestParam(required = false) handle: String?,
        @RequestParam(required = false) price: Double?,
        @RequestParam(required = false) imageUrl: String?, model: Model
    ): String {
        val productId = System.currentTimeMillis() // unique ID

        val newProduct = Product(
            id = productId,
            title = title,
            handle = handle ?: "",
            variants = if (price != null) mutableListOf(
                Variant(
                    id = System.currentTimeMillis(),
                    price = price,
                    product = null // will be set later by JPA if needed
                )
            ) else mutableListOf(),
            images = if (!imageUrl.isNullOrBlank()) mutableListOf(
                Image(
                    id = System.currentTimeMillis(),
                    src = imageUrl,
                    position = 1,
                    product = null // will be set later by JPA
                )
            ) else mutableListOf()
        )

        productRepository.save(newProduct)

        val products = productRepository.findAll()
        model.addAttribute("products", products)
        return "fragments/product-table :: table"
    }

    @GetMapping("/search-products")
    fun searchProducts(@RequestParam query: String, model: Model): String {
        val products =
            if (query.isEmpty()) productRepository.findAll() else productRepository.findByTitleContainingIgnoreCase(
                query
            )
        model.addAttribute("products", products)
        return "fragments/product-table :: table"
    }

    @GetMapping("/edit/{id}")
    fun editProduct(@PathVariable id: Long, model: Model): String {
        val product = productRepository.findById(id).orElseThrow()
        model.addAttribute("products", product)
        return "fragments/edit-update"
    }

    @PostMapping("/edit")
    fun updateProduct(
        @RequestParam id: Long,
        @RequestParam title: String,
        @RequestParam handle: String,
        model: Model
    ): String {
        val product = productRepository.findById(id).orElseThrow()
        product.title = title
        product.handle = handle
        productRepository.save(product)
        model.addAttribute("products", productRepository.findAll())
        return "fragments/product-table :: table"
    }
    @PostMapping("/delete/{id}")
    fun deleteProduct(@PathVariable id: Long, model: Model): String {
        productRepository.deleteById(id)
        model.addAttribute("products", productRepository.findAll())
        return "fragments/product-table :: table"
    }
}
