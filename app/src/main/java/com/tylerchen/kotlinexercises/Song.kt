package com.tylerchen.kotlinexercises

// Exercise 3

fun main() {
    val brunoSong = Song("We Don't Talk About Bruno", "Encanto Cast", 2022, 1_000_000)
    brunoSong.printDescription()
    println(brunoSong.isPopular)
}

// Cool and clean syntax for multiple variables
class Song (
    val title: String,
    val artist: String,
    val publishYear: Int,
    val playCount: Long
){
    // Retrieve a boolean without a function call.
    val isPopular: Boolean
        get() = playCount >= 1000

    // String interpolation just like Dart.
    fun printDescription() {
        println("$title, performed by $artist, was released in $publishYear.")
    }

}
