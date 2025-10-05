package com.example.cart

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling

@SpringBootApplication
@EnableScheduling
class AIcartApplication

fun main(args: Array<String>) {
	runApplication<AIcartApplication>(*args)
}
