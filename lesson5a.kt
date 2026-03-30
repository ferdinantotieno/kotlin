fun main(){
    // oop- object oriented programming
    // is a paradigm based on organizing software design around data,or"objects",rather that functions and logic

    val myobject=Person()
    myobject.eat()
    myobject.speak()
    myobject.yawn()
}

class Person {

    // state of class person

    var name="joe"
    var age=10

    fun speak(){
        println("the person $name can speak")
    }

    fun eat(){
        println("the person $name can eat and is $age years old")
    }

    fun yawn(){
        println("the person $name can yawn  and is $age years old")
    }
    
}