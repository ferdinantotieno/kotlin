fun main(){
    // when statement-replaces else if
    val marks=120
    when(marks){
        in 0..30->println("Below Average")
        in 31..50->println("Average")
        in 51..70->println("Above Average")
        in 71..100->println("Passed")

        else->println("Invalid marks")
    }
    val day=4
    when(day){
         1->println("monday")
         2->println("tueday")
         3->println("wednesday")
         4->println("thursday")
         5->println("friday")
         6->println("saturday")
         7->println("sunday")
    }
}