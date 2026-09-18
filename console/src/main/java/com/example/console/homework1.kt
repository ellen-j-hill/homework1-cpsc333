package com.example.console
import kotlin.collections.get
import kotlin.random.*

fun rulesSet(){
    println("Ranking Random Numbers Game!")
    println("Rules: 10 random numbers between 0 and 999 will be generated. " +
            "Your goal is to place the randomly generated numbers in ascending " +
            "rank order with rank 1 being the lowest and rank 10 being the highest number.")
    println()
    println("You must rank each number as it is generated and numbers cannot change rank after being placed.")
    println()
    println("Numbers can only be placed in an unranked spot and between numbers above/below its value in ascending rank order.")
    println()
    println("The game is over when either a) 10 randomly generated numbers have been correctly placed or" +
            " b) there are no more valid ranks to place the last randomly generated number")
    println()
    println("Good Luck!")
    println()
}
fun generateRandom(): Int {
    var randomNum: Int = Random.nextInt(0,999)
    return randomNum
}
fun gameLoop (){
    var rankedNumbers = arrayOf (-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,)
    for (count in 1..10){
        println("Round $count - Turns Remaining: ${10-count}")
        //Prints Ranked numbers
            for (num in 1..10){
                if(rankedNumbers[num] != -1){
                    println("$num.) ${rankedNumbers[num]}")
                }else{println("$num.) ")
            }}
        //Shows User new Number
            var randomNum: Int = (generateRandom())
            //Checks randomNum for duplicates
                for (num in 1..10) {
                    if (randomNum == rankedNumbers[num]){
                    //AUTHORS NOTE:
                    //There should be some check for making sure there are no duplicate numbers generated. I could not figure that out.
                    //This loop statement scans the array for a duplicate, and would effectively spot it, but I wasn't sure how to prompt it to
                    //Redefine randomNum after it. I understand I didn't implement it, but let the record show I understood the logic behind it!
                    //I also considered using a Mutable Set, but that idea got complicated really quickly... -Ellen
                    }
                }
            println("Your random number is: $randomNum")
        //Prompts User for Ranking
                println("What rank would you like to assign $randomNum?")
                val rankString: String = readln()
                val rankInt: Int = rankString.toInt()
        //Test for Evil Users
                if (rankInt < 0){
                    throw IllegalArgumentException(
                        "Rank must be a positive integer!"
                    )}
                if (rankInt > 10) {
                    throw IllegalArgumentException(
                      "Rank suggested is too high!"
                    )
                }

        //Check Array
            var aCounter: Int = 0
            while (aCounter<10){
                if(rankedNumbers[aCounter]<rankedNumbers[aCounter+1] || rankedNumbers[aCounter] ==-1 || rankedNumbers[aCounter+1] ==-1){
                    //Look at my lovely debugging code!
                    //println(aCounter)
                    //println("Criteria Met")
                    aCounter++
                }else{
                    println("Oh no! Your numbers aren't in the right order :(")
                    println("Better luck next time!")
                    return
                }
            }

        //Assigns given rank to array Index
        if (rankedNumbers[rankInt] != -1){
            println("Oh no! That spot is filled with a different number. Make sure to enter available rankings next time!")
            return
        }else{rankedNumbers[rankInt] = randomNum}

        //Check Array (again)
        var bCounter: Int = 0
        while (bCounter<10){
            if(rankedNumbers[bCounter]<rankedNumbers[bCounter+1] || rankedNumbers[bCounter] ==-1 || rankedNumbers[bCounter+1] ==-1){
                //Look at my beautiful debugging code!
                //println(bCounter)
                //println("Criteria Met")
                bCounter++
            }else{
                println("Oh no! Your numbers aren't in the right order :(")
                println("Better luck next time!")
                return
            }
        }
    }
}

fun main(){
    rulesSet()
    gameLoop()
}

