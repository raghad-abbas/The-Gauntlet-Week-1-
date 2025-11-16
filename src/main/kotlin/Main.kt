package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    // 1. Personalized Greeting
            //-- Program that asks for a user's name and their favorite color, and then prints a personalized message.
            println("Running Personalized Greeting:")
            val name = "Raghad"
            val color = "yellow"
            println("Hello $name! I see your favorite color is $color.")
            println("---------------------------------------------------")

    // 2. Even or Odd
            //-- Program that takes an integer and prints whether it is "Even" or "Odd".
            println("Running Even or Odd:")
            val number = 7
            if (number % 2 == 0) {
                println("The number $number is Even.")
            } else {
                println("The number $number is Odd.")
            }
            println("---------------------------------------------------")

    // 3. Age in a Decade
            //--  Program that asks for a user's current age and calculates what their age will be in 10 years .
            println("Running Age in a Decade:")
            val age = 21
            val futureAge = age + 10
            println("In 10 years, you will be $futureAge years old.")
            println("---------------------------------------------------")

    // 4. Sum of Numbers
            //-- Program that calculates the sum of all integers from 1 up to a given number N .
            println("Running Sum of Numbers:")
            val N = 100
            var sum = 0
            for (i in 1..N) {
                sum += i
            }
            println("The sum of numbers from 1 to $N is $sum.")
            println("---------------------------------------------------")

    // 5. Access Control
            //--  Program that checks if a user's age is 18 or older. It should print true if they have access.
            println("Running Access Control:")
            val accessAge = 15
            val accessGranted = accessAge >= 18
            println("Access Granted: $accessGranted")
            println("---------------------------------------------------")
    }
