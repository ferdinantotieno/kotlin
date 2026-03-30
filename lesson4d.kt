fun main(){
    addition(40,50)
    subtraction(56,49)
    multiplication(12,12)
    division(81,9)
    modulus(9,4)

}
fun addition(num1:Int,num2:Int){
    val addition=num1+num2
    println("the answer is $addition")
}
fun subtraction(num1:Int,num2:Int){
    val subtraction=num1-num2
    println("the answer is $subtraction")
}
fun multiplication(num1:Int,num2:Int){
    val multiplication=num1*num2
    println("the answer is $multiplication")
}
fun division(num1:Int,num2:Int){
    val division=num1/num2
    println("the answer is $division")
}
fun modulus(num1:Int,num2:Int){
    val modulus=num1%num2
    println("the answer is $modulus")
}