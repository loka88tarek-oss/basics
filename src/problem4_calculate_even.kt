fun calculateEven(l: List<Int>): Unit{
    var sum:Int=0
    for (i in l){
        if (i%2==0){
            sum+=i
        }
    }
    println("Sum of even values is : $sum")
}
fun main(){
    var l : MutableList<Int> =mutableListOf<Int>()
    println("Enter the value of List:")
    for (i in 1..6){
        l.add(readln().toInt())
    }
    calculateEven(l)
}