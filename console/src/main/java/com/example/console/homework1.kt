package com.example.console
import kotlin.random.*
//Hello! This is for the homework redo, and I am attempting the all of the bonus if still applicable:
//1- Play Again prompt
//2- Custom Range (<-- oh my god did this make testing easier)
//3- Loss condition automatic detection
    fun gameLoop(min: Int, max: Int) {
        var rankedNumbers: Array<Int?> = arrayOfNulls(10)
        for (count in 1..10) {
            println("***********")
            println("Round $count - Turns Remaining: ${11 - count}")
            println("Range: $min - $max")
            println("***********")
            //Prints Ranked numbers
            for (num in 0..9) {
                if (rankedNumbers[num] != null) {
                    println("${num+1}.) ${rankedNumbers[num]}")
                } else {
                    println("${num+1}.) ")
                }
            }
            //Shows User new Number
            var randomNum: Int = (generateRandom(min, max))
            //Checks randomNum for duplicates
            var isDuplicate = true
            while (isDuplicate) {
                var flaggedValue = false
                for (num in 0..9) {
                    if (randomNum == rankedNumbers[num]) {
                        //generating new number...
                        // println("Found duplicate at Rank: $num")
                        flaggedValue = true
                        randomNum = (generateRandom(min, max))
                    }
                }
                if (!flaggedValue){
                    isDuplicate = false
                }
            }

            println("Your random number is: $randomNum")
            //Checks if a valid move exists
            if (!isValidMove(rankedNumbers, randomNum)){
                println("Oh no! There are no valid moves remaining!")
                println("Game Over! Better luck next time :( ")
                return
            }

            //Prompts User for Ranking
            println("What rank would you like to assign $randomNum?")
            var rankInt: Int? = readln().toIntOrNull()
            var validRanking: Boolean = false
            while (validRanking == false) {
                //Test for Evil Users
                if (rankInt == null||rankInt <= 0 ) {
                    println("Rank must be a positive integer!")
                    rankInt = readln().toIntOrNull()
                } else if (rankInt > 10) {
                    println("Rank suggested is too high!")
                    rankInt = readln().toIntOrNull()
                } else if ((rankedNumbers[rankInt-1]) != null) {
                    println("Oh no! That spot is already full with ${rankedNumbers[rankInt-1]}")
                    println("Select a different ranking: ")
                    rankInt = readln().toIntOrNull()
                } else {
                validRanking = true
                }
            }
            //Assign Random number to valid ranking
            rankedNumbers[rankInt!!-1] = randomNum

            //Check Array
                if (!isArraySorted(rankedNumbers)){
                    println("Oh no! Your numbers aren't in the right order:(")
                    println("Game Over! Better luck next time!")
                    return
                }
        }
        winMessage(rankedNumbers)
    }
    fun printRulesSet() {
        println("Ranking Random Numbers Game!")
        println("Rules: 10 random numbers within the range you specify will be generated.")
        println("Your goal is to place the randomly generated numbers in ascending")
        println("rank order with rank 1 being the lowest and rank 10 being the highest number.")
        println("You must rank each number as it is generated and numbers cannot change rank after being placed.")
        println("Numbers can only be placed in an unranked spot and between numbers above/below its value in ascending rank order.")
        println()
        println("The game is over when either:")
        println("a) 10 randomly generated numbers have been correctly placed or")
        println("b) there are no more valid ranks to place the last randomly generated number")
        println("Good Luck!")
        println()
    }
    fun generateRandom(min: Int, max: Int): Int {
        val randomNum: Int = Random.nextInt(min, max+1)
        return randomNum
    }
    fun main() {
        var activeGame = "y"
        var min = 0
        var max = 1
        printRulesSet()
        while (activeGame == "y") {
            var validRange = false
            while (validRange == false){
                min = getMin()
                max = getMax()
                validRange = checkValue(min, max)
            }
            println("Range: $min - $max")
            gameLoop(min,max)
            println()
            println("Play Again? (y/n)")
            activeGame = readln().lowercase()
            while(activeGame !="y" && activeGame !="n"){
                println ("Invalid input! Please enter y or n")
                activeGame = readln().lowercase()
            }
        }
        println("Thank you for playing my game! :)")
    }
    fun checkValue(min: Int, max: Int): Boolean{
       if (min > max) {
            println("Invalid range.")
            println("The minimum must be less than the maximum.")
            return false
       }
        if (max - min + 1 < 10) {
            println("Invalid range.")
            println("There must be 10 valid numbers!")
            return false
        }
        return true
    }
    fun getMin(): Int{
        println("What would you like the (inclusive) minimum value to be? The default is 0")
        println()
        return readln().toIntOrNull() ?: 0
    }
    fun getMax(): Int{
        println("What would you like the (inclusive) maximum value to be? The default is 999")
        println()
        return readln().toIntOrNull() ?: 999
    }
    fun isArraySorted(rankedNumbers: Array<Int?>): Boolean {
        var lastValidNum: Int? = null

        for(i in 0..9){
            val current = rankedNumbers[i]
            if(current !=null){
                if(lastValidNum != null && current < lastValidNum){
                    return false
                }
                lastValidNum = current
            }
        }
        return true
    }
    fun isValidMove(rankedNumbers: Array<Int?>, newNumber: Int):Boolean {
        for (i in 0..9){
            if (rankedNumbers[i] == null){
                rankedNumbers[i] = newNumber
                val isMoveValid = isArraySorted(rankedNumbers)
                rankedNumbers[i] = null
                if (isMoveValid) {return true}
            }
        }
        return false
    }
    fun winMessage(rankedNumbers: Array<Int?>) {
        println("**********")
        println("CONGRATULATION! YOU SUCCESSFULLY ORGANIZED THE NUMBERS!")
        println("Your final arrangement was...")
        println("**********")
        for (i in 0..9) {
            println("${i+1}.) ${rankedNumbers[i]}")
        }
        println("You won immense bragging rights today...")
        println("**********")
    }
