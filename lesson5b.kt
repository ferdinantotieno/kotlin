fun main(){

    val myarea=Square()
    myarea.area()
    myarea.perimeter()

}

class Square{
    var lenght=5

    fun area(){
       var area=lenght*lenght
        println("the area of a square is$area")
    }

    fun perimeter(){
        var perimeter=lenght*4
        println("the perimeter of a square is$perimeter")
    }

}