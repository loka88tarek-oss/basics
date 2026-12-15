fun selectionSort(l: MutableList<Int>) {
    for (i in 0 until l.size - 1) {
        var minIndex = i

        for (j in i + 1 until l.size) {
            if (l[j] < l[minIndex]) {
                minIndex = j
            }
        }

        val temp = l[i]
        l[i] = l[minIndex]
        l[minIndex] = temp
    }
}

fun main() {
    val l = mutableListOf<Int>()

    println("Enter the values of the list:")
    for (i in 1..6) {
        l.add(readln().toInt())
    }

    selectionSort(l)
    println(l)
}