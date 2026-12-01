package `06BreakContinue`

fun main() {
    val listOfInt = listOf(1, 2, 3, null, 5, null, 7)
    for (i in listOfInt) {
        if (i == null) break //Break digunakan untuk menghentikan proses iterasi
        println(i)
    }
}