package com.example.advance_android_cse227

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Int451_Class1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_int451_class1)
        addition()
        subtraction()
        multiplication()
        division()
        modulus()

        val a = 10;
        val b = 20;
        if(a>b){
            println("a is greater than b")
        }
        else{
            println("b is greater than a")
        }
        var science = 30
        var english = 24
        var maths = 28
        var avg = (maths + science + english) / 3
        println(avg)
        if(avg>15){
            println("above 50%")
        }
        else{
            println("below 50%")
        }
        val day = 7
        val daytime = when(day){
            1 -> "Monday"
            2 -> "Tuesday"
            3 -> "Wednesday"
            4 -> "Thursday"
            5 -> "Friday"
            6 -> "Saturday"
            7 -> "Sunday"
            else -> "Invalid day"
        }
        println(daytime)

        fun main(){
            for (i in 1..10){
                println(i)
            }
        }
        var count = 5
        while(count>0){
            println(count)
            count--
        }
    }
    fun addition(){
        var a = 10
        var b = 20
        var sum = a + b
        println(sum)
    }
    fun subtraction(){
        var a = 10
        var b = 20
        var sub = a - b
        println(sub)
    }
    fun multiplication(){
        var a = 10
        var b = 20
        var mul = a * b
        println(mul)
    }

    fun division(){
        var a = 10
        var b = 20
        var div = a / b
        println(div)
    }
    fun modulus(){
        var a = 10
        var b = 20
        var mod = a % b
        println(mod)
    }
    override fun onStart() {
        super.onStart()
        println("onStart called")
    }
    override fun onResume() {
        super.onResume()
        println("onResume called")
    }
    override fun onPause() {
        super.onPause()
        println("onPause called")
    }
    override fun onStop() {
        super.onStop()
        println("onStop called")
    }
    override fun onDestroy() {
        super.onDestroy()
        println("onDestroy called")
    }
    override fun onRestart() {
        super.onRestart()
        println("onRestart called")
    }
}