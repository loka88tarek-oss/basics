fun assignGrades(l: List<Int>){
var bestScore=l.max()
    for ((index1 ,value1) in l.withIndex()){
        when {
            value1 >= bestScore - 10 -> println("Student ${index1+1} score is $value1 and grade is  A")

            value1 >= bestScore - 20 ->  println("Student ${index1 + 1} score is $value1 and grade is B")

            value1 >= bestScore - 30 -> println("Student ${index1 + 1} score is $value1 and grade is C")
            value1 >= bestScore - 40 ->  println("Student ${index1 + 1} score is $value1 and grade is D")
            else -> println("Student ${index1 + 1} score is $value1 and grade is F")
        }
    }
}
fun main(){
    var l : MutableList<Int> =mutableListOf<Int>()
    println("Enter the value of List:")
    for (i in 1..4){
        l.add(readln().toInt())
    }

assignGrades(l)
}