package com.example.firstkotlinprogram

/*
   Variables are case sensitive in Kotlin

   Types of variables:
   -> Mutable variables: represented by var -> It is like general variable and can be assigned multiple times
   -> Immutable variables: represented by val -> It is a constant variable and cannot be assigned multiple times
                           and can be initialized one single time
 */

fun main(args: Array<String>) {

    var a = 10
    var b = 20
    var c = a + b

    println(c)

   /*
    var age = 10 //valid
    var _age = 20 //valid
    var _age3 = 30 //valid
    var a ge = 10 // invalid
    var 3age = 40 //
   */


    var age = 20
    age = 10
    println(age)


    /*
    val year = 2020
    year = 2019  / cannot change the value as we have defined year using val variable
    */




}