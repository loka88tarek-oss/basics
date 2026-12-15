fun containsValue(l1: List<Int>,targetVal:Int): Unit{
    if (targetVal in l1){
        println("Yes")
    }else{
        println("No")
    }
}
fun main(){
    var l : MutableList<Int> =mutableListOf<Int>()
    println("Enter the value of List:")
    for (i in 1..4){
        l.add(readln().toInt())
    }
    println("Enter the target value:")
    var target:Int=readln().toInt()
    containsValue(l,target)

}