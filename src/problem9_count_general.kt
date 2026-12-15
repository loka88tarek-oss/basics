fun countGeneral(l: List<Int>) {
    val sortedList = l.sorted()
    var count = 1

    for (index in 1..sortedList.size) {
        if (index < sortedList.size && sortedList[index] == sortedList[index - 1]) {
            count++
        } else {
            println("${sortedList[index - 1]}->$count")
            count = 1
        }
    }
}

fun main() {
    val l = mutableListOf<Int>()

    println("Enter the values of the list:")
    for (i in 1..6) {
        l.add(readln().toInt())
    }

    countGeneral(l)
}