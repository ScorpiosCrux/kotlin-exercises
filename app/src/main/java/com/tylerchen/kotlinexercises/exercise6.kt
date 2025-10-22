package com.tylerchen.kotlinexercises

fun main() {
    val amanda = Person("Amanda", 33, "play tennis", null)
    val atiqah = Person("Atiqah", 28, "climb", amanda)

    amanda.showProfile()
    atiqah.showProfile()
}


class Person(
    val name: String,
    val age: Int,
    val hobby: String?,
    val referrer: Person?
) {

    fun showProfile() {
        println("Name: $name")
        println("Age: $age")
        println(getHobbyString() + " " +  getRefererString() + "\n")
    }

    fun getHobbyString() : String {
        return if (hobby == null){
            "Doesn't have a hobby."
        } else {
            "Likes to $hobby."
        }
    }

    fun getRefererString() : String {
        return if (referrer == null){
            "Doesn't have a referrer."
        } else {
            "Has a referrer named ${referrer.name}, who likes to ${referrer.hobby}."
        }
    }
}