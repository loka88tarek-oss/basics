fun getDistinct(l:List<Int>){
    var numOfDistinct=0
    var l=l.sorted()
    var distinct: MutableList<Int> = mutableListOf()
    for ((index1,value) in l.withIndex()){
        if (index1>0&&l[index1]==l[index1-1]){
            continue
        }
        numOfDistinct++
        distinct.add(value)
    }
    println("The number of distinct number : $numOfDistinct");
    println("The distinct numbers is: $distinct");
}
fun main(){
    var l : MutableList<Int> =mutableListOf<Int>()

    println("Enter the value of List:")
    for (i in 1..10){
        l.add(readln().toInt())
    }
    getDistinct(l)
}