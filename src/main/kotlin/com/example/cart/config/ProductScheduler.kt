package com.example.cart.config

import com.example.cart.model.Product
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate
import java.time.LocalDateTime
import com.example.cart.model.Variant
import com.example.cart.model.Image
import com.example.cart.repo.ProductsRepository

@Component
class ProductScheduler(
    private val productRepository: ProductsRepository,
    private val restTemplate: RestTemplate
) {
    private val mapper = jacksonObjectMapper()

    @Scheduled(fixedRate = 86400000) // every 24h
    fun fetchProducts() {
        val url = "https://famme.no/products.json"
        val response = restTemplate.getForObject(url, String::class.java) ?: return
        val root = mapper.readTree(response)
        val products = root["products"]

        // Delete all old products
        productRepository.deleteAll()

        products.take(50).forEach { productNode ->

            val product = Product(
                id = productNode["id"].asLong(),
                title = productNode["title"].asText(),
                handle = productNode["handle"].asText(),
                bodyHtml = productNode["body_html"]?.asText(),
                vendor = productNode["vendor"]?.asText(),
                productType = productNode["product_type"]?.asText(),
                tags = productNode["tags"].map { it.asText() }.toMutableList(),
                createdAt = LocalDateTime.parse(productNode["created_at"].asText().substring(0, 19)),
                updatedAt = LocalDateTime.parse(productNode["updated_at"].asText().substring(0, 19)),
                variants = mutableListOf(), // will populate later
                images = mutableListOf()    // will populate later
            )

            // Create variants
            val variants = productNode["variants"]?.map { variantNode ->
                Variant(
                    id = variantNode["id"].asLong(),
                    title = variantNode["title"]?.asText(),
                    option1 = variantNode["option1"]?.asText(),
                    option2 = variantNode["option2"]?.asText(),
                    sku = variantNode["sku"]?.asText(),
                    price = variantNode["price"]?.asDouble(),
                    available = variantNode["available"]?.asBoolean(),
                    imageUrl = variantNode["featured_image"]?.get("src")?.asText(),
                    product = product
                )
            }?.toMutableList() ?: mutableListOf()

            // Create images
            val images = productNode["images"]?.map { img ->
                Image(
                    id = img["id"].asLong(),
                    src = img["src"].asText(),
                    position = img["position"].asInt(),
                    product = product
                )
            }?.toMutableList() ?: mutableListOf()

            // Attach variants and images to product
            product.variants.addAll(variants)
            product.images.addAll(images)

            // Save product with its variants and images
            productRepository.save(product)
        }

        println("✅ Fetched and saved ${productRepository.count()} products.")
    }
}
