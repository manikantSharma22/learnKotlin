fun main() {
    println("Enter the input")
    val input = readln()

    for(i in input.lastIndex downTo 0){
        println(input[i])
    }

    val finalString = buildString {
        for(i in input.lastIndex downTo 0){
            append(input[i])
        }
    }
    println("finalString $finalString")
}