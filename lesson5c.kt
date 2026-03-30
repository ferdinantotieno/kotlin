fun main(){

    val dogObject=Dog()
    dogObject.eat()
    dogObject.bark()
    // inheritance: is where the child class inherits from the parent class
}

open class Animal{
    fun eat(){
        println("the animal can eat")
    }
}

class Dog:Animal(){

    fun bark(){
        println("the dog can bark")
    }
}