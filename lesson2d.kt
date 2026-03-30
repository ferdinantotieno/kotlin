fun main(){
    val marks=120
    if (marks>0 && marks<30){
        println("below average")
    }
    else if(marks>30 && marks<=51){
        println("average")
    }
    else if(marks>50 && marks<=71){
        println("above average")
    }
    else if(marks>70 && marks<=100){
        println("you passed")
    }
    else{
        println("ivalid marks")
    }
    
}