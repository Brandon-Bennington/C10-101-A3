package com.example.c10_101_a3

fun main() {
    // LIST EXAMPLE: DUPLICATES ARE ALLOWED
    val fruits = listOf("Apple", "Banana", "Orange", "Banana")

    println(fruits)
    println("First fruit: ${fruits[0]}")
    println("Second fruit: ${fruits[1]}")

    // SET EXAMPLE: DUPLICATES ARE NOT ALLOWED
    val subjects = setOf("UX/UI", "Programming", "Math", "Programming", "Kotlin")

    println(subjects)

    val colors = setOf("Red", "Orange", "Yellow", "Green", "Red", "Purple", "Green")

    println("Unique colors: $colors")
    println("Total of unique colors: ${colors.size}")

    // CHALLENGE 1
    val hobbies = setOf("Reading", "Gaming", "Swimming", "Reading", "Movies", "Gaming")
    println("Hobbies: $hobbies")
    println("Total number of unique hobbies: ${hobbies.size}")

    // MAP EXAMPLE
    val student = mapOf("name" to "Claudia", "age" to 32, "major" to "Computer Engineering")

    println(student)
    println("Student name: ${student["name"]}")
    println("Student age: ${student["age"]}")
    println("Student major: ${student["major"]}")

    // CHALLENGE 2
    val capitals = mapOf(
        "USA" to "Washington D.C.",
        "France" to "Paris",
        "Japan" to "Tokyo",
        "Brazil" to "Brasilia")

    println("Countries and Capitals: $capitals")
    println("The capital of France is: ${capitals["France"]}")

    for ((country, capital) in capitals) {
        println("The capital of $country is $capital")
    }

    // CHALLENGE 3
    println("\n--- CHALLENGE 3 ---")
    val favApps = listOf("YouTube", "Reddit", "Instagram", "Robinhood", "WhatsApp")
    println("Favorite Apps: ${favApps.joinToString(", ")}")

    val favMovies = setOf("The Departed", "The Dark Knight", "The Godfather", "Gladiator", "The Town", "Heat", "The Departed", "The Town")
    println("My Favorite Movies are: ${favMovies.joinToString(", ")}")

    val myProfile = mapOf(
        "name" to "Brandon",
        "age" to 39,
        "city" to "Rio de Janeiro",
        "major" to "Finance"
    )
    println("Personal Profile:")
    for ((key, value) in myProfile) {
        println("${key.replaceFirstChar { it.uppercase() }}: $value")
    }

    // IMMUTABLE LIST EXAMPLE
    val cars = listOf("BMW", "Honda", "Toyota", "Kia", "Chevrolet")

    println(cars)
    println("First car: ${cars[0]}")
    println("Second car: ${cars[1]}")

    for (car in cars) {
        println(car)
    }

    // CHALLENGE: IMMUTABLE LIST OF MOVIES
    val myFavMovies = listOf("The Departed", "The Dark Knight", "The Godfather", "Gladiator", "The Town")

    println("\nFull list of movies:")
    for (movie in myFavMovies) {
        println(movie)
    }

    println("First movie: ${myFavMovies.first()}")
    println("Last movie: ${myFavMovies.last()}")

    // MUTABLE LIST: ADDING ITEMS
    val TVBrands = mutableListOf("LG", "Samsung", "TLC")

    TVBrands.add("Sony")

    println(TVBrands)

    // REMOVING ITEMS
    TVBrands.remove("LG")

    println(TVBrands)

    // UPDATING ITEMS
    TVBrands[1] = "Hisense"
    println(TVBrands)

    // CHALLENGE: MUTABLE LIST OF FOODS
    val favFoods = mutableListOf("Pizza", "Sushi", "Burgers")
    println("\nInitial favorite foods: $favFoods")

    favFoods.add("Tacos")
    println("After adding a food: $favFoods")

    favFoods.remove("Sushi")
    println("After removing a food: $favFoods")

    favFoods[0] = "Pasta"
    println("After replacing a food: $favFoods")
}
