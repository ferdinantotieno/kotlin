fun main(){
    // using if statement or when statement, create a program to find if given year is leap or not
    
    val year=2042
    if(year%4==0){
        println("this is a leap year")
    }
    else{
        println("this is not a leap year")
    }

    val Year=2038
    when(Year%4){
    0->println("this is a leap year")
    else ->println("")
    }

    val number=17
    if(number%2==0){
        println("this is not odd number")
    }
    else{
        println("this is odd number")
    }

    val Number=19
    when(Number%2){
    0->println("this is not odd number")
    else->println("")
    }
}