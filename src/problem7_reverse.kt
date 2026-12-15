fun getReverse(l:List<Int>){
  println ( l.reversed())

}
fun main(){
    var l : MutableList<Int> =mutableListOf<Int>()

    println("Enter the value of List:")
    for (i in 1..10){
        l.add(readln().toInt())
    }
   getReverse(l)
}