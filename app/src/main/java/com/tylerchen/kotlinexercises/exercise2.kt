package com.tylerchen.kotlinexercises

fun main() {
    // Fill in the code.

    printFinalTemperature(27.0, "Celsius", "Fahrenheit", { convertCelsiusToFahrenheit(27.0) })

    // Here we learnt that when we use lambda functions without a param name, you can use "it"
    // as the default variable name.
    printFinalTemperature(350.0, "Kelvin", "Celsius", { it - 273.15 })

    // When the lambda function is the last parameter of a function, Kotlin has syntactic sugar where
    // you can put it outside of the parenthesis.
    printFinalTemperature(10.0, "Fahrenheit", "Celsius") {5.0/9.0 * (it-32) + 273.15}
}

// First lesson is that 9/5 automatically results in an Integer. You need to specify 9.0 OR
// 5.0 to let the compiler know it is a Double.
fun convertCelsiusToFahrenheit(celsius: Double) : Double{
    return (9.0 / 5.0 * celsius) + 32
}

fun printFinalTemperature(
    initialMeasurement: Double,
    initialUnit: String,
    finalUnit: String,
    conversionFormula: (Double) -> Double
) {
    val finalMeasurement = String.format("%.2f", conversionFormula(initialMeasurement)) // two decimal places
    println("$initialMeasurement degrees $initialUnit is $finalMeasurement degrees $finalUnit.")
}