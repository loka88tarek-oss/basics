fun getmin(l1: List<Int>):Int{
  var min:Int= l1.min()
    return min
}
fun main(){
    var l : MutableList<Int> =mutableListOf<Int>()

    println("Enter the value of List:")
    for (i in 1..4){
        l.add(readln().toInt())
    }
    println("Minimum value is ${getmin(l)}")
}