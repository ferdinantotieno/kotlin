fun main(){
    // parameters-passed in the function definition
    // arguments-passed when calling the function
    greet("jeff")
    sayWelcome("modcom")
}
fun greet(name:String){
println(name)
}
fun sayWelcome(modcom:String){
    println("welcome $modcom")
}