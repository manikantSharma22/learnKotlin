fun main() {
    println("Hello World!")
    println("Please enter a number: ")
    val num = readln()
    val intNum = num.toIntOrNull() ?: 0;
//    val isNumberEven = intNum % 2 == 0;
//    println("You've entered the number $intNum and isNumberEven - $isNumberEven")

    val result = if(false) { "Success!"} else { "Failure!"}
    println(result);

    // when expression
    val output = when(intNum) {
        null -> "Invalid number provided"
        2 -> "The number is 2"
        in 10..20 -> "The number is between 10 and 20"
        else -> "I have no idea!"
    }

    println(output);
}
