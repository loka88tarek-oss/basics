fun getAvg(l: List<Int>):Int{
    var sum=0
    for (i in l){
        sum+=i
    }
    var avg=sum/l.size
    return avg
}


fun analyzeScore(l: List<Int>){
    var aboveAvg=0
    var belowAvg=0

    var equalAvg=0
for (i in l){
    if (i >getAvg(l)){
        aboveAvg++
    } else if (i<getAvg(l) ){

        belowAvg++
    }else{
        equalAvg++
    }

}
    println("Above average: $aboveAvg")
    println("Below average: $belowAvg")
    println("Equal average: $equalAvg")
}
fun main(){
    var l : MutableList<Int> =mutableListOf<Int>()

    println("Enter the value of List:")
    for (i in 1..4){
        l.add(readln().toInt())
    }
    analyzeScore(l)
}