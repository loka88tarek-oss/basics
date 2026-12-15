fun getSecondSmaallest( l:List<Int>):Int{
 var  l=  l.sorted()
    return l.indexOf(1)
}
fun main(){
    var l : MutableList<Int> =mutableListOf<Int>()

    println("Enter the value of List:")
    for (i in 1..6){
        l.add(readln().toInt())
    }
    println("Second smallest value is ${getSecondSmaallest(l)}")
}